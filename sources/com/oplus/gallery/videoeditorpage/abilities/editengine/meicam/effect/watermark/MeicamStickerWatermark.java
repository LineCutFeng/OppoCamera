package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.meicam.sdk.NvsTimeline;
import com.oplus.aiunit.vision.m13;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamStickerEffect;

/* loaded from: classes11.dex */
public class MeicamStickerWatermark extends BaseWaterMark {
    public static final String JSON_TYPE_NAME = "meicamStickerWatermark";
    private static final String TAG = "MeicamStickerWatermark";
    @SerializedName("class_type")
    private final String mClassType = JSON_TYPE_NAME;
    private NvsTimeline mNvsTimeline;
    private MeicamStickerEffect mStickerEffect;

    public MeicamStickerWatermark() {
        super(TAG);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark
    public BaseCaption addCaption(@NonNull m13 m13) {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark
    public BaseVideoTimelineEffect addSticker(String str, int i, int i2, float f, int i3, int i4) {
        MeicamStickerEffect meicamStickerEffect = new MeicamStickerEffect(str);
        meicamStickerEffect.setSize(i, i2);
        meicamStickerEffect.setOpacity(f);
        meicamStickerEffect.setTransition((float) i3, (float) i4);
        meicamStickerEffect.setInTime(0);
        meicamStickerEffect.setRepeatType(2);
        meicamStickerEffect.setIsUseAllClipExceptTail(false);
        this.mStickerEffect = meicamStickerEffect;
        return meicamStickerEffect;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark
    public BaseCaption getCaption() {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark
    public BaseVideoTimelineEffect getSticker() {
        return this.mStickerEffect;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003b A[RETURN] */
    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.MeicamStickerWatermark clone() {
        /*
            r4 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r4)     // Catch: Exception -> 0x0019
            java.lang.Class r4 = r4.getClass()     // Catch: Exception -> 0x0017
            java.lang.Object r4 = r0.fromJson(r2, r4)     // Catch: Exception -> 0x0017
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.MeicamStickerWatermark r4 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.MeicamStickerWatermark) r4     // Catch: Exception -> 0x0017
            r1 = r4
            goto L_0x0033
        L_0x0017:
            r4 = move-exception
            goto L_0x001b
        L_0x0019:
            r4 = move-exception
            r2 = r1
        L_0x001b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "clone, json = "
            r0.<init>(r3)
            r0.append(r2)
            java.lang.String r2 = ", failed:"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "MeicamStickerWatermark"
            com.oplus.aiunit.vision.kg8.o(r2, r0, r4)
        L_0x0033:
            if (r1 != 0) goto L_0x003b
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.MeicamStickerWatermark r4 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.MeicamStickerWatermark
            r4.<init>()
            return r4
        L_0x003b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.MeicamStickerWatermark.clone():com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.MeicamStickerWatermark");
    }
}
