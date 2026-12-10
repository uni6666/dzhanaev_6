package com.example.dzhanaev_6;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private final static String FILE_NAME = "note.txt";
    private EditText editor;
    private float currentTextSize = 18f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editor = findViewById(R.id.editor);
    }

    // Сохранение заметки во внутреннее хранилище
    public void saveText(View view) {
        String text = editor.getText().toString();
        try (FileOutputStream fos = openFileOutput(FILE_NAME, MODE_PRIVATE)) {
            fos.write(text.getBytes());
            Toast.makeText(this, "Заметка сохранена", Toast.LENGTH_SHORT).show();
        } catch (IOException ex) {
            Toast.makeText(this, "Ошибка сохранения: " + ex.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // Открытие заметки для просмотра и редактирования
    public void openText(View view) {
        try (FileInputStream fin = openFileInput(FILE_NAME)) {
            byte[] bytes = new byte[fin.available()];
            fin.read(bytes);
            String text = new String(bytes);
            editor.setText(text);
            // Ставим курсор в конец текста для удобного редактирования
            editor.setSelection(text.length());
            Toast.makeText(this, "Заметка загружена", Toast.LENGTH_SHORT).show();
        } catch (IOException ex) {
            Toast.makeText(this, "Сохраненная заметка не найдена", Toast.LENGTH_SHORT).show();
        }
    }

    // Методы форматирования текста
    public void setNormal(View view) {
        editor.setTypeface(null, Typeface.NORMAL);
    }

    public void setBold(View view) {
        editor.setTypeface(null, Typeface.BOLD);
    }

    public void setItalic(View view) {
        editor.setTypeface(null, Typeface.ITALIC);
    }

    public void increaseSize(View view) {
        if (currentTextSize < 40f) {
            currentTextSize += 2f;
            editor.setTextSize(TypedValue.COMPLEX_UNIT_SP, currentTextSize);
        }
    }

    public void decreaseSize(View view) {
        if (currentTextSize > 10f) {
            currentTextSize -= 2f;
            editor.setTextSize(TypedValue.COMPLEX_UNIT_SP, currentTextSize);
        }
    }
}