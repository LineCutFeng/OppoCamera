package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GainRawTexture.kt */
/* loaded from: classes9.dex */
public final class si8 extends ifi implements cba {
    public IHdrMetadataPack q;
    public final String r = "GainRawTexture";

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public si8(int r9, int r10) {
        /*
            r8 = this;
            android.graphics.ColorSpace r3 = com.oplus.aiunit.vision.yk4.j()
            com.oplus.gallery.foundation.opengl2.texture.TexConfig r4 = com.oplus.gallery.foundation.opengl2.texture.TexConfig.ARGB_8888
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 3553(0xde1, float:4.979E-42)
            com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack r7 = new com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack
            com.oplus.gallery.addon.graphics.UltraHdrInfo r0 = com.oplus.gallery.addon.graphics.a.f13293a
            r7.<init>(r0)
            java.lang.String r0 = "colorSpace"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "texConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "metadataPack"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = r8
            r1 = r9
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.q = r7
            java.lang.String r9 = "GainRawTexture"
            r8.r = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.si8.<init>(int, int):void");
    }

    @Override // com.oplus.aiunit.vision.wyl
    public final void d(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        map.put("metadataPack", this.q);
    }

    @Override // com.oplus.aiunit.vision.ifi, com.oplus.aiunit.vision.gna
    public final String getTag() {
        return this.r;
    }

    @Override // com.oplus.aiunit.vision.cba
    public final IHdrMetadataPack x() {
        return this.q;
    }
}
