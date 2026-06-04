package com.example.bebas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class BalokActivity extends AppCompatActivity {
    EditText etPanjang, etLebar, etTinggi, etVolume;
    Button btnProses, btnKembali, btnBersih;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_balok);
        etPanjang = findViewById(R.id.etPanjang);
        etLebar = findViewById(R.id.etLebar);
        etTinggi = findViewById(R.id.etTinggi);
        etVolume = findViewById(R.id.etVolume);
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
        String strPanjang = etPanjang.getText().toString();
        String strLebar = etLebar.getText().toString();
        String strTinggi = etTinggi.getText().toString();

        if (strPanjang.isEmpty() || strLebar.isEmpty() || strTinggi.isEmpty()) {
            Toast.makeText(this, "Mohon isi semua data!", Toast.LENGTH_SHORT).show();
//            return;
        }

        try {
            int panjang = Integer.parseInt(strPanjang);
            int lebar = Integer.parseInt(strLebar);
            int tinggi = Integer.parseInt(strTinggi);
            int volume = panjang * lebar * tinggi;
            etVolume.setText(String.valueOf(volume));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input tidak valid!", Toast.LENGTH_SHORT).show();
        }
    }

    private void bersihkanForm() {
        etPanjang.setText("");
        etLebar.setText("");
        etTinggi.setText("");
        etVolume.setText("");
        etPanjang.requestFocus();
    }
}