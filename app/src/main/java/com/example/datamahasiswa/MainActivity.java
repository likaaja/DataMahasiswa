package com.example.datamahasiswa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNama, etNim, etJurusan, etKelas;
    Button btnSimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNama = findViewById(R.id.etNama);
        etNim = findViewById(R.id.etNim);
        etJurusan = findViewById(R.id.etJurusan);
        etKelas = findViewById(R.id.etKelas);
        btnSimpan = findViewById(R.id.btnSimpan);

        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString();
            String nim = etNim.getText().toString();
            String jurusan = etJurusan.getText().toString();
            String kelas = etKelas.getText().toString();

            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("nama", nama);
            intent.putExtra("nim", nim);
            intent.putExtra("jurusan", jurusan);
            intent.putExtra("kelas", kelas);

            startActivity(intent);
        });
    }
}