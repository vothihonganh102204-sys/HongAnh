package com.honganh.filemanager.model;

public enum FileCategory {
    IMAGES("Hình ảnh", new String[]{".jpg", ".jpeg", ".png", ".gif", ".bmp", ".webp", ".svg"}),
    VIDEOS("Video", new String[]{".mp4", ".avi", ".mkv", ".mov", ".wmv", ".flv", ".3gp"}),
    MUSIC("Âm nhạc", new String[]{".mp3", ".wav", ".flac", ".aac", ".ogg", ".m4a", ".wma"}),
    DOCUMENTS("Tài liệu", new String[]{".pdf", ".doc", ".docx", ".xls", ".xlsx", ".ppt", ".pptx", ".txt"}),
    ARCHIVES("Nén", new String[]{".zip", ".rar", ".7z", ".tar", ".gz", ".apk"}),
    APPS("Ứng dụng", new String[]{".apk"});

    private final String displayName;
    private final String[] extensions;

    FileCategory(String displayName, String[] extensions) {
        this.displayName = displayName;
        this.extensions = extensions;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String[] getExtensions() {
        return extensions;
    }

    public static FileCategory fromFileName(String fileName) {
        String lowerCaseName = fileName.toLowerCase();
        for (FileCategory category : values()) {
            for (String ext : category.extensions) {
                if (lowerCaseName.endsWith(ext)) {
                    return category;
                }
            }
        }
        return null;
    }

    public boolean matchesFile(String fileName) {
        String lowerCaseName = fileName.toLowerCase();
        for (String ext : extensions) {
            if (lowerCaseName.endsWith(ext)) {
                return true;
            }
        }
        return false;
    }
}
