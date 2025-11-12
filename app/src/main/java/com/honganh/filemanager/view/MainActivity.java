package com.honganh.filemanager.view;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.honganh.filemanager.R;
import com.honganh.filemanager.model.FileCategory;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    
    private static final int PERMISSION_REQUEST_CODE = 100;
    
    private CardView cardImages, cardVideos, cardMusic, cardDocuments, cardArchives, cardApps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        checkPermissions();
    }

    private void initViews() {
        cardImages = findViewById(R.id.cardImages);
        cardVideos = findViewById(R.id.cardVideos);
        cardMusic = findViewById(R.id.cardMusic);
        cardDocuments = findViewById(R.id.cardDocuments);
        cardArchives = findViewById(R.id.cardArchives);
        cardApps = findViewById(R.id.cardApps);

        cardImages.setOnClickListener(this);
        cardVideos.setOnClickListener(this);
        cardMusic.setOnClickListener(this);
        cardDocuments.setOnClickListener(this);
        cardArchives.setOnClickListener(this);
        cardApps.setOnClickListener(this);
    }

    private void checkPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                try {
                    Intent intent = new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                    startActivity(intent);
                } catch (Exception e) {
                    Intent intent = new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                    startActivity(intent);
                }
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)
                    != PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    != PackageManager.PERMISSION_GRANTED) {
                
                ActivityCompat.requestPermissions(this,
                        new String[]{
                                Manifest.permission.READ_EXTERNAL_STORAGE,
                                Manifest.permission.WRITE_EXTERNAL_STORAGE
                        },
                        PERMISSION_REQUEST_CODE);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Quyền truy cập đã được cấp", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Cần cấp quyền để truy cập file", Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    public void onClick(View v) {
        FileCategory category = null;
        
        if (v.getId() == R.id.cardImages) {
            category = FileCategory.IMAGES;
        } else if (v.getId() == R.id.cardVideos) {
            category = FileCategory.VIDEOS;
        } else if (v.getId() == R.id.cardMusic) {
            category = FileCategory.MUSIC;
        } else if (v.getId() == R.id.cardDocuments) {
            category = FileCategory.DOCUMENTS;
        } else if (v.getId() == R.id.cardArchives) {
            category = FileCategory.ARCHIVES;
        } else if (v.getId() == R.id.cardApps) {
            category = FileCategory.APPS;
        }

        if (category != null) {
            openFileListActivity(category);
        }
    }

    private void openFileListActivity(FileCategory category) {
        Intent intent = new Intent(this, FileListActivity.class);
        intent.putExtra("CATEGORY", category.name());
        startActivity(intent);
    }
}
