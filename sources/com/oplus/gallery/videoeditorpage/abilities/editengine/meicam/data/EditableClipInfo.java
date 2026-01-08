package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.kj1;
import java.util.List;
import java.util.Objects;

/* loaded from: classes11.dex */
public class EditableClipInfo extends ClipIndexInfo {
    public static final int ALLOW_DEDUPLICATION = 1;
    public static final int NOT_DEDUPLICATION = 0;
    public static final int PHOTO = 1;
    public static final int UNKNOWN = 0;
    public static final int VIDEO = 2;
    @SerializedName("repeatpath")
    protected String mClipPath;
    @SerializedName("effectInfoList")
    protected List<EditableCloudEffectInfo> mEditableCloudEffectInfoList;
    @SerializedName("useFaceSticker")
    protected boolean mUseFaceSticker;
    @SerializedName("isrepeat")
    protected int mIsRepeat = 0;
    @SerializedName("portraitType")
    protected int mPortraitType = -1;
    @SerializedName("materialType")
    protected int mMaterialType = 0;

    public EditableClipInfo() {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.ClipIndexInfo, java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EditableClipInfo editableClipInfo = (EditableClipInfo) obj;
        if (this.mTrackIndex == editableClipInfo.mTrackIndex && this.mClipIndex == editableClipInfo.mClipIndex) {
            return true;
        }
        return false;
    }

    public int getClipIndex() {
        return this.mClipIndex;
    }

    public String getClipPath() {
        return this.mClipPath;
    }

    public List<EditableCloudEffectInfo> getEditableCloudEffectInfoList() {
        return this.mEditableCloudEffectInfoList;
    }

    public int getIsRepeat() {
        return this.mIsRepeat;
    }

    public int getMaterialType() {
        return this.mMaterialType;
    }

    public int getPortraitType() {
        return this.mPortraitType;
    }

    public int getTrackIndex() {
        return this.mTrackIndex;
    }

    public boolean getUseFaceSticker() {
        return this.mUseFaceSticker;
    }

    public boolean hasCloudEffect() {
        List<EditableCloudEffectInfo> list = this.mEditableCloudEffectInfoList;
        if (list == null || list.size() == 0) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.ClipIndexInfo, java.lang.Object
    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mTrackIndex), Integer.valueOf(this.mClipIndex));
    }

    public void setClipIndex(int i) {
        this.mClipIndex = i;
    }

    public void setClipPath(String str) {
        this.mClipPath = str;
    }

    public void setEditableCloudEffectInfoList(List<EditableCloudEffectInfo> list) {
        this.mEditableCloudEffectInfoList = list;
    }

    public void setIsRepeat(int i) {
        this.mIsRepeat = i;
    }

    public void setMaterialType(int i) {
        this.mMaterialType = i;
    }

    public void setTrackIndex(int i) {
        this.mTrackIndex = i;
    }

    public void setUseFaceSticker(boolean z) {
        this.mUseFaceSticker = z;
    }

    public void setUsePortrait(int i) {
        this.mPortraitType = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.ClipIndexInfo, java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("EditableClipInfo{mIsRepeat=");
        sb.append(this.mIsRepeat);
        sb.append(", mClipPath='");
        sb.append(this.mClipPath);
        sb.append("', mUseFaceSticker=");
        sb.append(this.mUseFaceSticker);
        sb.append(", mPortraitType=");
        sb.append(this.mPortraitType);
        sb.append(", mEditableCloudEffectInfoList=");
        sb.append(this.mEditableCloudEffectInfoList);
        sb.append(", mMaterialType=");
        return kj1.a(sb, this.mMaterialType, '}');
    }

    public EditableClipInfo(int i, int i2) {
        super(i, i2);
    }
}
