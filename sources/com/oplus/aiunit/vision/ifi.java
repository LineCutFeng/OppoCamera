package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RawTexture.kt */
/* loaded from: classes9.dex */
public class ifi extends wyl {
    public final String p;

    public /* synthetic */ ifi(int i, int i2, ColorSpace colorSpace, TexConfig texConfig, int i3, int i4) {
        this(i, i2, (i4 & 4) != 0 ? yk4.j() : colorSpace, (i4 & 8) != 0 ? TexConfig.ARGB_8888 : texConfig, (i4 & 16) != 0 ? 1.0f : 0.0f, (i4 & 32) != 0 ? 3553 : i3);
    }

    @Override // com.oplus.aiunit.vision.gna
    public String getTag() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.wyl, com.oplus.aiunit.vision.ioa
    public void load() {
        if (!this.n) {
            this.e.getValue().load();
            this.n = true;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ifi(int i, int i2, ColorSpace colorSpace, TexConfig texConfig, float f, int i3) {
        super(new ovl(i, i2, 0, texConfig, i3, 32, 0), colorSpace, f, 8);
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
        this.p = "RawTexture";
    }
}
