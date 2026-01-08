package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.foundation.codec.CompressQuality;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiskCacheHelper.kt */
/* loaded from: classes9.dex */
public final class sk5 {

    /* compiled from: DiskCacheHelper.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9965a;

        static {
            int[] iArr = new int[StorageQuality.values().length];
            try {
                iArr[StorageQuality.LOSSLESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StorageQuality.HIGH_QUALITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StorageQuality.MIDDLE_QUALITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StorageQuality.LOW_QUALITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f9965a = iArr;
        }
    }

    /* compiled from: DiskCacheHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ FileNotFoundException $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(FileNotFoundException fileNotFoundException) {
            super(0);
            this.$e = fileNotFoundException;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getThumbnailFromBuffer fail, file not found: " + this.$e;
        }
    }

    /* compiled from: DiskCacheHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ IOException $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(IOException iOException) {
            super(0);
            this.$e = iOException;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getThumbnailFromBuffer fail, IO exception: " + this.$e;
        }
    }

    /* compiled from: DiskCacheHelper.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ IllegalArgumentException $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(IllegalArgumentException illegalArgumentException) {
            super(0);
            this.$e = illegalArgumentException;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getThumbnailFromBuffer fail, illegal argument: " + this.$e;
        }
    }

    @JvmStatic
    public static final Bitmap a(gic gic) {
        Intrinsics.checkNotNullParameter(gic, "mediaCacheKey");
        ai2 a2 = bi2.a(0);
        try {
            Bitmap bitmap = null;
            if (bl5.g(gic, a2) && (bitmap = w42.e(a2, null, 14)) == null) {
                bitmap = b(a2);
            }
            return bitmap;
        } finally {
            bi2.c(a2);
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, android.graphics.Bitmap] */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0059, code lost:
        if (r5 == false) goto L_0x005c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap b(com.oplus.aiunit.vision.ai2 r9) {
        /*
            java.lang.String r0 = "DiskCacheHelper"
            java.lang.String r1 = "video_"
            java.lang.String r2 = ""
            java.io.File r1 = java.io.File.createTempFile(r1, r2)
            r1.deleteOnExit()
            r2 = 4
            r3 = 3
            r4 = 0
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: FileNotFoundException -> 0x008f, IOException -> 0x0085, IllegalArgumentException -> 0x007b, all -> 0x0079
            r5.<init>(r1)     // Catch: FileNotFoundException -> 0x008f, IOException -> 0x0085, IllegalArgumentException -> 0x007b, all -> 0x0079
            byte[] r6 = r9.c     // Catch: all -> 0x0072
            int r7 = r9.b     // Catch: all -> 0x0072
            int r9 = r9.f1940a     // Catch: all -> 0x0072
            r5.write(r6, r7, r9)     // Catch: all -> 0x0072
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0072
            kotlin.io.CloseableKt.closeFinally(r5, r4)     // Catch: FileNotFoundException -> 0x008f, IOException -> 0x0085, IllegalArgumentException -> 0x007b, all -> 0x0079
            android.media.MediaMetadataRetriever r9 = new android.media.MediaMetadataRetriever     // Catch: FileNotFoundException -> 0x008f, IOException -> 0x0085, IllegalArgumentException -> 0x007b, all -> 0x0079
            r9.<init>()     // Catch: FileNotFoundException -> 0x008f, IOException -> 0x0085, IllegalArgumentException -> 0x007b, all -> 0x0079
            java.lang.String r5 = r1.getAbsolutePath()     // Catch: all -> 0x006b
            r9.setDataSource(r5)     // Catch: all -> 0x006b
            r5 = 17
            java.lang.String r5 = r9.extractMetadata(r5)     // Catch: all -> 0x006b
            r6 = 0
            if (r5 == 0) goto L_0x003e
            boolean r5 = java.lang.Boolean.parseBoolean(r5)     // Catch: all -> 0x006b
            goto L_0x003f
        L_0x003e:
            r5 = r6
        L_0x003f:
            r7 = 1
            if (r5 != 0) goto L_0x005b
            r5 = 12
            java.lang.String r5 = r9.extractMetadata(r5)     // Catch: all -> 0x006b
            if (r5 == 0) goto L_0x0058
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: all -> 0x006b
            java.lang.String r8 = "video/"
            boolean r5 = kotlin.text.StringsKt.K(r5, r8)     // Catch: all -> 0x006b
            if (r5 != r7) goto L_0x0058
            r5 = r7
            goto L_0x0059
        L_0x0058:
            r5 = r6
        L_0x0059:
            if (r5 == 0) goto L_0x005c
        L_0x005b:
            r6 = r7
        L_0x005c:
            if (r6 == 0) goto L_0x0063
            android.graphics.Bitmap r5 = r9.getFrameAtTime()     // Catch: all -> 0x006b
            goto L_0x0064
        L_0x0063:
            r5 = r4
        L_0x0064:
            kotlin.jdk7.AutoCloseableKt.closeFinally(r9, r4)     // Catch: FileNotFoundException -> 0x008f, IOException -> 0x0085, IllegalArgumentException -> 0x007b, all -> 0x0079
            r1.delete()
            return r5
        L_0x006b:
            r5 = move-exception
            throw r5     // Catch: all -> 0x006d
        L_0x006d:
            r6 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r9, r5)     // Catch: FileNotFoundException -> 0x008f, IOException -> 0x0085, IllegalArgumentException -> 0x007b, all -> 0x0079
            throw r6     // Catch: FileNotFoundException -> 0x008f, IOException -> 0x0085, IllegalArgumentException -> 0x007b, all -> 0x0079
        L_0x0072:
            r9 = move-exception
            throw r9     // Catch: all -> 0x0074
        L_0x0074:
            r6 = move-exception
            kotlin.io.CloseableKt.closeFinally(r5, r9)     // Catch: FileNotFoundException -> 0x008f, IOException -> 0x0085, IllegalArgumentException -> 0x007b, all -> 0x0079
            throw r6     // Catch: FileNotFoundException -> 0x008f, IOException -> 0x0085, IllegalArgumentException -> 0x007b, all -> 0x0079
        L_0x0079:
            r9 = move-exception
            goto L_0x009c
        L_0x007b:
            r9 = move-exception
            com.oplus.aiunit.vision.sk5$d r5 = new com.oplus.aiunit.vision.sk5$d     // Catch: all -> 0x0079
            r5.<init>(r9)     // Catch: all -> 0x0079
            com.oplus.aiunit.vision.kg8.s(r0, r3, r4, r5, r2)     // Catch: all -> 0x0079
            goto L_0x0098
        L_0x0085:
            r9 = move-exception
            com.oplus.aiunit.vision.sk5$c r5 = new com.oplus.aiunit.vision.sk5$c     // Catch: all -> 0x0079
            r5.<init>(r9)     // Catch: all -> 0x0079
            com.oplus.aiunit.vision.kg8.s(r0, r3, r4, r5, r2)     // Catch: all -> 0x0079
            goto L_0x0098
        L_0x008f:
            r9 = move-exception
            com.oplus.aiunit.vision.sk5$b r5 = new com.oplus.aiunit.vision.sk5$b     // Catch: all -> 0x0079
            r5.<init>(r9)     // Catch: all -> 0x0079
            com.oplus.aiunit.vision.kg8.s(r0, r3, r4, r5, r2)     // Catch: all -> 0x0079
        L_0x0098:
            r1.delete()
            return r4
        L_0x009c:
            r1.delete()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sk5.b(com.oplus.aiunit.vision.ai2):android.graphics.Bitmap");
    }

    @JvmStatic
    public static final void c(gic gic, Bitmap bitmap, zu2 zu2, n7a n7a) {
        CompressQuality compressQuality;
        Intrinsics.checkNotNullParameter(gic, "mediaCacheKey");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(zu2, "options");
        Intrinsics.checkNotNullParameter(n7a, "strategy");
        int i = a.f9965a[n7a.a(zu2).ordinal()];
        if (i == 1) {
            compressQuality = CompressQuality.LOSSLESS;
        } else if (i == 2) {
            compressQuality = CompressQuality.HIGH_QUALITY;
        } else if (i == 3) {
            compressQuality = CompressQuality.MIDDLE_QUALITY;
        } else if (i != 4) {
            compressQuality = CompressQuality.HIGH_QUALITY;
        } else {
            compressQuality = CompressQuality.LOW_QUALITY;
        }
        bl5.i(gic, k77.a(bitmap, compressQuality, tk5.INSTANCE, uk5.INSTANCE));
    }
}
