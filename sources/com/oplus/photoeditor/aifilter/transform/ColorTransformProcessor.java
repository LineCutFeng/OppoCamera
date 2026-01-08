package com.oplus.photoeditor.aifilter.transform;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.kg8;

/* loaded from: classes11.dex */
public class ColorTransformProcessor {

    /* renamed from: a  reason: collision with root package name */
    public long f15993a = -1;
    public Bitmap b = null;
    public byte[] c = null;
    public boolean d = false;

    private native void destroy();

    private native void destroyContent(long j);

    public static native void emptyCall();

    public static native byte[] generateStyle(Bitmap bitmap);

    private native void init();

    private native long setContent(Bitmap bitmap, int i, byte[] bArr);

    private native void transform(long j, byte[] bArr, Bitmap bitmap);

    public final void a() {
        try {
            init();
            this.d = true;
        } catch (Throwable th) {
            kg8.o("ColorTransformProcessor", "initialize: ", th);
            this.d = false;
        }
    }

    public final void b() {
        try {
            long j = this.f15993a;
            if (j != -1) {
                destroyContent(j);
                this.f15993a = -1;
            }
            this.b = null;
            this.c = null;
            destroy();
        } catch (Throwable th) {
            kg8.o("ColorTransformProcessor", "release: ", th);
        }
    }

    public final Bitmap c(Bitmap bitmap, byte[] bArr, int i, byte[] bArr2, boolean z) {
        boolean z2;
        if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            kg8.n("ColorTransformProcessor", "transform: contentBmp is invalid!");
            return null;
        } else if (bArr == null) {
            return bitmap;
        } else {
            if (bitmap == this.b && this.c == bArr2) {
                z2 = false;
            } else {
                z2 = true;
            }
            kg8.d("ColorTransformProcessor", "transform: hasChanged = " + z2);
            if (z2) {
                try {
                    long j = this.f15993a;
                    if (j != -1) {
                        destroyContent(j);
                    }
                    this.f15993a = setContent(bitmap, i, bArr2);
                } catch (Throwable th) {
                    kg8.o("ColorTransformProcessor", "transform: ", th);
                    return null;
                }
            }
            this.c = bArr2;
            this.b = bitmap;
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
            transform(this.f15993a, bArr, createBitmap);
            if (!z) {
                return createBitmap;
            }
            Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap);
            createBitmap.recycle();
            return createBitmap2;
        }
    }
}
