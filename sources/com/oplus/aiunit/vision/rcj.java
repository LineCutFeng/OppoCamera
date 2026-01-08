package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.opengl.GLES20;
import com.oplus.aiunit.vision.re8;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SaveTextureTask.java */
/* loaded from: classes10.dex */
public final class rcj implements re8.a<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final w6n f9372a;
    public final yyl b;
    public final Bitmap.Config c = Bitmap.Config.ARGB_8888;

    public rcj(rm4 rm4) {
        this.f9372a = rm4;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        if (this.f9372a == null && this.b == null) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final Object b(re8.c cVar) {
        Bitmap bitmap;
        ColorSpace colorSpace;
        ColorSpace colorSpace2;
        if (cVar.b) {
            kg8.e("SaveTextureTask", "onRun, cancelled!", null);
            return null;
        }
        pe8 pe8 = cVar.d;
        if (pe8 == null) {
            kg8.K("SaveTextureTask", "onRun, canvas is null!", null);
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        yyl yyl = this.b;
        if (yyl != null) {
            bitmap = yyl.d;
            if (!yyl.g()) {
                this.b.n(pe8);
            }
            if (bitmap == null) {
                bitmap = c(this.b.e(), this.b.f(), this.b.d(), this.b.g);
            }
            rm4 rm4 = this.b.f12773a;
            if (!(bitmap == null || bitmap.getConfig() == Bitmap.Config.ALPHA_8 || rm4 == null || (colorSpace2 = rm4.j) == null)) {
                bitmap.setColorSpace(colorSpace2);
            }
        } else {
            w6n w6n = this.f9372a;
            if (w6n != null) {
                if (!w6n.u()) {
                    this.f9372a.x(pe8);
                }
                bitmap = c(this.f9372a.getId(), this.f9372a.getWidth(), this.f9372a.getHeight(), null);
                w6n w6n2 = this.f9372a;
                if (!(bitmap == null || bitmap.getConfig() == Bitmap.Config.ALPHA_8 || w6n2 == null || (colorSpace = w6n2.j) == null)) {
                    bitmap.setColorSpace(colorSpace);
                }
            } else {
                bitmap = c(0, 0, 0, null);
            }
        }
        StringBuilder sb = new StringBuilder("SaveTextureTask, time: ");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis, sb, "SaveTextureTask", null);
        return bitmap;
    }

    public final Bitmap c(int i, int i2, int i3, Bitmap.Config config) {
        Bitmap bitmap;
        int i4;
        if (!h01.c() || config != Bitmap.Config.RGBA_1010102) {
            bitmap = pe8.a0(i, i2, i3);
        } else {
            kg8.b("GLES20Canvas", 3, String.format("textureTo10BitBitmap, texId: %d, width: %d, height: %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
            if (h01.c()) {
                Bitmap.Config config2 = Bitmap.Config.RGBA_1010102;
                kg8.b("GLES20Canvas", 3, "<textureTo10BitBitmap> config=" + config2);
                GLES20.glBindTexture(3553, i);
                Intrinsics.checkNotNullParameter(config2, "<this>");
                if (config2 != Bitmap.Config.HARDWARE) {
                    if (config2 == Bitmap.Config.ALPHA_8) {
                        i4 = 1;
                    } else if (config2 == Bitmap.Config.RGB_565) {
                        i4 = 2;
                    } else if (config2 == Bitmap.Config.ARGB_8888 || config2 == Bitmap.Config.RGBA_1010102) {
                        i4 = 4;
                    } else if (config2 == Bitmap.Config.RGBA_F16) {
                        i4 = 8;
                    }
                    int[] iArr = new int[1];
                    GLES20.glGenFramebuffers(1, iArr, 0);
                    GLES20.glBindFramebuffer(36160, iArr[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
                    pe8.q();
                    ByteBuffer allocate = ByteBuffer.allocate(i2 * i3 * i4);
                    GLES20.glPixelStorei(3333, i4);
                    GLES20.glReadPixels(0, 0, i2, i3, 6408, 33640, allocate);
                    pe8.q();
                    allocate.position(0);
                    bitmap = Bitmap.createBitmap(i2, i3, config2);
                    bitmap.copyPixelsFromBuffer(allocate);
                }
                i4 = -1;
                int[] iArr = new int[1];
                GLES20.glGenFramebuffers(1, iArr, 0);
                GLES20.glBindFramebuffer(36160, iArr[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
                pe8.q();
                ByteBuffer allocate = ByteBuffer.allocate(i2 * i3 * i4);
                GLES20.glPixelStorei(3333, i4);
                GLES20.glReadPixels(0, 0, i2, i3, 6408, 33640, allocate);
                pe8.q();
                allocate.position(0);
                bitmap = Bitmap.createBitmap(i2, i3, config2);
                bitmap.copyPixelsFromBuffer(allocate);
            } else {
                kg8.G(3, "GLES20Canvas", "<textureTo10BitBitmap> not support convert below Android U! return null!");
                bitmap = null;
            }
        }
        Bitmap.Config config3 = Bitmap.Config.ALPHA_8;
        Bitmap.Config config4 = this.c;
        if (config4 == config3) {
            return w52.f(bitmap, config4);
        }
        return bitmap;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return false;
    }

    public rcj(yyl yyl) {
        this.b = yyl;
    }
}
