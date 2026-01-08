package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.studyalbum.client.StudyAlbumClient;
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

/* compiled from: StudyScanner.kt */
@SourceDebugExtension({"SMAP\nStudyScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudyScanner.kt\ncom/oplus/gallery/framework/abilities/scan/study/StudyScanner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,387:1\n1855#2,2:388\n1855#2,2:390\n*S KotlinDebug\n*F\n+ 1 StudyScanner.kt\ncom/oplus/gallery/framework/abilities/scan/study/StudyScanner\n*L\n142#1:388,2\n205#1:390,2\n*E\n"})
/* loaded from: classes9.dex */
public final class vfl extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11240a;
    public sfl b;
    public ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public int e;

    /* compiled from: StudyScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doStudyRecognize],  start.";
        }
    }

    /* compiled from: StudyScanner.kt */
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
            StringBuilder sb = new StringBuilder("[doStudyRecognize], loopScanNew total cost:");
            long j = this.$time.element;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* compiled from: StudyScanner.kt */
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
            StringBuilder sb = new StringBuilder("[doStudyRecognize], loopScanUpdate total cost:");
            long j = this.$time.element;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* compiled from: StudyScanner.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ vfl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(vfl vfl) {
            super(0);
            this.this$0 = vfl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[doStudyRecognize], end. Scan image count = ");
            sb.append(this.this$0.mScanImageCount);
            sb.append(", cost:");
            long j = this.this$0.mStartScanTime;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* compiled from: StudyScanner.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loopScanNew], list is empty.";
        }
    }

    /* compiled from: StudyScanner.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $batchTotalCount;
        final /* synthetic */ boolean $isUpdate;
        final /* synthetic */ long $loopScanTime;
        final /* synthetic */ vfl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(vfl vfl, boolean z, long j, int i) {
            super(0);
            this.this$0 = vfl;
            this.$isUpdate = z;
            this.$loopScanTime = j;
            this.$batchTotalCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loopScan], end! Current already scanned ImageCount: = " + this.this$0.mScanImageCount + ", isUpdate: " + this.$isUpdate + ", studyScan costTime this loopScanTime: " + this.$loopScanTime + " ms, perItemScanTime:" + (((float) this.$loopScanTime) / ((float) this.$batchTotalCount)) + "ms";
        }
    }

    /* compiled from: StudyScanner.kt */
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

    /* compiled from: StudyScanner.kt */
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
            return "[onScan], start study scan, triggerType:" + this.$triggerType;
        }
    }

    /* compiled from: StudyScanner.kt */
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

    /* compiled from: StudyScanner.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onScan], study scan end";
        }
    }

    /* compiled from: StudyScanner.kt */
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

    /* compiled from: StudyScanner.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ vfl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(vfl vfl) {
            super(0);
            this.this$0 = vfl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return z53.b(this.this$0.c, new StringBuilder("[prepareScanData],  first time scan, newImages = "));
        }
    }

    /* compiled from: StudyScanner.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ vfl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(vfl vfl) {
            super(0);
            this.this$0 = vfl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareScanData],  newCount = " + this.this$0.mNewCount + ", updateCount = " + this.this$0.mUpdateCount + ", allCount = " + this.this$0.mAllCount;
        }
    }

    /* compiled from: StudyScanner.kt */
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

    /* compiled from: StudyScanner.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ vfl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(vfl vfl) {
            super(0);
            this.this$0 = vfl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            this.this$0.getClass();
            return "StudyScanner release.";
        }
    }

    /* compiled from: StudyScanner.kt */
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
            return "[trackStudyScan],  recordItem = " + this.$scanTrackInfo;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vfl(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11240a = context;
    }

    public final void f() {
        kg8.c("GalleryScan.StudyScanner", 3, a.INSTANCE);
        markConditionsOnStartScan();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        this.mRemainedNewCount = g(this.c, new Function1<List<? extends qlc>, Unit>(this) { // from class: com.oplus.aiunit.vision.vfl.b
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends qlc> list) {
                invoke(list);
                return Unit.INSTANCE;
            }

            public final void invoke(List<? extends qlc> list) {
                Intrinsics.checkNotNullParameter(list, "p0");
                ((vfl) this.receiver).h(list, false);
            }
        });
        kg8.c("GalleryScan.StudyScanner", 3, new c(longRef));
        longRef.element = System.currentTimeMillis();
        g(this.d, new Function1<List<? extends qlc>, Unit>(this) { // from class: com.oplus.aiunit.vision.vfl.d
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends qlc> list) {
                invoke(list);
                return Unit.INSTANCE;
            }

            public final void invoke(List<? extends qlc> list) {
                Intrinsics.checkNotNullParameter(list, "p0");
                ((vfl) this.receiver).h(list, true);
            }
        });
        kg8.c("GalleryScan.StudyScanner", 3, new e(longRef));
        k(null, false);
        kg8.c("GalleryScan.StudyScanner", 3, new f(this));
    }

    public final int g(ArrayList arrayList, Function1 function1) {
        boolean z;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = arrayList.size();
        kg8.c("GalleryScan.StudyScanner", 3, new agl(intRef));
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        while (intRef.element > 0) {
            if (isCancel() || isInterrupt() || !an8.m(this.mScanImageCount, this.mScanConfig.b) || !an8.h(this.mContext, true, this.mCanScanWhenGalleryRunOnTop)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                break;
            }
            int i2 = 0;
            while (true) {
                int i3 = 20;
                if (!qz1.c(false)) {
                    i3 = Math.min(20, 20);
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
                int c2 = zn4.c(this.mContext, "study_scan_count_24h", 0) + size;
                this.e = c2;
                zn4.f(this.mContext, "study_scan_count_24h", c2);
            }
            int size2 = arrayList2.size();
            if (at8.i) {
                int c3 = zn4.c(this.mContext, "study_scan_count_all", 0) + size2;
                zn4.f(this.mContext, "study_scan_count_all", c3);
                at8.b(this.mContext, "GalleryScan.StudyScanner", (long) this.e, (long) c3);
            }
            bindSmallCore();
            arrayList2.clear();
        }
        kg8.c("GalleryScan.StudyScanner", 3, new bgl(currentTimeMillis));
        return intRef.element;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 16777216;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "StudyScanner";
    }

    /* JADX WARNING: Removed duplicated region for block: B:105:0x014d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x023d  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0243  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x02a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(java.util.List<? extends com.oplus.aiunit.vision.qlc> r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 703
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vfl.h(java.util.List, boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:75:0x01f6  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01fc A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean i(int r17) {
        /*
        // Method dump skipped, instructions count: 585
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vfl.i(int):boolean");
    }

    public final void j() {
        kg8.c("GalleryScan.StudyScanner", 3, new q(this));
        sfl sfl = this.b;
        if (sfl != null) {
            StudyAlbumClient studyAlbumClient = sfl.f9910a;
            if (studyAlbumClient != null) {
                studyAlbumClient.destroy();
            }
            sfl.f9910a = null;
        }
        this.b = null;
        this.c.clear();
        this.d.clear();
    }

    public final void k(v3d v3d, boolean z) {
        int reasonType = getReasonType(true, this.e, 20);
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        HashMap hashMap = new HashMap();
        hashMap.put("scan_study_count", String.valueOf(0));
        hashMap.put("scan_format_count", this.mScanFormatCount.toString());
        hashMap.put("is_monitor", String.valueOf(z));
        vej generateScanTrackItem = generateScanTrackItem("StudyScanner", endNativeHeapSize, reasonType, hashMap);
        kg8.c("GalleryScan.StudyScanner", 3, new r(generateScanTrackItem));
        Intrinsics.checkNotNull(generateScanTrackItem);
        sej.b(generateScanTrackItem);
    }

    @Override // com.oplus.aiunit.vision.vm8, com.oplus.aiunit.vision.rda
    public final void onMonitorRecord(v3d v3d, boolean z) {
        Intrinsics.checkNotNullParameter(v3d, NotificationCompat.CATEGORY_EVENT);
        super.onMonitorRecord(v3d, z);
        markConditionsOnStartScan();
        kg8.c("GalleryScan.StudyScanner", 3, new i(v3d, z));
        k(v3d, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0078  */
    @Override // com.oplus.aiunit.vision.vm8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScan(int r9, com.oplus.aiunit.vision.aej r10) {
        /*
            r8 = this;
            com.oplus.aiunit.vision.vfl$j r0 = new com.oplus.aiunit.vision.vfl$j
            r0.<init>(r9)
            java.lang.String r1 = "GalleryScan.StudyScanner"
            r2 = 3
            com.oplus.aiunit.vision.kg8.H(r1, r2, r0)
            super.onScan(r9, r10)
            android.content.Context r10 = r8.mContext
            java.lang.String r0 = "mContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            java.lang.String r3 = "study_album"
            r4 = 0
            r5 = 4
            com.oplus.aiunit.core.data.DetectData r10 = com.oplus.aiunit.toolkits.AISettings.getDetectData$default(r10, r3, r4, r5, r4)
            int r10 = r10.getState()
            r3 = 1
            r6 = 0
            if (r10 == 0) goto L_0x005d
            r7 = 6
            if (r10 == r7) goto L_0x0057
            com.oplus.aiunit.vision.sfl r10 = r8.b
            if (r10 != 0) goto L_0x0039
            com.oplus.aiunit.vision.sfl r10 = new com.oplus.aiunit.vision.sfl
            android.content.Context r7 = r8.mContext
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            r10.<init>(r7)
            r8.b = r10
        L_0x0039:
            com.oplus.aiunit.vision.sfl r10 = r8.b
            if (r10 == 0) goto L_0x0040
            java.lang.String r10 = r10.b
            goto L_0x0041
        L_0x0040:
            r10 = r4
        L_0x0041:
            if (r10 == 0) goto L_0x004c
            int r10 = r10.length()
            if (r10 != 0) goto L_0x004a
            goto L_0x004c
        L_0x004a:
            r10 = r6
            goto L_0x004d
        L_0x004c:
            r10 = r3
        L_0x004d:
            if (r10 == 0) goto L_0x0055
            com.oplus.aiunit.vision.zfl r10 = com.oplus.aiunit.vision.zfl.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r10)
            goto L_0x0062
        L_0x0055:
            r10 = r3
            goto L_0x0063
        L_0x0057:
            com.oplus.aiunit.vision.xfl r10 = com.oplus.aiunit.vision.xfl.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r10)
            goto L_0x0062
        L_0x005d:
            com.oplus.aiunit.vision.yfl r10 = com.oplus.aiunit.vision.yfl.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r10)
        L_0x0062:
            r10 = r6
        L_0x0063:
            if (r10 != 0) goto L_0x0078
            com.oplus.aiunit.vision.vfl$k r10 = com.oplus.aiunit.vision.vfl.k.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r10)
            r8.j()
            android.content.Context r8 = r8.mContext
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            java.lang.String r10 = "StudyScanner_Init"
            com.oplus.aiunit.vision.sej.d(r8, r9, r10)
            return
        L_0x0078:
            com.oplus.aiunit.vision.cgl r10 = com.oplus.aiunit.vision.cgl.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r1, r2, r10)
            android.content.Context r10 = r8.f11240a
            boolean r10 = com.oplus.aiunit.vision.an8.i(r10, r3, r6)
            if (r10 == 0) goto L_0x00bc
            boolean r10 = r8.isInterrupt()
            if (r10 != 0) goto L_0x00bc
            kotlin.Result$Companion r10 = kotlin.Result.Companion     // Catch: all -> 0x00a3
            boolean r9 = r8.i(r9)     // Catch: all -> 0x00a3
            if (r9 != 0) goto L_0x0099
            com.oplus.aiunit.vision.dgl r9 = com.oplus.aiunit.vision.dgl.INSTANCE     // Catch: all -> 0x00a3
            com.oplus.aiunit.vision.kg8.H(r1, r2, r9)     // Catch: all -> 0x00a3
            goto L_0x00bf
        L_0x0099:
            r8.f()     // Catch: all -> 0x00a3
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00a3
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)     // Catch: all -> 0x00a3
            goto L_0x00ae
        L_0x00a3:
            r9 = move-exception
            kotlin.Result$Companion r10 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)
        L_0x00ae:
            java.lang.Throwable r9 = kotlin.Result.m102exceptionOrNullimpl(r9)
            if (r9 == 0) goto L_0x00bc
            com.oplus.aiunit.vision.egl r10 = new com.oplus.aiunit.vision.egl
            r10.<init>(r9)
            com.oplus.aiunit.vision.kg8.s(r1, r2, r4, r10, r5)
        L_0x00bc:
            r8.j()
        L_0x00bf:
            com.oplus.aiunit.vision.vfl$l r8 = com.oplus.aiunit.vision.vfl.l.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vfl.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return true;
    }
}
