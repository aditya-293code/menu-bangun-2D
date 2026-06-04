package com.example.bebas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LingkaranActivity extends AppCompatActivity {
    EditText etJariJari, etLuas;
    Button btnProses, btnKembali, btnBersih;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lingkaran);
        etJariJari = findViewById(R.id.etJariJari);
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
        String strJariJari = etJariJari.getText().toString();

        if (strJariJari.isEmpty()) {
            Toast.makeText(this, "Mohon isi jari-jari!", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int jariJari = Integer.parseInt(strJariJari);
            double luas = Math.PI * jariJari * jariJari;
            etLuas.setText(String.format("%.2f", luas));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input tidak valid!", Toast.LENGTH_SHORT).show();
        }
    }

    private void bersihkanForm() {
        etJariJari.setText("");
        etLuas.setText("");
        etJariJari.requestFocus();
    }
}