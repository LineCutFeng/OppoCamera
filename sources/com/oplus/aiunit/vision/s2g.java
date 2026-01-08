package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import com.oplus.aiunit.vision.ebi;
import java.io.Closeable;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: PhotoLoadUtil.kt */
@SourceDebugExtension({"SMAP\nPhotoLoadUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoLoadUtil.kt\ncom/oplus/gallery/pictureeditorpage/util/PhotoLoadUtil\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,338:1\n314#2,9:339\n323#2,2:350\n29#3:348\n81#4:349\n*S KotlinDebug\n*F\n+ 1 PhotoLoadUtil.kt\ncom/oplus/gallery/pictureeditorpage/util/PhotoLoadUtil\n*L\n300#1:339,9\n300#1:350,2\n302#1:348\n302#1:349\n*E\n"})
/* loaded from: classes10.dex */
public final class s2g {

    /* compiled from: PhotoLoadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Bitmap> {
        final /* synthetic */ ParcelFileDescriptor $fileDescriptor;
        final /* synthetic */ BitmapFactory.Options $opts;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ParcelFileDescriptor parcelFileDescriptor, BitmapFactory.Options options) {
            super(0);
            this.$fileDescriptor = parcelFileDescriptor;
            this.$opts = options;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bitmap invoke() {
            return q64.a(this.$fileDescriptor.getFileDescriptor(), this.$opts);
        }
    }

    /* compiled from: PhotoLoadUtil.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $mFilePath;
        final /* synthetic */ BitmapFactory.Options $opts;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, BitmapFactory.Options options) {
            super(0);
            this.$mFilePath = str;
            this.$opts = options;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            StringBuilder sb = new StringBuilder("getUserPhoto: crash file = ");
            xr4.c(que.b, this.$mFilePath, sb, " , options = ");
            sb.append(g42.a(this.$opts));
            kg8.K("PhotoLoadUtils", sb.toString(), null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0051, code lost:
        if ((r1 - ((((java.lang.Math.max(r3, r10) / java.lang.Math.min(r3, r10)) - r8) * ((double) r14)) + r8)) >= 0.0d) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0065, code lost:
        if (r1 > (java.lang.Math.max(r3, r5) / java.lang.Math.min(r3, r5))) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0067, code lost:
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0069, code lost:
        r14 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002a, code lost:
        if (r1 > 4.0d) goto L_0x0067;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int a(int r14, int r15) {
        /*
            int r0 = com.oplus.aiunit.vision.wp4.d.a()
            double r1 = (double) r14
            double r3 = (double) r15
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L_0x000c
            double r1 = r1 / r3
            goto L_0x000e
        L_0x000c:
            double r1 = r3 / r1
        L_0x000e:
            int r3 = com.oplus.aiunit.vision.wp4.b.f
            long r3 = (long) r3
            int r5 = com.oplus.aiunit.vision.wp4.b.e
            long r5 = (long) r5
            int r14 = java.lang.Math.max(r14, r15)
            float r14 = (float) r14
            int r15 = com.oplus.aiunit.vision.wp4.b.f11803a
            float r7 = (float) r15
            float r14 = r14 - r7
            int r7 = r0 - r15
            float r7 = (float) r7
            float r14 = r14 / r7
            r7 = 0
            int r7 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            r8 = 4616189618054758400(0x4010000000000000, double:4.0)
            if (r7 > 0) goto L_0x002d
            int r14 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r14 <= 0) goto L_0x0069
            goto L_0x0067
        L_0x002d:
            r7 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r7 > 0) goto L_0x0054
            long r3 = java.lang.Math.min(r3, r5)
            double r3 = (double) r3
            int r5 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            r6 = 0
            if (r5 >= 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r8 = r6
        L_0x0040:
            double r10 = (double) r0
            double r12 = java.lang.Math.max(r3, r10)
            double r3 = java.lang.Math.min(r3, r10)
            double r12 = r12 / r3
            double r12 = r12 - r8
            double r3 = (double) r14
            double r12 = r12 * r3
            double r12 = r12 + r8
            double r1 = r1 - r12
            int r14 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r14 < 0) goto L_0x0069
            goto L_0x0067
        L_0x0054:
            long r3 = java.lang.Math.min(r3, r5)
            double r3 = (double) r3
            double r5 = (double) r0
            double r7 = java.lang.Math.max(r3, r5)
            double r3 = java.lang.Math.min(r3, r5)
            double r7 = r7 / r3
            int r14 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r14 <= 0) goto L_0x0069
        L_0x0067:
            r14 = 1
            goto L_0x006a
        L_0x0069:
            r14 = 0
        L_0x006a:
            if (r0 > 0) goto L_0x006d
            r0 = r15
        L_0x006d:
            if (r14 == 0) goto L_0x0070
            r15 = r0
        L_0x0070:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s2g.a(int, int):int");
    }

    @JvmStatic
    public static final int b(qlc qlc, Uri uri) {
        Object obj;
        int intValue;
        int i;
        String path;
        Object obj2;
        int i2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        long i3 = oc7.i(uri);
        boolean z = true;
        int i4 = -1;
        if (i3 == -1) {
            intValue = -1;
        } else {
            try {
                Result.Companion companion = Result.Companion;
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = new String[]{"orientation"};
                aVar.g = "media_id = ? ";
                aVar.h = new String[]{String.valueOf(i3)};
                aVar.m = new e93();
                Closeable closeable = (Closeable) new ebi(aVar).a();
                Cursor cursor = (Cursor) closeable;
                if (cursor == null || !cursor.moveToFirst()) {
                    i = -1;
                } else {
                    i = cursor.getInt(0);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(closeable, null);
                obj = Result.m99constructorimpl(Integer.valueOf(i));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.K("PhotoLoadUtils", "getOrientationWithIdUri uri:" + uri + " error:", r1);
            }
            boolean r12 = Result.m105isFailureimpl(obj);
            Object obj3 = obj;
            if (r12) {
                obj3 = -1;
            }
            intValue = ((Number) obj3).intValue();
        }
        if (intValue == -1 && (path = uri.getPath()) != null) {
            if (path.length() != 0) {
                z = false;
            }
            if (z) {
                intValue = -1;
            } else {
                try {
                    Result.Companion companion3 = Result.Companion;
                    ebi.a aVar2 = new ebi.a();
                    aVar2.f6623a = 0;
                    aVar2.b = 0;
                    aVar2.f = new String[]{"orientation"};
                    aVar2.g = "_data = ? ";
                    aVar2.h = new String[]{path};
                    aVar2.m = new e93();
                    Closeable closeable2 = (Closeable) new ebi(aVar2).a();
                    Cursor cursor2 = (Cursor) closeable2;
                    if (cursor2 == null || !cursor2.moveToFirst()) {
                        i2 = -1;
                    } else {
                        i2 = cursor2.getInt(0);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(closeable2, null);
                    obj2 = Result.m99constructorimpl(Integer.valueOf(i2));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                if (r0 != null) {
                    kg8.K("PhotoLoadUtils", "getOrientationWithFilePath error:", r0);
                }
                if (!Result.m105isFailureimpl(obj2)) {
                    i4 = obj2;
                }
                intValue = ((Number) i4).intValue();
            }
        }
        if (intValue == -1) {
            return qlc.K();
        }
        return intValue;
    }

    @JvmStatic
    public static final Bitmap c(ParcelFileDescriptor parcelFileDescriptor, String str) {
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "fileDescriptor");
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor(), null, options);
        int a2 = a(options.outWidth, options.outHeight);
        int b2 = oya.b(options.outWidth, options.outHeight, a2, a2);
        options.inJustDecodeBounds = false;
        options.inSampleSize = b2;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        sgd b3 = os7.b(new a(parcelFileDescriptor, options), "OriginalRegionDecoder", bd2.c(str, 0L));
        b3.c(new b(str, options));
        Bitmap bitmap = (Bitmap) b3.a();
        if (h01.c() && bitmap != null) {
            bitmap.setGainmap(null);
        }
        Bitmap d = d(w85.l(bitmap));
        if (d != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.ENGLISH, "[loadPhoto.getUserPhoto] duration = %dms%n , advisedSampleSize = %d%n , opts = (%d, %d)%n , imageSize = (%d, %d)%n", Arrays.copyOf(new Object[]{Long.valueOf(kg8.v(currentThreadTimeMillis)), Integer.valueOf(b2), Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight), Integer.valueOf(d.getWidth()), Integer.valueOf(d.getHeight())}, 6));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            kg8.A("PhotoLoadUtils", format);
        }
        return d;
    }

    @JvmStatic
    public static final Bitmap d(Bitmap bitmap) {
        boolean z;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        int a2 = a(bitmap.getWidth(), bitmap.getHeight());
        if (!tgc.o(bitmap.getWidth()) || !tgc.o(bitmap.getHeight())) {
            z = false;
        } else {
            z = true;
        }
        float a3 = oya.a(bitmap.getWidth(), bitmap.getHeight(), a2, a2);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (a3 < 1.0f) {
            width = tgc.n((int) (((float) bitmap.getWidth()) * a3));
            height = tgc.n((int) (((float) bitmap.getHeight()) * a3));
        } else if (!z) {
            width = tgc.n(bitmap.getWidth());
            height = tgc.n(bitmap.getHeight());
        }
        if (width >= bitmap.getWidth() && height >= bitmap.getHeight()) {
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
        bitmap.recycle();
        return createScaledBitmap;
    }
}
