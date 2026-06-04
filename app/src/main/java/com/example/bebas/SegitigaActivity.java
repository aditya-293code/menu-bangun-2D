package com.example.bebas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SegitigaActivity extends AppCompatActivity {
    EditText etAlas, etTinggi, etLuas;
    Button btnProses, btnKembali, btnBersih;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segitiga);
        etAlas = findViewById(R.id.etAlas);
        etTinggi = findViewById(R.id.etTinggi);
        etLuas = findViewById(R.id.etLuas);
        btnProses = findViewById(R.id.btnProses);
        btnKembali = findViewById(R.id.btnKembali);
        btnBersih = findViewById(R.id.btnBersih);

        btnProses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hitunghasil();
            }
        });

        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnBersih.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bersihkanForm();
            }
        });
    }

    private void hitunghasil() {
        String strAlas = etAlas.getText().toString();
        String strTinggi = etTinggi.getText().toString();

        if (strAlas.isEmpty() || strTinggi.isEmpty()) {
            Toast.makeText(this, "Mohon isi semua data!", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int alas = Integer.parseInt(strAlas);
            int tinggi = Integer.parseInt(strTinggi);
            int luas = (alas * tinggi) / 2;
            etLuas.setText(String.valueOf(luas));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input tidak valid!", Toast.LENGTH_SHORT).show();
        }
    }

    private void bersihkanForm() {
        etAlas.setText("");
        etTinggi.setText("");
        etLuas.setText("");
        etAlas.requestFocus();
    }
}