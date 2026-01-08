package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.m13;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;

/* loaded from: classes11.dex */
public abstract class BaseWaterMark extends BaseVideoTimelineEffect {
    public static final int WATERMARK_IN_POINT = 0;

    public BaseWaterMark(String str) {
        super(str);
    }

    public abstract BaseCaption addCaption(@NonNull m13 m13);

    public abstract BaseVideoTimelineEffect addSticker(String str, int i, int i2, float f, int i3, int i4);

    @NonNull
    public abstract Object clone();

    public abstract BaseCaption getCaption();

    public abstract BaseVideoTimelineEffect getSticker();
}
