package com.oplus.gallery.videoeditorpage.resource.room.entity;

import androidx.room.ColumnInfo;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseMusicItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000 <2\u00020\u0001:\u0001<B\u0005¢\u0006\u0002\u0010\u0002J\b\u00106\u001a\u00020\u0004H\u0016J\b\u00107\u001a\u00020\nH\u0016J\b\u00108\u001a\u00020\nH\u0016J\b\u00109\u001a\u00020:H\u0016J\u0006\u0010;\u001a\u00020:R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR \u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001e\u0010\u001b\u001a\u00020\u00048\u0016@\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020\u00048\u0016@\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001e\u0010'\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001e\u0010*\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR \u0010-\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\f\"\u0004\b/\u0010\u000eR \u00100\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\f\"\u0004\b2\u0010\u000eR \u00103\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\f\"\u0004\b5\u0010\u000e¨\u0006="}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/entity/BaseMusicItem;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/Item;", "()V", "builtin", "", "getBuiltin", "()I", "setBuiltin", "(I)V", "chName", "", "getChName", "()Ljava/lang/String;", "setChName", "(Ljava/lang/String;)V", "downloadState", "getDownloadState", "setDownloadState", "enName", "getEnName", "setEnName", "filePath", "getFilePath", "setFilePath", "iconUrl", "getIconUrl", "setIconUrl", "id", "getId", "setId", "playState", "Lcom/oplus/gallery/standard_lib/codec/player/AVController$PlaybackState;", "getPlayState", "()Lcom/oplus/gallery/standard_lib/codec/player/AVController$PlaybackState;", "setPlayState", "(Lcom/oplus/gallery/standard_lib/codec/player/AVController$PlaybackState;)V", "songId", "getSongId", "setSongId", "songType", "getSongType", "setSongType", "timeSecondLength", "getTimeSecondLength", "setTimeSecondLength", "updateTime", "getUpdateTime", "setUpdateTime", "version", "getVersion", "setVersion", "zhName", "getZhName", "setZhName", "getItemDownloadState", "getItemUniqueId", "getItemVersion", "isBuiltin", "", "isDownloaded", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public abstract class BaseMusicItem extends Item {
    public static final Companion Companion = new Companion(null);
    public static final int SONG_TYPE_LOCAL_VIDEO = 3;
    public static final int SONG_TYPE_SOLOOP = 0;
    public static final String TAG = "BaseMusicItem";
    @ColumnInfo(name = "is_builtin")
    private int builtin;
    @ColumnInfo(name = "ch_name")
    private String chName;
    @ColumnInfo(name = "download_state")
    private int downloadState;
    @ColumnInfo(name = "en_name")
    private String enName;
    @ColumnInfo(name = Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH)
    private String filePath;
    @ColumnInfo(name = "icon_url")
    private String iconUrl;
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private int id;
    @Ignore
    private AVController.PlaybackState playState = AVController.PlaybackState.IDLE;
    @ColumnInfo(name = "song_id")
    private int songId;
    @ColumnInfo(name = "song_type")
    private int songType;
    @ColumnInfo(name = "time_length")
    private int timeSecondLength;
    @ColumnInfo(name = AppIds.UPDATE_TIME)
    private String updateTime;
    @ColumnInfo(name = "version")
    private String version;
    @ColumnInfo(name = "zh_name")
    private String zhName;

    /* compiled from: BaseMusicItem.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/entity/BaseMusicItem$Companion;", "", "()V", "SONG_TYPE_LOCAL_VIDEO", "", "SONG_TYPE_SOLOOP", "TAG", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final int getBuiltin() {
        return this.builtin;
    }

    public final String getChName() {
        return this.chName;
    }

    public final int getDownloadState() {
        return this.downloadState;
    }

    public final String getEnName() {
        return this.enName;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public int getId() {
        return this.id;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public int getItemDownloadState() {
        return this.downloadState;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemUniqueId() {
        return String.valueOf(getSongId());
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemVersion() {
        return String.valueOf(this.version);
    }

    public final AVController.PlaybackState getPlayState() {
        return this.playState;
    }

    public int getSongId() {
        return this.songId;
    }

    public final int getSongType() {
        return this.songType;
    }

    public final int getTimeSecondLength() {
        return this.timeSecondLength;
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

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public boolean isBuiltin() {
        if (this.builtin == 1) {
            return true;
        }
        return false;
    }

    public final boolean isDownloaded() {
        if ((this.downloadState & 2) == 2) {
            return true;
        }
        return false;
    }

    public final void setBuiltin(int i) {
        this.builtin = i;
    }

    public final void setChName(String str) {
        this.chName = str;
    }

    public final void setDownloadState(int i) {
        this.downloadState = i;
    }

    public final void setEnName(String str) {
        this.enName = str;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public final void setPlayState(AVController.PlaybackState playbackState) {
        Intrinsics.checkNotNullParameter(playbackState, "<set-?>");
        this.playState = playbackState;
    }

    public void setSongId(int i) {
        this.songId = i;
    }

    public final void setSongType(int i) {
        this.songType = i;
    }

    public final void setTimeSecondLength(int i) {
        this.timeSecondLength = i;
    }

    public final void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public final void setZhName(String str) {
        this.zhName = str;
    }
}
