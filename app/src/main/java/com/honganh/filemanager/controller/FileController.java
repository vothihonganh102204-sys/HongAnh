package com.honganh.filemanager.controller;

import android.content.Context;
import android.os.Environment;
import android.util.Log;

import com.honganh.filemanager.model.FileCategory;
import com.honganh.filemanager.model.FileItem;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FileController {
    private static final String TAG = "FileController";
    private Context context;

    public FileController(Context context) {
        this.context = context;
    }

    public List<FileItem> getFilesByCategory(FileCategory category) {
        List<FileItem> fileItems = new ArrayList<>();
        
        // Lấy thư mục Download
        File downloadDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        
        if (downloadDir != null && downloadDir.exists()) {
            scanDirectory(downloadDir, category, fileItems);
        }

        // Quét thêm các thư mục khác
        File[] externalDirs = context.getExternalFilesDirs(null);
        if (externalDirs != null) {
            for (File dir : externalDirs) {
                if (dir != null && dir.exists()) {
                    scanDirectory(dir, category, fileItems);
                }
            }
        }

        Log.d(TAG, "Found " + fileItems.size() + " files for category: " + category.getDisplayName());
        return fileItems;
    }

    private void scanDirectory(File directory, FileCategory category, List<FileItem> fileItems) {
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    scanDirectory(file, category, fileItems);
                } else {
                    if (category.matchesFile(file.getName())) {
                        fileItems.add(new FileItem(file, category.getDisplayName()));
                    }
                }
            }
        }
    }

    public boolean deleteFile(FileItem fileItem) {
        try {
            File file = fileItem.getFile();
            if (file.exists()) {
                boolean deleted = file.delete();
                if (deleted) {
                    Log.d(TAG, "File deleted successfully: " + fileItem.getFileName());
                } else {
                    Log.e(TAG, "Failed to delete file: " + fileItem.getFileName());
                }
                return deleted;
            }
        } catch (Exception e) {
            Log.e(TAG, "Error deleting file: " + e.getMessage());
        }
        return false;
    }

    public int getFileCountByCategory(FileCategory category) {
        return getFilesByCategory(category).size();
    }
}
