package com.oplus.gallery.videoeditorpage.resource.room.entity;

import android.text.TextUtils;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;

/* compiled from: VideoAudioItem.kt */
@Entity(tableName = "resource_video_audio")
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\nR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/entity/VideoAudioItem;", "Lcom/oplus/gallery/videoeditorpage/resource/room/entity/BaseMusicItem;", "()V", "dateTaken", "", "getDateTaken", "()J", "setDateTaken", "(J)V", "originalVideoPath", "", "getOriginalVideoPath", "()Ljava/lang/String;", "setOriginalVideoPath", "(Ljava/lang/String;)V", "getTitle", "setTitle", "", "title", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class VideoAudioItem extends BaseMusicItem {
    @ColumnInfo(name = "date_taken")
    private long dateTaken;
    @ColumnInfo(name = "original_video_path")
    private String originalVideoPath;

    public VideoAudioItem() {
        setSongId(-2);
        setSongType(3);
        setDownloadState(2);
    }

    public final long getDateTaken() {
        return this.dateTaken;
    }

    public final String getOriginalVideoPath() {
        return this.originalVideoPath;
    }

    public final String getTitle() {
        if (TextUtils.equals("zh_cn", "zh_cn")) {
            return super.getZhName();
        }
        if (TextUtils.equals("zh_cn", "zh_tw")) {
            return super.getChName();
        }
        return super.getEnName();
    }

    public final void setDateTaken(long j) {
        this.dateTaken = j;
    }

    public final void setOriginalVideoPath(String str) {
        this.originalVideoPath = str;
    }

    public final void setTitle(String str) {
        super.setChName(str);
        super.setEnName(str);
        super.setZhName(str);
    }
}
