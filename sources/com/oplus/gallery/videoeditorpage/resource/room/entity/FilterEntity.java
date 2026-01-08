package com.oplus.gallery.videoeditorpage.resource.room.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.oplus.aiunit.vision.que;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;

@Entity(indices = {@Index(unique = true, value = {"filter_id"})}, tableName = "filterEntity")
/* loaded from: classes11.dex */
public class FilterEntity {
    @ColumnInfo(name = "category_id")
    private int mCategoryId;
    @ColumnInfo(name = "ch_name")
    private String mChName;
    @ColumnInfo(name = "en_name")
    private String mEnName;
    @ColumnInfo(name = Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH)
    private String mFilePath;
    @ColumnInfo(name = "file_url")
    private String mFileUrl;
    @ColumnInfo(name = "filter_id")
    private int mFilterId;
    @Ignore
    private String mFilterName;
    @Ignore
    private int mIcon;
    @Ignore
    private String mIconName;
    @ColumnInfo(name = "icon_path")
    private String mIconPath;
    @ColumnInfo(name = "icon_url")
    private String mIconUrl;
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private int mId;
    @ColumnInfo(name = "is_builtin")
    private int mIsBuiltin;
    @ColumnInfo(name = "package_id")
    private String mPackageId;
    @ColumnInfo(name = "remark")
    private String mRemark;
    @ColumnInfo(name = "type")
    private int mType;
    @ColumnInfo(name = AppIds.UPDATE_TIME)
    private String mUpdateTime;
    @ColumnInfo(name = "version")
    private String mVersion;
    @ColumnInfo(name = "zh_name")
    private String mZhName;
    @ColumnInfo(name = "download_state")
    private int mDownloadState = 0;
    @Ignore
    private int mProgress = -1;

    public int getCategoryId() {
        return this.mCategoryId;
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

    public String getFilePath() {
        return this.mFilePath;
    }

    public String getFileUrl() {
        return this.mFileUrl;
    }

    public int getFilterId() {
        return this.mFilterId;
    }

    public String getFilterName() {
        return this.mFilterName;
    }

    @Ignore
    public int getIcon() {
        return this.mIcon;
    }

    @Ignore
    public String getIconName() {
        return this.mIconName;
    }

    public String getIconPath() {
        return this.mIconPath;
    }

    public String getIconUrl() {
        return this.mIconUrl;
    }

    public int getId() {
        return this.mId;
    }

    public int getIsBuiltin() {
        return this.mIsBuiltin;
    }

    public String getPackageId() {
        return this.mPackageId;
    }

    @Ignore
    public int getProgress() {
        return this.mProgress;
    }

    public String getRemark() {
        return this.mRemark;
    }

    public int getType() {
        return this.mType;
    }

    public String getUpdateTime() {
        return this.mUpdateTime;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public String getZhName() {
        return this.mZhName;
    }

    @Ignore
    public boolean isDownloaded() {
        if ((this.mDownloadState & 2) == 2) {
            return true;
        }
        return false;
    }

    public void setCategoryId(int i) {
        this.mCategoryId = i;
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

    public void setFilePath(String str) {
        this.mFilePath = str;
    }

    public void setFileUrl(String str) {
        this.mFileUrl = str;
    }

    public void setFilterId(int i) {
        this.mFilterId = i;
    }

    public void setFilterName(String str) {
        this.mFilterName = str;
    }

    @Ignore
    public void setIcon(int i) {
        this.mIcon = i;
    }

    @Ignore
    public void setIconName(String str) {
        this.mIconName = str;
    }

    public void setIconPath(String str) {
        this.mIconPath = str;
    }

    public void setIconUrl(String str) {
        this.mIconUrl = str;
    }

    public void setId(int i) {
        this.mId = i;
    }

    public void setIsBuiltin(int i) {
        this.mIsBuiltin = i;
    }

    public void setPackageId(String str) {
        this.mPackageId = str;
    }

    @Ignore
    public void setProgress(int i) {
        this.mProgress = i;
    }

    public void setRemark(String str) {
        this.mRemark = str;
    }

    public void setType(int i) {
        this.mType = i;
    }

    public void setUpdateTime(String str) {
        this.mUpdateTime = str;
    }

    public void setVersion(String str) {
        this.mVersion = str;
    }

    public void setZhName(String str) {
        this.mZhName = str;
    }

    public String toString() {
        return "FilterEntity{mId=" + this.mId + ", mFilterId=" + this.mFilterId + ", mZhName='" + this.mZhName + "', mChName='" + this.mChName + "', mEnName='" + this.mEnName + "', mPackageId='" + this.mPackageId + "', mIconUrl='" + this.mIconUrl + "', mIconPath='" + this.mIconPath + "', mFileUrl='" + this.mFileUrl + "', mDownloadState=" + this.mDownloadState + ", mType=" + this.mType + ", mIsBuiltin=" + this.mIsBuiltin + ", mRemark='" + this.mRemark + "', mVersion='" + this.mVersion + "', mUpdateTime='" + this.mUpdateTime + "', mCategoryId=" + this.mCategoryId + "', mFilterName=" + this.mFilterName + "', mFilePath=" + que.b.a(this.mFilePath) + '}';
    }
}
