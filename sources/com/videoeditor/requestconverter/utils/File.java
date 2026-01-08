package com.videoeditor.requestconverter.utils;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import java.io.FileFilter;
import java.io.FilenameFilter;

/* loaded from: classes4.dex */
public class File implements Comparable<File> {
    public static final String separator = java.io.File.separator;
    public static final char separatorChar = java.io.File.separatorChar;
    private java.io.File mFile;

    public File(String str) {
        this.mFile = new java.io.File(str);
    }

    public static File createTempFile(String str, String str2, @Nullable File file) {
        return getFile(java.io.File.createTempFile(str, str2, file == null ? null : file.getFile()));
    }

    public static File getFile(java.io.File file) {
        if (file == null) {
            return null;
        }
        return new File(file);
    }

    public static File[] listRoots() {
        java.io.File[] listRoots = java.io.File.listRoots();
        if (listRoots == null) {
            return null;
        }
        File[] fileArr = new File[listRoots.length];
        for (int i = 0; i < listRoots.length; i++) {
            fileArr[i] = getFile(listRoots[i]);
        }
        return fileArr;
    }

    public boolean canExecute() {
        return this.mFile.canExecute();
    }

    public boolean canRead() {
        return this.mFile.canRead();
    }

    public boolean canWrite() {
        return this.mFile.canWrite();
    }

    public boolean createNewFile() {
        return this.mFile.createNewFile();
    }

    public boolean delete() {
        return this.mFile.delete();
    }

    public void deleteOnExit() {
        this.mFile.deleteOnExit();
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof File) || compareTo((File) obj) != 0) {
            return false;
        }
        return true;
    }

    public boolean exists() {
        return this.mFile.exists();
    }

    public File getAbsoluteFile() {
        return getFile(this.mFile.getAbsoluteFile());
    }

    public String getAbsolutePath() {
        return this.mFile.getAbsolutePath();
    }

    public File getCanonicalFile() {
        return getFile(this.mFile.getCanonicalFile());
    }

    public String getCanonicalPath() {
        return this.mFile.getCanonicalPath();
    }

    public long getFreeSpace() {
        return this.mFile.getFreeSpace();
    }

    public String getName() {
        return this.mFile.getName();
    }

    public String getParent() {
        return this.mFile.getParent();
    }

    public File getParentFile() {
        return getFile(this.mFile.getParentFile());
    }

    public String getPath() {
        return this.mFile.getPath();
    }

    public long getTotalSpace() {
        return this.mFile.getTotalSpace();
    }

    @SuppressLint({"UsableSpace"})
    public long getUsableSpace() {
        return this.mFile.getUsableSpace();
    }

    @Override // java.lang.Object
    public int hashCode() {
        return this.mFile.hashCode();
    }

    public boolean isAbsolute() {
        return this.mFile.isAbsolute();
    }

    public boolean isDirectory() {
        return this.mFile.isDirectory();
    }

    public boolean isFile() {
        return this.mFile.isFile();
    }

    public boolean isHidden() {
        return this.mFile.isHidden();
    }

    public long lastModified() {
        return this.mFile.lastModified();
    }

    public long length() {
        return this.mFile.length();
    }

    public String[] list() {
        return this.mFile.list();
    }

    public File[] listFiles() {
        java.io.File[] listFiles = this.mFile.listFiles();
        if (listFiles == null) {
            return null;
        }
        File[] fileArr = new File[listFiles.length];
        for (int i = 0; i < listFiles.length; i++) {
            fileArr[i] = getFile(listFiles[i]);
        }
        return fileArr;
    }

    public boolean mkdir() {
        return this.mFile.mkdir();
    }

    public boolean mkdirs() {
        return this.mFile.mkdirs();
    }

    public boolean renameTo(File file) {
        return this.mFile.renameTo(file.getFile());
    }

    public boolean setExecutable(boolean z, boolean z2) {
        return this.mFile.setExecutable(z, z2);
    }

    public boolean setLastModified(long j) {
        return this.mFile.setLastModified(j);
    }

    public boolean setReadOnly() {
        return this.mFile.setReadOnly();
    }

    public boolean setReadable(boolean z, boolean z2) {
        return this.mFile.setReadable(z, z2);
    }

    public boolean setWritable(boolean z, boolean z2) {
        return this.mFile.setWritable(z, z2);
    }

    @Override // java.lang.Object
    public String toString() {
        return this.mFile.getPath();
    }

    public static File createTempFile(String str, String str2) {
        return createTempFile(str, str2, null);
    }

    public int compareTo(File file) {
        return this.mFile.compareTo(file.getFile());
    }

    public java.io.File getFile() {
        return this.mFile;
    }

    public String[] list(FilenameFilter filenameFilter) {
        return this.mFile.list(filenameFilter);
    }

    public boolean setExecutable(boolean z) {
        return setExecutable(z, true);
    }

    public boolean setReadable(boolean z) {
        return setReadable(z, true);
    }

    public boolean setWritable(boolean z) {
        return setWritable(z, true);
    }

    private File(java.io.File file) {
        this.mFile = file;
    }

    public File(String str, String str2) {
        this.mFile = new java.io.File(str, str2);
    }

    public File[] listFiles(FilenameFilter filenameFilter) {
        java.io.File[] listFiles = this.mFile.listFiles(filenameFilter);
        if (listFiles == null) {
            return null;
        }
        File[] fileArr = new File[listFiles.length];
        for (int i = 0; i < listFiles.length; i++) {
            fileArr[i] = getFile(listFiles[i]);
        }
        return fileArr;
    }

    public File(File file, String str) {
        this(file.getFile(), str);
    }

    public File(java.io.File file, String str) {
        this.mFile = new java.io.File(file, str);
    }

    public File[] listFiles(FileFilter fileFilter) {
        java.io.File[] listFiles = this.mFile.listFiles(fileFilter);
        if (listFiles == null) {
            return null;
        }
        File[] fileArr = new File[listFiles.length];
        for (int i = 0; i < listFiles.length; i++) {
            fileArr[i] = getFile(listFiles[i]);
        }
        return fileArr;
    }
}
