package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.ParcelFileDescriptor;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.FileOutputStream;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: SecurityShareBaseImageService.kt */
@SourceDebugExtension({"SMAP\nSecurityShareBaseImageService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecurityShareBaseImageService.kt\ncom/oplus/gallery/business_lib/securityshare/service/image/SecurityShareBaseImageService\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,324:1\n29#2:325\n81#3:326\n1#4:327\n2661#5,7:328\n*S KotlinDebug\n*F\n+ 1 SecurityShareBaseImageService.kt\ncom/oplus/gallery/business_lib/securityshare/service/image/SecurityShareBaseImageService\n*L\n157#1:325\n157#1:326\n229#1:328,7\n*E\n"})
/* loaded from: classes8.dex */
public abstract class loj extends moj {

    /* renamed from: a  reason: collision with root package name */
    public qlc f6859a;

    /* compiled from: SecurityShareBaseImageService.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clearWatermarkExtData], filePath is null or empty";
        }
    }

    /* compiled from: SecurityShareBaseImageService.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clearWatermarkExtData], IWatermarkAbility is null";
        }
    }

    /* JADX INFO: finally extract failed */
    public static void j(String str) {
        boolean z;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Unit unit;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.H("SecurityShareBaseImageService", 3, a.INSTANCE);
            return;
        }
        Context context = zt4.f13129a;
        Unit unit2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(aqa.class);
        } else {
            autoCloseable = null;
        }
        aqa aqa = (aqa) autoCloseable;
        if (aqa != null) {
            try {
                eqa n3 = aqa.n3(str, OpenFileMode.MODE_READ_AND_WRITE);
                if (n3 != null) {
                    n3.F8();
                    Unit unit3 = Unit.INSTANCE;
                    CloseableKt.closeFinally(n3, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                AutoCloseableKt.closeFinally(aqa, null);
                unit2 = unit;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(aqa, th);
                    throw th2;
                }
            }
        }
        if (unit2 == null) {
            kg8.H("SecurityShareBaseImageService", 3, b.INSTANCE);
        }
    }

    public static Bitmap k(qlc qlc) {
        Object obj;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        try {
            Result.Companion companion = Result.Companion;
            ut7 j = ut7.j();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            ParcelFileDescriptor e = j.e(context, qlc.e());
            if (e != null) {
                Intrinsics.checkNotNull(e);
                BitmapFactory.Options h = w85.h(e.getFileDescriptor(), null);
                if (xlc.e(qlc)) {
                    h.inSampleSize = w85.c(((float) m6m.g) / ((float) RangesKt.coerceAtLeast(h.outWidth, h.outHeight)));
                }
                h.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap decodeFileDescriptor = BitmapFactory.decodeFileDescriptor(e.getFileDescriptor(), null, h);
                if (decodeFileDescriptor != null) {
                    Intrinsics.checkNotNull(decodeFileDescriptor);
                    Bitmap.Config config = decodeFileDescriptor.getConfig();
                    if (config == null || config != Bitmap.Config.RGBA_1010102) {
                        CloseableKt.closeFinally(e, null);
                        return decodeFileDescriptor;
                    }
                    Bitmap f = w52.f(decodeFileDescriptor, Bitmap.Config.ARGB_8888);
                    CloseableKt.closeFinally(e, null);
                    return f;
                }
                CloseableKt.closeFinally(e, null);
            }
            obj = Result.m99constructorimpl(null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.o("SecurityShareBaseImageService", "decodeCacheBitmap", r5);
        }
        return null;
    }

    public static void m(ExifInterface exifInterface) {
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_DATETIME, null);
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_DATETIME_DIGITIZED, null);
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(System.currentTimeMillis());
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_DATETIME_ORIGINAL, com.oplus.gallery.foundation.exif.raw.b.b(instance));
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, null);
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_GPS_DATESTAMP, null);
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_GPS_TIMESTAMP, null);
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_MODEL, null);
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_FOCAL_LENGTH, null);
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, null);
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_F_NUMBER, null);
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_ISO_SPEED_RATINGS, null);
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_FLASH, null);
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_WHITE_BALANCE, null);
        exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_EXPOSURE_TIME, null);
    }

    public static void n(ExifInterface exifInterface, List list) {
        String str;
        String attribute = exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_USER_COMMENT);
        if (attribute == null) {
            attribute = "";
        }
        Intrinsics.checkNotNull(attribute);
        if (StringsKt.startsWith(attribute, "Oplus_", true)) {
            if (list.isEmpty()) {
                str = null;
            } else {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = Long.valueOf(((Number) it.next()).longValue() | ((Number) next).longValue());
                    }
                    str = aw.a("Oplus_", ((Number) next).longValue());
                } else {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
            }
            exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_USER_COMMENT, str);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.media.ExifInterface */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: android.media.ExifInterface */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: com.oplus.aiunit.vision.ut7 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0059  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.media.ExifInterface o(android.net.Uri r4) {
        /*
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0047
            com.oplus.aiunit.vision.ut7 r1 = com.oplus.aiunit.vision.ut7.j()     // Catch: all -> 0x0047
            android.content.Context r2 = com.oplus.aiunit.vision.zt4.f13129a     // Catch: all -> 0x0047
            if (r2 == 0) goto L_0x0012
            goto L_0x0018
        L_0x0012:
            java.lang.String r2 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)     // Catch: all -> 0x0047
            r2 = r0
        L_0x0018:
            android.os.ParcelFileDescriptor r4 = r1.e(r2, r4)     // Catch: all -> 0x0047
            if (r4 == 0) goto L_0x003e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: all -> 0x0047
            android.media.ExifInterface r1 = new android.media.ExifInterface     // Catch: all -> 0x0034
            java.io.FileDescriptor r2 = r4.getFileDescriptor()     // Catch: all -> 0x0034
            r1.<init>(r2)     // Catch: all -> 0x0034
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0032
            kotlin.io.CloseableKt.closeFinally(r4, r0)     // Catch: all -> 0x0044
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0044
            goto L_0x003f
        L_0x0032:
            r0 = move-exception
            goto L_0x0038
        L_0x0034:
            r1 = move-exception
            r3 = r1
            r1 = r0
            r0 = r3
        L_0x0038:
            throw r0     // Catch: all -> 0x0039
        L_0x0039:
            r2 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r0)     // Catch: all -> 0x0044
            throw r2     // Catch: all -> 0x0044
        L_0x003e:
            r1 = r0
        L_0x003f:
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x0044
            goto L_0x0053
        L_0x0044:
            r4 = move-exception
            r0 = r1
            goto L_0x0048
        L_0x0047:
            r4 = move-exception
        L_0x0048:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r4)
            r1 = r0
        L_0x0053:
            java.lang.Throwable r4 = kotlin.Result.m102exceptionOrNullimpl(r4)
            if (r4 == 0) goto L_0x0060
            java.lang.String r0 = "SecurityShareBaseImageService"
            java.lang.String r2 = "getImageExifInterfaceByFd"
            com.oplus.aiunit.vision.kg8.e(r0, r2, r4)
        L_0x0060:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.loj.o(android.net.Uri):android.media.ExifInterface");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00f0, code lost:
        if (r5 == false) goto L_0x00f3;
     */
    @Override // com.oplus.aiunit.vision.ila
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.aiunit.vision.zwh f(com.oplus.aiunit.vision.qlc r6) {
        /*
        // Method dump skipped, instructions count: 276
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.loj.f(com.oplus.aiunit.vision.qlc):com.oplus.aiunit.vision.zwh");
    }

    public final String i(qlc qlc, boolean z) {
        Object obj;
        Bitmap k;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            k = k(qlc);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (k != null) {
            String w = qlc.w();
            Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
            String h = h(w, z);
            FileOutputStream fileOutputStream = new FileOutputStream(h);
            Matrix matrix = new Matrix();
            if (qlc.K() != 0) {
                matrix.postRotate((float) qlc.K());
            }
            Bitmap.createBitmap(k, 0, 0, k.getWidth(), k.getHeight(), matrix, true).compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            kg8.e("SecurityShareBaseImageService", "bitmapCompressToNewImage cos time = " + (System.currentTimeMillis() - currentTimeMillis), null);
            CloseableKt.closeFinally(fileOutputStream, null);
            return h;
        }
        obj = Result.m99constructorimpl(null);
        Throwable r13 = Result.m102exceptionOrNullimpl(obj);
        if (r13 != null) {
            kg8.o("SecurityShareBaseImageService", "bitmapCompressToNewImage", r13);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0087  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean l(java.lang.String r9, java.util.List r10, boolean r11, boolean r12) {
        /*
            r8 = this;
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "keepOplusExifTagList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 0
            r3 = 0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0073
            android.media.ExifInterface r4 = new android.media.ExifInterface     // Catch: all -> 0x0073
            r4.<init>(r9)     // Catch: all -> 0x0073
            if (r11 == 0) goto L_0x002d
            java.lang.String r5 = "GPSLatitude"
            r4.setAttribute(r5, r2)     // Catch: all -> 0x0073
            java.lang.String r5 = "GPSLongitude"
            r4.setAttribute(r5, r2)     // Catch: all -> 0x0073
            java.lang.String r5 = "GPSLatitudeRef"
            r4.setAttribute(r5, r2)     // Catch: all -> 0x0073
            java.lang.String r5 = "GPSLongitudeRef"
            r4.setAttribute(r5, r2)     // Catch: all -> 0x0073
        L_0x002d:
            if (r12 == 0) goto L_0x0035
            m(r4)     // Catch: all -> 0x0073
            n(r4, r10)     // Catch: all -> 0x0073
        L_0x0035:
            r4.saveAttributes()     // Catch: all -> 0x0073
            com.oplus.aiunit.vision.qlc r10 = r8.f6859a     // Catch: all -> 0x0073
            if (r10 == 0) goto L_0x0048
            long r4 = r10.Q()     // Catch: all -> 0x0073
            r6 = 262144(0x40000, double:1.295163E-318)
            boolean r10 = com.oplus.aiunit.vision.ehc.i(r4, r6)     // Catch: all -> 0x0073
            goto L_0x0049
        L_0x0048:
            r10 = r3
        L_0x0049:
            r4 = 1
            if (r11 != 0) goto L_0x004e
            if (r12 == 0) goto L_0x0069
        L_0x004e:
            if (r12 == 0) goto L_0x0052
            if (r10 != 0) goto L_0x0069
        L_0x0052:
            j(r9)     // Catch: all -> 0x0073
            com.oplus.aiunit.vision.qlc r8 = r8.f6859a     // Catch: all -> 0x0073
            if (r8 == 0) goto L_0x0061
            boolean r8 = com.oplus.aiunit.vision.vlc.r(r8)     // Catch: all -> 0x0073
            if (r8 != r4) goto L_0x0061
            r8 = r4
            goto L_0x0062
        L_0x0061:
            r8 = r3
        L_0x0062:
            if (r8 == 0) goto L_0x0069
            com.oplus.gallery.foundation.fileaccess.extension.OliveFileExtenderContainerHelper r8 = com.oplus.gallery.foundation.fileaccess.extension.OliveFileExtenderContainerHelper.INSTANCE     // Catch: all -> 0x0073
            r8.refreshOliveVideoLength(r9)     // Catch: all -> 0x0073
        L_0x0069:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0070
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)     // Catch: all -> 0x0070
            goto L_0x007f
        L_0x0070:
            r8 = move-exception
            r3 = r4
            goto L_0x0074
        L_0x0073:
            r8 = move-exception
        L_0x0074:
            kotlin.Result$Companion r9 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)
            r4 = r3
        L_0x007f:
            java.lang.Throwable r8 = kotlin.Result.m102exceptionOrNullimpl(r8)
            java.lang.String r9 = "SecurityShareBaseImageService"
            if (r8 == 0) goto L_0x008c
            java.lang.String r10 = "eraseImageCachePrivacyInfo  e "
            com.oplus.aiunit.vision.kg8.o(r9, r10, r8)
        L_0x008c:
            java.lang.String r8 = "eraseImageCachePrivacyInfo result = "
            java.lang.String r10 = ", cost time "
            java.lang.StringBuilder r8 = com.oplus.aiunit.vision.ddo.a(r8, r4, r10)
            com.oplus.aiunit.vision.xn.c(r0, r8, r9, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.loj.l(java.lang.String, java.util.List, boolean, boolean):boolean");
    }
}
