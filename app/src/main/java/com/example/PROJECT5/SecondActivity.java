package com.example.PROJECT5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    private TextView textHitung, textHasil;
    String hitung;
    double hasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        textHitung = findViewById(R.id.textHitung);
        textHasil = findViewById(R.id.textHasil);


        Intent intent = getIntent();

        if (intent != null) {
            if (intent.hasExtra(MainActivity.EXTRA_HITUNG)) {
                hitung = intent.getStringExtra(MainActivity.EXTRA_HITUNG);
                if (hitung != null) {
                    textHitung.setText(hitung + "=");
                }
            }
            if (intent.hasExtra(MainActivity.EXTRA_HASIL)) {
                hasil = intent.getDoubleExtra(MainActivity.EXTRA_HASIL, 0);
                if (hitung.contains("/")) {
                    textHasil.setText(String.valueOf(hasil));
                } else {
                    textHasil.setText(hasil+"");
                }
            }
        }
    }
}
