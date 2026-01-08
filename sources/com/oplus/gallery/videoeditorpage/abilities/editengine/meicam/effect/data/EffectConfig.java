package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamStickerEffect;

/* loaded from: classes11.dex */
public class EffectConfig {
    @SerializedName(MeicamStickerEffect.JSON_TYPE_NAME)
    private StickerInfo mSticker = null;

    public StickerInfo getSticker() {
        return this.mSticker;
    }
}
