package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import com.oplus.aiunit.vision.ioa;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class h4e extends Lambda implements Function1<ke8, Bitmap> {
    final /* synthetic */ Gainmap $gainmap;
    final /* synthetic */ Bitmap $inputBitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h4e(Bitmap bitmap, Gainmap gainmap) {
        super(1);
        this.$inputBitmap = bitmap;
        this.$gainmap = gainmap;
    }

    public final Bitmap invoke(ke8 ke8) {
        Intrinsics.checkNotNullParameter(ke8, "$this$runOnGLContext");
        lri.f6888a.getClass();
        eri b = lri.b();
        ioa a2 = lri.a(b, new r52(this.$inputBitmap), new wi8(this.$gainmap), this.$gainmap.getDisplayRatioForFullHdr());
        int width = a2.getWidth();
        int height = a2.getHeight();
        ColorSpace a3 = yk4.a();
        Intrinsics.checkNotNull(a3);
        ifi ifi = new ifi(width, height, a3, TexConfig.RGBA_1010102, 0, 48);
        lri.g(b, a2, ifi.g(), ifi);
        Bitmap a4 = ioa.b.a(ifi, false, 3);
        lri.d(b);
        return a4;
    }
}
