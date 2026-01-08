package com.oplus.gallery.videoeditorpage.resource.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.lg2;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SongByTagResponseBean.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\"\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/data/SongByTagResponseBean;", "", "()V", "items", "", "Lcom/oplus/gallery/videoeditorpage/resource/data/SongByTagResponseBean$SongListBean;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "pageNum", "", "getPageNum", "()Ljava/lang/Integer;", "setPageNum", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "pageSize", "getPageSize", "setPageSize", "total", "getTotal", "setTotal", "toString", "", "SongListBean", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SongByTagResponseBean {
    @SerializedName("items")
    private List<SongListBean> items;
    @SerializedName("pageNum")
    private Integer pageNum;
    @SerializedName("pageSize")
    private Integer pageSize;
    @SerializedName("total")
    private Integer total;

    /* compiled from: SongByTagResponseBean.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010>\u001a\u00020\nH\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR \u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR \u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR \u0010\u001e\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020'8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R \u0010,\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\f\"\u0004\b.\u0010\u000eR \u0010/\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\f\"\u0004\b1\u0010\u000eR \u00102\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\f\"\u0004\b4\u0010\u000eR \u00105\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\f\"\u0004\b7\u0010\u000eR\u001e\u00108\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\f\"\u0004\b:\u0010\u000eR \u0010;\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\f\"\u0004\b=\u0010\u000e¨\u0006?"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/data/SongByTagResponseBean$SongListBean;", "Lcom/oplus/gallery/videoeditorpage/resource/data/BaseResourceBean;", "()V", "audioTimeLength", "", "getAudioTimeLength", "()J", "setAudioTimeLength", "(J)V", "category", "", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "chName", "getChName", "setChName", "enName", "getEnName", "setEnName", "fileHash", "getFileHash", "setFileHash", "filePath", "getFilePath", "setFilePath", "fileSize", "getFileSize", "setFileSize", "iconPath", "getIconPath", "setIconPath", "isPreset", "", "()Z", "setPreset", "(Z)V", "position", "", "getPosition", "()I", "setPosition", "(I)V", "songId", "getSongId", "setSongId", "source", "getSource", "setSource", TriggerEvent.NOTIFICATION_TAG, "getTag", "setTag", "updateTime", "getUpdateTime", "setUpdateTime", "version", "getVersion", "setVersion", "zhName", "getZhName", "setZhName", "toString", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class SongListBean extends BaseResourceBean {
        @SerializedName("audioTimeLength")
        private long audioTimeLength;
        @SerializedName("category")
        private String category;
        @SerializedName("chName")
        private String chName;
        @SerializedName("enName")
        private String enName;
        @SerializedName("songFileMd5")
        private String fileHash;
        @SerializedName("songFilePath")
        private String filePath;
        @SerializedName("songFileSize")
        private long fileSize;
        @SerializedName("iconPath")
        private String iconPath;
        @SerializedName("isPreset")
        private boolean isPreset;
        @SerializedName("songId")
        private String songId;
        @SerializedName("source")
        private String source;
        @SerializedName(TriggerEvent.NOTIFICATION_TAG)
        private String tag;
        @SerializedName("updateTime")
        private String updateTime;
        @SerializedName("zhName")
        private String zhName;
        @SerializedName("position")
        private int position = -1;
        @SerializedName("version")
        private String version = "";

        public final long getAudioTimeLength() {
            return this.audioTimeLength;
        }

        public final String getCategory() {
            return this.category;
        }

        public final String getChName() {
            return this.chName;
        }

        public final String getEnName() {
            return this.enName;
        }

        public final String getFileHash() {
            return this.fileHash;
        }

        public final String getFilePath() {
            return this.filePath;
        }

        public final long getFileSize() {
            return this.fileSize;
        }

        public final String getIconPath() {
            return this.iconPath;
        }

        public final int getPosition() {
            return this.position;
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

        public final String getUpdateTime() {
            return this.updateTime;
        }

        public final String getVersion() {
            return this.version;
        }

        public final String getZhName() {
            return this.zhName;
        }

        public final boolean isPreset() {
            return this.isPreset;
        }

        public final void setAudioTimeLength(long j) {
            this.audioTimeLength = j;
        }

        public final void setCategory(String str) {
            this.category = str;
        }

        public final void setChName(String str) {
            this.chName = str;
        }

        public final void setEnName(String str) {
            this.enName = str;
        }

        public final void setFileHash(String str) {
            this.fileHash = str;
        }

        public final void setFilePath(String str) {
            this.filePath = str;
        }

        public final void setFileSize(long j) {
            this.fileSize = j;
        }

        public final void setIconPath(String str) {
            this.iconPath = str;
        }

        public final void setPosition(int i) {
            this.position = i;
        }

        public final void setPreset(boolean z) {
            this.isPreset = z;
        }

        public final void setSongId(String str) {
            this.songId = str;
        }

        public final void setSource(String str) {
            this.source = str;
        }

        public final void setTag(String str) {
            this.tag = str;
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
            StringBuilder sb = new StringBuilder("SongListBean(songId=");
            sb.append(this.songId);
            sb.append(", zhName=");
            sb.append(this.zhName);
            sb.append(", fileSize=");
            sb.append(this.fileSize);
            sb.append(", position=");
            sb.append(this.position);
            sb.append(", version=");
            sb.append(this.version);
            sb.append(", audioTimeLength=");
            sb.append(this.audioTimeLength);
            sb.append(", isPreset=");
            return lg2.c(sb, this.isPreset, ')');
        }
    }

    public final List<SongListBean> getItems() {
        return this.items;
    }

    public final Integer getPageNum() {
        return this.pageNum;
    }

    public final Integer getPageSize() {
        return this.pageSize;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public final void setItems(List<SongListBean> list) {
        this.items = list;
    }

    public final void setPageNum(Integer num) {
        this.pageNum = num;
    }

    public final void setPageSize(Integer num) {
        this.pageSize = num;
    }

    public final void setTotal(Integer num) {
        this.total = num;
    }

    public String toString() {
        return irl.a(new StringBuilder("SongByTagResponseBean(items="), this.items, ')');
    }
}
