package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: MediaSyncActionStatistic.java */
/* loaded from: classes9.dex */
public final class goc {

    /* compiled from: MediaSyncActionStatistic.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f4679a;
        public int b;
        public String c;
        public int d;
        public String e;

        public final String toString() {
            StringBuilder sb = new StringBuilder("RescanStatisticData{anchorDateAdded=");
            sb.append(this.f4679a);
            sb.append(", anchorCount=");
            sb.append(this.b);
            sb.append(", currentMinDateAdded=");
            sb.append(this.c);
            sb.append(", currentCount=");
            sb.append(this.d);
            sb.append(", triggerTime=");
            return q15.a(sb, this.e, '}');
        }
    }

    /* compiled from: MediaSyncActionStatistic.java */
    /* loaded from: classes9.dex */
    public static class b {
    }

    public static String a(long j) {
        return uam.d("yyyy:MM:dd HH:mm:ss", null).format(new Date(j * 1000));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00b5, code lost:
        if (r14.f <= java.lang.System.currentTimeMillis()) goto L_0x00b8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0056  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(com.oplus.aiunit.vision.hte r14) {
        /*
            boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
            r1 = 631123200(0x259e2d00, double:3.118162914E-315)
            r3 = 631123200000(0x92f1dfc800, double:3.118162914134E-312)
            java.lang.String r5 = "EXCEPTION"
            r6 = 0
            r8 = 0
            r9 = 1
            if (r0 == 0) goto L_0x006a
            long r10 = r14.e
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 <= 0) goto L_0x001e
            long r12 = r14.d
            int r0 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r0 != 0) goto L_0x0053
        L_0x001e:
            long r10 = r14.g
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 <= 0) goto L_0x002a
            long r12 = r14.f
            int r0 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r0 != 0) goto L_0x0053
        L_0x002a:
            java.lang.String r0 = r14.c
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L_0x0053
            long r10 = r14.d
            int r0 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r0 < 0) goto L_0x0053
            long r12 = r14.f
            int r0 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r0 < 0) goto L_0x0053
            long r12 = java.lang.System.currentTimeMillis()
            int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r0 > 0) goto L_0x0053
            long r10 = r14.f
            long r12 = java.lang.System.currentTimeMillis()
            int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r0 <= 0) goto L_0x0051
            goto L_0x0053
        L_0x0051:
            r0 = r8
            goto L_0x0054
        L_0x0053:
            r0 = r9
        L_0x0054:
            if (r0 == 0) goto L_0x006a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r10 = "onSyncDateTaken:"
            r0.<init>(r10)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            r10 = 0
            java.lang.String r11 = "MediaSyncActionStatistic"
            com.oplus.aiunit.vision.kg8.K(r11, r0, r10)
        L_0x006a:
            long r10 = r14.e
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 <= 0) goto L_0x007e
            long r12 = r14.d
            long r12 = r12 - r10
            long r10 = java.lang.Math.abs(r12)
            r12 = 3600000(0x36ee80, double:1.7786363E-317)
            int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r0 > 0) goto L_0x00b7
        L_0x007e:
            long r10 = r14.g
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 <= 0) goto L_0x0091
            long r6 = r14.f
            long r6 = r6 - r10
            long r6 = java.lang.Math.abs(r6)
            r10 = 3600(0xe10, double:1.7786E-320)
            int r0 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r0 > 0) goto L_0x00b7
        L_0x0091:
            java.lang.String r0 = r14.c
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L_0x00b7
            long r5 = r14.d
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 < 0) goto L_0x00b7
            long r3 = r14.f
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L_0x00b7
            long r0 = java.lang.System.currentTimeMillis()
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L_0x00b7
            long r0 = r14.f
            long r2 = java.lang.System.currentTimeMillis()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x00b8
        L_0x00b7:
            r8 = r9
        L_0x00b8:
            if (r8 != 0) goto L_0x00bb
            return
        L_0x00bb:
            com.oplus.aiunit.vision.coc r0 = new com.oplus.aiunit.vision.coc
            r0.<init>()
            java.lang.String r14 = "sync_datetaken"
            c(r14, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.goc.b(com.oplus.aiunit.vision.hte):void");
    }

    public static void c(String str, Function1<SingleTrack, Unit> function1) {
        kom.b.b(str, "2006016", new DcsSingleTrackTemplate(), false, function1);
    }
}
