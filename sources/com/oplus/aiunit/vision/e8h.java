package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickerSpecialThumbnailDecoder.kt */
@SourceDebugExtension({"SMAP\nPickerSpecialThumbnailDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerSpecialThumbnailDecoder.kt\ncom/oplus/gallery/openabilitypage/photopicker/PickerSpecialThumbnailDecoder\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,176:1\n29#2:177\n81#3:178\n*S KotlinDebug\n*F\n+ 1 PickerSpecialThumbnailDecoder.kt\ncom/oplus/gallery/openabilitypage/photopicker/PickerSpecialThumbnailDecoder\n*L\n111#1:177\n111#1:178\n*E\n"})
/* loaded from: classes9.dex */
public final class e8h {

    /* renamed from: a  reason: collision with root package name */
    public static final e8h f3582a = new e8h();

    /* compiled from: PickerSpecialThumbnailDecoder.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getThumbnailFileDescriptor], fail to create ResourceKey";
        }
    }

    /* compiled from: PickerSpecialThumbnailDecoder.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getThumbnailFileDescriptor], fail to load resourcing ability";
        }
    }

    /* compiled from: PickerSpecialThumbnailDecoder.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $nonNullBitmap;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Bitmap bitmap, long j) {
            super(0);
            this.$nonNullBitmap = bitmap;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getThumbnailFileDescriptor] Successfully got bitmap from gallery cache, width:");
            mqa.a(this.$nonNullBitmap, sb, ",height:");
            sb.append(this.$nonNullBitmap.getHeight());
            sb.append(", costTime:");
            return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
        }
    }

    /* compiled from: PickerSpecialThumbnailDecoder.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getThumbnailFileDescriptor] Failed to get bitmap from gallery cache, bitmap is null";
        }
    }

    /* compiled from: PickerSpecialThumbnailDecoder.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isLongImage] width or height is <0";
        }
    }

    /* compiled from: PickerSpecialThumbnailDecoder.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ float $aspectRatio;
        final /* synthetic */ int $height;
        final /* synthetic */ boolean $isLong;
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, int i2, float f, boolean z) {
            super(0);
            this.$width = i;
            this.$height = i2;
            this.$aspectRatio = f;
            this.$isLong = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isLongImage] Image " + this.$width + " x " + this.$height + ", aspect ratio: " + this.$aspectRatio + ", is long: " + this.$isLong;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r15v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r15v19, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0065, code lost:
        if (r15 == null) goto L_0x0070;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.AssetFileDescriptor a(android.net.Uri r14, kotlin.jvm.functions.Function0 r15) {
        /*
        // Method dump skipped, instructions count: 266
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e8h.a(android.net.Uri, kotlin.jvm.functions.Function0):android.content.res.AssetFileDescriptor");
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(android.content.Context r7, android.net.Uri r8) {
        /*
            java.lang.String r0 = "PickerSpecialThumbnailDecoder"
            java.lang.String r1 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            r1 = 1
            r2 = 3
            r3 = 0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0049
            if (r7 == 0) goto L_0x0044
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch: all -> 0x0049
            if (r7 == 0) goto L_0x0044
            java.io.InputStream r7 = r7.openInputStream(r8)     // Catch: all -> 0x0049
            if (r7 == 0) goto L_0x0044
            android.graphics.BitmapFactory$Options r4 = new android.graphics.BitmapFactory$Options     // Catch: all -> 0x003d
            r4.<init>()     // Catch: all -> 0x003d
            r4.inJustDecodeBounds = r1     // Catch: all -> 0x003d
            android.graphics.BitmapFactory.decodeStream(r7, r3, r4)     // Catch: all -> 0x003d
            int r5 = r4.outWidth     // Catch: all -> 0x003d
            if (r5 <= 0) goto L_0x0037
            int r5 = r4.outHeight     // Catch: all -> 0x003d
            if (r5 <= 0) goto L_0x0037
            android.graphics.Point r5 = new android.graphics.Point     // Catch: all -> 0x003d
            int r6 = r4.outWidth     // Catch: all -> 0x003d
            int r4 = r4.outHeight     // Catch: all -> 0x003d
            r5.<init>(r6, r4)     // Catch: all -> 0x003d
            goto L_0x0038
        L_0x0037:
            r5 = r3
        L_0x0038:
            kotlin.io.CloseableKt.closeFinally(r7, r3)     // Catch: all -> 0x0049
            r3 = r5
            goto L_0x0062
        L_0x003d:
            r4 = move-exception
            throw r4     // Catch: all -> 0x003f
        L_0x003f:
            r5 = move-exception
            kotlin.io.CloseableKt.closeFinally(r7, r4)     // Catch: all -> 0x0049
            throw r5     // Catch: all -> 0x0049
        L_0x0044:
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x0049
            goto L_0x0054
        L_0x0049:
            r7 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x0054:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r7)
            if (r7 == 0) goto L_0x0062
            com.oplus.aiunit.vision.d8h r4 = new com.oplus.aiunit.vision.d8h
            r4.<init>(r8)
            com.oplus.aiunit.vision.kg8.m(r0, r2, r7, r4)
        L_0x0062:
            r7 = 0
            if (r3 == 0) goto L_0x008f
            int r8 = r3.x
            int r3 = r3.y
            if (r8 <= 0) goto L_0x008a
            if (r3 > 0) goto L_0x006e
            goto L_0x008a
        L_0x006e:
            int r4 = java.lang.Math.max(r8, r3)
            float r4 = (float) r4
            int r5 = java.lang.Math.min(r8, r3)
            float r5 = (float) r5
            float r4 = r4 / r5
            r5 = 1075838976(0x40200000, float:2.5)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x0080
            goto L_0x0081
        L_0x0080:
            r1 = r7
        L_0x0081:
            com.oplus.aiunit.vision.e8h$f r7 = new com.oplus.aiunit.vision.e8h$f
            r7.<init>(r8, r3, r4, r1)
            com.oplus.aiunit.vision.kg8.c(r0, r2, r7)
            return r1
        L_0x008a:
            com.oplus.aiunit.vision.e8h$e r8 = com.oplus.aiunit.vision.e8h.e.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r0, r2, r8)
        L_0x008f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e8h.b(android.content.Context, android.net.Uri):boolean");
    }
}
