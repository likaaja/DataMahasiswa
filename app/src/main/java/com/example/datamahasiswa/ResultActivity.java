package com.example.datamahasiswa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView tvNama, tvNim, tvJurusan, tvKelas;
    Button btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvNama = findViewById(R.id.etNama);
        tvNim = findViewById(R.id.etNim);
        tvJurusan = findViewById(R.id.etJurusan);
        tvKelas = findViewById(R.id.etKelas);
        btnKembali = findViewById(R.id.btnKembali);

        Intent intent = getIntent();

        tvNama.setText("Nama : " + intent.getStringExtra("nama"));
        tvNim.setText("NIM : " + intent.getStringExtra("nim"));
        tvJurusan.setText("Jurusan : " + intent.getStringExtra("jurusan"));
        tvKelas.setText("Kelas : " + intent.getStringExtra("kelas"));

        btnKembali.setOnClickListener(v -> {
            finish();
        });
    }
}