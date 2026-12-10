package com.example.latihanintentdata;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfilPegawai extends AppCompatActivity {

    EditText ed_nama_pegawai, ed_alamat, ed_umur;
    Button bt_kirim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profil_pegawai);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ed_nama_pegawai = findViewById(R.id.ed_nama_pegawai);
        ed_alamat = findViewById(R.id.ed_alamat);
        ed_umur = findViewById(R.id.ed_umur);
        bt_kirim = findViewById(R.id.bt_kirim);

        bt_kirim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent x = new Intent(ProfilPegawai.this, ProfilPegawaiKirim.class);
                x.putExtra("nama", ed_nama_pegawai.getText().toString());
                x.putExtra("alamat", ed_alamat.getText().toString());
                x.putExtra("umur", Float.parseFloat(ed_umur.getText().toString()));
                startActivity(x);
            }
        });
    }
}