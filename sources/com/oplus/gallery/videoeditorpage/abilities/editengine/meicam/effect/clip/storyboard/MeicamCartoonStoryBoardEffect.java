package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard;

import android.text.TextUtils;
import com.oplus.aiunit.vision.vdo;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import java.util.Map;

/* loaded from: classes11.dex */
public class MeicamCartoonStoryBoardEffect extends BaseStoryBoardVideoClipEffect {
    private static final float FLOAT_ONE_VALUE = 1.0f;
    public static final String JSON_TYPE_NAME = "cartoon";
    private static final int ONE_SECOND = 1000;
    private static final String TAG = "MeicamCartoonStoryBoardEffect";
    private static final float TIME_SECOND = 1000000.0f;

    public MeicamCartoonStoryBoardEffect(String str, int i, String str2, float f, long j, Map<String, Object> map) {
        super(str, i, str2, f, j, map);
        this.mStrength = 1.0f;
        this.mClassType = JSON_TYPE_NAME;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.BaseStoryBoardVideoClipEffect
    public BaseVideoClipEffect buildEffectParam(String str, String str2, float f, int i, int i2, int i3, int i4, long j, int i5, int i6, boolean z) {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.BaseStoryBoardVideoClipEffect
    public String getBlurDescription(String str, int i, int i2, int i3, int i4, int i5) {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setBooleanVal(String str, boolean z) {
        if (this.mBooleanParams.containsKey(str)) {
            this.mBooleanParams.remove(str);
        }
        this.mBooleanParams.put(str, Boolean.valueOf(z));
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.BaseStoryBoardVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public boolean setDuration(long j, long j2) {
        float round = (((float) Math.round(((((float) j) * 1.0f) / TIME_SECOND) * 1000.0f)) * 1.0f) / 1000.0f;
        if (TextUtils.isEmpty(this.mXmlFilePath)) {
            return false;
        }
        boolean buildEffectParam = buildEffectParam(this, this.mXmlFilePath, this.mDirPath, round, j2, this.mExtendsData);
        if (buildEffectParam) {
            String filterRatioFilePath = StoryBoardUtils.getFilterRatioFilePath(this.mDirPath, this.mTimelineRatio);
            if (!TextUtils.isEmpty(filterRatioFilePath)) {
                MeicamCartoonStoryBoardEffect meicamCartoonStoryBoardEffect = new MeicamCartoonStoryBoardEffect(this.mDirPath, this.mPlayType, filterRatioFilePath, this.mTimelineRatio, j2, null);
                boolean buildEffectParam2 = buildEffectParam(meicamCartoonStoryBoardEffect, filterRatioFilePath, vdo.a(new StringBuilder(), this.mDirPath, "filter/"), round, j2, null);
                if (buildEffectParam2) {
                    meicamCartoonStoryBoardEffect.setIsMainEffect(false);
                    setAttachment(BaseVideoClipEffect.AttachmentKeys.ATTACHMENT_KEY_SUB_EFFECT, meicamCartoonStoryBoardEffect);
                }
                super.setDuration(j, j2);
                return buildEffectParam2;
            }
        }
        super.setDuration(j, j2);
        return buildEffectParam;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setFloatValue(String str, float f) {
        if (this.mFloatParams.containsKey(str)) {
            this.mFloatParams.remove(str);
        }
        this.mFloatParams.put(str, Float.valueOf(f));
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect
    public void setStringValue(String str, String str2) {
        if (this.mStringParams.containsKey(str)) {
            this.mStringParams.remove(str);
        }
        this.mStringParams.put(str, str2);
    }

    private boolean buildEffectParam(MeicamCartoonStoryBoardEffect meicamCartoonStoryBoardEffect, String str, String str2, float f, long j, Map<String, Object> map) {
        boolean isStoryboard3d = StoryBoardUtils.isStoryboard3d(str);
        String storyboardData = StoryBoardUtils.getStoryboardData(isStoryboard3d, str, (long) ((((float) j) * 1.0f) / 1000.0f), this.mPlayType, f);
        if (TextUtils.isEmpty(storyboardData)) {
            return false;
        }
        if (map != null) {
            String str3 = (String) map.get(BaseVideoClipEffect.AttachmentKeys.EXTENDS_DATA_KEY_BACKGROUND);
            String composeStory = !TextUtils.isEmpty(str3) ? StoryBoardUtils.composeStory(str3, storyboardData) : null;
            if (!TextUtils.isEmpty(composeStory)) {
                storyboardData = composeStory;
            }
        }
        meicamCartoonStoryBoardEffect.setEffectType(0);
        meicamCartoonStoryBoardEffect.setEffectPlayType(this.mPlayType);
        if (isStoryboard3d) {
            meicamCartoonStoryBoardEffect.setName("Storyboard 3D");
            meicamCartoonStoryBoardEffect.setStringValue("Description File", storyboardData);
        } else {
            meicamCartoonStoryBoardEffect.setName("Storyboard");
            meicamCartoonStoryBoardEffect.setStringValue("Description String", storyboardData);
            meicamCartoonStoryBoardEffect.setBooleanVal("No Background", true);
            meicamCartoonStoryBoardEffect.setStringValue("Resource Dir", str2);
        }
        return true;
    }
}
