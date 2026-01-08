package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.annotation.NonNull;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import java.util.function.Function;

/* compiled from: MutableTexture.java */
/* loaded from: classes10.dex */
public final class wed extends zy1 {
    public Bitmap n;
    public int o = -1;

    public wed(@NonNull Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width < 0 || height < 0) {
            throw new IllegalArgumentException(cfi.a("MutableTexture Error! width or height < 0. width = ", width, ", height = ", height));
        }
        this.n = bitmap;
        p(width, height);
    }

    @Override // com.oplus.aiunit.vision.j4a
    public final boolean b(GLCanvas gLCanvas) {
        r(gLCanvas, this.n);
        if (this.f == 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.j4a
    public final int getTarget() {
        return 3553;
    }

    @Override // com.oplus.aiunit.vision.koa
    public final boolean isOpaque() {
        return false;
    }

    public final synchronized boolean q(Bitmap bitmap) {
        boolean z = false;
        if (bitmap == null) {
            return false;
        }
        if (bitmap.getGenerationId() == this.o) {
            z = true;
        }
        return z;
    }

    public final synchronized void r(GLCanvas gLCanvas, Bitmap bitmap) {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                kg8.e("MutableTexture", "updateContent, mId = " + this.e + ", mState = " + this.f + ", bitmap id  = " + bitmap.getGenerationId() + ", mBitmap id = " + this.n.getGenerationId() + ", mUploadedBitmapId = " + this.o, null);
                uf8 uf8 = (uf8) gLCanvas;
                if (this.e == 0) {
                    qe8 qe8 = uf8.w;
                    int[] iArr = qe8.f8946a;
                    GLES20.glGenTextures(1, iArr, 0);
                    pe8.q();
                    int i = iArr[0];
                    Function<j4a, Object> function = qe8.b;
                    if (function != null) {
                        function.apply(this);
                    }
                    this.e = i;
                    uf8.h(this);
                    GLES20.glBindTexture(3553, this.e);
                    pe8.q();
                    qi8.d("initializeEmptyTexture");
                    GLES20.glTexImage2D(3553, 0, 6408, this.g, this.h, 0, 6408, 5121, null);
                    qi8.g();
                    pe8.q();
                }
                int generationId = bitmap.getGenerationId();
                if (generationId != this.o) {
                    int i2 = this.g;
                    int i3 = this.h;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (width > i2 || height > i3) {
                        kg8.K("MutableTexture", "updateContent, size error! bitmapWidth: " + width + ", bitmapHeight: " + height + ", textureWidth: " + i2 + ", textureHeight: " + i3, null);
                        p(width, height);
                    }
                    gLCanvas.a(this, 0, 0, bitmap, GLUtils.getInternalFormat(bitmap), GLUtils.getType(bitmap));
                    int error = gLCanvas.getError();
                    if (error == 0) {
                        this.o = generationId;
                        this.n = bitmap;
                        this.f = 1;
                        this.i = uf8;
                    } else {
                        this.f = -1;
                        kg8.K("MutableTexture", "updateContent, glError. error = " + error, null);
                    }
                }
                return;
            }
        }
        kg8.K("MutableTexture", "updateContent, invalid bitmap! bitmap = " + bitmap, null);
    }

    @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.j4a
    public final synchronized void reset() {
        super.reset();
        this.o = -1;
        this.e = 0;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("mState: ");
        sb.append(this.f);
        sb.append(", mUploadedBitmapId: ");
        sb.append(this.o);
        sb.append(", bitmap id: ");
        Bitmap bitmap = this.n;
        if (bitmap == null) {
            obj = "is null ";
        } else {
            obj = Integer.valueOf(bitmap.getGenerationId());
        }
        sb.append(obj);
        return sb.toString();
    }
}
