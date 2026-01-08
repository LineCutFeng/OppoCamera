package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker;

import android.graphics.PointF;
import com.google.gson.annotations.SerializedName;
import com.meicam.sdk.NvsTimelineAnimatedSticker;
import com.oplus.aiunit.vision.kg8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class MeicamAnimatedSticker extends BaseSticker {
    public static final float DEFAULT_SCALE = 1.0f;
    public static final String JSON_TYPE_NAME = "animated sticker";
    private static final String TAG = "MeicamAnimatedSticker";
    protected transient NvsTimelineAnimatedSticker mNvsAnimatedSticker;
    @SerializedName("trans_x")
    private float mTranslationX;
    @SerializedName("trans_y")
    private float mTranslationY;
    @SerializedName("class_type")
    private String mEffectNameForSave = JSON_TYPE_NAME;
    @SerializedName("scale")
    private float mScale = 1.0f;
    @SerializedName("rotation")
    private float mRotationAngle = 0.0f;
    @SerializedName("clip_affinity_enable")
    private boolean mClipAffinityEnabled = true;

    public MeicamAnimatedSticker(String str) {
        super(str);
    }

    private void resetPositionVariablesByNvs() {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            this.mScale = nvsTimelineAnimatedSticker.getScale();
            PointF translation = this.mNvsAnimatedSticker.getTranslation();
            if (translation != null) {
                this.mTranslationX = translation.x;
                this.mTranslationY = translation.y;
            }
            this.mRotationAngle = this.mNvsAnimatedSticker.getRotationZ();
            kg8.d(TAG, "resetPositionVariablesByNvs: scale(" + this.mScale + "),translation(" + this.mTranslationX + "," + this.mTranslationY + "),angle(" + this.mRotationAngle + ")");
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect
    public Object getAttachment(String str) {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            return nvsTimelineAnimatedSticker.getAttachment(str);
        }
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public List<PointF> getBoundingRectangleVertices() {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            return nvsTimelineAnimatedSticker.getBoundingRectangleVertices();
        }
        return new ArrayList();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public boolean getClipAffinityEnabled() {
        return this.mClipAffinityEnabled;
    }

    public String getInstalledName() {
        return this.mName;
    }

    public NvsTimelineAnimatedSticker getNvsAnimatedSticker() {
        return this.mNvsAnimatedSticker;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public float getRotation() {
        return this.mRotationAngle;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public float getScale() {
        return this.mScale;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public PointF getTranslation() {
        return new PointF(this.mTranslationX, this.mTranslationY);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public float getZValue() {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            return nvsTimelineAnimatedSticker.getZValue();
        }
        return 0.0f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public void rotateSticker(float f, PointF pointF) {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            nvsTimelineAnimatedSticker.rotateAnimatedSticker(f, pointF);
        }
        this.mRotationAngle += f;
        setAnchor(pointF);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public void scaleSticker(float f, PointF pointF) {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            nvsTimelineAnimatedSticker.scaleAnimatedSticker(f, pointF);
        }
        resetPositionVariablesByNvs();
        setAnchor(pointF);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect
    public void setAttachment(String str, Object obj) {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            nvsTimelineAnimatedSticker.setAttachment(str, obj);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public void setClipAffinityEnabled(boolean z) {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            nvsTimelineAnimatedSticker.setClipAffinityEnabled(z);
        }
        this.mClipAffinityEnabled = z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setInTime(long j) {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            nvsTimelineAnimatedSticker.changeInPoint(j);
        }
        super.setInTime(j);
    }

    public void setNvsAnimatedSticker(NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker) {
        this.mNvsAnimatedSticker = nvsTimelineAnimatedSticker;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setOutTime(long j) {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            nvsTimelineAnimatedSticker.changeOutPoint(j);
        }
        super.setOutTime(j);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public void setRotation(float f) {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            nvsTimelineAnimatedSticker.setRotationZ(f);
        }
        this.mRotationAngle = f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public void setScale(float f) {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            nvsTimelineAnimatedSticker.setScale(f);
        }
        this.mScale = f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setTrackIndex(int i) {
        super.setTrackIndex(i);
        setZValue((float) i);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public void setTranslation(PointF pointF) {
        if (pointF != null) {
            NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
            if (nvsTimelineAnimatedSticker != null) {
                nvsTimelineAnimatedSticker.setTranslation(pointF);
            }
            this.mTranslationX = pointF.x;
            this.mTranslationY = pointF.y;
            kg8.d(TAG, "setTranslation: (" + this.mTranslationX + "," + this.mTranslationY + ")");
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public void setZValue(float f) {
        NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
        if (nvsTimelineAnimatedSticker != null) {
            nvsTimelineAnimatedSticker.setZValue(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.BaseSticker
    public void translateStcker(PointF pointF) {
        if (pointF != null) {
            NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker = this.mNvsAnimatedSticker;
            if (nvsTimelineAnimatedSticker != null) {
                nvsTimelineAnimatedSticker.translateAnimatedSticker(pointF);
                PointF translation = this.mNvsAnimatedSticker.getTranslation();
                if (translation != null) {
                    this.mTranslationX = translation.x;
                    this.mTranslationY = translation.y;
                }
            }
            kg8.d(TAG, "translateCaption: (" + this.mTranslationX + "," + this.mTranslationY + ")");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003f A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamAnimatedSticker clone() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r5)     // Catch: Exception -> 0x0019
            java.lang.Class r3 = r5.getClass()     // Catch: Exception -> 0x0017
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: Exception -> 0x0017
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamAnimatedSticker r0 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamAnimatedSticker) r0     // Catch: Exception -> 0x0017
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
            java.lang.String r3 = "MeicamAnimatedSticker"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0033:
            if (r1 != 0) goto L_0x003f
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamAnimatedSticker r0 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamAnimatedSticker
            java.lang.String r5 = r5.getName()
            r0.<init>(r5)
            return r0
        L_0x003f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamAnimatedSticker.clone():com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamAnimatedSticker");
    }
}
