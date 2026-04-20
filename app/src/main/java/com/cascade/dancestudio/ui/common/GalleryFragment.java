package com.cascade.dancestudio.ui.common;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.model.GalleryMedia;
import com.cascade.dancestudio.data.model.GalleryStats;
import com.cascade.dancestudio.data.model.GalleryUploadRequest;
import com.cascade.dancestudio.databinding.FragmentGalleryBinding;
import com.cascade.dancestudio.ui.viewmodel.GalleryViewModel;
import com.cascade.dancestudio.ui.viewmodel.MainViewModel;
import com.cascade.dancestudio.utils.Constants;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@AndroidEntryPoint
public class GalleryFragment extends Fragment implements GalleryAdapter.OnMediaClickListener {

    private FragmentGalleryBinding binding;
    private GalleryViewModel viewModel;
    private MainViewModel mainViewModel;
    private GalleryAdapter adapter;
    private ActivityResultLauncher<Intent> pickMediaLauncher;

    private static final int SPAN_COUNT = 3;
    private static final String[] CATEGORIES = {"", "performance", "training", "class", "event"};
    private static final String[] TYPES = {"", "photo", "video"};

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        pickMediaLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == getActivity().RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    if (uri != null) {
                        handleMediaSelection(uri);
                    }
                }
            }
        );
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentGalleryBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupViewModels();
        setupUI();
        setupRecyclerView();
        setupListeners();
        observeViewModel();
        loadInitialData();
    }

    private void setupViewModels() {
        viewModel = new ViewModelProvider(this).get(GalleryViewModel.class);
        mainViewModel = new ViewModelProvider(requireActivity()).get(MainViewModel.class);
    }

    private void setupUI() {
        // Set project name
        binding.tvProjectName.setText("Cascade Dance Studio");

        // Set user role and welcome message
        mainViewModel.userRole.observe(getViewLifecycleOwner(), role -> {
            if (role != null) {
                String roleDisplay = getRoleDisplayName(role);
                binding.tvUserRole.setText(roleDisplay);

                String welcomeText = "Добро пожаловать, " + (mainViewModel.userFirstName.getValue() != null ?
                    mainViewModel.userFirstName.getValue() : "Пользователь") + "!";
                binding.tvWelcomeMessage.setText(welcomeText);
            }
        });

        // Setup category spinner
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(requireContext(),
            android.R.layout.simple_spinner_item, getCategoryDisplayNames());
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerCategory.setAdapter(categoryAdapter);

        // Setup type spinner
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(requireContext(),
            android.R.layout.simple_spinner_item, getTypeDisplayNames());
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerType.setAdapter(typeAdapter);
    }

    private void setupRecyclerView() {
        GridLayoutManager layoutManager = new GridLayoutManager(requireContext(), SPAN_COUNT);
        binding.recyclerView.setLayoutManager(layoutManager);

        adapter = new GalleryAdapter(this);
        binding.recyclerView.setAdapter(adapter);

        // Add scroll listener for pagination
        binding.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (!binding.recyclerView.canScrollVertically(1) && !viewModel.getIsLoading().getValue()) {
                    viewModel.loadNextPage();
                }
            }
        });
    }

    private void setupListeners() {
        // Search with debounce
        binding.etSearch.addTextChangedListener(new android.text.TextWatcher() {
            private android.os.Handler handler = new android.os.Handler();
            private Runnable runnable;

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (runnable != null) {
                    handler.removeCallbacks(runnable);
                }
                runnable = () -> viewModel.setSearchQuery(s.toString());
                handler.postDelayed(runnable, 500); // 500ms debounce
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });

        // Category filter
        binding.spinnerCategory.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                viewModel.setCategory(CATEGORIES[position]);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // Type filter
        binding.spinnerType.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                viewModel.setType(TYPES[position]);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // Upload button
        binding.btnUpload.setOnClickListener(v -> openMediaPicker());

        // Swipe to refresh
        binding.swipeRefreshLayout.setOnRefreshListener(() -> {
            viewModel.refresh();
            binding.swipeRefreshLayout.setRefreshing(false);
        });
    }

    private void observeViewModel() {
        // Gallery media
        viewModel.galleryMedia.observe(getViewLifecycleOwner(), media -> {
            if (media != null) {
                adapter.setMedia(media);
            }
        });

        // Gallery stats
        viewModel.galleryStats.observe(getViewLifecycleOwner(), stats -> {
            if (stats != null) {
                updateStats(stats);
            }
        });

        // Loading state
        viewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
        });

        // Error handling
        viewModel.getError().observe(getViewLifecycleOwner(), error -> {
            if (error != null && !error.isEmpty()) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            }
        });

        // Upload result
        viewModel.getUploadResult().observe(getViewLifecycleOwner(), media -> {
            if (media != null) {
                Toast.makeText(requireContext(), "Медиа загружено успешно", Toast.LENGTH_SHORT).show();
                viewModel.refresh(); // Refresh the list
            }
        });
    }

    private void loadInitialData() {
        viewModel.refresh();
    }

    private void updateStats(GalleryStats stats) {
        binding.tvPhotosCount.setText(String.valueOf(stats.getTotalPhotos()));
        binding.tvVideosCount.setText(String.valueOf(stats.getTotalVideos()));
        binding.tvLikesCount.setText(String.valueOf(stats.getTotalLikes()));
        binding.tvCommentsCount.setText(String.valueOf(stats.getTotalComments()));
    }

    private void openMediaPicker() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, false);
        pickMediaLauncher.launch(intent);
    }

    private void handleMediaSelection(Uri uri) {
        try {
            File file = createFileFromUri(uri);
            if (file != null) {
                showUploadDialog(file);
            }
        } catch (IOException e) {
            Toast.makeText(requireContext(), "Ошибка обработки файла", Toast.LENGTH_SHORT).show();
        }
    }

    private File createFileFromUri(Uri uri) throws IOException {
        InputStream inputStream = requireContext().getContentResolver().openInputStream(uri);
        if (inputStream == null) return null;

        File tempFile = File.createTempFile("upload_", ".tmp", requireContext().getCacheDir());
        try (FileOutputStream outputStream = new FileOutputStream(tempFile)) {
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }
        return tempFile;
    }

    private void showUploadDialog(File file) {
        // Create upload dialog
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(requireContext());
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_upload_media, null);

        android.widget.EditText etTitle = dialogView.findViewById(R.id.etTitle);
        android.widget.EditText etDescription = dialogView.findViewById(R.id.etDescription);
        android.widget.Spinner spinnerCategory = dialogView.findViewById(R.id.spinnerCategory);
        ChipGroup chipGroupTags = dialogView.findViewById(R.id.chipGroupTags);

        // Setup category spinner
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(requireContext(),
            android.R.layout.simple_spinner_item, Arrays.copyOfRange(getCategoryDisplayNames(), 1, getCategoryDisplayNames().length));
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        builder.setView(dialogView)
            .setTitle("Загрузить медиа")
            .setPositiveButton("Загрузить", (dialog, which) -> {
                String title = etTitle.getText().toString().trim();
                String description = etDescription.getText().toString().trim();
                String category = CATEGORIES[spinnerCategory.getSelectedItemPosition() + 1];
                List<String> tags = getSelectedTags(chipGroupTags);

                if (title.isEmpty()) {
                    Toast.makeText(requireContext(), "Введите название", Toast.LENGTH_SHORT).show();
                    return;
                }

                GalleryUploadRequest request = new GalleryUploadRequest(title, description, category, "photo", tags);
                viewModel.uploadMedia(file, request);
            })
            .setNegativeButton("Отмена", null)
            .show();
    }

    private List<String> getSelectedTags(ChipGroup chipGroup) {
        List<String> tags = new ArrayList<>();
        for (int i = 0; i < chipGroup.getChildCount(); i++) {
            Chip chip = (Chip) chipGroup.getChildAt(i);
            if (chip.isChecked()) {
                tags.add(chip.getText().toString());
            }
        }
        return tags;
    }

    private String getRoleDisplayName(String role) {
        switch (role) {
            case "super_admin": return "Супер администратор";
            case "admin": return "Администратор";
            case "teacher": return "Преподаватель";
            case "parent": return "Родитель";
            case "child": return "Ученик";
            default: return "Пользователь";
        }
    }

    private String[] getCategoryDisplayNames() {
        return new String[]{"Все категории", "Выступление", "Обучение", "Занятие", "Мероприятие"};
    }

    private String[] getTypeDisplayNames() {
        return new String[]{"Все типы", "Фото", "Видео"};
    }

    @Override
    public void onMediaClick(GalleryMedia media) {
        // Open media details or full screen view
        // Implementation depends on requirements
        Toast.makeText(requireContext(), "Открыть: " + media.getTitle(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onLikeClick(GalleryMedia media) {
        viewModel.toggleLike(media.getId(), media.getLikesCount() > 0);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
