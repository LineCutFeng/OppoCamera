package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom;

import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.meicam.sdk.NvsCustomVideoFx;
import com.meicam.sdk.NvsVideoFx;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.zdb;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.SLRectF;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask.MeicamMaskRegionInfo;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.FxConfigInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class CustomClipEffect extends BaseVideoClipEffect implements IMeicamCustomerEffect {
    public static final String JSON_TYPE_NAME = "CustomClipEffect";
    private static final String TAG = "CustomClipEffect";
    @SerializedName("mClipOffset")
    protected double mClipOffset;
    private FxConfigInfo mConfigInfo;
    private SLRectF mCutRectF;
    @SerializedName("mInTime")
    protected long mInTime;
    @SerializedName("mIsRawFx")
    protected boolean mIsRawFx;
    protected transient List<NvsVideoFx> mNvsVideoFxList;
    @SerializedName("mOutTime")
    protected long mOutTime;
    @SerializedName("mPreviewUrl")
    protected String mPreviewUrl;
    private transient List<NvsCustomVideoFx.Renderer> mRendererList;
    @SerializedName("mStickerPath")
    protected String mStickerPath;
    protected transient ipa mTargetClip;
    @SerializedName("mTrackIndex")
    protected int mTrackIndex;
    @SerializedName("mDurationPercentage")
    protected double mDurationPercentage = 1.0d;
    @SerializedName("mEffectId")
    protected int mEffectId = 0;
    @SerializedName("mVideoClipType")
    private int mVideoClipType = -1;
    @SerializedName("mEffectPlayType")
    private int mEffectPlayType = -1;
    @SerializedName("mIsInverseRegion")
    private boolean mIsInverseRegion = false;
    @SerializedName("mFloatParams")
    private HashMap<String, Float> mFloatParams = new HashMap<>();

    public CustomClipEffect(String str) {
        super(str);
        this.mClassType = "CustomClipEffect";
    }

    public void addNvsVideoFx(NvsVideoFx nvsVideoFx) {
        if (this.mNvsVideoFxList == null) {
            this.mNvsVideoFxList = new ArrayList();
        }
        this.mNvsVideoFxList.add(nvsVideoFx);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean clearEffectRendererCache() {
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003f A[RETURN] */
    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, java.lang.Object
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object clone() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r5)     // Catch: Exception -> 0x0019
            java.lang.Class r3 = r5.getClass()     // Catch: Exception -> 0x0017
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: Exception -> 0x0017
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect r0 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect) r0     // Catch: Exception -> 0x0017
            r1 = r0
            goto L_0x0033
        L_0x0017:
            r0 = move-exception
            goto L_0x001b
        L_0x0019:
            r0 = move-exception
            r2 = r1
        L_0x001b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "clone, json = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ", failed:"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "CustomClipEffect"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0033:
            if (r1 != 0) goto L_0x003f
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect r0 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect
            java.lang.String r5 = r5.getName()
            r0.<init>(r5)
            return r0
        L_0x003f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect.clone():java.lang.Object");
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public Object getAttachment(String str) {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public HashMap<String, Boolean> getBooleanParams() {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public Boolean getBooleanVal(String str) {
        return null;
    }

    public double getClipOffset() {
        return this.mClipOffset;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public SLRectF getCutRectF() {
        return this.mCutRectF;
    }

    public double getDurationPercentage() {
        return this.mDurationPercentage;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public int getEffectId() {
        return this.mEffectId;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public long getEffectPlayDuration() {
        return 0;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public int getEffectPlayType() {
        return this.mEffectPlayType;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public HashMap<String, Float> getFloatParams() {
        HashMap<String, Float> hashMap = this.mFloatParams;
        if (hashMap != null) {
            return (HashMap) hashMap.clone();
        }
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getFloatValAtTime(String str, long j) {
        return 0.0f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getFloatValue(String str) {
        HashMap<String, Float> hashMap = this.mFloatParams;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return 0.0f;
        }
        return this.mFloatParams.get(str).floatValue();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean getIgnoreBackground() {
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public long getInTime() {
        return this.mInTime;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public Map<String, Integer> getIntParams() {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public int getIntVal(String str) {
        return 0;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getLocalFloatValue(String str) {
        return 0.0f;
    }

    public List<NvsVideoFx> getNvsVideoFxList() {
        return this.mNvsVideoFxList;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public long getOutTime() {
        return this.mOutTime;
    }

    public String getPreviewUrl() {
        return this.mPreviewUrl;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float[] getRegion() {
        return new float[0];
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public MeicamMaskRegionInfo getRegionInfo() {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getRegionalFeatherWidth() {
        return 0.0f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.IMeicamCustomerEffect
    public List<NvsCustomVideoFx.Renderer> getRendererList() {
        kg8.n("CustomClipEffect", "getRendererList mRendererList = " + this.mRendererList);
        List<NvsCustomVideoFx.Renderer> list = this.mRendererList;
        if (list == null) {
            this.mRendererList = new ArrayList();
            int effectType = getEffectType();
            if (effectType == 8 || effectType == 9) {
                CustomRenderer customRenderer = new CustomRenderer(this.mName);
                customRenderer.setTargetClip(this.mTargetClip, getEffectType());
                customRenderer.setCutRectF(this.mCutRectF, isFillClipEdge());
                customRenderer.setFloatParams(getFloatParams(), isInverseRegion());
                this.mRendererList.add(customRenderer);
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(this.mName);
                FxConfigInfo fxConfigInfo = (FxConfigInfo) zdb.a(s6o.k(new File(vdo.a(sb, File.separator, "config"))), new TypeToken<FxConfigInfo>() { // from class: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect.1
                });
                this.mConfigInfo = fxConfigInfo;
                if (fxConfigInfo != null) {
                    ipa ipa = this.mTargetClip;
                    if (ipa != null) {
                        ipa = ipa.clone();
                    }
                    for (int i = 0; i < this.mConfigInfo.getPassCount(); i++) {
                        Renderer renderer = new Renderer(this.mName + File.separator + BaseVideoFx.SHADER_PASS_DIR + i);
                        renderer.setConfigInfo(this.mConfigInfo);
                        renderer.setTargetClip(ipa);
                        this.mRendererList.add(renderer);
                    }
                }
            }
        } else {
            for (NvsCustomVideoFx.Renderer renderer2 : list) {
                if (renderer2 instanceof CustomRenderer) {
                    CustomRenderer customRenderer2 = (CustomRenderer) renderer2;
                    customRenderer2.setTargetClip(this.mTargetClip, getEffectType());
                    customRenderer2.setCutRectF(this.mCutRectF, isFillClipEdge());
                    customRenderer2.setFloatParams(getFloatParams(), isInverseRegion());
                }
            }
        }
        return this.mRendererList;
    }

    public String getStickerPath() {
        return this.mStickerPath;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getStrength() {
        return 0.0f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public HashMap<String, String> getStringParams() {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public String getStringValue(String str) {
        return null;
    }

    public ipa getTargetClip() {
        return this.mTargetClip;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public HashMap<String, HashMap<Long, Float>> getTimeFloatParams() {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public HashMap<Long, float[]> getTimeRegions() {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public int getTrackIndex() {
        return this.mTrackIndex;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public int getType() {
        return 2;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean hasKeyframe() {
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean isFilterMask() {
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean isInverseRegion() {
        return this.mIsInverseRegion;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean isRawFx() {
        return this.mIsRawFx;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean isRegional() {
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setCutRectF(SLRectF sLRectF) {
        this.mCutRectF = sLRectF;
        List<NvsCustomVideoFx.Renderer> list = this.mRendererList;
        if (list != null) {
            for (NvsCustomVideoFx.Renderer renderer : list) {
                if (renderer instanceof CustomRenderer) {
                    CustomRenderer customRenderer = (CustomRenderer) renderer;
                    customRenderer.setTargetClip(this.mTargetClip, getEffectType());
                    customRenderer.setCutRectF(this.mCutRectF, isFillClipEdge());
                    customRenderer.setFloatParams(getFloatParams(), isInverseRegion());
                }
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean setDuration(long j, long j2) {
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setEffectId(int i) {
        this.mEffectId = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setEffectPlayType(int i) {
        this.mEffectPlayType = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setFloatValue(String str, float f) {
        HashMap<String, Float> hashMap = this.mFloatParams;
        if (hashMap != null && hashMap.containsKey(str)) {
            this.mFloatParams.remove(str);
        }
        HashMap<String, Float> hashMap2 = this.mFloatParams;
        if (hashMap2 != null) {
            hashMap2.put(str, Float.valueOf(f));
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setInTime(long j) {
        this.mInTime = j;
        ipa ipa = this.mTargetClip;
        if (ipa != null) {
            double outPoint = (double) (ipa.getOutPoint() - this.mTargetClip.getInPoint());
            this.mClipOffset = ((double) (this.mInTime - this.mTargetClip.getInPoint())) / outPoint;
            double d = ((double) (this.mOutTime - this.mInTime)) / outPoint;
            if (d > 0.0d) {
                this.mDurationPercentage = d;
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setInverseRegion(boolean z) {
        this.mIsInverseRegion = z;
        List<NvsCustomVideoFx.Renderer> list = this.mRendererList;
        if (list != null) {
            for (NvsCustomVideoFx.Renderer renderer : list) {
                if (renderer instanceof CustomRenderer) {
                    ((CustomRenderer) renderer).setFloatParams(getFloatParams(), isInverseRegion());
                }
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setIsRawFx(boolean z) {
        this.mIsRawFx = z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setOutTime(long j) {
        this.mOutTime = j;
        ipa ipa = this.mTargetClip;
        if (ipa != null) {
            double outPoint = ((double) (this.mOutTime - this.mInTime)) / ((double) (ipa.getOutPoint() - this.mTargetClip.getInPoint()));
            if (outPoint > 0.0d) {
                this.mDurationPercentage = outPoint;
            }
        }
    }

    public void setPreviewUrl(String str) {
        this.mPreviewUrl = str;
    }

    public void setStickerPath(String str) {
        this.mStickerPath = str;
    }

    public void setTargetVideoTrack(ipa ipa) {
        this.mTargetClip = ipa;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setTrackIndex(int i) {
        this.mTrackIndex = i;
    }

    public void setVideoClipType(int i) {
        this.mVideoClipType = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void removeAllKeyframe() {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void removeKeyframeAtTime(long j) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setEffectPlayDuration(long j) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setFilterMask(boolean z) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setIgnoreBackground(boolean z) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setRegion(float[] fArr) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setRegionInfo(MeicamMaskRegionInfo meicamMaskRegionInfo) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setRegional(boolean z) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setRegionalFeatherWidth(float f) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setStrength(float f) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setAttachment(String str, Object obj) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setBooleanVal(String str, boolean z) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setFloatOffset(String str, float f) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setIntVal(String str, int i) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setLocalFloatValue(String str, float f) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setRegionAtTime(float[] fArr, long j) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setStringValue(String str, String str2) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setFloatValAtTime(String str, float f, long j) {
    }
}
