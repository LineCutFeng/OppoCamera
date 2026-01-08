package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLUtils;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BitmapUploader.kt */
/* loaded from: classes9.dex */
public final class u52 implements bpa {
    @Override // com.oplus.aiunit.vision.bpa
    public final void a(GLCanvas gLCanvas, j4a j4a, dsa dsa, int i) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dsa, "imageData");
        Bitmap bitmap = dsa.f;
        if (bitmap != null) {
            gLCanvas.o(j4a, GLUtils.getInternalFormat(bitmap), GLUtils.getType(bitmap));
        }
    }

    @Override // com.oplus.aiunit.vision.bpa
    public final void b(GLCanvas gLCanvas, j4a j4a, dsa dsa, sm4 sm4) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dsa, "imageData");
        Intrinsics.checkNotNullParameter(sm4, "listener");
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dsa, "imageData");
        Bitmap bitmap = dsa.f;
        if (bitmap != null) {
            gLCanvas.i(j4a, bitmap);
        }
    }

    @Override // com.oplus.aiunit.vision.bpa
    public final void c(GLCanvas gLCanvas, j4a j4a) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        gLCanvas.h(j4a);
    }

    @Override // com.oplus.aiunit.vision.bpa
    public final void d(GLCanvas gLCanvas, j4a j4a, dsa dsa, sm4 sm4) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dsa, "imageData");
        Intrinsics.checkNotNullParameter(sm4, "listener");
        e(gLCanvas, j4a, 0, 0, dsa);
    }

    @Override // com.oplus.aiunit.vision.bpa
    public final void e(GLCanvas gLCanvas, j4a j4a, int i, int i2, dsa dsa) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dsa, "imageData");
        Bitmap bitmap = dsa.f;
        if (bitmap != null) {
            gLCanvas.a(j4a, i, i2, bitmap, GLUtils.getInternalFormat(bitmap), GLUtils.getType(bitmap));
        }
    }

    @Override // com.oplus.aiunit.vision.bpa
    public final int getTarget() {
        return 3553;
    }
}
