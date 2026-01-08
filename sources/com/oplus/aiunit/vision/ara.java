package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IdTexture.kt */
/* loaded from: classes9.dex */
public class ara extends wyl {
    public final String p;

    public /* synthetic */ ara(int i, int i2, int i3, TexConfig texConfig, ColorSpace colorSpace, float f, int i4) {
        this(i, i2, i3, (i4 & 8) != 0 ? TexConfig.ARGB_8888 : texConfig, (i4 & 16) != 0 ? yk4.j() : colorSpace, (i4 & 32) != 0 ? 1.0f : f, (i4 & 64) != 0 ? 3553 : 0, (i4 & 128) != 0);
    }

    @Override // com.oplus.aiunit.vision.gna
    public String getTag() {
        return this.p;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ara(int i, int i2, int i3, TexConfig texConfig, ColorSpace colorSpace, float f, int i4, boolean z) {
        super(new ovl(i2, i3, 0, texConfig, i4, i), colorSpace, f, z);
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        this.p = "IdTexture";
    }
}
