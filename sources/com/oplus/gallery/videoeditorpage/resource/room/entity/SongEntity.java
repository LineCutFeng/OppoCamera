package com.oplus.gallery.videoeditorpage.resource.room.entity;

import com.oplus.aiunit.vision.kj1;
import com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem;
import kotlin.Metadata;

/* compiled from: SongEntity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010*\u001a\u00020+J\b\u0010,\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000eR\u001c\u0010$\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u000eR\u001c\u0010'\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\f\"\u0004\b)\u0010\u000e¨\u0006-"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/entity/SongEntity;", "Lcom/oplus/gallery/videoeditorpage/resource/room/entity/BaseMusicItem;", "()V", "categoryId", "", "getCategoryId", "()I", "setCategoryId", "(I)V", "fileMd5", "", "getFileMd5", "()Ljava/lang/String;", "setFileMd5", "(Ljava/lang/String;)V", "fileSize", "", "getFileSize", "()J", "setFileSize", "(J)V", "fileUrl", "getFileUrl", "setFileUrl", "iconPath", "getIconPath", "setIconPath", "position", "getPosition", "setPosition", "progress", "getProgress", "setProgress", "remark", "getRemark", "setRemark", "singer", "getSinger", "setSinger", "systemFilePath", "getSystemFilePath", "setSystemFilePath", "convertToSongItem", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/SongItem;", "toString", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SongEntity extends BaseMusicItem {
    private String fileMd5;
    private long fileSize;
    private String fileUrl;
    private String iconPath;
    private int position;
    private String remark;
    private String singer;
    private String systemFilePath;
    private int categoryId = -1;
    private int progress = -1;

    public final SongItem convertToSongItem() {
        SongItem songItem = new SongItem();
        songItem.setSongId(String.valueOf(getSongId()));
        songItem.setBuiltin(getBuiltin());
        songItem.setZhName(getZhName());
        songItem.setChName(getChName());
        songItem.setEnName(getEnName());
        if (isDownloaded()) {
            songItem.setResourcePath(getFilePath());
        } else {
            songItem.setResourceUrl(this.fileUrl);
        }
        songItem.setDuration((long) getTimeSecondLength());
        String version = getVersion();
        if (version == null) {
            version = "";
        }
        songItem.setVersion(version);
        songItem.setUpdateTime(getUpdateTime());
        songItem.setPosition(this.position);
        songItem.setDownloadState(getDownloadState());
        if (getBuiltin() == 1) {
            songItem.setThumbnailPath(getIconUrl());
        } else {
            songItem.setThumbnailUrl(getIconUrl());
        }
        return songItem;
    }

    public final int getCategoryId() {
        return this.categoryId;
    }

    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final String getIconPath() {
        return this.iconPath;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final String getSinger() {
        return this.singer;
    }

    public final String getSystemFilePath() {
        return this.systemFilePath;
    }

    public final void setCategoryId(int i) {
        this.categoryId = i;
    }

    public final void setFileMd5(String str) {
        this.fileMd5 = str;
    }

    public final void setFileSize(long j) {
        this.fileSize = j;
    }

    public final void setFileUrl(String str) {
        this.fileUrl = str;
    }

    public final void setIconPath(String str) {
        this.iconPath = str;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public final void setRemark(String str) {
        this.remark = str;
    }

    public final void setSinger(String str) {
        this.singer = str;
    }

    public final void setSystemFilePath(String str) {
        this.systemFilePath = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SongEntity{mSongId=");
        sb.append(getSongId());
        sb.append(", mSinger='");
        sb.append(this.singer);
        sb.append("', mIconPath='");
        sb.append(this.iconPath);
        sb.append("', mFileUrl='");
        sb.append(this.fileUrl);
        sb.append("', mRemark='");
        sb.append(this.remark);
        sb.append("', mFileMd5='");
        sb.append(this.fileMd5);
        sb.append("', mFileSize=");
        sb.append(this.fileSize);
        sb.append(", mProgress=");
        sb.append(this.progress);
        sb.append(", mCategoryId=");
        return kj1.a(sb, this.categoryId, '}');
    }
}
