package com.oplus.synergy.sdk.bean;

import android.net.Uri;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes9.dex */
public class SynergyFileInfo {
    private String mFileMd5;
    private String mFileName;
    private String mFilePreViewBase64;
    private long mFileSize;
    private String mFileType;
    private Uri mFileUri;

    public SynergyFileInfo() {
    }

    public SynergyFileInfo(String str, long j, String str2, Uri uri, String str3, String str4) {
        this.mFileName = str;
        this.mFileSize = j;
        this.mFileMd5 = str2;
        this.mFileUri = uri;
        this.mFilePreViewBase64 = str3;
        this.mFileType = str4;
    }

    public String getFileMd5() {
        return this.mFileMd5;
    }

    public String getFileName() {
        return this.mFileName;
    }

    public String getFilePreViewBase64() {
        return this.mFilePreViewBase64;
    }

    public long getFileSize() {
        return this.mFileSize;
    }

    public String getFileType() {
        return this.mFileType;
    }

    public Uri getFileUri() {
        return this.mFileUri;
    }

    public void setFileMd5(String str) {
        this.mFileMd5 = str;
    }

    public void setFileName(String str) {
        this.mFileName = str;
    }

    public void setFilePreViewBase64(String str) {
        this.mFilePreViewBase64 = str;
    }

    public void setFileSize(long j) {
        this.mFileSize = j;
    }

    public void setFileType(String str) {
        this.mFileType = str;
    }

    public void setFileUri(Uri uri) {
        this.mFileUri = uri;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SynergyFileInfo{mFileName='");
        sb.append(this.mFileName);
        sb.append("', mFileSize=");
        sb.append(this.mFileSize);
        sb.append(", mFileMd5='");
        sb.append(this.mFileMd5);
        sb.append("', mFileUri=");
        sb.append(this.mFileUri);
        sb.append(", mFilePreViewBase64='");
        return vdo.a(sb, this.mFilePreViewBase64, "'}");
    }
}
