package com.example.asynctask;

import android.os.AsyncTask;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Random;

public class SimpleAsyncTask extends AsyncTask<Void, Void, String> {

    // Menggunakan WeakReference agar tidak terjadi memory leak
    private WeakReference<TextView> mTextView;

    public SimpleAsyncTask(TextView tv) {
        mTextView = new WeakReference<>(tv);
    }

    @Override
    protected String doInBackground(Void... voids) {
        // Membuat angka random antara 0 - 10
        Random r = new Random();
        int n = r.nextInt(11);

        // Kalikan dengan 200 untuk mendapatkan durasi milidetik
        int s = n * 200;

        try {
            // Simulasi proses berat (istirahat)
            Thread.sleep(s);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return "Bangun setelah istirahat selama " + s + " ms";
    }

    @Override
    protected void onPostExecute(String result) {
        // Update UI setelah proses background selesai
        if (mTextView.get() != null) {
            mTextView.get().setText(result);
        }
    }
}