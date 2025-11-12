package com.honganh.filemanager.view;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.honganh.filemanager.R;
import com.honganh.filemanager.controller.FileController;
import com.honganh.filemanager.model.FileCategory;
import com.honganh.filemanager.model.FileItem;
import com.honganh.filemanager.view.adapter.FileAdapter;

import java.util.List;

public class FileListActivity extends AppCompatActivity implements FileAdapter.OnFileActionListener {

    private RecyclerView recyclerView;
    private FileAdapter fileAdapter;
    private FileController fileController;
    private FileCategory currentCategory;
    private ProgressBar progressBar;
    private TextView emptyView;
    private List<FileItem> fileItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file_list);

        initViews();
        setupToolbar();
        loadFiles();
    }

    private void initViews() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);
        emptyView = findViewById(R.id.emptyView);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        fileController = new FileController(this);
        
        String categoryName = getIntent().getStringExtra("CATEGORY");
        if (categoryName != null) {
            currentCategory = FileCategory.valueOf(categoryName);
        }
    }

    private void setupToolbar() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            if (currentCategory != null) {
                getSupportActionBar().setTitle(currentCategory.getDisplayName());
            }
        }
    }

    private void loadFiles() {
        progressBar.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);
        emptyView.setVisibility(View.GONE);

        new Thread(() -> {
            fileItems = fileController.getFilesByCategory(currentCategory);
            
            runOnUiThread(() -> {
                progressBar.setVisibility(View.GONE);
                
                if (fileItems.isEmpty()) {
                    emptyView.setVisibility(View.VISIBLE);
                    recyclerView.setVisibility(View.GONE);
                } else {
                    emptyView.setVisibility(View.GONE);
                    recyclerView.setVisibility(View.VISIBLE);
                    
                    fileAdapter = new FileAdapter(fileItems, this);
                    recyclerView.setAdapter(fileAdapter);
                }
            });
        }).start();
    }

    @Override
    public void onDeleteClick(FileItem fileItem, int position) {
        new AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa")
                .setMessage("Bạn có chắc chắn muốn xóa file \"" + fileItem.getFileName() + "\" không?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    boolean deleted = fileController.deleteFile(fileItem);
                    if (deleted) {
                        fileItems.remove(position);
                        fileAdapter.notifyItemRemoved(position);
                        fileAdapter.notifyItemRangeChanged(position, fileItems.size());
                        
                        Toast.makeText(this, "Đã xóa file thành công", Toast.LENGTH_SHORT).show();
                        
                        if (fileItems.isEmpty()) {
                            emptyView.setVisibility(View.VISIBLE);
                            recyclerView.setVisibility(View.GONE);
                        }
                    } else {
                        Toast.makeText(this, "Không thể xóa file", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    @Override
    public void onFileClick(FileItem fileItem) {
        Toast.makeText(this, "File: " + fileItem.getFileName(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
