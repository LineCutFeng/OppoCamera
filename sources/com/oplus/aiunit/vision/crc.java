package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsVideoFx;

/* compiled from: MeicamVideoClipEffect.kt */
/* loaded from: classes11.dex */
public final class crc extends dy1 {
    public transient NvsVideoFx c;

    public crc() {
        super("");
        d(1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.crc clone() {
        /*
            r5 = this;
            com.google.gson.GsonBuilder r0 = new com.google.gson.GsonBuilder
            r0.<init>()
            com.oplus.gallery.videoeditorpage.memories.engine.meicam.VideoClipEffectAdapter r1 = new com.oplus.gallery.videoeditorpage.memories.engine.meicam.VideoClipEffectAdapter
            r1.<init>()
            java.lang.Class<com.oplus.aiunit.vision.dy1> r2 = com.oplus.aiunit.vision.dy1.class
            com.google.gson.GsonBuilder r0 = r0.registerTypeAdapter(r2, r1)
            com.google.gson.GsonBuilder r0 = r0.serializeNulls()
            com.google.gson.GsonBuilder r0 = r0.setPrettyPrinting()
            com.google.gson.GsonBuilder r0 = r0.serializeSpecialFloatingPointValues()
            com.google.gson.Gson r0 = r0.create()
            java.lang.String r1 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r1 = 0
            java.lang.String r2 = r0.toJson(r5)     // Catch: Exception -> 0x0036
            java.lang.Class<com.oplus.aiunit.vision.crc> r3 = com.oplus.aiunit.vision.crc.class
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: Exception -> 0x0034
            com.oplus.aiunit.vision.crc r0 = (com.oplus.aiunit.vision.crc) r0     // Catch: Exception -> 0x0034
            r1 = r0
            goto L_0x0050
        L_0x0034:
            r0 = move-exception
            goto L_0x0038
        L_0x0036:
            r0 = move-exception
            r2 = r1
        L_0x0038:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "clone, json = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ", failed:"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "MeicamVideoClipEffect"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0050:
            if (r1 != 0) goto L_0x005f
            com.oplus.aiunit.vision.crc r1 = new com.oplus.aiunit.vision.crc
            java.lang.String r0 = r5.a()
            int r5 = r5.b()
            r1.<init>(r0, r5)
        L_0x005f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.crc.clone():com.oplus.aiunit.vision.crc");
    }

    public final void f(float f) {
        NvsVideoFx nvsVideoFx = this.c;
        if (nvsVideoFx != null) {
            nvsVideoFx.setFilterIntensity(f);
        }
    }

    public crc(String str, int i) {
        super(str);
        d(i);
        f(0.8f);
    }
}
