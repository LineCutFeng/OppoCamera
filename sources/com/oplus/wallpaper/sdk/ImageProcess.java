package com.oplus.wallpaper.sdk;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.b0c;

/* loaded from: classes4.dex */
public final class ImageProcess {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f16236a = b0c.f2168a;

    static {
        System.loadLibrary("oplus_image_process");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int a(android.graphics.Bitmap r9, android.graphics.Rect r10) {
        /*
            r5 = 2
            boolean r0 = r9.isRecycled()
            r6 = 1
            r7 = 0
            java.lang.String r1 = "WS.ImageProcess"
            boolean r2 = com.oplus.wallpaper.sdk.ImageProcess.f16236a
            if (r0 != 0) goto L_0x002a
            android.graphics.Rect r0 = new android.graphics.Rect
            int r3 = r9.getWidth()
            int r4 = r9.getHeight()
            r0.<init>(r7, r7, r3, r4)
            boolean r0 = r0.contains(r10)
            if (r0 == 0) goto L_0x0022
            r0 = r6
            goto L_0x0032
        L_0x0022:
            if (r2 == 0) goto L_0x0031
            java.lang.String r0 = "Arguments illegal, rect isn't in bitmap's region."
            android.util.Log.w(r1, r0)
            goto L_0x0031
        L_0x002a:
            if (r2 == 0) goto L_0x0031
            java.lang.String r0 = "Arguments illegal, bitmap or rect useless."
            android.util.Log.w(r1, r0)
        L_0x0031:
            r0 = r7
        L_0x0032:
            if (r0 != 0) goto L_0x003b
            if (r2 == 0) goto L_0x003b
            java.lang.String r2 = "Arguments illegal, do nothing about calculate, we will return Default Color."
            android.util.Log.w(r1, r2)
        L_0x003b:
            r8 = -1
            if (r0 != 0) goto L_0x003f
            return r8
        L_0x003f:
            int r1 = r10.left
            int r2 = r10.top
            int r3 = r10.right
            int r4 = r10.bottom
            r0 = r9
            int[] r9 = calculateTextColorNative(r0, r1, r2, r3, r4, r5)
            r10 = r9[r7]
            r0 = 180(0xb4, float:2.52E-43)
            if (r10 >= r0) goto L_0x0056
            r1 = r9[r6]
            if (r1 < r0) goto L_0x0063
        L_0x0056:
            r0 = r9[r6]
            int r10 = r10 + r0
            r0 = 2
            r9 = r9[r0]
            int r10 = r10 + r9
            r9 = 600(0x258, float:8.41E-43)
            if (r10 >= r9) goto L_0x0062
            goto L_0x0063
        L_0x0062:
            r6 = r7
        L_0x0063:
            if (r6 != 0) goto L_0x0069
            r9 = -13619152(0xffffffffff303030, float:-2.3419433E38)
            return r9
        L_0x0069:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.ImageProcess.a(android.graphics.Bitmap, android.graphics.Rect):int");
    }

    private static native int[] calculateTextColorNative(Bitmap bitmap, int i, int i2, int i3, int i4, int i5);

    public static native int getBitmapBrightnessValue(Bitmap bitmap);

    public static native int getBitmapBrightnessValue(Bitmap bitmap, int i, int i2, int i3, int i4);

    public static native int getBitmapBrightnessValue(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6);

    public static native boolean saveBitmap(Bitmap bitmap, String str);
}
