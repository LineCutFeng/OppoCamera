package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask.MeicamMaskRegionInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class BaseVideoClipEffect extends BaseVideoEffect implements Cloneable, IBaseClip {
    public static final int DEFAULT_FX_ID = 0;
    public static final float FX_CLIP_STRENGTH = 1.0f;
    public static final int PLAY_TYPE_COMPOSE = 2;
    public static final int PLAY_TYPE_IN = 0;
    public static final int PLAY_TYPE_OUT = 1;
    private static final String TAG = "BaseVideoClipEffect";
    public static final int TYPE_BUILT_IN_FX = 1;
    public static final int TYPE_CUSTOMER_FX = 2;
    public static final int TYPE_PACKAGED_FX = 0;
    private String mChName;
    @SerializedName("class_type")
    protected String mClassType;
    private String mEnName;
    private String mZhName;
    protected List<BaseVideoClipEffect> mSubEffectList = new ArrayList();
    protected int mEffectType = -1;
    protected Map<String, String> mSatisticsMaps = new HashMap();
    private boolean mIsMainEffect = true;
    private int mSpecialEffectsPlayMode = 0;
    private boolean mFillClipEdge = false;

    /* loaded from: classes11.dex */
    public interface AttachmentKeys {
        public static final String ATTACHMENT_KEY_EFFECT_NAME = "effect_name";
        public static final String ATTACHMENT_KEY_SUB_EFFECT = "sub_effect";
        public static final String EXTENDS_DATA_KEY_BACKGROUND = "background_story";
        public static final String EXTENDS_DATA_KEY_BACKGROUND_TRANS = "background_trans";
    }

    public BaseVideoClipEffect(String str) {
        super(str);
    }

    public boolean clearEffectRendererCache() {
        return false;
    }

    @Override // java.lang.Object
    @NonNull
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            kg8.j(3, TAG, "clone, fail:" + e.getMessage());
            return null;
        }
    }

    public abstract Object getAttachment(String str);

    public abstract HashMap<String, Boolean> getBooleanParams();

    public abstract Boolean getBooleanVal(String str);

    public String getChName() {
        return this.mChName;
    }

    public String getClassType() {
        return this.mClassType;
    }

    public abstract SLRectF getCutRectF();

    public abstract int getEffectId();

    public abstract long getEffectPlayDuration();

    public abstract int getEffectPlayType();

    public int getEffectType() {
        return this.mEffectType;
    }

    public String getEnName() {
        return this.mEnName;
    }

    public abstract HashMap<String, Float> getFloatParams();

    public abstract float getFloatValAtTime(String str, long j);

    public abstract float getFloatValue(String str);

    public abstract boolean getIgnoreBackground();

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public long getInPoint() {
        return getInTime();
    }

    public abstract long getInTime();

    public abstract Map<String, Integer> getIntParams();

    public abstract int getIntVal(String str);

    public abstract float getLocalFloatValue(String str);

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public long getOutPoint() {
        return getOutTime();
    }

    public abstract long getOutTime();

    public abstract float[] getRegion();

    public abstract MeicamMaskRegionInfo getRegionInfo();

    public abstract float getRegionalFeatherWidth();

    @NonNull
    public Map<String, String> getSatisticsMaps() {
        if (this.mSatisticsMaps == null) {
            this.mSatisticsMaps = new HashMap();
        }
        return this.mSatisticsMaps;
    }

    public int getSpecialEffectsPlayMode() {
        return this.mSpecialEffectsPlayMode;
    }

    public abstract float getStrength();

    public abstract HashMap<String, String> getStringParams();

    public abstract String getStringValue(String str);

    public List<BaseVideoClipEffect> getSubEffectList() {
        return this.mSubEffectList;
    }

    public abstract HashMap<String, HashMap<Long, Float>> getTimeFloatParams();

    public abstract HashMap<Long, float[]> getTimeRegions();

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public abstract int getTrackIndex();

    public abstract int getType();

    public String getZhName() {
        return this.mZhName;
    }

    public abstract boolean hasKeyframe();

    public boolean isFillClipEdge() {
        return this.mFillClipEdge;
    }

    public abstract boolean isFilterMask();

    public abstract boolean isInverseRegion();

    public boolean isMainEffect() {
        return this.mIsMainEffect;
    }

    public abstract boolean isRawFx();

    public abstract boolean isRegional();

    public abstract void removeAllKeyframe();

    public abstract void removeKeyframeAtTime(long j);

    public abstract void setAttachment(String str, Object obj);

    public abstract void setBooleanVal(String str, boolean z);

    public void setChName(String str) {
        this.mChName = str;
    }

    public abstract void setCutRectF(SLRectF sLRectF);

    public abstract boolean setDuration(long j, long j2);

    public abstract void setEffectId(int i);

    public abstract void setEffectPlayDuration(long j);

    public abstract void setEffectPlayType(int i);

    public void setEffectType(int i) {
        this.mEffectType = i;
    }

    public void setEnName(String str) {
        this.mEnName = str;
    }

    public void setFillClipEdge(boolean z) {
        this.mFillClipEdge = z;
    }

    public abstract void setFilterMask(boolean z);

    public abstract void setFloatOffset(String str, float f);

    public abstract void setFloatValAtTime(String str, float f, long j);

    public abstract void setFloatValue(String str, float f);

    public abstract void setIgnoreBackground(boolean z);

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public abstract void setInTime(long j);

    public abstract void setIntVal(String str, int i);

    public abstract void setInverseRegion(boolean z);

    public void setIsMainEffect(boolean z) {
        this.mIsMainEffect = z;
    }

    public abstract void setIsRawFx(boolean z);

    public abstract void setLocalFloatValue(String str, float f);

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public abstract void setOutTime(long j);

    public abstract void setRegion(float[] fArr);

    public abstract void setRegionAtTime(float[] fArr, long j);

    public abstract void setRegionInfo(MeicamMaskRegionInfo meicamMaskRegionInfo);

    public abstract void setRegional(boolean z);

    public abstract void setRegionalFeatherWidth(float f);

    public void setSpecialEffectsPlayMode(int i) {
        this.mSpecialEffectsPlayMode = i;
    }

    public abstract void setStrength(float f);

    public abstract void setStringValue(String str, String str2);

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public abstract void setTrackIndex(int i);

    public void setZhName(String str) {
        this.mZhName = str;
    }
}
