package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RawTexture.kt */
/* loaded from: classes12.dex */
public final class hfi extends xyl {
    public final String n = "RawTexture";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hfi(int i, int i2, ColorSpace colorSpace, TexConfig texConfig) {
        super(new nvl(i, i2, texConfig, 3553, 0), colorSpace, 1.0f, true);
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
    }

    @Override // com.oplus.aiunit.vision.xyl, com.oplus.aiunit.vision.joa
    public final void b(boolean z) {
        if (!this.m) {
            this.e.getValue().b(true);
            this.m = true;
        }
    }

    @Override // com.oplus.aiunit.vision.fna
    public final String getTag() {
        return this.n;
    }
}
