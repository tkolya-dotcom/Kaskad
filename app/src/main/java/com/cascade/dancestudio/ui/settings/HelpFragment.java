package com.cascade.dancestudio.ui.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.cascade.dancestudio.R;

public class HelpFragment extends Fragment {

    private Spinner roleSpinner;
    private TextView helpContent;

    // User guides for different roles
    private final String parentGuide = "Добро пожаловать, Родитель!\n\n" +
            "1. Просмотр информации о ребенке: Перейдите в раздел \"Мои дети\", чтобы увидеть информацию о посещаемости, достижениях и прогрессе вашего ребенка.\n\n" +
            "2. Галерея: Просматривайте фотографии и видео с мероприятий в разделе \"Галерея\".\n\n" +
            "3. Уведомления: Включите push-уведомления, чтобы получать важные объявления и напоминания о занятиях.\n\n" +
            "4. Чат: Общайтесь с преподавателями и другими родителями через встроенный чат.\n\n" +
            "5. Платежи: Просматривайте статус платежей и историю оплат в разделе \"Платежи\".";

    private final String teacherGuide = "Добро пожаловать, Учитель!\n\n" +
            "1. Отметка посещаемости: Используйте раздел \"Посещаемость\" для отметки присутствия учеников на занятиях.\n\n" +
            "2. Расписание: Просматривайте свое расписание в разделе \"Расписание\".\n\n" +
            "3. Создание постов: Делитесь важной информацией с родителями, создавая посты в ленте новостей.\n\n" +
            "4. Чат: Общайтесь с родителями и администрацией через встроенный чат.\n\n" +
            "5. Управление классом: Просматривайте информацию о своих учениках и их прогрессе в разделе \"Классы\".";

    private final String adminGuide = "Добро пожаловать, Администратор!\n\n" +
            "1. Управление пользователями: Добавляйте и редактируйте пользователей в разделе \"Управление пользователями\".\n\n" +
            "2. Аналитика: Просматривайте статистику студии, доходы и активность пользователей в разделе \"Аналитика\".\n\n" +
            "3. Настройки студии: Управляйте настройками студии, расписанием и классами.\n\n" +
            "4. Галерея: Загружайте фотографии и видео с мероприятий в общую галерею.\n\n" +
            "5. Уведомления: Отправляйте важные объявления всем пользователям через систему push-уведомлений.";

    private final String childGuide = "Добро пожаловать, Ученик!\n\n" +
            "1. Достижения: Просматривайте свои значки и достижения в разделе \"Достижения\".\n\n" +
            "2. Игры: Развлекайтесь и тренируйте свои навыки, играя в мини-игры.\n\n" +
            "3. Расписание: Просматривайте свое расписание занятий в разделе \"Расписание\".\n\n" +
            "4. Галерея: Просматривайте фотографии и видео с мероприятий.\n\n" +
            "5. Чат: Общайтесь с друзьями и преподавателями через встроенный чат.";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_help, container, false);

        roleSpinner = view.findViewById(R.id.role_spinner);
        helpContent = view.findViewById(R.id.help_content);

        // Setup role spinner
        setupRoleSpinner();

        return view;
    }

    private void setupRoleSpinner() {
        // Define roles
        String[] roles = {"Родитель", "Учитель", "Администратор", "Ученик"};
        
        // Create adapter for spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), 
            android.R.layout.simple_spinner_item, roles);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        
        // Set adapter to spinner
        roleSpinner.setAdapter(adapter);
        
        // Set default selection and initial content
        roleSpinner.setSelection(0);
        updateHelpContent(0);
        
        // Set listener for role changes
        roleSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                updateHelpContent(position);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
                helpContent.setText("Пожалуйста, выберите роль.");
            }
        });
    }

    private void updateHelpContent(int position) {
        switch (position) {
            case 0: // Parent
                helpContent.setText(parentGuide);
                break;
            case 1: // Teacher
                helpContent.setText(teacherGuide);
                break;
            case 2: // Admin
                helpContent.setText(adminGuide);
                break;
            case 3: // Child
                helpContent.setText(childGuide);
                break;
            default:
                helpContent.setText("Пожалуйста, выберите роль.");
                break;
        }
    }
}