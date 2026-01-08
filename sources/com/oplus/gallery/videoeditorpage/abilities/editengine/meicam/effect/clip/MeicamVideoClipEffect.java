package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip;

import android.graphics.PointF;
import android.text.TextUtils;
import com.meicam.sdk.NvsMaskRegionInfo;
import com.meicam.sdk.NvsPosition2D;
import com.meicam.sdk.NvsVideoFx;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.q93;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask.MeicamEllipse2D;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask.MeicamMaskRegionInfo;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask.MeicamTransform2D;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.MeicamRegionInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class MeicamVideoClipEffect extends BaseVideoClipEffect {
    public static final float DEFAULT_STRENGTH = 0.8f;
    public static final String JSON_TYPE_NAME = "common";
    public static final int REGION_SIZE = 8;
    private static final String TAG = "MeicamVideoClipEffect";
    protected Map<String, Object> mAttachment;
    protected HashMap<String, Boolean> mBooleanParams;
    protected int mEffectId;
    protected long mEffectPlayDuration;
    protected int mEffectPlayType;
    protected HashMap<String, Float> mFloatParams;
    protected long mInTime;
    protected HashMap<String, Integer> mIntParams;
    protected boolean mIsFilterMask;
    protected boolean mIsIgnoreBackground;
    protected boolean mIsInverseRegion;
    protected boolean mIsRawFx;
    protected boolean mIsRegional;
    protected MeicamMaskRegionInfo mMaskRegionInfo;
    protected transient NvsVideoFx mNvsVideoFx;
    protected long mOutTime;
    protected float[] mRegion;
    protected float mRegionalFeatherWidth;
    protected float mStrength;
    protected HashMap<String, String> mStringParams;
    protected HashMap<String, HashMap<Long, Float>> mTimeFloatParams;
    protected HashMap<Long, float[]> mTimeRegions;
    protected int mTrackIndex;
    protected int mType;

    public MeicamVideoClipEffect() {
        this("", 1);
    }

    private void convert2NvsMaskRegionInfo(MeicamMaskRegionInfo meicamMaskRegionInfo) {
        List<MeicamRegionInfo> list;
        NvsMaskRegionInfo.RegionInfo regionInfo;
        if (this.mNvsVideoFx != null) {
            if (meicamMaskRegionInfo == null) {
                list = null;
            } else {
                list = meicamMaskRegionInfo.getRegionInfoArray();
            }
            if (list == null || list.size() == 0) {
                this.mNvsVideoFx.setRegionInfo(null);
                return;
            }
            NvsMaskRegionInfo nvsMaskRegionInfo = null;
            for (MeicamRegionInfo meicamRegionInfo : list) {
                if (meicamRegionInfo != null) {
                    int type = meicamRegionInfo.getType();
                    if (type == 1) {
                        regionInfo = new NvsMaskRegionInfo.RegionInfo(0);
                        List<NvsPosition2D> positions = toPositions(meicamRegionInfo.getCubicBezierPoints());
                        if (positions != null) {
                            regionInfo.getPoints().addAll(positions);
                        }
                    } else if (type == 2) {
                        regionInfo = new NvsMaskRegionInfo.RegionInfo(1);
                        List<NvsPosition2D> positions2 = toPositions(meicamRegionInfo.getCubicBezierPoints());
                        if (positions2 != null) {
                            regionInfo.getPoints().addAll(positions2);
                        }
                    } else if (type != 3) {
                        regionInfo = null;
                    } else {
                        regionInfo = new NvsMaskRegionInfo.RegionInfo(2);
                        MeicamEllipse2D meicamEllipse2D = meicamRegionInfo.getMeicamEllipse2D();
                        if (meicamEllipse2D != null) {
                            regionInfo.setEllipse2D(new NvsMaskRegionInfo.Ellipse2D(new NvsPosition2D(meicamEllipse2D.getCenter().x, meicamEllipse2D.getCenter().y), meicamEllipse2D.getWidthPercent(), meicamEllipse2D.getHeightPercent(), meicamEllipse2D.getTheta()));
                        }
                        MeicamTransform2D meicamTransform2D = meicamRegionInfo.getMeicamTransform2D();
                        if (meicamTransform2D != null) {
                            NvsMaskRegionInfo.Transform2D transform2D = new NvsMaskRegionInfo.Transform2D();
                            transform2D.setRotation(meicamTransform2D.getRotation());
                            transform2D.setAnchor(new NvsPosition2D(meicamTransform2D.getAnchor().x, meicamTransform2D.getAnchor().y));
                            regionInfo.setTransform2D(transform2D);
                        }
                    }
                    if (regionInfo != null) {
                        if (nvsMaskRegionInfo == null) {
                            nvsMaskRegionInfo = new NvsMaskRegionInfo();
                        }
                        nvsMaskRegionInfo.addRegionInfo(regionInfo);
                    }
                }
            }
            this.mNvsVideoFx.setRegionInfo(nvsMaskRegionInfo);
        }
    }

    private List<NvsPosition2D> toPositions(List<PointF> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (PointF pointF : list) {
            arrayList.add(new NvsPosition2D(pointF.x, pointF.y));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public Object getAttachment(String str) {
        return this.mAttachment.get(str);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public HashMap<String, Boolean> getBooleanParams() {
        return (HashMap) this.mBooleanParams.clone();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public Boolean getBooleanVal(String str) {
        if (this.mBooleanParams.containsKey(str)) {
            return this.mBooleanParams.get(str);
        }
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public SLRectF getCutRectF() {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public int getEffectId() {
        return this.mEffectId;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public long getEffectPlayDuration() {
        return this.mEffectPlayDuration;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public int getEffectPlayType() {
        return this.mEffectPlayType;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public HashMap<String, Float> getFloatParams() {
        return (HashMap) this.mFloatParams.clone();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getFloatValAtTime(String str, long j) {
        HashMap<Long, Float> hashMap;
        Float f;
        if (this.mTimeFloatParams.containsKey(str) && (hashMap = this.mTimeFloatParams.get(str)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Long, Float> entry : hashMap.entrySet()) {
                arrayList.add(entry.getKey());
            }
            Collections.sort(arrayList, new Comparator<Long>() { // from class: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect.1
                public int compare(Long l, Long l2) {
                    return (int) (l.longValue() - l2.longValue());
                }
            });
            if (arrayList.isEmpty()) {
                return 0.0f;
            }
            if (arrayList.size() == 1 || j <= ((Long) arrayList.get(0)).longValue()) {
                Float f2 = hashMap.get(arrayList.get(0));
                if (f2 != null) {
                    return f2.floatValue();
                }
            } else if (j >= ((Long) q93.a(arrayList, 1)).longValue() && (f = hashMap.get(arrayList.get(arrayList.size() - 1))) != null) {
                return f.floatValue();
            }
            for (int i = 0; i < arrayList.size(); i++) {
                if (j == ((Long) arrayList.get(i)).longValue()) {
                    Float f3 = hashMap.get(arrayList.get(i));
                    if (f3 != null) {
                        return f3.floatValue();
                    }
                } else {
                    int i2 = i + 1;
                    if (i2 < arrayList.size() && j > ((Long) arrayList.get(i)).longValue() && j < ((Long) arrayList.get(i2)).longValue()) {
                        float longValue = (float) (((double) (j - ((Long) arrayList.get(i)).longValue())) / ((double) (((Long) arrayList.get(i2)).longValue() - ((Long) arrayList.get(i)).longValue())));
                        Float f4 = hashMap.get(arrayList.get(i));
                        Float f5 = hashMap.get(arrayList.get(i2));
                        if (!(f4 == null || f5 == null)) {
                            return f4.floatValue() + ((f5.floatValue() - f4.floatValue()) * longValue);
                        }
                    }
                }
            }
        }
        return 0.0f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getFloatValue(String str) {
        if (this.mFloatParams.containsKey(str)) {
            return this.mFloatParams.get(str).floatValue();
        }
        return 0.0f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean getIgnoreBackground() {
        return this.mIsIgnoreBackground;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public long getInTime() {
        return this.mInTime;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public Map<String, Integer> getIntParams() {
        if (this.mIntParams == null) {
            this.mIntParams = new HashMap<>();
        }
        return (Map) this.mIntParams.clone();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public int getIntVal(String str) {
        Integer num;
        if (str == null || (num = this.mIntParams.get(str)) == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getLocalFloatValue(String str) {
        return 0.0f;
    }

    public MeicamMaskRegionInfo getMaskRegionInfo() {
        return this.mMaskRegionInfo;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public long getOutTime() {
        return this.mOutTime;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float[] getRegion() {
        return this.mRegion;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public MeicamMaskRegionInfo getRegionInfo() {
        return this.mMaskRegionInfo;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getRegionalFeatherWidth() {
        return this.mRegionalFeatherWidth;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getStrength() {
        return this.mStrength;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public HashMap<String, String> getStringParams() {
        return (HashMap) this.mStringParams.clone();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public String getStringValue(String str) {
        if (this.mStringParams.containsKey(str)) {
            return this.mStringParams.get(str);
        }
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public HashMap<String, HashMap<Long, Float>> getTimeFloatParams() {
        return (HashMap) this.mTimeFloatParams.clone();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public HashMap<Long, float[]> getTimeRegions() {
        return this.mTimeRegions;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public int getTrackIndex() {
        return this.mTrackIndex;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public int getType() {
        return this.mType;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean hasKeyframe() {
        HashMap<String, HashMap<Long, Float>> hashMap = this.mTimeFloatParams;
        if (hashMap != null) {
            return !hashMap.isEmpty();
        }
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean isFilterMask() {
        return this.mIsFilterMask;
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
        return this.mIsRegional;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void removeAllKeyframe() {
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.removeAllKeyframe("Trans X");
            this.mNvsVideoFx.removeAllKeyframe("Trans Y");
            this.mNvsVideoFx.removeAllKeyframe("Scale X");
            this.mNvsVideoFx.removeAllKeyframe("Scale Y");
            this.mNvsVideoFx.removeAllKeyframe("Rotation");
        }
        this.mTimeFloatParams.clear();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void removeKeyframeAtTime(long j) {
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.removeKeyframeAtTime("Trans X", j);
            this.mNvsVideoFx.removeKeyframeAtTime("Trans Y", j);
            this.mNvsVideoFx.removeKeyframeAtTime("Scale X", j);
            this.mNvsVideoFx.removeKeyframeAtTime("Scale Y", j);
            this.mNvsVideoFx.removeKeyframeAtTime("Rotation", j);
        }
        HashMap<Long, Float> hashMap = this.mTimeFloatParams.get("Trans X");
        if (hashMap != null) {
            hashMap.remove(Long.valueOf(j));
        }
        HashMap<Long, Float> hashMap2 = this.mTimeFloatParams.get("Trans Y");
        if (hashMap2 != null) {
            hashMap2.remove(Long.valueOf(j));
        }
        HashMap<Long, Float> hashMap3 = this.mTimeFloatParams.get("Scale X");
        if (hashMap3 != null) {
            hashMap3.remove(Long.valueOf(j));
        }
        HashMap<Long, Float> hashMap4 = this.mTimeFloatParams.get("Scale Y");
        if (hashMap4 != null) {
            hashMap4.remove(Long.valueOf(j));
        }
        HashMap<Long, Float> hashMap5 = this.mTimeFloatParams.get("Rotation");
        if (hashMap5 != null) {
            hashMap5.remove(Long.valueOf(j));
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setAttachment(String str, Object obj) {
        this.mAttachment.put(str, obj);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setBooleanVal(String str, boolean z) {
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.setBooleanVal(str, z);
        }
        if (this.mBooleanParams.containsKey(str)) {
            this.mBooleanParams.remove(str);
        }
        this.mBooleanParams.put(str, Boolean.valueOf(z));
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
    public void setEffectPlayDuration(long j) {
        this.mEffectPlayDuration = j;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setEffectPlayType(int i) {
        this.mEffectPlayType = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setFilterMask(boolean z) {
        this.mIsFilterMask = z;
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.setFilterMask(z);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setFloatOffset(String str, float f) {
        HashMap<Long, Float> hashMap;
        if (this.mTimeFloatParams.containsKey(str) && (hashMap = this.mTimeFloatParams.get(str)) != null) {
            for (Map.Entry<Long, Float> entry : hashMap.entrySet()) {
                if (TextUtils.equals("Scale X", str) || TextUtils.equals("Scale Y", str)) {
                    hashMap.put(entry.getKey(), Float.valueOf(entry.getValue().floatValue() * f));
                } else {
                    hashMap.put(entry.getKey(), Float.valueOf(entry.getValue().floatValue() + f));
                }
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setFloatValAtTime(String str, float f, long j) {
        HashMap<Long, Float> hashMap;
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.setFloatValAtTime(str, (double) f, j);
        }
        if (this.mTimeFloatParams.containsKey(str)) {
            hashMap = this.mTimeFloatParams.get(str);
            if (hashMap != null) {
                hashMap.remove(Long.valueOf(j));
            }
        } else {
            hashMap = null;
        }
        if (hashMap == null) {
            hashMap = new HashMap<>();
        }
        hashMap.put(Long.valueOf(j), Float.valueOf(f));
        this.mTimeFloatParams.put(str, hashMap);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setFloatValue(String str, float f) {
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.setFloatVal(str, (double) f);
        }
        if (this.mFloatParams.containsKey(str)) {
            this.mFloatParams.remove(str);
        }
        this.mFloatParams.put(str, Float.valueOf(f));
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setIgnoreBackground(boolean z) {
        this.mIsIgnoreBackground = z;
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.setIgnoreBackground(z);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setInTime(long j) {
        this.mInTime = j;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setIntVal(String str, int i) {
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.setIntVal(str, i);
        }
        this.mIntParams.put(str, Integer.valueOf(i));
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setInverseRegion(boolean z) {
        this.mIsInverseRegion = z;
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.setInverseRegion(z);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setIsRawFx(boolean z) {
        this.mIsRawFx = z;
    }

    public void setNvsVideoFx(NvsVideoFx nvsVideoFx) {
        this.mNvsVideoFx = nvsVideoFx;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setOutTime(long j) {
        this.mOutTime = j;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setRegion(float[] fArr) {
        if (fArr == null) {
            kg8.n(TAG, "setRegion region empty");
        }
        this.mRegion = fArr;
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null && fArr != null) {
            nvsVideoFx.setRegion(fArr);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setRegionAtTime(float[] fArr, long j) {
        if (fArr == null || fArr.length != 8) {
            kg8.n(TAG, "setRegionAtTime region error");
            return;
        }
        NvsMaskRegionInfo nvsMaskRegionInfo = new NvsMaskRegionInfo();
        NvsMaskRegionInfo.RegionInfo regionInfo = new NvsMaskRegionInfo.RegionInfo(0);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fArr.length; i += 2) {
            arrayList.add(new NvsPosition2D(fArr[i], fArr[i + 1]));
        }
        regionInfo.setPoints(arrayList);
        nvsMaskRegionInfo.addRegionInfo(regionInfo);
        this.mTimeRegions.put(Long.valueOf(j), fArr);
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.setRegionInfoAtTime(nvsMaskRegionInfo, j);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setRegionInfo(MeicamMaskRegionInfo meicamMaskRegionInfo) {
        this.mMaskRegionInfo = meicamMaskRegionInfo;
        convert2NvsMaskRegionInfo(meicamMaskRegionInfo);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setRegional(boolean z) {
        this.mIsRegional = z;
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.setRegional(z);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setRegionalFeatherWidth(float f) {
        this.mRegionalFeatherWidth = f;
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.setRegionalFeatherWidth(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setStrength(float f) {
        this.mStrength = f;
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx == null) {
            kg8.d(TAG, "mNvsVideoFx is null");
        } else {
            nvsVideoFx.setFilterIntensity(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setStringValue(String str, String str2) {
        NvsVideoFx nvsVideoFx = this.mNvsVideoFx;
        if (nvsVideoFx != null) {
            nvsVideoFx.setStringVal(str, str2);
        }
        if (this.mStringParams.containsKey(str)) {
            this.mStringParams.remove(str);
        }
        this.mStringParams.put(str, str2);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setTrackIndex(int i) {
        this.mTrackIndex = i;
    }

    public MeicamVideoClipEffect(String str, int i) {
        super(str);
        this.mEffectId = 0;
        this.mEffectPlayType = -1;
        this.mIsFilterMask = false;
        this.mIsIgnoreBackground = false;
        this.mIsRegional = false;
        this.mRegion = null;
        this.mType = i;
        this.mStrength = 0.8f;
        this.mFloatParams = new HashMap<>();
        this.mTimeFloatParams = new HashMap<>();
        this.mStringParams = new HashMap<>();
        this.mBooleanParams = new HashMap<>();
        this.mAttachment = new HashMap();
        this.mIntParams = new HashMap<>();
        this.mTimeRegions = new HashMap<>();
        this.mClassType = JSON_TYPE_NAME;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0043 A[RETURN] */
    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect, java.lang.Object
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect clone() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r5)     // Catch: Exception -> 0x0019
            java.lang.Class r3 = r5.getClass()     // Catch: Exception -> 0x0017
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: Exception -> 0x0017
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect r0 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect) r0     // Catch: Exception -> 0x0017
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
            java.lang.String r3 = "MeicamVideoClipEffect"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0033:
            if (r1 != 0) goto L_0x0043
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect r0 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect
            java.lang.String r1 = r5.getName()
            int r5 = r5.getType()
            r0.<init>(r1, r5)
            return r0
        L_0x0043:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect.clone():com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect");
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setCutRectF(SLRectF sLRectF) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setLocalFloatValue(String str, float f) {
    }
}
