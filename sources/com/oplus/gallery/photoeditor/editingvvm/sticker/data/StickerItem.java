package com.oplus.gallery.photoeditor.editingvvm.sticker.data;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.rd5;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickerItem.kt */
@Entity(tableName = "sticker_item")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010H\u001a\u00020\u0000J\u0013\u0010I\u001a\u00020\u001f2\b\u0010J\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010K\u001a\u00020\u0004H\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR \u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u000eR\u001e\u0010&\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\bR\u001e\u0010)\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0006\"\u0004\b+\u0010\bR\"\u0010,\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u00103\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010 \"\u0004\b5\u0010\"R\u001e\u00106\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\f\"\u0004\b8\u0010\u000eR \u00109\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\f\"\u0004\b;\u0010\u000eR \u0010<\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\f\"\u0004\b>\u0010\u000eR \u0010?\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\f\"\u0004\bA\u0010\u000eR\u001e\u0010B\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0006\"\u0004\bD\u0010\bR\u001e\u0010E\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0006\"\u0004\bG\u0010\b¨\u0006L"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/data/StickerItem;", "", "()V", "buildIn", "", "getBuildIn", "()I", "setBuildIn", "(I)V", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "setDisplayName", "(Ljava/lang/String;)V", "downloadState", "getDownloadState", "setDownloadState", "fileMd5", "getFileMd5", "setFileMd5", "filePath", "getFilePath", "setFilePath", "fileUrl", "getFileUrl", "setFileUrl", "id", "getId", "setId", "isSelected", "", "()Z", "setSelected", "(Z)V", "name", "getName", "setName", "newData", "getNewData", "setNewData", "position", "getPosition", "setPosition", "requestTime", "", "getRequestTime", "()Ljava/lang/Long;", "setRequestTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "selectViewVisible", "getSelectViewVisible", "setSelectViewVisible", "stickerCategoryId", "getStickerCategoryId", "setStickerCategoryId", "thumbnailMd5", "getThumbnailMd5", "setThumbnailMd5", "thumbnailPath", "getThumbnailPath", "setThumbnailPath", "thumbnailUrl", "getThumbnailUrl", "setThumbnailUrl", "valid", "getValid", "setValid", "version", "getVersion", "setVersion", "copy", "equals", "other", "hashCode", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class StickerItem {
    @SerializedName("is_build_in")
    @ColumnInfo(defaultValue = "0", name = "is_build_in")
    private int buildIn;
    @SerializedName(GalleryOpenProvider.COLUMN_DISPLAY_NAME)
    @ColumnInfo(name = GalleryOpenProvider.COLUMN_DISPLAY_NAME)
    private String displayName;
    @SerializedName("download_state")
    @ColumnInfo(defaultValue = "0", name = "download_state")
    private int downloadState;
    @SerializedName("file_md5")
    @ColumnInfo(name = "file_md5")
    private String fileMd5;
    @SerializedName(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH)
    @ColumnInfo(name = Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH)
    private String filePath;
    @SerializedName("file_url")
    @ColumnInfo(name = "file_url")
    private String fileUrl;
    @SerializedName("id")
    @PrimaryKey(autoGenerate = true)
    private int id;
    @Ignore
    private boolean isSelected;
    private String name;
    @SerializedName("is_new")
    @ColumnInfo(defaultValue = "0", name = "is_new")
    private int newData;
    @SerializedName("position")
    private int position;
    @SerializedName("request_time")
    @ColumnInfo(name = "request_time")
    private Long requestTime;
    @Ignore
    private boolean selectViewVisible;
    @SerializedName("thumbnail_md5")
    @ColumnInfo(name = "thumbnail_md5")
    private String thumbnailMd5;
    @SerializedName("thumbnail_path")
    @ColumnInfo(name = "thumbnail_path")
    private String thumbnailPath;
    @SerializedName("thumbnail_url")
    @ColumnInfo(name = "thumbnail_url")
    private String thumbnailUrl;
    @SerializedName("version")
    @ColumnInfo(defaultValue = "0")
    private int version;
    @SerializedName("category_id")
    @ColumnInfo(name = "category_id")
    private String stickerCategoryId = "";
    @SerializedName("is_valid")
    @ColumnInfo(defaultValue = "1", name = "is_valid")
    private int valid = 1;

    public final StickerItem copy() {
        StickerItem stickerItem = new StickerItem();
        stickerItem.id = this.id;
        stickerItem.name = this.name;
        stickerItem.position = this.position;
        stickerItem.stickerCategoryId = this.stickerCategoryId;
        stickerItem.requestTime = this.requestTime;
        stickerItem.filePath = this.filePath;
        stickerItem.fileUrl = this.fileUrl;
        stickerItem.fileMd5 = this.fileMd5;
        stickerItem.thumbnailPath = this.thumbnailPath;
        stickerItem.thumbnailUrl = this.thumbnailUrl;
        stickerItem.thumbnailMd5 = this.thumbnailMd5;
        stickerItem.version = this.version;
        stickerItem.valid = this.valid;
        stickerItem.buildIn = this.buildIn;
        stickerItem.isSelected = this.isSelected;
        stickerItem.selectViewVisible = this.selectViewVisible;
        stickerItem.displayName = this.displayName;
        return stickerItem;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerItem)) {
            return false;
        }
        StickerItem stickerItem = (StickerItem) obj;
        if (stickerItem.id != this.id || !Intrinsics.areEqual(stickerItem.name, this.name) || stickerItem.position != this.position || !Intrinsics.areEqual(stickerItem.stickerCategoryId, this.stickerCategoryId) || !Intrinsics.areEqual(stickerItem.requestTime, this.requestTime) || !Intrinsics.areEqual(stickerItem.filePath, this.filePath) || !Intrinsics.areEqual(stickerItem.fileUrl, this.fileUrl) || !Intrinsics.areEqual(stickerItem.fileMd5, this.fileMd5) || !Intrinsics.areEqual(stickerItem.thumbnailPath, this.thumbnailPath) || !Intrinsics.areEqual(stickerItem.thumbnailUrl, this.thumbnailUrl) || !Intrinsics.areEqual(stickerItem.thumbnailMd5, this.thumbnailMd5) || stickerItem.version != this.version || stickerItem.valid != this.valid || stickerItem.buildIn != this.buildIn || stickerItem.isSelected != this.isSelected || stickerItem.selectViewVisible != this.selectViewVisible || !Intrinsics.areEqual(stickerItem.displayName, this.displayName)) {
            return false;
        }
        return true;
    }

    public final int getBuildIn() {
        return this.buildIn;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final int getDownloadState() {
        return this.downloadState;
    }

    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getNewData() {
        return this.newData;
    }

    public final int getPosition() {
        return this.position;
    }

    public final Long getRequestTime() {
        return this.requestTime;
    }

    public final boolean getSelectViewVisible() {
        return this.selectViewVisible;
    }

    public final String getStickerCategoryId() {
        return this.stickerCategoryId;
    }

    public final String getThumbnailMd5() {
        return this.thumbnailMd5;
    }

    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final int getValid() {
        return this.valid;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.name;
        int i9 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int b = nl.b(this.stickerCategoryId, l65.a(this.position, (hashCode + i) * 31, 31), 31);
        Long l = this.requestTime;
        if (l != null) {
            i2 = l.hashCode();
        } else {
            i2 = 0;
        }
        int i10 = (b + i2) * 31;
        String str2 = this.filePath;
        if (str2 != null) {
            i3 = str2.hashCode();
        } else {
            i3 = 0;
        }
        int i11 = (i10 + i3) * 31;
        String str3 = this.fileUrl;
        if (str3 != null) {
            i4 = str3.hashCode();
        } else {
            i4 = 0;
        }
        int i12 = (i11 + i4) * 31;
        String str4 = this.fileMd5;
        if (str4 != null) {
            i5 = str4.hashCode();
        } else {
            i5 = 0;
        }
        int i13 = (i12 + i5) * 31;
        String str5 = this.thumbnailPath;
        if (str5 != null) {
            i6 = str5.hashCode();
        } else {
            i6 = 0;
        }
        int i14 = (i13 + i6) * 31;
        String str6 = this.thumbnailUrl;
        if (str6 != null) {
            i7 = str6.hashCode();
        } else {
            i7 = 0;
        }
        int i15 = (i14 + i7) * 31;
        String str7 = this.thumbnailMd5;
        if (str7 != null) {
            i8 = str7.hashCode();
        } else {
            i8 = 0;
        }
        int a2 = rd5.a(this.selectViewVisible, rd5.a(this.isSelected, l65.a(this.buildIn, l65.a(this.valid, l65.a(this.version, (i15 + i8) * 31, 31), 31), 31), 31), 31);
        String str8 = this.displayName;
        if (str8 != null) {
            i9 = str8.hashCode();
        }
        return a2 + i9;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setBuildIn(int i) {
        this.buildIn = i;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setDownloadState(int i) {
        this.downloadState = i;
    }

    public final void setFileMd5(String str) {
        this.fileMd5 = str;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setFileUrl(String str) {
        this.fileUrl = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNewData(int i) {
        this.newData = i;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setRequestTime(Long l) {
        this.requestTime = l;
    }

    public final void setSelectViewVisible(boolean z) {
        this.selectViewVisible = z;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setStickerCategoryId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stickerCategoryId = str;
    }

    public final void setThumbnailMd5(String str) {
        this.thumbnailMd5 = str;
    }

    public final void setThumbnailPath(String str) {
        this.thumbnailPath = str;
    }

    public final void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public final void setValid(int i) {
        this.valid = i;
    }

    public final void setVersion(int i) {
        this.version = i;
    }
}
