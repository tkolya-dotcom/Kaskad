package com.cascade.dancestudio.ui.parents.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.cascade.dancestudio.databinding.ItemChildBinding;
import com.cascade.dancestudio.ui.viewmodel.ParentsDashboardViewModel;
import java.util.List;

public class ChildrenAdapter extends RecyclerView.Adapter<ChildrenAdapter.ChildViewHolder> {
    private List<ParentsDashboardViewModel.ChildProfile> children;
    private OnChildClickListener listener;

    public interface OnChildClickListener {
        void onChildClick(ParentsDashboardViewModel.ChildProfile child);
    }

    public ChildrenAdapter(OnChildClickListener listener) {
        this.listener = listener;
    }

    public void submitList(List<ParentsDashboardViewModel.ChildProfile> children) {
        this.children = children;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ChildViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemChildBinding binding = ItemChildBinding.inflate(
            LayoutInflater.from(parent.getContext()), parent, false);
        return new ChildViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ChildViewHolder holder, int position) {
        ParentsDashboardViewModel.ChildProfile child = children.get(position);
        holder.bind(child);
    }

    @Override
    public int getItemCount() {
        return children != null ? children.size() : 0;
    }

    public void updateChildren(List<ParentsDashboardViewModel.ChildProfile> children) {
        this.children = children;
        notifyDataSetChanged();
    }

    static class ChildViewHolder extends RecyclerView.ViewHolder {
        private final ItemChildBinding binding;

        public ChildViewHolder(ItemChildBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(ParentsDashboardViewModel.ChildProfile child) {
            binding.tvChildName.setText(child.getFirstName() + " " + child.getLastName());
            // tvChildAge removed as it doesn't exist in item_child.xml

        }
    }
}


