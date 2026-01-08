package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker;

import com.google.gson.annotations.SerializedName;
import com.meicam.sdk.NvsCaptionSpan;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mu4;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect;
import com.oplus.gallery.videoeditorpage.resource.data.File;

/* loaded from: classes11.dex */
public class MeicamStickerEffect extends MeicamTimelineEffect {
    public static final float DEFAULT_OPACITY = 1.0f;
    private static final String EFFECT_NAME = "Storyboard";
    public static final String JSON_TYPE_NAME = "sticker";
    private static final String REPEAT_STRING_LAST_FRAME = "\" cafLoopMode=\"repeatLastFrame\"";
    private static final String REPEAT_STRING_NONE = "\"";
    private static final String REPEAT_STRING_REPEAT = "\" cafLoopMode=\"repeat\"";
    private static final String TAG = "MeicamStickerEffect";
    @SerializedName(BusinessConstants.AI_RECALL_RESOURCE_FILE)
    private String mFilePath;
    @SerializedName("height")
    private int mHeight;
    @SerializedName("trans_x")
    private float mTransX;
    @SerializedName("trans_y")
    private float mTransY;
    @SerializedName("width")
    private int mWidth;
    @SerializedName("class_type")
    private String mEffectNameForSave = JSON_TYPE_NAME;
    @SerializedName(NvsCaptionSpan.SPAN_TYPE_OPACITY)
    private Float mOpacity = Float.valueOf(1.0f);
    @SerializedName("repeat")
    private int mRepeatType = 0;

    public MeicamStickerEffect(String str) {
        super(EFFECT_NAME, 1);
        this.mFilePath = str;
    }

    private String getRepeatString() {
        int i = this.mRepeatType;
        if (i == 1) {
            return REPEAT_STRING_REPEAT;
        }
        if (i != 2) {
            return REPEAT_STRING_NONE;
        }
        return REPEAT_STRING_LAST_FRAME;
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public float getOpacity() {
        return this.mOpacity.floatValue();
    }

    public float getTransX() {
        return this.mTransX;
    }

    public float getTransY() {
        return this.mTransY;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void setOpacity(float f) {
        this.mOpacity = Float.valueOf(f);
    }

    public void setRepeatType(int i) {
        this.mRepeatType = i;
    }

    public void setSize(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
    }

    public void setTransition(float f, float f2) {
        this.mTransX = f;
        this.mTransY = f2;
    }

    public void syncPropertyToNvs(int i, int i2) {
        if (this.mNvsVideoFx == null) {
            kg8.n(TAG, "syncPropertyToNvs, mNvsVideoFx is null");
            return;
        }
        String str = this.mFilePath;
        if (str == null) {
            kg8.n(TAG, "syncPropertyToNvs, mFilePath is null");
            return;
        }
        int lastIndexOf = str.lastIndexOf(File.SEPARATOR);
        if (lastIndexOf <= 0 || lastIndexOf >= this.mFilePath.length() - 1) {
            kg8.n(TAG, "syncPropertyToNvs, mFilePath illegal:" + this.mFilePath);
            return;
        }
        String substring = this.mFilePath.substring(0, lastIndexOf);
        String substring2 = this.mFilePath.substring(lastIndexOf + 1);
        long j = this.mOutTime - this.mInTime;
        String repeatString = getRepeatString();
        StringBuilder a2 = bl2.a("<?xml version=\"1.0\" encoding=\"UTF-8\"?><storyboard sceneWidth=\"", i, "\" sceneHeight=\"", i2, "\"><track source=\"");
        mu4.c(a2, substring2, repeatString, " width=\"");
        a2.append(this.mWidth);
        a2.append("\" height=\"");
        a2.append(this.mHeight);
        a2.append("\" clipStart=\"0\" clipDuration=\"");
        a2.append(j);
        a2.append("\"><effect name=\"transform\"><param name=\"opacity\" value=\"");
        Float f = this.mOpacity;
        if (f == null) {
            f = Float.valueOf(1.0f);
        }
        a2.append(f);
        a2.append("\"/><param name=\"transX\" value=\"0\"/><param name=\"transY\" value=\"0\"/></effect></track></storyboard>");
        String sb = a2.toString();
        this.mNvsVideoFx.setStringVal("Resource Dir", substring);
        this.mNvsVideoFx.setStringVal("Description String", sb);
        this.mNvsVideoFx.setBooleanVal("Is Animated Sticker", true);
        this.mNvsVideoFx.setFloatVal("Sticker TransX", (double) this.mTransX);
        this.mNvsVideoFx.setFloatVal("Sticker TransY", (double) (-this.mTransY));
        kg8.d(TAG, "syncPropertyToNvs,mTransX:" + this.mTransX + ", mTransY:" + (-this.mTransY));
    }
}
