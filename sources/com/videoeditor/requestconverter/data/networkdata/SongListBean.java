package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.mu7;

/* loaded from: classes4.dex */
public class SongListBean extends BaseResourceBean {
    @SerializedName("audioTimeLength")
    private int mAudioTimeLength;
    @SerializedName("autoDownload")
    private boolean mAutoDownload;
    @SerializedName("chName")
    private String mChName;
    @SerializedName("cutOffPointPosition")
    private String mCutOffPointPosition;
    @SerializedName("enName")
    private String mEnName;
    @SerializedName("fileMd5")
    private String mFileMd5;
    @SerializedName("fileSize")
    private long mFileSize;
    @SerializedName("iconPath")
    private String mIconPath;
    @SerializedName("langs")
    private String mLangs;
    @SerializedName("remark")
    private String mRemark;
    @SerializedName("singer")
    private String mSinger;
    @SerializedName("songFilePath")
    private String mSongFilePath;
    @SerializedName("songId")
    private int mSongId;
    @SerializedName("songType")
    private int mSongType = 0;
    @SerializedName("tripartSongId")
    private String mTripartiteSongId;
    @SerializedName("updateTime")
    private String mUpdateTime;
    @SerializedName("version")
    private String mVersion;
    @SerializedName("zhName")
    private String mZhName;

    public int getAudioTimeLength() {
        return this.mAudioTimeLength;
    }

    public boolean getAutoDownload() {
        return this.mAutoDownload;
    }

    public String getChName() {
        return this.mChName;
    }

    public String getCutOffPointPosition() {
        return this.mCutOffPointPosition;
    }

    public String getEnName() {
        return this.mEnName;
    }

    public String getFileMd5() {
        return this.mFileMd5;
    }

    public long getFileSize() {
        return this.mFileSize;
    }

    public String getIconPath() {
        return this.mIconPath;
    }

    public String getLangs() {
        return this.mLangs;
    }

    public String getRemark() {
        return this.mRemark;
    }

    public String getSinger() {
        return this.mSinger;
    }

    public String getSongFilePath() {
        return this.mSongFilePath;
    }

    public int getSongId() {
        return this.mSongId;
    }

    public int getSongType() {
        return this.mSongType;
    }

    public String getTripartiteSongId() {
        return this.mTripartiteSongId;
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

    public void setAudioTimeLength(int i) {
        this.mAudioTimeLength = i;
    }

    public void setAutoDownload(boolean z) {
        this.mAutoDownload = z;
    }

    public void setChName(String str) {
        this.mChName = str;
    }

    public void setCutOffPointPosition(String str) {
        this.mCutOffPointPosition = str;
    }

    public void setEnName(String str) {
        this.mEnName = str;
    }

    public void setFileMd5(String str) {
        this.mFileMd5 = str;
    }

    public void setFileSize(long j) {
        this.mFileSize = j;
    }

    public void setIconPath(String str) {
        this.mIconPath = str;
    }

    public void setLangs(String str) {
        this.mLangs = str;
    }

    public void setRemark(String str) {
        this.mRemark = str;
    }

    public void setSinger(String str) {
        this.mSinger = str;
    }

    public void setSongFilePath(String str) {
        this.mSongFilePath = str;
    }

    public void setSongId(int i) {
        this.mSongId = i;
    }

    public void setSongType(int i) {
        this.mSongType = i;
    }

    public void setTripartiteSongId(String str) {
        this.mTripartiteSongId = str;
    }

    public void setUpdateTime(String str) {
        this.mUpdateTime = str;
    }

    public void setValues(SongListBean songListBean) {
        if (songListBean != null) {
            this.mZhName = songListBean.mZhName;
            this.mChName = songListBean.mChName;
            this.mEnName = songListBean.mEnName;
            this.mSinger = songListBean.mSinger;
            this.mLangs = songListBean.mLangs;
            this.mIconPath = songListBean.mIconPath;
            this.mSongFilePath = songListBean.mSongFilePath;
            this.mCutOffPointPosition = songListBean.mCutOffPointPosition;
            this.mAudioTimeLength = songListBean.mAudioTimeLength;
            this.mAutoDownload = songListBean.mAutoDownload;
            this.mRemark = songListBean.mRemark;
            this.mSongId = songListBean.mSongId;
            this.mVersion = songListBean.mVersion;
            this.mUpdateTime = songListBean.mUpdateTime;
            this.mSongType = songListBean.mSongType;
            this.mTripartiteSongId = songListBean.mTripartiteSongId;
            this.mFileMd5 = songListBean.mFileMd5;
            this.mFileSize = songListBean.mFileSize;
        }
    }

    public void setVersion(String str) {
        this.mVersion = str;
    }

    public void setZhName(String str) {
        this.mZhName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SongListBean{mZhName='");
        sb.append(this.mZhName);
        sb.append("', mChName='");
        sb.append(this.mChName);
        sb.append("', mEnName='");
        sb.append(this.mEnName);
        sb.append("', mSinger='");
        sb.append(this.mSinger);
        sb.append("', mLangs='");
        sb.append(this.mLangs);
        sb.append("', mIconPath='");
        sb.append(this.mIconPath);
        sb.append("', mSongFilePath='");
        sb.append(this.mSongFilePath);
        sb.append("', mCutOffPointPosition='");
        sb.append(this.mCutOffPointPosition);
        sb.append("', mAudioTimeLength=");
        sb.append(this.mAudioTimeLength);
        sb.append(", mAutoDownload=");
        sb.append(this.mAutoDownload);
        sb.append(", mRemark='");
        sb.append(this.mRemark);
        sb.append("', mSongId=");
        sb.append(this.mSongId);
        sb.append(", mVersion='");
        sb.append(this.mVersion);
        sb.append("', mUpdateTime='");
        sb.append(this.mUpdateTime);
        sb.append("', mSongType=");
        sb.append(this.mSongType);
        sb.append(", mTripartiteSongId='");
        sb.append(this.mTripartiteSongId);
        sb.append("', mFileMd5='");
        sb.append(this.mFileMd5);
        sb.append("', mFileSize=");
        return mu7.a(sb, this.mFileSize, '}');
    }
}
