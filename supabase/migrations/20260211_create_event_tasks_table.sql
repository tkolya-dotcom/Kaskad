-- Create event_tasks table for tasks associated with calendar events
CREATE TABLE public.event_tasks (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    event_id TEXT REFERENCES public.calendar_events(id) ON DELETE CASCADE,
    created_by UUID REFERENCES auth.users(id) ON DELETE SET NULL,
    assigned_to UUID REFERENCES auth.users(id) ON DELETE SET NULL,
    title TEXT NOT NULL,
    description TEXT,
    status TEXT NOT NULL DEFAULT 'new' CHECK (status IN ('new', 'planned', 'in_progress', 'done')),
    due_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- Create indexes for better performance
CREATE INDEX idx_event_tasks_event_id ON public.event_tasks(event_id);
CREATE INDEX idx_event_tasks_assigned_to ON public.event_tasks(assigned_to);
CREATE INDEX idx_event_tasks_status ON public.event_tasks(status);
CREATE INDEX idx_event_tasks_due_at ON public.event_tasks(due_at);

-- Enable Row Level Security
ALTER TABLE public.event_tasks ENABLE ROW LEVEL SECURITY;

-- RLS Policies for event_tasks
-- Admins and teachers can view all tasks in their studio
CREATE POLICY "Admins and teachers can view all tasks in their studio" ON public.event_tasks
    FOR SELECT USING (
        EXISTS (
            SELECT 1 FROM public.profiles p
            WHERE p.id = auth.uid()
            AND p.role IN ('admin', 'teacher', 'super_admin')
            AND p.studio_id = (
                SELECT ce.studio_id FROM public.calendar_events ce WHERE ce.id = event_tasks.event_id
            )
        )
    );

-- Parents and children can view tasks assigned to them or related to their groups
CREATE POLICY "Parents and children can view assigned tasks" ON public.event_tasks
    FOR SELECT USING (
        EXISTS (
            SELECT 1 FROM public.profiles p
            WHERE p.id = auth.uid()
            AND p.role IN ('parent', 'child')
            AND (
                event_tasks.assigned_to = auth.uid()
                OR event_tasks.event_id IN (
                    SELECT ce.id FROM public.calendar_events ce
                    WHERE ce.group_name IN (
                        SELECT DISTINCT ce2.group_name FROM public.calendar_events ce2
                        JOIN public.profiles p2 ON p2.studio_id = ce2.studio_id
                        WHERE p2.id = auth.uid()
                    )
                )
            )
        )
    );

-- Users can insert tasks if they are admin/teacher or assigned to the event
CREATE POLICY "Users can insert tasks in their studio" ON public.event_tasks
    FOR INSERT WITH CHECK (
        EXISTS (
            SELECT 1 FROM public.profiles p
            WHERE p.id = auth.uid()
            AND p.role IN ('admin', 'teacher', 'super_admin')
            AND p.studio_id = (
                SELECT ce.studio_id FROM public.calendar_events ce WHERE ce.id = event_tasks.event_id
            )
        )
    );

-- Users can update tasks they created or are assigned to
CREATE POLICY "Users can update their tasks" ON public.event_tasks
    FOR UPDATE USING (
        created_by = auth.uid() OR assigned_to = auth.uid()
        OR EXISTS (
            SELECT 1 FROM public.profiles p
            WHERE p.id = auth.uid()
            AND p.role IN ('admin', 'teacher', 'super_admin')
        )
    );

-- Trigger for updated_at
CREATE TRIGGER handle_event_tasks_updated_at
    BEFORE UPDATE ON public.event_tasks
    FOR EACH ROW EXECUTE FUNCTION public.handle_updated_at();