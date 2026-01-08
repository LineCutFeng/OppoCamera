package com.oplus.gallery.videoeditorpage.resource.room.bean;

import android.text.TextUtils;
import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.dh6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.q15;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.resource.room.entity.SongEntity;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SongItem.kt */
@Entity(indices = {@Index(unique = true, value = {"position"})}, tableName = "resource_song")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b5\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u0000 X2\u00020\u0001:\u0001XB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010K\u001a\u00020LJ\u0013\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010PH\u0002J\b\u0010Q\u001a\u00020\u0004H\u0016J\b\u0010R\u001a\u00020\nH\u0016J\b\u0010S\u001a\u00020\nH\u0016J\n\u0010T\u001a\u0004\u0018\u00010\nH\u0017J\b\u0010U\u001a\u00020\u0004H\u0016J\b\u0010V\u001a\u00020NH\u0017J\b\u0010W\u001a\u00020\nH\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001e\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001e\u0010!\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001e\u0010$\u001a\u00020\u00048F@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR \u0010'\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\f\"\u0004\b)\u0010\u000eR \u0010*\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\f\"\u0004\b,\u0010\u000eR\u001e\u0010-\u001a\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0018\"\u0004\b/\u0010\u001aR \u00100\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\f\"\u0004\b2\u0010\u000eR\u001e\u00103\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\f\"\u0004\b5\u0010\u000eR \u00106\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\f\"\u0004\b8\u0010\u000eR \u00109\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\f\"\u0004\b;\u0010\u000eR \u0010<\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\f\"\u0004\b>\u0010\u000eR \u0010?\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\f\"\u0004\bA\u0010\u000eR \u0010B\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\f\"\u0004\bD\u0010\u000eR\u001e\u0010E\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\f\"\u0004\bG\u0010\u000eR \u0010H\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\f\"\u0004\bJ\u0010\u000e¨\u0006Y"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/bean/SongItem;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/Item;", "()V", "builtin", "", "getBuiltin", "()I", "setBuiltin", "(I)V", "category", "", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "chName", "getChName", "setChName", "downloadState", "getDownloadState", "setDownloadState", "duration", "", "getDuration", "()J", "setDuration", "(J)V", "enName", "getEnName", "setEnName", "newResource", "getNewResource", "setNewResource", "position", "getPosition", "setPosition", "progress", "getProgress", "setProgress", "resourceHash", "getResourceHash", "setResourceHash", "resourcePath", "getResourcePath", "setResourcePath", "resourceSize", "getResourceSize", "setResourceSize", "resourceUrl", "getResourceUrl", "setResourceUrl", "songId", "getSongId", "setSongId", "source", "getSource", "setSource", TriggerEvent.NOTIFICATION_TAG, "getTag", "setTag", "thumbnailPath", "getThumbnailPath", "setThumbnailPath", "thumbnailUrl", "getThumbnailUrl", "setThumbnailUrl", "updateTime", "getUpdateTime", "setUpdateTime", "version", "getVersion", "setVersion", "zhName", "getZhName", "setZhName", "convertToSongEntity", "Lcom/oplus/gallery/videoeditorpage/resource/room/entity/SongEntity;", "equals", "", "other", "", "getItemDownloadState", "getItemUniqueId", "getItemVersion", "getName", "hashCode", "isBuiltin", "toString", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SongItem extends Item {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_BUILT_IN_ASSET = 1;
    @ColumnInfo(name = "builtin")
    private int builtin;
    @ColumnInfo(name = "category")
    private String category;
    @ColumnInfo(name = "ch_name")
    private String chName;
    @ColumnInfo(name = "download_state")
    private int downloadState;
    @ColumnInfo(name = "duration")
    private long duration;
    @ColumnInfo(name = "en_name")
    private String enName;
    @ColumnInfo(name = "new_resource")
    private int newResource;
    @ColumnInfo(name = "position")
    private int position;
    @ColumnInfo(name = "resource_hash")
    private String resourceHash;
    @ColumnInfo(name = "resource_path")
    private String resourcePath;
    @ColumnInfo(name = "resource_size")
    private long resourceSize;
    @ColumnInfo(name = "resource_url")
    private String resourceUrl;
    @ColumnInfo(name = "source")
    private String source;
    @ColumnInfo(name = TriggerEvent.NOTIFICATION_TAG)
    private String tag;
    @ColumnInfo(name = "thumbnail_path")
    private String thumbnailPath;
    @ColumnInfo(name = "thumbnail_url")
    private String thumbnailUrl;
    @ColumnInfo(name = AppIds.UPDATE_TIME)
    private String updateTime;
    @ColumnInfo(name = "zh_name")
    private String zhName;
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "song_id")
    private String songId = "";
    @Ignore
    private int progress = -1;
    @ColumnInfo(name = "version")
    private String version = "";

    /* compiled from: SongItem.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/bean/SongItem$Companion;", "", "()V", "DEFAULT_BUILT_IN_ASSET", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final SongEntity convertToSongEntity() {
        String str;
        SongEntity songEntity = new SongEntity();
        songEntity.setBuiltin(this.builtin);
        songEntity.setSongId(Integer.parseInt(this.songId));
        songEntity.setZhName(this.zhName);
        songEntity.setChName(this.chName);
        songEntity.setEnName(this.enName);
        songEntity.setFilePath(this.resourcePath);
        songEntity.setFileUrl(this.resourceUrl);
        songEntity.setTimeSecondLength((int) this.duration);
        if (songEntity.getTimeSecondLength() < 0) {
            dh6 b = dh6.b();
            String filePath = songEntity.getFilePath();
            b.e.getClass();
            NvsStreamingContext nvsStreamingContext = dh6.b().f3268a;
            long j = 0;
            if (nvsStreamingContext == null) {
                kg8.n("MeicamAVFileInfo", "streaming context is null");
            } else {
                NvsAVFileInfo aVFileInfo = nvsStreamingContext.getAVFileInfo(filePath);
                if (aVFileInfo == null) {
                    kg8.n("MeicamAVFileInfo", "file info is null");
                } else {
                    if (aVFileInfo.getVideoStreamCount() > 0) {
                        int i = aVFileInfo.getVideoStreamDimension(0).width;
                        int i2 = aVFileInfo.getVideoStreamDimension(0).height;
                        aVFileInfo.getVideoStreamRotation(0);
                        NvsRational videoStreamFrameRate = aVFileInfo.getVideoStreamFrameRate(0);
                        if (videoStreamFrameRate != null && videoStreamFrameRate.den > 0) {
                            new Rational(videoStreamFrameRate.num, videoStreamFrameRate.den).floatValue();
                        }
                    }
                    aVFileInfo.getAVFileType();
                    long duration = aVFileInfo.getDuration();
                    aVFileInfo.getDataRate();
                    aVFileInfo.getVideoStreamComponentBitCount(0);
                    j = duration;
                }
            }
            songEntity.setTimeSecondLength((int) j);
        }
        songEntity.setVersion(this.version.toString());
        songEntity.setUpdateTime(this.updateTime);
        if (this.builtin == 1) {
            str = this.thumbnailPath;
        } else {
            str = this.thumbnailUrl;
        }
        songEntity.setIconUrl(str);
        songEntity.setDownloadState(this.downloadState);
        songEntity.setPosition(this.position);
        return songEntity;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(SongItem.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem");
        if (!Intrinsics.areEqual(this.songId, ((SongItem) obj).songId)) {
            return false;
        }
        return true;
    }

    public final int getBuiltin() {
        return this.builtin;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getChName() {
        return this.chName;
    }

    public final int getDownloadState() {
        return this.downloadState;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getEnName() {
        return this.enName;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public int getItemDownloadState() {
        return this.downloadState;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemUniqueId() {
        return this.songId;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemVersion() {
        return this.version;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item, com.oplus.aiunit.vision.sl6
    @Ignore
    public String getName() {
        if (ResourceUtils.c()) {
            if (!TextUtils.isEmpty(this.zhName)) {
                return this.zhName;
            }
        } else if (!ResourceUtils.d()) {
            return this.enName;
        } else {
            if (!TextUtils.isEmpty(this.chName)) {
                return this.chName;
            }
        }
        return this.enName;
    }

    public final int getNewResource() {
        return this.newResource;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getProgress() {
        if (isNeedDownloadFile()) {
            return this.progress;
        }
        return 100;
    }

    public final String getResourceHash() {
        return this.resourceHash;
    }

    public final String getResourcePath() {
        return this.resourcePath;
    }

    public final long getResourceSize() {
        return this.resourceSize;
    }

    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    public final String getSongId() {
        return this.songId;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getZhName() {
        return this.zhName;
    }

    public int hashCode() {
        return this.songId.hashCode();
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    @Ignore
    public boolean isBuiltin() {
        if (this.builtin == 1) {
            return true;
        }
        return false;
    }

    public final void setBuiltin(int i) {
        this.builtin = i;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setChName(String str) {
        this.chName = str;
    }

    public final void setDownloadState(int i) {
        this.downloadState = i;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEnName(String str) {
        this.enName = str;
    }

    public final void setNewResource(int i) {
        this.newResource = i;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public final void setResourceHash(String str) {
        this.resourceHash = str;
    }

    public final void setResourcePath(String str) {
        this.resourcePath = str;
    }

    public final void setResourceSize(long j) {
        this.resourceSize = j;
    }

    public final void setResourceUrl(String str) {
        this.resourceUrl = str;
    }

    public final void setSongId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.songId = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setThumbnailPath(String str) {
        this.thumbnailPath = str;
    }

    public final void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public final void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public final void setZhName(String str) {
        this.zhName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SongItem(songId='");
        sb.append(this.songId);
        sb.append("', zhName=");
        sb.append(this.zhName);
        sb.append(", resourceSize=");
        sb.append(this.resourceSize);
        sb.append(", downloadState=");
        sb.append(this.downloadState);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", builtin=");
        sb.append(this.builtin);
        sb.append(", progress=");
        sb.append(getProgress());
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(",resourcePath=");
        return q15.a(sb, this.resourcePath, ')');
    }
}
