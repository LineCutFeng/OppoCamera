package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.irl;
import java.util.List;

/* loaded from: classes4.dex */
public class TemplateResponseBean {
    @SerializedName("musicTemplateList")
    private List<TemplateListBean> mTemplateList;

    /* loaded from: classes4.dex */
    public static class TemplateListBean extends BaseResourceBean {
        @SerializedName("category")
        private String mCategory;
        @SerializedName("chName")
        private String mChName;
        @SerializedName("enName")
        private String mEnName;
        @SerializedName("iconPath")
        private String mIconPath;
        @SerializedName("isMovie")
        private int mIsMovie = 0;
        @SerializedName("langs")
        private String mLangs;
        @SerializedName("songId")
        private int mSongId;
        @SerializedName("templateId")
        private int mTemplateId;
        @SerializedName("templateName")
        private String mTemplateName;
        @SerializedName("updateTime")
        private String mUpdateTime;
        @SerializedName("version")
        private String mVersion;
        @SerializedName("zipPath")
        private String mZipPath;

        public String getCategory() {
            return this.mCategory;
        }

        public String getChName() {
            return this.mChName;
        }

        public String getEnName() {
            return this.mEnName;
        }

        public String getIconPath() {
            return this.mIconPath;
        }

        public int getIsMovie() {
            return this.mIsMovie;
        }

        public String getLangs() {
            return this.mLangs;
        }

        public int getSongId() {
            return this.mSongId;
        }

        public int getTemplateId() {
            return this.mTemplateId;
        }

        public String getTemplateName() {
            return this.mTemplateName;
        }

        public String getUpdateTime() {
            return this.mUpdateTime;
        }

        public String getVersion() {
            return this.mVersion;
        }

        public String getZipPath() {
            return this.mZipPath;
        }

        public void setCategory(String str) {
            this.mCategory = str;
        }

        public void setChName(String str) {
            this.mChName = str;
        }

        public void setEnName(String str) {
            this.mEnName = str;
        }

        public void setIconPath(String str) {
            this.mIconPath = str;
        }

        public void setIsMovie(int i) {
            this.mIsMovie = i;
        }

        public void setLangs(String str) {
            this.mLangs = str;
        }

        public void setSongId(int i) {
            this.mSongId = i;
        }

        public void setTemplateId(int i) {
            this.mTemplateId = i;
        }

        public void setTemplateName(String str) {
            this.mTemplateName = str;
        }

        public void setUpdateTime(String str) {
            this.mUpdateTime = str;
        }

        public void setVersion(String str) {
            this.mVersion = str;
        }

        public void setZipPath(String str) {
            this.mZipPath = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("TemplateListBean{mChName='");
            sb.append(this.mChName);
            sb.append("', mEnName='");
            sb.append(this.mEnName);
            sb.append("', mTemplateName='");
            sb.append(this.mTemplateName);
            sb.append("', mCategory='");
            sb.append(this.mCategory);
            sb.append("', mSongId=");
            sb.append(this.mSongId);
            sb.append(", mLangs='");
            sb.append(this.mLangs);
            sb.append("', mIconPath='");
            sb.append(this.mIconPath);
            sb.append("', mZipPath='");
            sb.append(this.mZipPath);
            sb.append("', mTemplateId=");
            sb.append(this.mTemplateId);
            sb.append(", mVersion='");
            sb.append(this.mVersion);
            sb.append("', mUpdateTime='");
            sb.append(this.mUpdateTime);
            sb.append("', mIsMovie='");
            return cic.a(sb, this.mIsMovie, "'}");
        }
    }

    public List<TemplateListBean> getMusicTemplateList() {
        return this.mTemplateList;
    }

    public void setTemplateList(List<TemplateListBean> list) {
        this.mTemplateList = list;
    }

    public String toString() {
        return irl.a(new StringBuilder("TemplateResponseData{mTemplateList="), this.mTemplateList, '}');
    }
}
