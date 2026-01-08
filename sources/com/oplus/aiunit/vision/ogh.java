package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.rgh;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PoiScanner.kt */
/* loaded from: classes9.dex */
public final class ogh extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final kgh f8039a;
    public final rgh b;
    public final AtomicBoolean c = new AtomicBoolean(false);

    /* compiled from: PoiScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ v3d $event;
        final /* synthetic */ boolean $reachThreshold;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(v3d v3d, boolean z) {
            super(0);
            this.$event = v3d;
            this.$reachThreshold = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMonitorRecord, event = " + this.$event + ", reachThreshold = " + this.$reachThreshold;
        }
    }

    /* compiled from: PoiScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $triggerType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$triggerType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, start scan poi triggerType:" + this.$triggerType;
        }
    }

    /* compiled from: PoiScanner.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, poi scan cancel";
        }
    }

    /* compiled from: PoiScanner.kt */
    @SourceDebugExtension({"SMAP\nPoiScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PoiScanner.kt\ncom/oplus/gallery/framework/abilities/scan/poi/PoiScanner$poiUpdateJob$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n3792#2:141\n4307#2,2:142\n1549#3:144\n1620#3,3:145\n*S KotlinDebug\n*F\n+ 1 PoiScanner.kt\ncom/oplus/gallery/framework/abilities/scan/poi/PoiScanner$poiUpdateJob$1\n*L\n56#1:141\n56#1:142,2\n56#1:144\n56#1:145,3\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d implements rgh.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ogh f8040a;

        public d(ogh ogh) {
            this.f8040a = ogh;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r4v10 */
        @Override // com.oplus.aiunit.vision.rgh.b
        public final void a() {
            GalleryApplication galleryApplication;
            Object obj;
            ogh ogh = this.f8040a;
            int e = ogh.f8039a.e();
            ogh.f8039a.getClass();
            if (e != bq4.f("poi_scanned_version", 0)) {
                kgh kgh = ogh.f8039a;
                int e2 = kgh.e();
                Context applicationContext = kgh.j.getApplicationContext();
                Throwable th = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj = galleryApplication.a(m7a.class);
                } else {
                    obj = th;
                }
                m7a m7a = (m7a) obj;
                if (m7a != null) {
                    try {
                        m7a.z1(e2, "poi_scanned_version");
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } finally {
                            AutoCloseableKt.closeFinally(m7a, th2);
                        }
                    }
                }
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x001e  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0023  */
        @Override // com.oplus.aiunit.vision.rgh.b
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.List<java.io.File> b() {
            /*
                r8 = this;
                com.oplus.aiunit.vision.ogh r8 = r8.f8040a
                com.oplus.aiunit.vision.kgh r8 = r8.f8039a
                com.oplus.aiunit.vision.tt7 r8 = r8.f()
                com.oplus.aiunit.vision.tt7[] r8 = r8.u()
                r0 = 0
                r1 = 1
                if (r8 == 0) goto L_0x001b
                int r2 = r8.length
                if (r2 != 0) goto L_0x0015
                r2 = r1
                goto L_0x0016
            L_0x0015:
                r2 = r0
            L_0x0016:
                if (r2 == 0) goto L_0x0019
                goto L_0x001b
            L_0x0019:
                r2 = r0
                goto L_0x001c
            L_0x001b:
                r2 = r1
            L_0x001c:
                if (r2 == 0) goto L_0x0023
                java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
                return r8
            L_0x0023:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                int r3 = r8.length
                r4 = r0
            L_0x002d:
                if (r4 >= r3) goto L_0x004e
                r5 = r8[r4]
                java.lang.String r6 = r5.j()
                java.lang.String r7 = "config.json"
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
                if (r6 != 0) goto L_0x0045
                boolean r6 = r5.e()
                if (r6 == 0) goto L_0x0045
                r6 = r1
                goto L_0x0046
            L_0x0045:
                r6 = r0
            L_0x0046:
                if (r6 == 0) goto L_0x004b
                r2.add(r5)
            L_0x004b:
                int r4 = r4 + 1
                goto L_0x002d
            L_0x004e:
                java.util.ArrayList r8 = new java.util.ArrayList
                int r0 = kotlin.collections.CollectionsKt.h(r2)
                r8.<init>(r0)
                java.util.Iterator r0 = r2.iterator()
            L_0x005b:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L_0x006d
                java.lang.Object r1 = r0.next()
                com.oplus.aiunit.vision.tt7 r1 = (com.oplus.aiunit.vision.tt7) r1
                java.io.File r1 = r1.b
                r8.add(r1)
                goto L_0x005b
            L_0x006d:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ogh.d.b():java.util.List");
        }
    }

    /* compiled from: PoiScanner.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ vej $scanTrackInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(vej vej) {
            super(0);
            this.$scanTrackInfo = vej;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "trackPoiScan, recordItem = " + this.$scanTrackInfo;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ogh(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8039a = new kgh(context);
        this.b = new rgh(context, new d(this));
    }

    public final void b(v3d v3d, boolean z) {
        rgh rgh = this.b;
        int reasonType = getReasonType(false, rgh.l, Integer.MAX_VALUE);
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_monitor", String.valueOf(z));
        linkedHashMap.put("scan_unsolved_gps_count", String.valueOf(rgh.l));
        linkedHashMap.put("scan_poi_cache_count", String.valueOf(rgh.k));
        linkedHashMap.put("scan_poi_cloud_count", String.valueOf(0));
        vej generateScanTrackItem = generateScanTrackItem("PoiScanner", endNativeHeapSize, reasonType, linkedHashMap);
        kg8.H("GalleryScan.PoiScanner", 3, new e(generateScanTrackItem));
        Intrinsics.checkNotNull(generateScanTrackItem);
        sej.b(generateScanTrackItem);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 1048576;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "PoiScanner";
    }

    @Override // com.oplus.aiunit.vision.vm8, com.oplus.aiunit.vision.rda
    public final void onMonitorRecord(v3d v3d, boolean z) {
        Intrinsics.checkNotNullParameter(v3d, NotificationCompat.CATEGORY_EVENT);
        super.onMonitorRecord(v3d, z);
        markConditionsOnStartScan();
        kg8.H("GalleryScan.PoiScanner", 3, new a(v3d, z));
        b(v3d, true);
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:85:0x0224 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0210, code lost:
        if (r10 != null) goto L_0x0212;
     */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x02da A[LOOP:4: B:106:0x02d4->B:108:0x02da, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02f4  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0312  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x033b  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x03aa  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x03b4  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0408  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x04cb  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x04d0  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x04dc  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x04f7  */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x0345 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0259 A[LOOP:2: B:91:0x0253->B:93:0x0259, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0290  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.vm8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScan(int r25, com.oplus.aiunit.vision.aej r26) {
        /*
        // Method dump skipped, instructions count: 1335
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ogh.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return false;
    }
}
