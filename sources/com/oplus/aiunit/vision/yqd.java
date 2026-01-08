package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveUtils.kt */
@SourceDebugExtension({"SMAP\nOLiveUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveUtils.kt\ncom/oplus/gallery/foundation/codec/olive/OLiveUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"})
/* loaded from: classes9.dex */
public final class yqd {

    /* compiled from: OLiveUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $meicamBitrate;
        final /* synthetic */ Long $srcBitrate;
        final /* synthetic */ long $targetBitrate;
        final /* synthetic */ float $targetFps;
        final /* synthetic */ Size $targetSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, Long l, long j2, Size size, float f) {
            super(0);
            this.$targetBitrate = j;
            this.$srcBitrate = l;
            this.$meicamBitrate = j2;
            this.$targetSize = size;
            this.$targetFps = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getCustomBitrate] bitrate=" + this.$targetBitrate + ", srcBitrate=" + this.$srcBitrate + ", meicam=" + this.$meicamBitrate + ", targetSize=" + this.$targetSize + ", targetFps=" + this.$targetFps;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x007d  */
    @kotlin.Deprecated(message = "是不是计算错了？")
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final long a(android.util.Size r12, float r13, java.lang.Long r14) {
        /*
            java.lang.String r0 = "targetSize"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            int r1 = r12.getWidth()
            int r2 = r12.getHeight()
            int r2 = r2 * r1
            float r1 = (float) r2
            com.oplus.gallery.videoeditor.utils.VideoResolutionType r2 = com.oplus.gallery.videoeditor.utils.VideoResolutionType.R_720P
            android.util.Size r2 = com.oplus.aiunit.vision.l2a.b(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r2.getWidth()
            int r2 = r2.getHeight()
            int r2 = r2 * r0
            float r0 = (float) r2
            float r1 = r1 / r0
            r0 = 1106247680(0x41f00000, float:30.0)
            float r0 = r13 / r0
            float r0 = r0 * r1
            r1 = 6000000(0x5b8d80, double:2.964394E-317)
            float r1 = (float) r1
            float r0 = r0 * r1
            long r5 = (long) r0
            r0 = 3
            r1 = 67000000(0x3fe56c0, double:3.31023983E-316)
            if (r14 == 0) goto L_0x004b
            long r3 = r14.longValue()
            long r7 = (long) r0
            long r7 = r5 / r7
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 <= 0) goto L_0x004b
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 >= 0) goto L_0x004b
            r3 = 1
            goto L_0x004c
        L_0x004b:
            r3 = 0
        L_0x004c:
            if (r3 == 0) goto L_0x0050
            r3 = r14
            goto L_0x0076
        L_0x0050:
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r3 <= 0) goto L_0x0059
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            goto L_0x0076
        L_0x0059:
            r3 = 50000000(0x2faf080, double:2.47032823E-316)
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0072
            float r3 = (float) r5
            r4 = 50000000(0x2faf080, float:3.6872239E-37)
            long r7 = (long) r4
            long r7 = r5 - r7
            float r4 = (float) r7
            r7 = 1049582633(0x3e8f5c29, float:0.28)
            float r4 = r4 * r7
            float r4 = r4 + r3
            java.lang.Float r3 = java.lang.Float.valueOf(r4)
            goto L_0x0076
        L_0x0072:
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
        L_0x0076:
            if (r3 == 0) goto L_0x007d
            long r1 = r3.longValue()
            goto L_0x0081
        L_0x007d:
            long r1 = kotlin.ranges.RangesKt.coerceAtMost(r5, r1)
        L_0x0081:
            r9 = r1
            com.oplus.aiunit.vision.yqd$a r11 = new com.oplus.aiunit.vision.yqd$a
            r1 = r11
            r2 = r9
            r4 = r14
            r7 = r12
            r8 = r13
            r1.<init>(r2, r4, r5, r7, r8)
            java.lang.String r12 = "OLiveUtils"
            com.oplus.aiunit.vision.kg8.c(r12, r0, r11)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yqd.a(android.util.Size, float, java.lang.Long):long");
    }

    @JvmStatic
    public static final Pair<Long, Long> c(String str) {
        i0d i0d;
        Intrinsics.checkNotNullParameter(str, "filePath");
        int i = wod.b;
        Intrinsics.checkNotNullParameter(str, "filePath");
        npd b = new xod(new tv7(str)).b();
        if (!(b == null || (i0d = b.h) == null)) {
            long j = i0d.b;
            if (i0d != null) {
                return new Pair<>(Long.valueOf(j), Long.valueOf(i0d.c));
            }
        }
        return null;
    }
}
