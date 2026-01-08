package com.oplus.gallery.videoeditorpage.resource.room.bean;

import android.text.TextUtils;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.vdo;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.videoedit.data.ThemeInfo;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;

@Entity(indices = {@Index(unique = true, value = {"theme_id", "song_id"})}, tableName = "source_theme")
/* loaded from: classes11.dex */
public class ThemeItem extends Item {
    @ColumnInfo(name = "ch_name")
    private String mChName;
    @ColumnInfo(name = "download_state")
    private int mDownloadState = 0;
    @ColumnInfo(name = "en_name")
    private String mEnName;
    @SerializedName("isBuiltin")
    @ColumnInfo(name = "builtin")
    private boolean mIsBuiltin;
    @SerializedName("isMemoryTheme")
    @ColumnInfo(name = "memory_theme")
    private boolean mIsMemoryTheme;
    @PrimaryKey
    @ColumnInfo(name = "position")
    private int mPosition;
    @ColumnInfo(name = "song_id")
    private int mSongId;
    @ColumnInfo(name = "source_path")
    private String mSourcePath;
    @ColumnInfo(name = "theme_id")
    private int mThemeId;
    @ColumnInfo(name = "thumbnail_path")
    private String mThumbnailPath;
    @ColumnInfo(name = "thumbnail_url")
    private String mThumbnailUrl;
    @ColumnInfo(name = AppIds.UPDATE_TIME)
    private String mUpdateTime;
    @ColumnInfo(name = "version")
    private long mVersion;
    @ColumnInfo(name = "zh_name")
    private String mZhName;
    @ColumnInfo(name = "zip_url")
    private String mZipUrl;

    public ThemeInfo convertToThemeInfo() {
        boolean z = this.mIsBuiltin;
        boolean z2 = this.mIsMemoryTheme;
        return new ThemeInfo(this.mSourcePath, z ? 1 : 0, z2 ? 1 : 0, this.mSongId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ThemeItem themeItem = (ThemeItem) obj;
        if (this.mPosition == themeItem.mPosition && this.mIsMemoryTheme == themeItem.mIsMemoryTheme) {
            return true;
        }
        return false;
    }

    public String getChName() {
        return this.mChName;
    }

    public int getDownloadState() {
        return this.mDownloadState;
    }

    public String getEnName() {
        return this.mEnName;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public int getItemDownloadState() {
        return this.mDownloadState;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemUniqueId() {
        return String.valueOf(this.mThemeId);
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemVersion() {
        return String.valueOf(this.mVersion);
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item, com.oplus.aiunit.vision.sl6
    public String getName() {
        if (ResourceUtils.c()) {
            if (!TextUtils.isEmpty(getZhName())) {
                return getZhName();
            }
        } else if (!ResourceUtils.d()) {
            return getEnName();
        } else {
            if (!TextUtils.isEmpty(getChName())) {
                return getChName();
            }
        }
        return getEnName();
    }

    public int getPosition() {
        return this.mPosition;
    }

    public int getSongId() {
        return this.mSongId;
    }

    public String getSourcePath() {
        return this.mSourcePath;
    }

    public int getThemeId() {
        return this.mThemeId;
    }

    public String getThumbnailPath() {
        return this.mThumbnailPath;
    }

    public String getThumbnailUrl() {
        return this.mThumbnailUrl;
    }

    public String getUpdateTime() {
        return this.mUpdateTime;
    }

    public long getVersion() {
        return this.mVersion;
    }

    public String getZhName() {
        return this.mZhName;
    }

    public String getZipUrl() {
        return this.mZipUrl;
    }

    public int hashCode() {
        return super.hashCode();
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public boolean isBuiltin() {
        return this.mIsBuiltin;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    @Ignore
    public boolean isDefaultIcon() {
        if ((this.mDownloadState & 5) == 4) {
            return true;
        }
        return false;
    }

    public boolean isMemoryTheme() {
        return this.mIsMemoryTheme;
    }

    public void setChName(String str) {
        this.mChName = str;
    }

    public void setDownloadState(int i) {
        this.mDownloadState = i;
    }

    public void setEnName(String str) {
        this.mEnName = str;
    }

    public void setIsBuiltin(boolean z) {
        this.mIsBuiltin = z;
    }

    public void setIsMemoryTheme(boolean z) {
        this.mIsMemoryTheme = z;
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    public void setSongId(int i) {
        this.mSongId = i;
    }

    public void setSourcePath(String str) {
        this.mSourcePath = str;
    }

    public void setThemeId(int i) {
        this.mThemeId = i;
    }

    public void setThumbnailPath(String str) {
        this.mThumbnailPath = str;
    }

    public void setThumbnailUrl(String str) {
        this.mThumbnailUrl = str;
    }

    public void setUpdateTime(String str) {
        this.mUpdateTime = str;
    }

    public void setVersion(long j) {
        this.mVersion = j;
    }

    public void setZhName(String str) {
        this.mZhName = str;
    }

    public void setZipUrl(String str) {
        this.mZipUrl = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ThemeItem{mPosition=");
        sb.append(this.mPosition);
        sb.append(", mThemeId=");
        sb.append(this.mThemeId);
        sb.append(", mZhName='");
        sb.append(this.mZhName);
        sb.append("', mChName='");
        sb.append(this.mChName);
        sb.append("', mEnName='");
        sb.append(this.mEnName);
        sb.append("', mDownloadState=");
        sb.append(this.mDownloadState);
        sb.append(", mSongId=");
        sb.append(this.mSongId);
        sb.append(", mVersion=");
        sb.append(this.mVersion);
        sb.append(", isBuiltin=");
        sb.append(this.mIsBuiltin);
        sb.append(", isMemoryTheme=");
        sb.append(this.mIsMemoryTheme);
        sb.append(", mUpdateTime='");
        return vdo.a(sb, this.mUpdateTime, "'}");
    }

    @Ignore
    public void updateDownloadState(int i) {
        this.mDownloadState = i | this.mDownloadState;
    }
}
