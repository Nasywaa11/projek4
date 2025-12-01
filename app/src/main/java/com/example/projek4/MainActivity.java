package com.example.projek4;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projek4.R;

public class MainActivity extends AppCompatActivity {

    // optional: cache EditText references
    private EditText editUrl;
    private EditText editLokasi;
    private EditText editTextStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // pastikan nama layout benar

        // findViewById setelah setContentView
        editUrl = findViewById(R.id.edit_url);
        editLokasi = findViewById(R.id.edit_lokasi);
        editTextStatus = findViewById(R.id.edit_Text);
    }

    // signature harus: public void nama(View view)
    public void openWebsite(View view) {
        String link = editUrl.getText().toString().trim();
        if (link.isEmpty()) {
            Toast.makeText(this, "Masukkan URL dulu", Toast.LENGTH_SHORT).show();
            return;
        }

        // tambahkan http(s) jika user lupa
        if (!link.startsWith("http://") && !link.startsWith("https://")) {
            link = "http://" + link;
        }

        Uri uri = Uri.parse(link);
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);

        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "Tidak ada aplikasi untuk membuka URL ini.", Toast.LENGTH_SHORT).show();
        }
    }

    public void openLocation(View view) {
        String loc = editLokasi.getText().toString().trim();
        if (loc.isEmpty()) {
            Toast.makeText(this, "Masukkan lokasi dulu", Toast.LENGTH_SHORT).show();
            return;
        }

        // coba buka di Google Maps dulu
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(loc));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");

        try {
            startActivity(mapIntent);
        } catch (ActivityNotFoundException e) {
            // fallback: buka peta di browser menggunakan google maps web
            try {
                Uri webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode(loc));
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, webUri);
                startActivity(browserIntent);
            } catch (ActivityNotFoundException ex) {
                Toast.makeText(this, "Tidak ada aplikasi pemetaan atau browser untuk membuka lokasi.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    public void shareStatus(View view) {
        String status = editTextStatus.getText().toString().trim();
        if (status.isEmpty()) {
            Toast.makeText(this, "Masukkan teks status dulu", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent send = new Intent();
        send.setAction(Intent.ACTION_SEND);
        send.putExtra(Intent.EXTRA_TEXT, status);
        send.setType("text/plain");

        // pakai chooser supaya tidak crash jika tidak ada app
        Intent chooser = Intent.createChooser(send, "Share via");
        try {
            startActivity(chooser);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "Tidak ada aplikasi untuk membagikan teks.", Toast.LENGTH_SHORT).show();
        }
    }
}
