package com.cascade.dancestudio.ui.admin;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cascade.dancestudio.R;
import java.util.ArrayList;
import java.util.List;

public class UsersFragment extends Fragment {

    private RecyclerView recyclerViewUsers;
    private UsersAdapter usersAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_users, container, false);

        recyclerViewUsers = view.findViewById(R.id.recyclerViewUsers);
        recyclerViewUsers.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize with sample data
        List<User> users = new ArrayList<>();
        users.add(new User("John Doe", "john@example.com", "Student"));
        users.add(new User("Jane Smith", "jane@example.com", "Teacher"));
        users.add(new User("Bob Johnson", "bob@example.com", "Parent"));

        usersAdapter = new UsersAdapter(users);
        recyclerViewUsers.setAdapter(usersAdapter);

        return view;
    }

    // Simple User model class
    public static class User {
        private String name;
        private String email;
        private String role;

        public User(String name, String email, String role) {
            this.name = name;
            this.email = email;
            this.role = role;
        }

        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getRole() { return role; }
    }

    // Simple adapter class
    public static class UsersAdapter extends RecyclerView.Adapter<UsersAdapter.UserViewHolder> {

        private List<User> users;

        public UsersAdapter(List<User> users) {
            this.users = users;
        }

        @NonNull
        @Override
        public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(android.R.layout.simple_list_item_2, parent, false);
            return new UserViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
            User user = users.get(position);
            holder.text1.setText(user.getName() + " (" + user.getRole() + ")");
            holder.text2.setText(user.getEmail());
        }

        @Override
        public int getItemCount() {
            return users.size();
        }

        public static class UserViewHolder extends RecyclerView.ViewHolder {
            android.widget.TextView text1;
            android.widget.TextView text2;

            public UserViewHolder(@NonNull View itemView) {
                super(itemView);
                text1 = itemView.findViewById(android.R.id.text1);
                text2 = itemView.findViewById(android.R.id.text2);
            }
        }
    }
}
