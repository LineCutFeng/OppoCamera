package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.yce;
import com.oplus.tblplayer.misc.MediaInfo;
import java.io.FileDescriptor;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* compiled from: CodecHelper.java */
/* loaded from: classes9.dex */
public final class q64 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f8820a = Arrays.asList("PGEM10", "CPH2377");

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap a(java.io.FileDescriptor r8, android.graphics.BitmapFactory.Options r9) {
        /*
            java.lang.String r0 = "CodecHelper"
            r1 = 3
            r2 = 0
            r3 = 0
            boolean r4 = com.oplus.aiunit.vision.ps7.g()     // Catch: Exception -> 0x0046
            if (r4 == 0) goto L_0x0044
            java.lang.String r4 = r9.outMimeType     // Catch: Exception -> 0x0046
            boolean r4 = com.oplus.aiunit.vision.kni.c(r4)     // Catch: Exception -> 0x0046
            if (r4 == 0) goto L_0x0044
            android.graphics.Bitmap$Config r4 = com.oplus.aiunit.vision.w85.f11599a     // Catch: Exception -> 0x0046
            android.graphics.BitmapRegionDecoder r4 = android.graphics.BitmapRegionDecoder.newInstance(r8, r2)     // Catch: Exception -> 0x001a
            goto L_0x002f
        L_0x001a:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: Exception -> 0x0046
            java.lang.String r6 = "getRegionDecoder fail; "
            r5.<init>(r6)     // Catch: Exception -> 0x0046
            r5.append(r4)     // Catch: Exception -> 0x0046
            java.lang.String r4 = r5.toString()     // Catch: Exception -> 0x0046
            java.lang.String r5 = "DecodeUtils"
            com.oplus.aiunit.vision.kg8.n(r5, r4)     // Catch: Exception -> 0x0046
            r4 = r3
        L_0x002f:
            if (r4 == 0) goto L_0x0044
            android.graphics.Rect r5 = new android.graphics.Rect     // Catch: Exception -> 0x0046
            int r6 = r9.outWidth     // Catch: Exception -> 0x0046
            int r7 = r9.outHeight     // Catch: Exception -> 0x0046
            r5.<init>(r2, r2, r6, r7)     // Catch: Exception -> 0x0046
            android.graphics.Bitmap r5 = r4.decodeRegion(r5, r9)     // Catch: Exception -> 0x0046
            r4.recycle()     // Catch: Exception -> 0x0042
            goto L_0x0051
        L_0x0042:
            r4 = move-exception
            goto L_0x0048
        L_0x0044:
            r5 = r3
            goto L_0x0051
        L_0x0046:
            r4 = move-exception
            r5 = r3
        L_0x0048:
            com.oplus.aiunit.vision.dgh r6 = new com.oplus.aiunit.vision.dgh
            r7 = 1
            r6.<init>(r7)
            com.oplus.aiunit.vision.kg8.m(r0, r1, r4, r6)
        L_0x0051:
            if (r5 != 0) goto L_0x0069
            com.oplus.aiunit.vision.w54 r4 = new com.oplus.aiunit.vision.w54
            r4.<init>(r2)
            com.oplus.aiunit.vision.kg8.m(r0, r1, r3, r4)
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeFileDescriptor(r8, r3, r9)
            if (r5 != 0) goto L_0x0069
            com.oplus.aiunit.vision.x54 r8 = new com.oplus.aiunit.vision.x54
            r8.<init>(r2)
            com.oplus.aiunit.vision.kg8.m(r0, r1, r3, r8)
        L_0x0069:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q64.a(java.io.FileDescriptor, android.graphics.BitmapFactory$Options):android.graphics.Bitmap");
    }

    @VisibleForTesting(otherwise = 2)
    public static dsa b(boolean z, BitmapFactory.Options options, String str, FileDescriptor fileDescriptor, boolean z2, long j) {
        AtomicReference atomicReference;
        if (!z || t0d.i(options.outMimeType)) {
            return null;
        }
        try {
            atomicReference = new AtomicReference();
            try {
                sgd b = os7.b(new Function0(atomicReference, str, fileDescriptor, z2, j, options) { // from class: com.oplus.aiunit.vision.m64

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ AtomicReference f7056a;
                    public final /* synthetic */ String b;
                    public final /* synthetic */ FileDescriptor c;
                    public final /* synthetic */ long d;
                    public final /* synthetic */ BitmapFactory.Options e;

                    {
                        this.f7056a = r1;
                        this.b = r2;
                        this.c = r3;
                        this.d = r5;
                        this.e = r7;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        g52 g52;
                        Bitmap.Config config = w85.f11599a;
                        String str2 = this.b;
                        FileDescriptor fileDescriptor2 = this.c;
                        if (fileDescriptor2 != null) {
                            g52 = c95.e(fileDescriptor2);
                        } else if (!TextUtils.isEmpty(str2)) {
                            g52 = c95.f(str2);
                        } else {
                            g52 = null;
                        }
                        AtomicReference atomicReference2 = this.f7056a;
                        atomicReference2.set(g52);
                        qja qja = (qja) atomicReference2.get();
                        if (qja == null) {
                            return null;
                        }
                        qja.d(new ad2(str2, Long.valueOf(this.d)));
                        BitmapFactory.Options options2 = this.e;
                        return qja.e(new Rect(0, 0, options2.outWidth, options2.outHeight), options2, false);
                    }
                }, "BitmapRegionDecoder", bd2.c(str, Long.valueOf(j)));
                b.b(new n64(0, str, options));
                dsa dsa = (dsa) b.a();
                if (atomicReference.get() != null) {
                    ((qja) atomicReference.get()).b();
                }
                return dsa;
            } catch (Exception e) {
                kg8.m("CodecHelper", 3, e, new o64(0));
                if (atomicReference.get() != null) {
                    ((qja) atomicReference.get()).b();
                }
                return null;
            }
        } catch (Throwable th) {
            if (atomicReference.get() != null) {
                ((qja) atomicReference.get()).b();
            }
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:103:0x0185  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x01e4  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x01f6  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0135 A[Catch: Exception -> 0x0164, all -> 0x01c9, TryCatch #4 {all -> 0x01c9, blocks: (B:51:0x00c7, B:75:0x0117, B:82:0x0129, B:88:0x0135, B:89:0x0142, B:90:0x014e, B:92:0x0158, B:93:0x015c), top: B:158:0x00c7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0142 A[Catch: Exception -> 0x0164, all -> 0x01c9, TryCatch #4 {all -> 0x01c9, blocks: (B:51:0x00c7, B:75:0x0117, B:82:0x0129, B:88:0x0135, B:89:0x0142, B:90:0x014e, B:92:0x0158, B:93:0x015c), top: B:158:0x00c7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0158 A[Catch: Exception -> 0x0164, all -> 0x01c9, TryCatch #4 {all -> 0x01c9, blocks: (B:51:0x00c7, B:75:0x0117, B:82:0x0129, B:88:0x0135, B:89:0x0142, B:90:0x014e, B:92:0x0158, B:93:0x015c), top: B:158:0x00c7 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.dsa c(com.oplus.aiunit.vision.fcb r22, android.os.ParcelFileDescriptor r23, android.graphics.BitmapFactory.Options r24, int r25, int r26, java.lang.String r27, boolean r28, boolean r29, long r30, boolean r32) {
        /*
        // Method dump skipped, instructions count: 514
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q64.c(com.oplus.aiunit.vision.fcb, android.os.ParcelFileDescriptor, android.graphics.BitmapFactory$Options, int, int, java.lang.String, boolean, boolean, long, boolean):com.oplus.aiunit.vision.dsa");
    }

    public static dsa d(fcb fcb, String str, Uri uri, BitmapFactory.Options options, int i, int i2, boolean z, long j, boolean z2) {
        ParcelFileDescriptor parcelFileDescriptor;
        try {
            parcelFileDescriptor = ut7.j().e(zt4.f13129a, uri);
        } catch (Exception e) {
            kg8.m("CodecHelper", 3, e, new gw8(1));
            parcelFileDescriptor = null;
        }
        if (parcelFileDescriptor != null) {
            return c(fcb, parcelFileDescriptor, options, i, i2, str, false, z, j, z2);
        }
        kg8.m("CodecHelper", 3, null, new Function0(uri, str) { // from class: com.oplus.aiunit.vision.l64

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Uri f6641a;
            public final /* synthetic */ String b;

            {
                this.f6641a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StringBuilder sb = new StringBuilder("decodeThumbnail fd is null;");
                sb.append(this.f6641a);
                sb.append(",");
                return q62.a(que.b, this.b, sb);
            }
        });
        return null;
    }

    public static dsa e(fcb fcb, String str, String str2, BitmapFactory.Options options, int i, int i2, boolean z, long j, boolean z2) {
        if (str == null) {
            return null;
        }
        ParcelFileDescriptor i3 = i(str, str2);
        if (i3 != null) {
            return c(fcb, i3, options, i, i2, str, false, z, j, z2);
        }
        kg8.m("CodecHelper", 3, null, new Function0(str2, str) { // from class: com.oplus.aiunit.vision.j64

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f5770a;
            public final /* synthetic */ String b;

            {
                this.f5770a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StringBuilder sb = new StringBuilder("decodeThumbnail fd is null;mediaId=");
                sb.append(this.f5770a);
                sb.append(",");
                return q62.a(que.b, this.b, sb);
            }
        });
        return null;
    }

    public static Bitmap f(fcb fcb, byte[] bArr, int i, int i2, BitmapFactory.Options options, int i3, int i4) {
        Bitmap bitmap;
        int i5;
        if (options == null) {
            options = new BitmapFactory.Options();
        }
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, i, i2, options);
        if (fcb.isCancelled()) {
            return null;
        }
        int i6 = options.outWidth;
        int i7 = options.outHeight;
        if (m6m.j(i4)) {
            int c = w85.c(((float) i3) / ((float) Math.min(i6, i7)));
            options.inSampleSize = c;
            if ((i7 / c) * (i6 / c) > 640000) {
                options.inSampleSize = w85.a((float) Math.sqrt((double) (640000.0f / ((float) (i6 * i7)))));
            }
        } else {
            options.inSampleSize = w85.c(((float) i3) / ((float) Math.max(i6, i7)));
        }
        options.inJustDecodeBounds = false;
        options.inMutable = true;
        try {
            bitmap = BitmapFactory.decodeByteArray(bArr, i, i2, options);
        } catch (Exception unused) {
            bitmap = null;
        }
        if (bitmap == null) {
            return null;
        }
        n(bitmap);
        float f = (float) i3;
        if (m6m.j(i4)) {
            i5 = Math.min(bitmap.getWidth(), bitmap.getHeight());
        } else {
            i5 = Math.max(bitmap.getWidth(), bitmap.getHeight());
        }
        float f2 = f / ((float) i5);
        if (((double) f2) <= 0.5d) {
            bitmap = w52.u(bitmap, null, f2, true);
        }
        return w85.l(bitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.oplus.aiunit.vision.dsa] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.oplus.aiunit.vision.dsa] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 2 */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.dsa g(java.lang.String r6, java.io.FileDescriptor r7, android.graphics.BitmapFactory.Options r8, int r9, int r10, int r11, long r12) {
        /*
        // Method dump skipped, instructions count: 235
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q64.g(java.lang.String, java.io.FileDescriptor, android.graphics.BitmapFactory$Options, int, int, int, long):com.oplus.aiunit.vision.dsa");
    }

    public static dsa h(BitmapFactory.Options options, String str, FileDescriptor fileDescriptor, long j, float f, long j2) {
        dca dca;
        if (fileDescriptor != null) {
            String str2 = options.outMimeType;
            if (!t0d.h(str2) || xlc.c(j2, str2)) {
                dca = new k42();
            } else {
                dca = new v19((int) f);
            }
            sgd b = os7.b(new Function0(fileDescriptor, options) { // from class: com.oplus.aiunit.vision.t54
                public final /* synthetic */ FileDescriptor b;
                public final /* synthetic */ BitmapFactory.Options c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return dca.this.b(this.b, this.c);
                }
            }, dca.a(), bd2.c(str, Long.valueOf(j)));
            b.b(new u54(str, options));
            return (dsa) b.a();
        }
        kg8.m("CodecHelper", 3, null, new v54(0));
        return null;
    }

    public static ParcelFileDescriptor i(String str, String str2) {
        ParcelFileDescriptor parcelFileDescriptor;
        tt7 tt7 = new tt7(str);
        yce.a aVar = new yce.a();
        aVar.f12497a = tt7;
        aVar.c = Boolean.TRUE;
        aVar.e = str2;
        try {
            parcelFileDescriptor = ut7.j().b(zt4.f13129a, new yce(aVar));
        } catch (Exception e) {
            kg8.H("CodecHelper", 3, new k64(e, 0));
            parcelFileDescriptor = null;
        }
        if (parcelFileDescriptor != null) {
            return parcelFileDescriptor;
        }
        kg8.H("CodecHelper", 3, new fw8(2));
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0046 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.io.InputStream j(java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "CodecHelper"
            com.oplus.aiunit.vision.yce$a r1 = new com.oplus.aiunit.vision.yce$a
            r1.<init>()
            com.oplus.aiunit.vision.tt7 r2 = new com.oplus.aiunit.vision.tt7
            r2.<init>(r6)
            r1.f12497a = r2
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r1.c = r6
            r1.e = r7
            com.oplus.aiunit.vision.yce r6 = new com.oplus.aiunit.vision.yce
            r6.<init>(r1)
            r1 = 0
            r2 = 0
            r3 = 3
            com.oplus.aiunit.vision.ut7 r4 = com.oplus.aiunit.vision.ut7.j()     // Catch: Exception -> 0x0031
            android.content.Context r5 = com.oplus.aiunit.vision.zt4.f13129a     // Catch: Exception -> 0x0031
            java.io.InputStream r6 = r4.a(r5, r6)     // Catch: Exception -> 0x0031
            com.oplus.aiunit.vision.f64 r4 = new com.oplus.aiunit.vision.f64     // Catch: Exception -> 0x002f
            r4.<init>(r7, r1)     // Catch: Exception -> 0x002f
            com.oplus.aiunit.vision.kg8.c(r0, r3, r4)     // Catch: Exception -> 0x002f
            goto L_0x003b
        L_0x002f:
            r7 = move-exception
            goto L_0x0033
        L_0x0031:
            r7 = move-exception
            r6 = r2
        L_0x0033:
            com.oplus.aiunit.vision.g64 r4 = new com.oplus.aiunit.vision.g64
            r4.<init>()
            com.oplus.aiunit.vision.kg8.m(r0, r3, r7, r4)
        L_0x003b:
            if (r6 != 0) goto L_0x0046
            com.oplus.aiunit.vision.h64 r6 = new com.oplus.aiunit.vision.h64
            r6.<init>(r1)
            com.oplus.aiunit.vision.kg8.H(r0, r3, r6)
            return r2
        L_0x0046:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q64.j(java.lang.String, java.lang.String):java.io.InputStream");
    }

    public static Bitmap k(int i, int i2, int i3, Bitmap.Config config) {
        if (i <= 0 || i2 <= 0 || i3 < 1) {
            return null;
        }
        double d = (double) i3;
        return w42.f((int) Math.ceil(((double) i) / d), (int) Math.ceil(((double) i2) / d), config);
    }

    public static boolean l(Context context, long j, long j2, String str, String str2) {
        if (j * j2 < 600000000) {
            return false;
        }
        try {
            return new b7i(context, str, str2).d;
        } catch (Throwable th) {
            kg8.m("CodecHelper", 3, th, new fxe(1));
            return false;
        }
    }

    public static boolean m(boolean z) {
        kg8.c("CodecHelper", 3, new Function0(z) { // from class: com.oplus.aiunit.vision.z54

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f12845a = "video/dolby-vision";
            public final /* synthetic */ boolean b;

            {
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "isSupportCodecWithSpecifyMimeType, mineType:" + this.f12845a + ", isEncode:" + this.b;
            }
        });
        if (TextUtils.isEmpty("video/dolby-vision")) {
            kg8.H("CodecHelper", 3, new ofh(1));
            return false;
        }
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        if (codecInfos == null) {
            kg8.H("CodecHelper", 3, new pfh(1));
            return false;
        }
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            if (mediaCodecInfo.isEncoder() == z) {
                for (String str : mediaCodecInfo.getSupportedTypes()) {
                    if ("video/dolby-vision".equals(str)) {
                        kg8.c("CodecHelper", 3, new a64("video/dolby-vision", 0));
                        return true;
                    }
                }
                continue;
            }
        }
        kg8.c("CodecHelper", 3, new Function0() { // from class: com.oplus.aiunit.vision.c64

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f2656a = "video/dolby-vision";

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "isSupportCodecWithSpecifyMimeType, do not support type:" + this.f2656a;
            }
        });
        return false;
    }

    @VisibleForTesting(otherwise = 2)
    public static void n(Bitmap bitmap) {
        if (bitmap.getColorSpace() == null || bitmap.getColorSpace().getName().equals(MediaInfo.RENDERER_TYPE_UNKNOWN)) {
            mk4.f7211a.getClass();
            bitmap.setColorSpace(mk4.b);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public static void o(BitmapFactory.Options options, float f, int i, int i2, int i3) {
        boolean z;
        if (!m6m.j(i)) {
            if (i == 14) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !m6m.h(i)) {
                options.inSampleSize = w85.c(f / ((float) Math.max(i2, i3)));
                options.inBitmap = k(i2, i3, options.inSampleSize, options.outConfig);
                options.inJustDecodeBounds = false;
                options.inMutable = true;
            }
        }
        int c = w85.c(f / ((float) Math.min(i2, i3)));
        options.inSampleSize = c;
        int i4 = m6m.g;
        int i5 = i4 * i4;
        if ((i3 / c) * (i2 / c) > i5) {
            options.inSampleSize = w85.a((float) Math.sqrt((double) (((float) i5) / ((float) (i2 * i3)))));
        }
        options.inBitmap = k(i2, i3, options.inSampleSize, options.outConfig);
        options.inJustDecodeBounds = false;
        options.inMutable = true;
    }
}
