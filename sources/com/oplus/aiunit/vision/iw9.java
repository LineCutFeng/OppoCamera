package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.health.classify.ClassifyClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HealthScanner.kt */
@SourceDebugExtension({"SMAP\nHealthScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthScanner.kt\ncom/oplus/gallery/framework/abilities/scan/health/HealthScanner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,412:1\n1855#2,2:413\n1855#2,2:415\n*S KotlinDebug\n*F\n+ 1 HealthScanner.kt\ncom/oplus/gallery/framework/abilities/scan/health/HealthScanner\n*L\n153#1:413,2\n216#1:415,2\n*E\n"})
/* loaded from: classes9.dex */
public final class iw9 extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5660a;
    public kv9 b;
    public ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public int e;

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doHealthRecognize],  start.";
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.LongRef $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.LongRef longRef) {
            super(0);
            this.$time = longRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[doHealthRecognize], loopScanNew total cost:");
            long j = this.$time.element;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.LongRef $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Ref.LongRef longRef) {
            super(0);
            this.$time = longRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[doHealthRecognize], loopScanUpdate total cost:");
            long j = this.$time.element;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ iw9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(iw9 iw9) {
            super(0);
            this.this$0 = iw9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[doHealthRecognize], end. Scan image count = ");
            sb.append(this.this$0.mScanImageCount);
            sb.append(", cost:");
            long j = this.this$0.mStartScanTime;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loopScan], list is empty.";
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $batchTotalCount;
        final /* synthetic */ boolean $isUpdate;
        final /* synthetic */ long $loopScanTime;
        final /* synthetic */ iw9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(iw9 iw9, boolean z, long j, int i) {
            super(0);
            this.this$0 = iw9;
            this.$isUpdate = z;
            this.$loopScanTime = j;
            this.$batchTotalCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loopScan], end! Current already scanned ImageCount: = " + this.this$0.mScanImageCount + ", isUpdate: " + this.$isUpdate + ", healthScan costTime this loopScanTime: " + this.$loopScanTime + " ms, perItemScanTime:" + (((float) this.$loopScanTime) / ((float) this.$batchTotalCount)) + "ms";
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ v3d $event;
        final /* synthetic */ boolean $reachThreshold;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(v3d v3d, boolean z) {
            super(0);
            this.$event = v3d;
            this.$reachThreshold = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onMonitorRecord],  event = " + this.$event + ", reachThreshold = " + this.$reachThreshold;
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ int $triggerType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i) {
            super(0);
            this.$triggerType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onScan], start health scan, triggerType:" + this.$triggerType;
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onScan], init fail.";
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onScan], health scan end";
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareScanData],  start.";
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ iw9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(iw9 iw9) {
            super(0);
            this.this$0 = iw9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return z53.b(this.this$0.c, new StringBuilder("[prepareScanData],  first time scan, newImages = "));
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ iw9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(iw9 iw9) {
            super(0);
            this.this$0 = iw9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareScanData],  newCount = " + this.this$0.mNewCount + ", updateCount = " + this.this$0.mUpdateCount + ", allCount = " + this.this$0.mAllCount;
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareScanData],  has no new image and update image, do not need to continue!";
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ iw9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(iw9 iw9) {
            super(0);
            this.this$0 = iw9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            this.this$0.getClass();
            return "HealthScanner release.";
        }
    }

    /* compiled from: HealthScanner.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ vej $scanTrackInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(vej vej) {
            super(0);
            this.$scanTrackInfo = vej;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[trackHealthScan],  recordItem = " + this.$scanTrackInfo;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iw9(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5660a = context;
    }

    public final void f() {
        kg8.c("GalleryScan.HealthScanner", 3, a.INSTANCE);
        markConditionsOnStartScan();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        this.mRemainedNewCount = g(this.c, new Function1<List<? extends yej>, Unit>(this) { // from class: com.oplus.aiunit.vision.iw9.b
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends yej> list) {
                invoke((List<yej>) list);
                return Unit.INSTANCE;
            }

            public final void invoke(List<yej> list) {
                Intrinsics.checkNotNullParameter(list, "p0");
                ((iw9) this.receiver).h(list, false);
            }
        });
        kg8.c("GalleryScan.HealthScanner", 3, new c(longRef));
        longRef.element = System.currentTimeMillis();
        g(this.d, new Function1<List<? extends yej>, Unit>(this) { // from class: com.oplus.aiunit.vision.iw9.d
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends yej> list) {
                invoke((List<yej>) list);
                return Unit.INSTANCE;
            }

            public final void invoke(List<yej> list) {
                Intrinsics.checkNotNullParameter(list, "p0");
                ((iw9) this.receiver).h(list, true);
            }
        });
        kg8.c("GalleryScan.HealthScanner", 3, new e(longRef));
        k(null, false);
        kg8.c("GalleryScan.HealthScanner", 3, new f(this));
    }

    public final int g(ArrayList arrayList, Function1 function1) {
        long j2;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = arrayList.size();
        kg8.c("GalleryScan.HealthScanner", 3, new pw9(intRef));
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        while (intRef.element > 0 && isAllowContinueScan(this.e, 5000)) {
            int i2 = 0;
            while (true) {
                int i3 = 50;
                if (!qz1.c(false)) {
                    i3 = Math.min(50, 5000);
                }
                if (i2 >= i3 || !(!arrayList.isEmpty())) {
                    break;
                }
                arrayList2.add(arrayList.remove(0));
                i2++;
            }
            intRef.element = arrayList.size();
            function1.invoke(arrayList2);
            int size = arrayList2.size();
            if (!qz1.c(false)) {
                an8.v(this.mContext);
                int c2 = zn4.c(this.mContext, "health_scan_count_24h", 0) + size;
                this.e = c2;
                zn4.f(this.mContext, "health_scan_count_24h", c2);
            }
            int size2 = arrayList2.size();
            if (!at8.i) {
                j2 = currentTimeMillis;
            } else {
                int c3 = zn4.c(this.mContext, "health_scan_count_all", 0) + size2;
                zn4.f(this.mContext, "health_scan_count_all", c3);
                j2 = currentTimeMillis;
                at8.b(this.mContext, "GalleryScan.HealthScanner", (long) this.e, (long) c3);
            }
            bindSmallCore();
            arrayList2.clear();
            currentTimeMillis = j2;
        }
        kg8.c("GalleryScan.HealthScanner", 3, new qw9(currentTimeMillis));
        return intRef.element;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 134217728;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "HealthScanner";
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x00f7 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0027 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(java.util.List<com.oplus.aiunit.vision.yej> r17, boolean r18) {
        /*
        // Method dump skipped, instructions count: 594
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.iw9.h(java.util.List, boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:103:0x0259 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0256  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x025d  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0286  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x02a1 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean i(int r17) {
        /*
        // Method dump skipped, instructions count: 675
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.iw9.i(int):boolean");
    }

    public final void j() {
        kg8.c("GalleryScan.HealthScanner", 3, new q(this));
        kv9 kv9 = this.b;
        if (kv9 != null) {
            ClassifyClient classifyClient = kv9.f6483a;
            if (classifyClient != null) {
                classifyClient.destroy();
            }
            kv9.f6483a = null;
        }
        this.b = null;
        this.c.clear();
        this.d.clear();
    }

    public final void k(v3d v3d, boolean z) {
        int reasonType = getReasonType(true, this.e, 5000);
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        HashMap hashMap = new HashMap();
        hashMap.put("scan_health_count", String.valueOf(0));
        hashMap.put("scan_format_count", this.mScanFormatCount.toString());
        hashMap.put("is_monitor", String.valueOf(z));
        vej generateScanTrackItem = generateScanTrackItem("HealthScanner", endNativeHeapSize, reasonType, hashMap);
        kg8.c("GalleryScan.HealthScanner", 3, new r(generateScanTrackItem));
        Intrinsics.checkNotNull(generateScanTrackItem);
        sej.b(generateScanTrackItem);
    }

    @Override // com.oplus.aiunit.vision.vm8, com.oplus.aiunit.vision.rda
    public final void onMonitorRecord(v3d v3d, boolean z) {
        Intrinsics.checkNotNullParameter(v3d, NotificationCompat.CATEGORY_EVENT);
        super.onMonitorRecord(v3d, z);
        markConditionsOnStartScan();
        kg8.c("GalleryScan.HealthScanner", 3, new i(v3d, z));
        k(v3d, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007e  */
    @Override // com.oplus.aiunit.vision.vm8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScan(int r9, com.oplus.aiunit.vision.aej r10) {
        /*
            r8 = this;
            com.oplus.aiunit.vision.iw9$j r0 = new com.oplus.aiunit.vision.iw9$j
            r0.<init>(r9)
            java.lang.String r1 = "GalleryScan.HealthScanner"
            r2 = 3
            com.oplus.aiunit.vision.kg8.H(r1, r2, r0)
            super.onScan(r9, r10)
            android.content.Context r10 = r8.mContext
            java.lang.String r0 = "mContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            java.lang.String r3 = "health_file_classify"
            r4 = 0
            r5 = 4
            com.oplus.aiunit.core.data.DetectData r10 = com.oplus.aiunit.toolkits.AISettings.getDetectData$default(r10, r3, r4, r5, r4)
            int r3 = r10.getState()
            r6 = 0
            if (r3 == 0) goto L_0x0063
            r7 = 6
            if (r3 == r7) goto L_0x005d
            com.oplus.aiunit.vision.kv9 r3 = r8.b
            if (r3 != 0) goto L_0x0037
            com.oplus.aiunit.vision.kv9 r3 = new com.oplus.aiunit.vision.kv9
            android.content.Context r7 = r8.mContext
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            r3.<init>(r7)
            r8.b = r3
        L_0x0037:
            com.oplus.aiunit.vision.kv9 r3 = r8.b
            if (r3 == 0) goto L_0x003e
            java.lang.String r3 = r3.b
            goto L_0x003f
        L_0x003e:
            r3 = r4
        L_0x003f:
            r7 = 1
            if (r3 == 0) goto L_0x004b
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0049
            goto L_0x004b
        L_0x0049:
            r3 = r6
            goto L_0x004c
        L_0x004b:
            r3 = r7
        L_0x004c:
            if (r3 == 0) goto L_0x0054
            com.oplus.aiunit.vision.nw9 r10 = com.oplus.aiunit.vision.nw9.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r10)
            goto L_0x0068
        L_0x0054:
            com.oplus.aiunit.vision.ow9 r3 = new com.oplus.aiunit.vision.ow9
            r3.<init>(r10, r8)
            com.oplus.aiunit.vision.kg8.c(r1, r2, r3)
            goto L_0x0069
        L_0x005d:
            com.oplus.aiunit.vision.lw9 r10 = com.oplus.aiunit.vision.lw9.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r10)
            goto L_0x0068
        L_0x0063:
            com.oplus.aiunit.vision.mw9 r10 = com.oplus.aiunit.vision.mw9.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r10)
        L_0x0068:
            r7 = r6
        L_0x0069:
            if (r7 != 0) goto L_0x007e
            com.oplus.aiunit.vision.iw9$k r10 = com.oplus.aiunit.vision.iw9.k.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r10)
            r8.j()
            android.content.Context r8 = r8.mContext
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            java.lang.String r10 = "HealthScanner_Init"
            com.oplus.aiunit.vision.sej.d(r8, r9, r10)
            return
        L_0x007e:
            com.oplus.aiunit.vision.rw9 r10 = com.oplus.aiunit.vision.rw9.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r1, r2, r10)
            android.content.Context r10 = r8.f5660a
            boolean r10 = com.oplus.aiunit.vision.an8.i(r10, r6, r6)
            if (r10 == 0) goto L_0x00c2
            boolean r10 = r8.isInterrupt()
            if (r10 != 0) goto L_0x00c2
            kotlin.Result$Companion r10 = kotlin.Result.Companion     // Catch: all -> 0x00a9
            boolean r9 = r8.i(r9)     // Catch: all -> 0x00a9
            if (r9 != 0) goto L_0x009f
            com.oplus.aiunit.vision.sw9 r9 = com.oplus.aiunit.vision.sw9.INSTANCE     // Catch: all -> 0x00a9
            com.oplus.aiunit.vision.kg8.H(r1, r2, r9)     // Catch: all -> 0x00a9
            goto L_0x00c5
        L_0x009f:
            r8.f()     // Catch: all -> 0x00a9
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00a9
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)     // Catch: all -> 0x00a9
            goto L_0x00b4
        L_0x00a9:
            r9 = move-exception
            kotlin.Result$Companion r10 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)
        L_0x00b4:
            java.lang.Throwable r9 = kotlin.Result.m102exceptionOrNullimpl(r9)
            if (r9 == 0) goto L_0x00c2
            com.oplus.aiunit.vision.tw9 r10 = new com.oplus.aiunit.vision.tw9
            r10.<init>(r9)
            com.oplus.aiunit.vision.kg8.s(r1, r2, r4, r10, r5)
        L_0x00c2:
            r8.j()
        L_0x00c5:
            com.oplus.aiunit.vision.iw9$l r8 = com.oplus.aiunit.vision.iw9.l.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.iw9.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return true;
    }
}
