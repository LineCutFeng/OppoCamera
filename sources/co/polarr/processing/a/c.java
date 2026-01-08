package co.polarr.processing.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import androidx.annotation.RawRes;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public class c {
    private static int a(BitmapFactory.Options options, int i, int i2) {
        float f;
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        int max = Math.max(i2, i);
        if (i3 > max || i4 > max) {
            float f2 = (float) max;
            f = (float) Math.max(Math.ceil((double) Math.max(((float) i3) / f2, ((float) i4) / f2)), 1.0d);
        } else {
            f = 1.0f;
        }
        return (int) f;
    }

    private static Bitmap a(Bitmap bitmap, int i) {
        if (bitmap == null || i == 0) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postRotate((float) i, (float) (width / 2), (float) (height / 2));
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        if (createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static Bitmap a(Bitmap bitmap, int i, int i2) {
        float min = Math.min(1.0f, Math.min(((float) i) / ((float) bitmap.getWidth()), ((float) i2) / ((float) bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) (((float) bitmap.getWidth()) * min), (int) (((float) bitmap.getHeight()) * min), false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0035 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap a(java.lang.String r6, int r7, int r8) {
        /*
            r0 = 0
            android.media.ExifInterface r1 = new android.media.ExifInterface     // Catch: Exception -> 0x0007
            r1.<init>(r6)     // Catch: Exception -> 0x0007
            goto L_0x0008
        L_0x0007:
            r1 = r0
        L_0x0008:
            r2 = 0
            if (r1 == 0) goto L_0x0025
            java.lang.String r3 = "Orientation"
            int r1 = r1.getAttributeInt(r3, r2)
            r3 = 3
            if (r1 == r3) goto L_0x0022
            r3 = 6
            if (r1 == r3) goto L_0x001f
            r3 = 8
            if (r1 == r3) goto L_0x001c
            goto L_0x0025
        L_0x001c:
            r1 = 270(0x10e, float:3.78E-43)
            goto L_0x0026
        L_0x001f:
            r1 = 90
            goto L_0x0026
        L_0x0022:
            r1 = 180(0xb4, float:2.52E-43)
            goto L_0x0026
        L_0x0025:
            r1 = r2
        L_0x0026:
            android.graphics.BitmapFactory$Options r3 = new android.graphics.BitmapFactory$Options
            r3.<init>()
            r4 = 1
            r3.inJustDecodeBounds = r4
            android.graphics.BitmapFactory.decodeFile(r6, r3)
            int r5 = r3.outHeight
            if (r5 >= 0) goto L_0x0036
            return r0
        L_0x0036:
            int r0 = a(r3, r7, r8)
            int r0 = r0 - r4
            int r0 = java.lang.Math.max(r4, r0)
            r3.inSampleSize = r0
            r3.inJustDecodeBounds = r2
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r3.inPreferredConfig = r0
            android.graphics.Bitmap r6 = android.graphics.BitmapFactory.decodeFile(r6, r3)
            float r7 = (float) r7
            int r0 = r6.getWidth()
            float r0 = (float) r0
            float r7 = r7 / r0
            float r8 = (float) r8
            int r0 = r6.getHeight()
            float r0 = (float) r0
            float r8 = r8 / r0
            float r7 = java.lang.Math.min(r7, r8)
            r8 = 1065353216(0x3f800000, float:1.0)
            float r7 = java.lang.Math.min(r8, r7)
            int r8 = r6.getWidth()
            float r8 = (float) r8
            float r8 = r8 * r7
            int r8 = (int) r8
            int r0 = r6.getHeight()
            float r0 = (float) r0
            float r0 = r0 * r7
            int r7 = (int) r0
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createScaledBitmap(r6, r8, r7, r4)
            if (r6 == r7) goto L_0x007a
            r6.recycle()
        L_0x007a:
            android.graphics.Bitmap r6 = a(r7, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: co.polarr.processing.a.c.a(java.lang.String, int, int):android.graphics.Bitmap");
    }

    public static BitmapFactory.Options a(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        return options;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x0042 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.InputStream] */
    public static final void a(Context context, @RawRes int i, String str) {
        Throwable th;
        FileOutputStream fileOutputStream;
        Exception e;
        FileOutputStream fileOutputStream2;
        try {
            try {
                context = context.getResources().openRawResource(i);
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                fileOutputStream2 = new FileOutputStream(str);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = context.read(bArr);
                        if (read > 0) {
                            fileOutputStream2.write(bArr, 0, read);
                        } else {
                            context.close();
                            fileOutputStream2.close();
                            return;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    if (context != 0) {
                        context.close();
                    }
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                }
            } catch (Exception e3) {
                e = e3;
                fileOutputStream2 = null;
            } catch (Throwable th3) {
                th = th3;
                if (context != 0) {
                    try {
                        context.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        throw th;
                    }
                }
                if (0 != 0) {
                    fileOutputStream.close();
                }
                throw th;
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        }
    }
}
