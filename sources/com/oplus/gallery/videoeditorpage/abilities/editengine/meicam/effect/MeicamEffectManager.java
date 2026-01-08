package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IEffectManager;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamCartoonStoryBoardEffect;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class MeicamEffectManager implements IEffectManager {
    private static final float DEFAULT_TRANSFORM_2D_STRENGTH = 1.0f;
    private static final String TAG = "MeicamEffectManager";
    private HashMap<String, BaseVideoClipEffect> mVideoTransform = new HashMap<>();

    public MeicamEffectManager() {
        MeicamVideoClipEffect meicamVideoClipEffect = new MeicamVideoClipEffect("Transform 2D", 1);
        meicamVideoClipEffect.setStrength(1.0f);
        this.mVideoTransform.put("Transform 2D", meicamVideoClipEffect);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IEffectManager
    public BaseVideoClipEffect createBackGroundStoryBoardEffect(int i, int i2, long j) {
        return new MeicamBackgroundStoryboard().buildDefaultList(i, i2, j);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IEffectManager
    public BaseVideoClipEffect createCartoonStoryBoardEffect(String str, String str2, float f, long j, int i, Map<String, Object> map) {
        return new MeicamCartoonStoryBoardEffect(str, i, str2, f, j, map);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IEffectManager
    public BaseVideoClipEffect createVideoClipEffect(String str) {
        return new MeicamVideoClipEffect(str, 0);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IEffectManager
    public BaseVideoClipEffect getVideoClipTransform(String str) {
        BaseVideoClipEffect baseVideoClipEffect = this.mVideoTransform.get(str);
        if (baseVideoClipEffect == null) {
            return null;
        }
        return ((MeicamVideoClipEffect) baseVideoClipEffect).clone();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IEffectManager
    public BaseVideoClipEffect createVideoClipEffect(String str, int i) {
        return new MeicamVideoClipEffect(str, i);
    }
}
