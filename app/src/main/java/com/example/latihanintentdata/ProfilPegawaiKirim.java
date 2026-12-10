package com.example.latihanintentdata;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfilPegawaiKirim extends AppCompatActivity {

    EditText ed_nama_pegawai, ed_alamat, ed_umur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profil_pegawai_kirim);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ed_nama_pegawai = findViewById(R.id.ed_nama_pegawai);
        ed_alamat = findViewById(R.id.ed_alamat);
        ed_umur = findViewById(R.id.ed_umur);

        Intent x = getIntent();
        String vnama = x.getStringExtra("nama");
        String valamat = x.getStringExtra("alamat");
        Float vumur = x.getFloatExtra("umur", 0);

        ed_nama_pegawai.setText(vnama);
        ed_alamat.setText(valamat);
        ed_umur.setText("" + vumur);
    }
}