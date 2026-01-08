package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark;

/* compiled from: MeicamCaptionWatermark.java */
/* loaded from: classes11.dex */
public final class ppc extends BaseWaterMark {
    @SerializedName("class_type")

    /* renamed from: a  reason: collision with root package name */
    private final String f8598a = "meicamCptionWatermark";

    public ppc() {
        super("MeicamWatermark");
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark
    public final BaseCaption addCaption(@NonNull m13 m13) {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark
    public final BaseVideoTimelineEffect addSticker(String str, int i, int i2, float f, int i3, int i4) {
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object clone() {
        /*
            r4 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r4 = r0.toJson(r4)     // Catch: Exception -> 0x0017
            java.lang.Class<com.oplus.aiunit.vision.ppc> r2 = com.oplus.aiunit.vision.ppc.class
            java.lang.Object r0 = r0.fromJson(r4, r2)     // Catch: Exception -> 0x0015
            com.oplus.aiunit.vision.ppc r0 = (com.oplus.aiunit.vision.ppc) r0     // Catch: Exception -> 0x0015
            r1 = r0
            goto L_0x0031
        L_0x0015:
            r0 = move-exception
            goto L_0x0019
        L_0x0017:
            r0 = move-exception
            r4 = r1
        L_0x0019:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "clone, json = "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r4 = ", failed:"
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            java.lang.String r2 = "MeicamWatermark"
            com.oplus.aiunit.vision.kg8.o(r2, r4, r0)
        L_0x0031:
            if (r1 != 0) goto L_0x0038
            com.oplus.aiunit.vision.ppc r1 = new com.oplus.aiunit.vision.ppc
            r1.<init>()
        L_0x0038:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ppc.clone():java.lang.Object");
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark
    public final BaseCaption getCaption() {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark
    public final BaseVideoTimelineEffect getSticker() {
        return null;
    }
}
