package com.example.bebas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PersegiPanjangActivity extends AppCompatActivity {
    EditText etPanjang, etLebar, etLuas;
    Button btnProses, btnKembali, btnBersih;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_persegi_panjang);

        etPanjang = findViewById(R.id.etPanjang);
        etLebar = findViewById(R.id.etLebar);
        etLuas = findViewById(R.id.etLuas);
        btnProses = findViewById(R.id.btnProses);
        btnKembali = findViewById(R.id.btnKembali);
        btnBersih = findViewById(R.id.btnBersih);

        btnProses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hitungLuas();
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

    private void hitungLuas() {
        String strPanjang = etPanjang.getText().toString();
        String strLebar = etLebar.getText().toString();

        if (strPanjang.isEmpty() || strLebar.isEmpty()) {
            Toast.makeText(this, "Mohon isi semua data!", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int panjang = Integer.parseInt(strPanjang);
            int lebar = Integer.parseInt(strLebar);
            int luas = panjang * lebar;
            etLuas.setText(String.valueOf(luas));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input tidak valid!", Toast.LENGTH_SHORT).show();
        }
    }

    private void bersihkanForm() {
        etPanjang.setText("");
        etLebar.setText("");
        etLuas.setText("");
        etPanjang.requestFocus();
    }
}