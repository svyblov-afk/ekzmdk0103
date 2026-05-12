package com.example.examen_vyblov_var4;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SwitchCompat switchShowButton = findViewById(R.id.switchShowButton);
        Button btnInvisible = findViewById(R.id.btnInvisible);

        switchShowButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                btnInvisible.setVisibility(View.VISIBLE);
            } else {
                btnInvisible.setVisibility(View.GONE);
            }
        });

        btnInvisible.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Кнопка нажата", Toast.LENGTH_SHORT).show()
        );
    }
}