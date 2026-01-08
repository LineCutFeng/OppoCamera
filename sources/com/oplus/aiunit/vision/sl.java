package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.ExifInterface;
import com.oplus.aiunit.vision.gm;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryImageBitmapRequester.kt */
/* loaded from: classes9.dex */
public abstract class sl extends gm {
    public static final /* synthetic */ int w = 0;
    public final swb t;
    public final Lazy u;
    public final Lazy v;

    /* compiled from: AbsGalleryImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("adjustColorSpace after setColorSpace cost:"));
        }
    }

    /* compiled from: AbsGalleryImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "ExifThumbnail.new";
        }
    }

    /* compiled from: AbsGalleryImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ gm.h $decodeOption;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(gm.h hVar, long j) {
            super(0);
            this.$decodeOption = hVar;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getExifThumbnail: construct exif ");
            sb.append(this.$decodeOption.f4641a);
            sb.append(" cost: ");
            return lh0.a(System.currentTimeMillis(), this.$time, sb, "ms");
        }
    }

    /* compiled from: AbsGalleryImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "ExifThumbnail.thumbnailBitmap";
        }
    }

    /* compiled from: AbsGalleryImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ z1a $abilityBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(z1a z1a) {
            super(0);
            this.$abilityBus = z1a;
        }

        /* JADX INFO: finally extract failed */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            h7a h7a = (h7a) this.$abilityBus.c(h7a.class);
            boolean z = false;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("feature_is_support_camera_jpeg_exif_thumbnail", false);
                    AutoCloseableKt.closeFinally(h7a, null);
                    z = Intrinsics.areEqual(l6, Boolean.TRUE);
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th) {
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: AbsGalleryImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ gm.h $decodeOption;
        final /* synthetic */ dsa $imageData;
        final /* synthetic */ int $targetSize;
        final /* synthetic */ long $time;
        final /* synthetic */ int $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, int i2, dsa dsa, gm.h hVar, long j) {
            super(0);
            this.$targetSize = i;
            this.$type = i2;
            this.$imageData = dsa;
            this.$decodeOption = hVar;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bitmap bitmap;
            Bitmap bitmap2;
            StringBuilder sb = new StringBuilder("onDecodeOriginal targetSize=");
            sb.append(this.$targetSize);
            sb.append(", type=");
            sb.append(this.$type);
            sb.append(", hasGain=");
            dsa dsa = this.$imageData;
            String str = null;
            sb.append((dsa == null || (bitmap2 = dsa.f) == null) ? null : Boolean.valueOf(a42.i(bitmap2)));
            sb.append(", bitmap:");
            dsa dsa2 = this.$imageData;
            if (!(dsa2 == null || (bitmap = dsa2.f) == null)) {
                str = a42.v(bitmap);
            }
            sb.append(str);
            sb.append("filePath=");
            sb.append(this.$decodeOption.f4641a);
            sb.append(", ");
            sb.append(this.$decodeOption.c);
            sb.append(",cost: ");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, "ms,");
            sb.append(this.$imageData);
            return sb.toString();
        }
    }

    /* compiled from: AbsGalleryImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        final /* synthetic */ z1a $abilityBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(z1a z1a) {
            super(0);
            this.$abilityBus = z1a;
        }

        /* JADX INFO: finally extract failed */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean areEqual;
            boolean z = false;
            if (ps7.g()) {
                h7a h7a = (h7a) this.$abilityBus.c(h7a.class);
                if (h7a != null) {
                    try {
                        Boolean l6 = h7a.l6("is_enable_image_region_decode", false);
                        AutoCloseableKt.closeFinally(h7a, null);
                        areEqual = Intrinsics.areEqual(l6, Boolean.TRUE);
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th) {
                        }
                    }
                } else {
                    areEqual = false;
                }
                if (areEqual) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sl(Context context, swb swb, rxi rxi, z1a z1a, g5a g5a, c7a c7a, k5a k5a, boolean z) {
        super(context, swb, rxi, z1a, g5a, c7a, k5a, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(swb, "key");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.t = swb;
        this.u = LazyKt.lazy(new e(z1a));
        this.v = LazyKt.lazy(new g(z1a));
    }

    public static void l(Bitmap bitmap, gm.h hVar) {
        long currentTimeMillis = System.currentTimeMillis();
        w52.I(bitmap, w85.j(hVar.f4641a).outColorSpace, "adjustColorSpace");
        if (bi8.x()) {
            kg8.c("AbsGalleryImageBitmapRequester", 5, new a(currentTimeMillis));
        }
    }

    public static Bitmap m(gm.h hVar) {
        String attribute;
        qi8.e(b.INSTANCE);
        long currentTimeMillis = System.currentTimeMillis();
        String str = hVar.f4641a;
        ExifInterface exifInterface = new ExifInterface(str);
        qi8.g();
        if (bi8.x()) {
            kg8.c("AbsGalleryImageBitmapRequester", 3, new c(hVar, currentTimeMillis));
        }
        if (exifInterface.hasThumbnail()) {
            boolean z = true;
            if (Intrinsics.areEqual(hVar.d, "image/jpeg") && (attribute = exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_MAKE)) != null) {
                z = true ^ Intrinsics.areEqual(attribute, "Canon");
            }
            if (z) {
                qi8.e(d.INSTANCE);
                Bitmap thumbnailBitmap = exifInterface.getThumbnailBitmap();
                if (thumbnailBitmap != null) {
                    qi8.g();
                    if (!bi8.x()) {
                        return thumbnailBitmap;
                    }
                    StringBuilder sb = new StringBuilder("getExifThumbnail: success file: ");
                    sb.append(hma.l(str));
                    sb.append(" thumbnail: ");
                    sb.append(thumbnailBitmap.getWidth());
                    sb.append('*');
                    sb.append(thumbnailBitmap.getHeight());
                    sb.append(" cost: ");
                    sb.append(System.currentTimeMillis() - currentTimeMillis);
                    t58.c(sb, "ms", "AbsGalleryImageBitmapRequester", 3);
                    return thumbnailBitmap;
                }
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x01f8  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0203  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0207  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0250  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d5 A[Catch: all -> 0x00fa, TryCatch #2 {all -> 0x00fa, blocks: (B:23:0x007d, B:25:0x0085, B:28:0x0099, B:30:0x00a3, B:38:0x00b6, B:40:0x00c4, B:45:0x00d1, B:47:0x00d5, B:48:0x00d8, B:50:0x00dd, B:51:0x00e6, B:53:0x00eb, B:54:0x00f3), top: B:129:0x007d }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00dd A[Catch: all -> 0x00fa, TryCatch #2 {all -> 0x00fa, blocks: (B:23:0x007d, B:25:0x0085, B:28:0x0099, B:30:0x00a3, B:38:0x00b6, B:40:0x00c4, B:45:0x00d1, B:47:0x00d5, B:48:0x00d8, B:50:0x00dd, B:51:0x00e6, B:53:0x00eb, B:54:0x00f3), top: B:129:0x007d }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0197  */
    @Override // com.oplus.aiunit.vision.gm
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa g(com.oplus.aiunit.vision.gm.h r19, int r20, com.oplus.aiunit.vision.rxi r21, com.oplus.aiunit.vision.k5a r22) {
        /*
        // Method dump skipped, instructions count: 609
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sl.g(com.oplus.aiunit.vision.gm$h, int, com.oplus.aiunit.vision.rxi, com.oplus.aiunit.vision.k5a):com.oplus.aiunit.vision.dsa");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003d, code lost:
        if (((java.lang.Boolean) r5.u.getValue()).booleanValue() != false) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004d, code lost:
        if (r5.b.f10117a.x() >= com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSink.DEFAULT_FRAGMENT_SIZE) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0056, code lost:
        if (r0.equals("image/heif") == false) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005f, code lost:
        if (r0.equals("image/heic") == false) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0063, code lost:
        r5 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean n(com.oplus.aiunit.vision.gm.h r6, com.oplus.aiunit.vision.rxi r7) {
        /*
            r5 = this;
            boolean r0 = r7.p
            r1 = 0
            if (r0 == 0) goto L_0x0079
            java.lang.String r0 = r6.d
            int r2 = r0.hashCode()
            r3 = -1487464693(0xffffffffa757170b, float:-2.9849735E-15)
            r4 = 1
            if (r2 == r3) goto L_0x0059
            r3 = -1487464690(0xffffffffa757170e, float:-2.9849742E-15)
            if (r2 == r3) goto L_0x0050
            r3 = -1487394660(0xffffffffa758289c, float:-2.9998036E-15)
            if (r2 == r3) goto L_0x001c
            goto L_0x0061
        L_0x001c:
            java.lang.String r2 = "image/jpeg"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0025
            goto L_0x0061
        L_0x0025:
            com.oplus.aiunit.vision.oj5 r0 = com.oplus.aiunit.vision.oj5.i
            java.lang.String r0 = r0.f8082a
            java.lang.String r6 = r6.f4641a
            boolean r6 = kotlin.text.StringsKt.e(r6, r0)
            if (r6 == 0) goto L_0x0040
            kotlin.Lazy r6 = r5.u
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L_0x0040
            goto L_0x0063
        L_0x0040:
            com.oplus.aiunit.vision.swb r5 = r5.b
            com.oplus.aiunit.vision.qwb r5 = r5.f10117a
            long r5 = r5.x()
            r2 = 5242880(0x500000, double:2.590327E-317)
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 < 0) goto L_0x0061
            goto L_0x0063
        L_0x0050:
            java.lang.String r5 = "image/heif"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x0063
            goto L_0x0061
        L_0x0059:
            java.lang.String r5 = "image/heic"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x0063
        L_0x0061:
            r5 = r1
            goto L_0x0064
        L_0x0063:
            r5 = r4
        L_0x0064:
            if (r5 == 0) goto L_0x0079
            boolean r5 = r7.i
            if (r5 != 0) goto L_0x0079
            int r5 = r7.c()
            r6 = 256(0x100, float:3.59E-43)
            if (r5 > r6) goto L_0x0079
            int r5 = r7.b()
            if (r5 > r6) goto L_0x0079
            r1 = r4
        L_0x0079:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sl.n(com.oplus.aiunit.vision.gm$h, com.oplus.aiunit.vision.rxi):boolean");
    }
}
