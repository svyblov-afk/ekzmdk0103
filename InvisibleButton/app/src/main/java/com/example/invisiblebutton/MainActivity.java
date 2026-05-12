package com.example.invisiblebutton;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Switch switchShowButton;
    private Button btnInvisible;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        switchShowButton = findViewById(R.id.switchShowButton);
        btnInvisible = findViewById(R.id.btnInvisible);

        // Обработка переключателя
        switchShowButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // Показываем кнопку
                    btnInvisible.setVisibility(View.VISIBLE);
                } else {
                    // Скрываем кнопку
                    btnInvisible.setVisibility(View.GONE);
                }
            }
        });

        // Обработка нажатия на кнопку
        btnInvisible.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Кнопка нажата", Toast.LENGTH_SHORT).show();
            }
        });
    }
}