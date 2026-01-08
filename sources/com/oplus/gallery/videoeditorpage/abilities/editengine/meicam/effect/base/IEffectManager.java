package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import java.util.Map;

/* loaded from: classes11.dex */
public interface IEffectManager {
    BaseVideoClipEffect createBackGroundStoryBoardEffect(int i, int i2, long j);

    BaseVideoClipEffect createCartoonStoryBoardEffect(String str, String str2, float f, long j, int i, Map<String, Object> map);

    BaseVideoClipEffect createVideoClipEffect(String str);

    BaseVideoClipEffect createVideoClipEffect(String str, int i);

    BaseVideoClipEffect getVideoClipTransform(String str);
}
