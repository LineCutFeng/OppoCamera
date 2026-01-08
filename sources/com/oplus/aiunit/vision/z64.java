package com.oplus.aiunit.vision;

import android.media.MediaCodecInfo;
import android.util.Size;
import com.android.providers.downloads.Downloads;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CodecSupport.kt */
@SourceDebugExtension({"SMAP\nCodecSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodecSupport.kt\ncom/oplus/gallery/videoeditor/utils/CodecSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
/* loaded from: classes11.dex */
public final class z64 {

    /* renamed from: a  reason: collision with root package name */
    public static MediaCodecInfo[] f12858a;

    /* compiled from: CodecSupport.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $mimetype;
        final /* synthetic */ fin $spec;
        final /* synthetic */ boolean $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, fin fin, boolean z) {
            super(0);
            this.$mimetype = str;
            this.$spec = fin;
            this.$this_apply = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isPlatformSupportCodec: mimetype:" + this.$mimetype + ", spec:" + this.$spec + ", result:" + this.$this_apply;
        }
    }

    public static float a(qgn qgn, Size size) {
        Intrinsics.checkNotNullParameter(qgn, "videoOptions");
        Intrinsics.checkNotNullParameter(size, "size");
        MediaCodecInfo.VideoCapabilities c = c(qgn);
        if (c == null || !c.isSizeSupported(xsk.c(size), xsk.d(size))) {
            return 0.0f;
        }
        return (float) c.getSupportedFrameRatesFor(xsk.c(size), xsk.d(size)).getUpper().doubleValue();
    }

    public static Pair b(qgn qgn) {
        Intrinsics.checkNotNullParameter(qgn, "videoOptions");
        MediaCodecInfo.VideoCapabilities c = c(qgn);
        if (c == null) {
            return null;
        }
        Integer upper = c.getSupportedWidths().getUpper();
        Integer upper2 = c.getSupportedWidths().getUpper();
        Intrinsics.checkNotNullExpressionValue(upper2, "getUpper(...)");
        return TuplesKt.to(upper, c.getSupportedHeightsFor(upper2.intValue()).getUpper());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0040, code lost:
        if (r7 != false) goto L_0x0044;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.media.MediaCodecInfo.VideoCapabilities c(com.oplus.aiunit.vision.qgn r9) {
        /*
            android.media.MediaCodecInfo[] r0 = com.oplus.aiunit.vision.z64.f12858a
            r1 = 0
            if (r0 != 0) goto L_0x0015
            android.media.MediaCodecList r0 = new android.media.MediaCodecList
            r0.<init>(r1)
            android.media.MediaCodecInfo[] r0 = r0.getCodecInfos()
            com.oplus.aiunit.vision.z64.f12858a = r0
            java.lang.String r2 = "also(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
        L_0x0015:
            int r2 = r0.length
            r3 = r1
        L_0x0017:
            java.lang.String r4 = r9.f8986a
            r5 = 0
            if (r3 >= r2) goto L_0x004a
            r6 = r0[r3]
            java.lang.String[] r7 = r6.getSupportedTypes()
            java.lang.String r8 = "getSupportedTypes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            boolean r7 = kotlin.collections.ArraysKt.contains(r7, r4)
            if (r7 == 0) goto L_0x0043
            boolean r7 = r6.isEncoder()
            boolean r8 = r9.b
            if (r7 != r8) goto L_0x0043
            boolean r7 = r9.c
            r8 = 1
            if (r7 == 0) goto L_0x003f
            boolean r7 = r6.isHardwareAccelerated()
            goto L_0x0040
        L_0x003f:
            r7 = r8
        L_0x0040:
            if (r7 == 0) goto L_0x0043
            goto L_0x0044
        L_0x0043:
            r8 = r1
        L_0x0044:
            if (r8 == 0) goto L_0x0047
            goto L_0x004b
        L_0x0047:
            int r3 = r3 + 1
            goto L_0x0017
        L_0x004a:
            r6 = r5
        L_0x004b:
            if (r6 == 0) goto L_0x0057
            android.media.MediaCodecInfo$CodecCapabilities r9 = r6.getCapabilitiesForType(r4)
            if (r9 == 0) goto L_0x0057
            android.media.MediaCodecInfo$VideoCapabilities r5 = r9.getVideoCapabilities()
        L_0x0057:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z64.c(com.oplus.aiunit.vision.qgn):android.media.MediaCodecInfo$VideoCapabilities");
    }

    public static boolean d(fin fin, qgn qgn) {
        char c;
        Float f;
        Intrinsics.checkNotNullParameter(fin, "spec");
        Intrinsics.checkNotNullParameter(qgn, "videoOptions");
        MediaCodecInfo.VideoCapabilities c2 = c(qgn);
        if (c2 == null) {
            return false;
        }
        if (qgn.b) {
            Integer upper = c2.getSupportedWidths().getUpper();
            Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
            int intValue = upper.intValue();
            Integer upper2 = c2.getSupportedWidths().getUpper();
            Intrinsics.checkNotNullExpressionValue(upper2, "getUpper(...)");
            Integer upper3 = c2.getSupportedHeightsFor(upper2.intValue()).getUpper();
            Intrinsics.checkNotNullExpressionValue(upper3, "getUpper(...)");
            Size size = new Size(intValue, upper3.intValue());
            fin.getClass();
            Intrinsics.checkNotNullParameter(size, "size");
            int d = xsk.d(size);
            int i = fin.f;
            int i2 = fin.e;
            if (i2 == d && i == xsk.c(size)) {
                c = 0;
            } else if (i2 > xsk.d(size) || i > xsk.c(size)) {
                c = 1;
            } else {
                c = 65535;
            }
            if (c > 0) {
                return false;
            }
            Integer upper4 = c2.getSupportedFrameRates().getUpper();
            if (upper4 != null) {
                f = Float.valueOf((float) upper4.intValue());
            } else {
                f = null;
            }
            if (fin.c > f.floatValue()) {
                return false;
            }
        } else if (fin.c > a(qgn, new Size(fin.f4158a, fin.b)) + 2.0f) {
            return false;
        }
        return true;
    }

    public static boolean e(String str, fin fin) {
        Intrinsics.checkNotNullParameter(str, Downloads.Impl.COLUMN_MIME_TYPE);
        Intrinsics.checkNotNullParameter(fin, "spec");
        qgn qgn = new qgn(str, false, 4);
        qgn qgn2 = new qgn(str, true, 4);
        if (!d(fin, qgn)) {
            return false;
        }
        boolean d = d(fin, qgn2);
        kg8.c("CodecSupport", 3, new a(str, fin, d));
        if (d) {
            return true;
        }
        return false;
    }
}
