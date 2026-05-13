package com.example.asynctask;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView mTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Mengaktifkan fitur edge-to-edge (opsional, bawaan project baru)
        setContentView(R.layout.activity_main);

        mTextView = findViewById(R.id.textView);
    }

    public void startTask(View view) {
        // Update teks sebelum memulai task
        mTextView.setText("Istirahat...");

        // Jalankan AsyncTask
        new SimpleAsyncTask(mTextView).execute();
    }
}