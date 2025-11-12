package com.honganh.filemanager.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.honganh.filemanager.R;
import com.honganh.filemanager.model.FileItem;

import java.util.List;

public class FileAdapter extends RecyclerView.Adapter<FileAdapter.FileViewHolder> {

    private List<FileItem> fileItems;
    private OnFileActionListener listener;

    public interface OnFileActionListener {
        void onDeleteClick(FileItem fileItem, int position);
        void onFileClick(FileItem fileItem);
    }

    public FileAdapter(List<FileItem> fileItems, OnFileActionListener listener) {
        this.fileItems = fileItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public FileViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_file, parent, false);
        return new FileViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FileViewHolder holder, int position) {
        FileItem fileItem = fileItems.get(position);
        holder.bind(fileItem, listener);
    }

    @Override
    public int getItemCount() {
        return fileItems.size();
    }

    static class FileViewHolder extends RecyclerView.ViewHolder {
        private ImageView iconFile;
        private TextView textFileName;
        private TextView textFileSize;
        private TextView textFileDate;
        private ImageButton btnDelete;

        public FileViewHolder(@NonNull View itemView) {
            super(itemView);
            iconFile = itemView.findViewById(R.id.iconFile);
            textFileName = itemView.findViewById(R.id.textFileName);
            textFileSize = itemView.findViewById(R.id.textFileSize);
            textFileDate = itemView.findViewById(R.id.textFileDate);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }

        public void bind(FileItem fileItem, OnFileActionListener listener) {
            textFileName.setText(fileItem.getFileName());
            textFileSize.setText(fileItem.getFormattedSize());
            textFileDate.setText(fileItem.getFormattedDate());

            setFileIcon(fileItem);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onFileClick(fileItem);
                }
            });

            btnDelete.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onDeleteClick(fileItem, getAdapterPosition());
                }
            });
        }

        private void setFileIcon(FileItem fileItem) {
            String fileName = fileItem.getFileName().toLowerCase();
            
            if (fileName.endsWith(".jpg") || fileName.endsWith(".jpeg") || 
                fileName.endsWith(".png") || fileName.endsWith(".gif")) {
                iconFile.setImageResource(R.drawable.ic_image);
            } else if (fileName.endsWith(".mp4") || fileName.endsWith(".avi") || 
                       fileName.endsWith(".mkv")) {
                iconFile.setImageResource(R.drawable.ic_video);
            } else if (fileName.endsWith(".mp3") || fileName.endsWith(".wav") || 
                       fileName.endsWith(".flac")) {
                iconFile.setImageResource(R.drawable.ic_music);
            } else if (fileName.endsWith(".pdf") || fileName.endsWith(".doc") || 
                       fileName.endsWith(".docx")) {
                iconFile.setImageResource(R.drawable.ic_document);
            } else if (fileName.endsWith(".zip") || fileName.endsWith(".rar") || 
                       fileName.endsWith(".7z")) {
                iconFile.setImageResource(R.drawable.ic_archive);
            } else if (fileName.endsWith(".apk")) {
                iconFile.setImageResource(R.drawable.ic_app);
            } else {
                iconFile.setImageResource(R.drawable.ic_file);
            }
        }
    }
}
