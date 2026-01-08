package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.yce;
import java.io.FileDescriptor;
import kotlin.Result;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: CloudThumbUtils.kt */
/* loaded from: classes9.dex */
public final class ev3 {
    @JvmStatic
    public static final Bitmap a(String str) {
        try {
            Result.Companion companion = Result.Companion;
            yce.a aVar = new yce.a();
            aVar.c = Boolean.TRUE;
            aVar.a(str);
            yce yce = new yce(aVar);
            ut7 j = ut7.j();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            ParcelFileDescriptor b = j.b(context, yce);
            if (b != null) {
                FileDescriptor fileDescriptor = b.getFileDescriptor();
                Bitmap.Config config = w85.f11599a;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inMutable = true;
                Bitmap l = w85.l(BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options));
                CloseableKt.closeFinally(b, null);
                if (l != null) {
                    return l;
                }
            }
            kg8.K("CloudThumbUtils", "[decodeThumbnail] open file failed.", null);
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kk.c("[decodeThumbnail] error=", c, "CloudThumbUtils", null);
            }
            return null;
        }
    }

    @JvmStatic
    public static final void b(String str) {
        tt7 tt7 = new tt7(str);
        if (tt7.e()) {
            if (!tt7.p()) {
                kg8.e("CloudThumbUtils", "[ensureDirectory] directory is actually a normal file! ", null);
                StringBuilder a2 = wdo.a(str);
                a2.append(System.currentTimeMillis());
                if (!tt7.b.renameTo(new tt7(a2.toString()).b)) {
                    kg8.e("CloudThumbUtils", "[ensureDirectory] directory is actually a normal file and rename failed! ", null);
                    if (!tt7.d()) {
                        kg8.e("CloudThumbUtils", "[ensureDirectory] directory is actually a normal file and delete failed! ", null);
                    } else if (!tt7.x()) {
                        kg8.o("CloudThumbUtils", "[ensureDirectory] mkdirs failed. 2", null);
                    }
                } else if (!tt7.x()) {
                    kg8.o("CloudThumbUtils", "[ensureDirectory] mkdirs failed 1.", null);
                }
            }
        } else if (!tt7.x()) {
            kg8.o("CloudThumbUtils", "[ensureDirectory] mkdirs failed. 3", null);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.lang.Throwable, com.oplus.aiunit.vision.tt7] */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x02d6  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x032c A[Catch: FileNotFoundException -> 0x03a0, IOException -> 0x039e, Exception -> 0x039c, TryCatch #12 {FileNotFoundException -> 0x03a0, IOException -> 0x039e, Exception -> 0x039c, blocks: (B:125:0x0316, B:127:0x032c, B:128:0x0398), top: B:171:0x0316 }] */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x03f6  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x041c  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x041f  */
    /* JADX WARNING: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00f0 A[Catch: FileNotFoundException -> 0x016c, IllegalArgumentException -> 0x016a, all -> 0x0183, TryCatch #1 {all -> 0x0183, blocks: (B:16:0x005b, B:18:0x008e, B:21:0x0098, B:22:0x00ac, B:24:0x00b4, B:27:0x00be, B:29:0x00c6, B:30:0x00cf, B:31:0x00d7, B:34:0x00f0, B:39:0x00fd, B:41:0x0115, B:42:0x011b, B:44:0x0130, B:46:0x013a, B:48:0x0148, B:50:0x0152, B:58:0x0173, B:63:0x0189), top: B:160:0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x019e  */
    /* JADX WARNING: Unknown variable types count: 3 */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.tt7 c(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r25) {
        /*
        // Method dump skipped, instructions count: 1065
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ev3.c(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a):com.oplus.aiunit.vision.tt7");
    }

    @JvmStatic
    public static final Bitmap d(Bitmap bitmap, float f) {
        int roundToInt = MathKt.roundToInt(((float) bitmap.getWidth()) * f);
        int roundToInt2 = MathKt.roundToInt(((float) bitmap.getHeight()) * f);
        if (roundToInt == bitmap.getWidth() && roundToInt2 == bitmap.getHeight()) {
            return bitmap;
        }
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap createBitmap = Bitmap.createBitmap(roundToInt, roundToInt2, config);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(f, f);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(6));
        bitmap.recycle();
        return createBitmap;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.tt7] */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0055, code lost:
        if (r4 == false) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0067, code lost:
        if (0 != 0) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0069, code lost:
        r7.d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x006c, code lost:
        return r7;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.tt7 e(android.graphics.Bitmap r6, com.oplus.aiunit.vision.tt7 r7) {
        /*
            boolean r0 = r7.e()
            java.lang.String r1 = "CloudThumbUtils"
            r2 = 0
            if (r0 != 0) goto L_0x001c
            boolean r0 = r7.b()     // Catch: IOException -> 0x0015
            if (r0 != 0) goto L_0x001c
            java.lang.String r0 = "[saveBitmapToFile] create new file failed!"
            com.oplus.aiunit.vision.kg8.o(r1, r0, r2)     // Catch: IOException -> 0x0015
            goto L_0x001c
        L_0x0015:
            r6 = move-exception
            java.lang.String r7 = "[saveBitmapToFile] fail to create new file"
            com.oplus.aiunit.vision.kg8.o(r1, r7, r6)
            return r2
        L_0x001c:
            boolean r0 = r7.e()
            if (r0 == 0) goto L_0x0073
            boolean r0 = r7.q()
            if (r0 != 0) goto L_0x0029
            goto L_0x0073
        L_0x0029:
            java.io.File r0 = r7.b
            r3 = 1
            r4 = 0
            boolean r5 = r0.setReadable(r3, r4)
            if (r5 != 0) goto L_0x0038
            java.lang.String r5 = "[saveBitmapToFile] setReadable failed."
            com.oplus.aiunit.vision.kg8.e(r1, r5, r2)
        L_0x0038:
            boolean r3 = r0.setWritable(r3, r4)
            if (r3 != 0) goto L_0x0043
            java.lang.String r3 = "[saveBitmapToFile] setWritable failed."
            com.oplus.aiunit.vision.kg8.e(r1, r3, r2)
        L_0x0043:
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: IOException -> 0x0061, all -> 0x005f
            r3.<init>(r0)     // Catch: IOException -> 0x0061, all -> 0x005f
            android.graphics.Bitmap$CompressFormat r0 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: all -> 0x0058
            r5 = 90
            boolean r4 = r6.compress(r0, r5, r3)     // Catch: all -> 0x0058
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0058
            kotlin.io.CloseableKt.closeFinally(r3, r2)     // Catch: IOException -> 0x0061, all -> 0x005f
            if (r4 != 0) goto L_0x006c
            goto L_0x0069
        L_0x0058:
            r6 = move-exception
            throw r6     // Catch: all -> 0x005a
        L_0x005a:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r6)     // Catch: IOException -> 0x0061, all -> 0x005f
            throw r0     // Catch: IOException -> 0x0061, all -> 0x005f
        L_0x005f:
            r6 = move-exception
            goto L_0x006d
        L_0x0061:
            r6 = move-exception
            java.lang.String r0 = "[saveBitmapToFile] fail to save image"
            com.oplus.aiunit.vision.kg8.o(r1, r0, r6)     // Catch: all -> 0x005f
            if (r4 != 0) goto L_0x006c
        L_0x0069:
            r7.d()
        L_0x006c:
            return r7
        L_0x006d:
            if (r4 != 0) goto L_0x0072
            r7.d()
        L_0x0072:
            throw r6
        L_0x0073:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "[saveBitmapToFile] cannot create file: "
            r6.<init>(r0)
            java.lang.String r7 = r7.f()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.kg8.o(r1, r6, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ev3.e(android.graphics.Bitmap, com.oplus.aiunit.vision.tt7):com.oplus.aiunit.vision.tt7");
    }
}
