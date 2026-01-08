package com.oplus.aiunit.vision;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.bpa;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: YuvUploader.kt */
/* loaded from: classes9.dex */
public final class cao implements bpa {

    /* renamed from: a  reason: collision with root package name */
    public bpa.a f2699a;

    @Override // com.oplus.aiunit.vision.bpa
    public final void a(GLCanvas gLCanvas, j4a j4a, dsa dsa, int i) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dsa, "imageData");
        int j = j4a.j();
        int f = j4a.f();
        GLES20.glBindTexture(3553, i);
        GLES20.glTexImage2D(3553, 0, 6408, j, f, 0, 6408, 5121, null);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
    }

    @Override // com.oplus.aiunit.vision.bpa
    public final void b(GLCanvas gLCanvas, j4a j4a, dsa dsa, sm4 sm4) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dsa, "imageData");
        Intrinsics.checkNotNullParameter(sm4, "listener");
        this.f2699a = sm4;
        f(gLCanvas, j4a, dsa);
    }

    @Override // com.oplus.aiunit.vision.bpa
    public final void c(GLCanvas gLCanvas, j4a j4a) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
    }

    @Override // com.oplus.aiunit.vision.bpa
    public final void d(GLCanvas gLCanvas, j4a j4a, dsa dsa, sm4 sm4) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dsa, "imageData");
        Intrinsics.checkNotNullParameter(sm4, "listener");
        this.f2699a = sm4;
        e(gLCanvas, j4a, 0, 0, dsa);
    }

    @Override // com.oplus.aiunit.vision.bpa
    public final void e(GLCanvas gLCanvas, j4a j4a, int i, int i2, dsa dsa) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dsa, "imageData");
        Surface i3 = j4a.i();
        if (i3 == null) {
            f(gLCanvas, j4a, dsa);
            return;
        }
        rgd rgd = dsa.d;
        if (rgd != null) {
            rgd.a(i3);
        }
    }

    public final void f(GLCanvas gLCanvas, j4a j4a, dsa dsa) {
        rgd rgd;
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dsa, "imageData");
        Surface i = j4a.i();
        if (i == null) {
            if (j4a.g(gLCanvas)) {
                i = j4a.i();
            } else {
                return;
            }
        }
        SurfaceTexture c = j4a.c();
        if (c != null) {
            c.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.oplus.aiunit.vision.bao
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                    cao cao = cao.this;
                    Intrinsics.checkNotNullParameter(cao, "this$0");
                    bpa.a aVar = cao.f2699a;
                    if (aVar != null) {
                        aVar.a();
                    }
                }
            });
        }
        if (i != null && (rgd = dsa.d) != null) {
            rgd.a(i);
        }
    }

    @Override // com.oplus.aiunit.vision.bpa
    public final int getTarget() {
        return 36197;
    }
}
