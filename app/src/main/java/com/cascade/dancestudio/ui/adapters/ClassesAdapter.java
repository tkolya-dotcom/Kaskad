package com.cascade.dancestudio.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.remote.dto.ClassItem;
import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for displaying classes in the teachers dashboard
 */
public class ClassesAdapter extends RecyclerView.Adapter<ClassesAdapter.ClassViewHolder> {

    private List<ClassItem> classes = new ArrayList<>();
    private OnClassClickListener listener;

    public interface OnClassClickListener {
        void onClassClick(ClassItem classItem);
    }

    public ClassesAdapter(OnClassClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ClassViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_class, parent, false);
        return new ClassViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ClassViewHolder holder, int position) {
        ClassItem classItem = classes.get(position);
        holder.bind(classItem);
    }

    @Override
    public int getItemCount() {
        return classes.size();
    }

    public void setClasses(List<ClassItem> classes) {
        this.classes = classes != null ? classes : new ArrayList<>();
        notifyDataSetChanged();
    }

    class ClassViewHolder extends RecyclerView.ViewHolder {
        private final TextView classNameTextView;
        private final TextView classTimeTextView;
        private final TextView studentCountTextView;

        public ClassViewHolder(@NonNull View itemView) {
            super(itemView);
            classNameTextView = itemView.findViewById(R.id.className);
            classTimeTextView = itemView.findViewById(R.id.classTime);
            studentCountTextView = itemView.findViewById(R.id.classLocation);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onClassClick(classes.get(position));
                }
            });
        }

        public void bind(ClassItem classItem) {
            classNameTextView.setText(classItem.getName());
            classTimeTextView.setText(classItem.getTime());
            String location = classItem.getRoom();
            if (location == null || location.trim().isEmpty()) {
                location = itemView.getContext().getString(R.string.studio_location);
            }
            studentCountTextView.setText(location);
        }
    }
}
