package com.example.myasynctask;

import android.app.ProgressDialog;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myasynctask.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    public static final String TAG = "Mar";
    ActivityMainBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityMainBinding.inflate(getLayoutInflater());

        EdgeToEdge.enable(this);
        setContentView(b.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(b.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String imgSrc = "https://cdn-images.dzcdn.net/images/cover/871b86e043fa25a5e977477665bbca19/500x500-000000-80-0-0.jpg";


        ProgressDialog dialog = new ProgressDialog(this);
//        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.O) {
            MyAsyncTask task = new MyAsyncTask(dialog, findViewById(R.id.image_view));
            task.execute(imgSrc);
            Log.d(TAG, "onCreate: O");
//        } else {
//            Log.d(TAG, "onCreate: INNE");
//        }
    }
}