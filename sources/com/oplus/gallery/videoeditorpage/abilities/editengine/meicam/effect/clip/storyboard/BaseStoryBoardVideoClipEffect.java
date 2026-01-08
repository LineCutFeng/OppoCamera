package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class BaseStoryBoardVideoClipEffect extends MeicamVideoClipEffect {
    public static final int INVALID_INT = -1;
    protected String mDirPath;
    protected long mDuration;
    protected Map<String, Object> mExtendsData;
    protected int mPlayType;
    protected String mSourceFileName;
    protected float mTimelineRatio;
    protected String mXmlFilePath;
    protected float mEffectStrength = 1.0f;
    protected HashMap<String, Float> mLocalFloatParams = new HashMap<>();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes11.dex */
    public @interface BackgroundStoryType {
        public static final int TYPE_BLUR = 3;
        public static final int TYPE_COLOR = 1;
        public static final int TYPE_NUll = -1;
        public static final int TYPE_PIC = 2;
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes11.dex */
    public @interface StoryboardType {
        public static final int TYPE_BACKGROUND = 1;
        public static final int TYPE_CARTOON = 0;
    }

    public BaseStoryBoardVideoClipEffect(String str, int i, String str2, float f, long j, Map<String, Object> map) {
        super("Storyboard", 1);
        this.mPlayType = i;
        this.mDirPath = str;
        this.mXmlFilePath = str2;
        this.mTimelineRatio = f;
        this.mDuration = j;
        this.mExtendsData = map;
    }

    public abstract BaseVideoClipEffect buildEffectParam(String str, String str2, float f, int i, int i2, int i3, int i4, long j, int i5, int i6, boolean z);

    public abstract String getBlurDescription(String str, int i, int i2, int i3, int i4, int i5);

    public String getDirPath() {
        return this.mDirPath;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public float getEffectStrength() {
        return this.mEffectStrength;
    }

    public int getIndex() {
        return -1;
    }

    public HashMap<String, Float> getLocalFloatParams() {
        return (HashMap) this.mLocalFloatParams.clone();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public float getLocalFloatValue(String str) {
        if (this.mLocalFloatParams.containsKey(str)) {
            return this.mLocalFloatParams.get(str).floatValue();
        }
        return 0.0f;
    }

    public int getPlayType() {
        return this.mPlayType;
    }

    public String getSourceFileName() {
        return this.mSourceFileName;
    }

    public int getSubType() {
        return -1;
    }

    public float getTimelineRatio() {
        return this.mTimelineRatio;
    }

    public String getXmlFilePath() {
        return this.mXmlFilePath;
    }

    public void setDirPath(String str) {
        this.mDirPath = str;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean setDuration(long j, long j2) {
        this.mDuration = j;
        return true;
    }

    public void setEffectStrength(float f) {
        this.mEffectStrength = f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setLocalFloatValue(String str, float f) {
        if (this.mLocalFloatParams.containsKey(str)) {
            this.mLocalFloatParams.remove(str);
        }
        this.mLocalFloatParams.put(str, Float.valueOf(f));
    }

    public void setSourceFileName(String str) {
        this.mSourceFileName = str;
    }

    public void setXmlFilePath(String str) {
        this.mXmlFilePath = str;
    }

    public void setIndex(int i) {
    }

    public void setSubType(int i) {
    }
}
