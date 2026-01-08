package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.tg2;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MultiModalScanner.kt */
@SourceDebugExtension({"SMAP\nMultiModalScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiModalScanner.kt\ncom/oplus/gallery/framework/abilities/scan/multimodal/MultiModalScanner\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,678:1\n81#2:679\n81#2:681\n81#2:682\n81#2:683\n81#2:702\n81#2:703\n81#2:704\n81#2:724\n81#2:725\n29#3:680\n1549#4:684\n1620#4,3:685\n766#4:688\n857#4,2:689\n766#4:691\n857#4,2:692\n766#4:694\n857#4,2:695\n1855#4,2:697\n766#4:699\n857#4,2:700\n766#4:705\n857#4,2:706\n1549#4:708\n1620#4,3:709\n766#4:712\n857#4,2:713\n1549#4:715\n1620#4,3:716\n1855#4,2:719\n1855#4:721\n1856#4:723\n1#5:722\n*S KotlinDebug\n*F\n+ 1 MultiModalScanner.kt\ncom/oplus/gallery/framework/abilities/scan/multimodal/MultiModalScanner\n*L\n127#1:679\n145#1:681\n249#1:682\n263#1:683\n360#1:702\n369#1:703\n382#1:704\n609#1:724\n620#1:725\n145#1:680\n272#1:684\n272#1:685,3\n283#1:688\n283#1:689,2\n298#1:691\n298#1:692,2\n319#1:694\n319#1:695,2\n328#1:697,2\n339#1:699\n339#1:700,2\n386#1:705\n386#1:706,2\n388#1:708\n388#1:709,3\n402#1:712\n402#1:713,2\n437#1:715\n437#1:716,3\n450#1:719,2\n548#1:721\n548#1:723\n*E\n"})
/* loaded from: classes9.dex */
public final class ncd extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7538a;
    public int b;
    public int c;
    public long f;
    public long g;
    public long h;
    public boolean j;
    public boolean k;
    public List<xbd> d = new ArrayList();
    public ArrayList e = new ArrayList();
    public boolean i = true;

    /* compiled from: MultiModalScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<List<Long>> $bigPicturePreviewData;
        final /* synthetic */ Ref.ObjectRef<List<Long>> $lastData;
        final /* synthetic */ List<Long> $partNotChargingScanData;
        final /* synthetic */ HashSet<xbd> $result;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(HashSet<xbd> hashSet, List<Long> list, Ref.ObjectRef<List<Long>> objectRef, Ref.ObjectRef<List<Long>> objectRef2, long j) {
            super(0);
            this.$result = hashSet;
            this.$partNotChargingScanData = list;
            this.$bigPicturePreviewData = objectRef;
            this.$lastData = objectRef2;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getPartNotChargingScanData, result = ");
            sb.append(this.$result.size());
            sb.append(", partNotChargingScanData = ");
            nd5.a(this.$partNotChargingScanData, sb, ", bigPicturePreviewData = ");
            nd5.a(this.$bigPicturePreviewData.element, sb, ", lastData = ");
            nd5.a(this.$lastData.element, sb, ", cost time = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: MultiModalScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isExecuteAndesSearch;
        final /* synthetic */ ncd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ncd ncd, boolean z) {
            super(0);
            this.this$0 = ncd;
            this.$isExecuteAndesSearch = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "runTaskIsNeedCharging, runTaskIsNeedCharging = " + this.this$0.i + ", isExecuteAndesSearch = " + this.$isExecuteAndesSearch + ", allScanNotCharging = " + this.this$0.j + ", partScanNotCharging =  " + this.this$0.k;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ncd(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7538a = context;
    }

    public final void a(uda uda, List list, HashMap hashMap, boolean z) {
        m7a m7a;
        int i;
        long j;
        ArrayList<qlc> arrayList;
        Iterator it;
        boolean z2;
        qlc qlc;
        Unit unit;
        boolean z3;
        HashMap hashMap2 = hashMap;
        ArrayList arrayList2 = new ArrayList();
        while (list.size() > 0 && isAllowContinueScan(this.b, 5000, this.i)) {
            long currentTimeMillis = System.currentTimeMillis();
            int i2 = 30;
            if (list.size() < 30) {
                i2 = list.size();
            }
            ArrayList arrayList3 = new ArrayList();
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                arrayList3.add(list.remove(0));
            }
            ArrayList arrayList4 = new ArrayList();
            Intrinsics.checkNotNull(arrayList3, "null cannot be cast to non-null type kotlin.collections.List<com.oplus.gallery.business_lib.bean.BaseImageInfo>");
            ArrayList<qlc> e = ws8.e(arrayList3);
            ra3.b(e, new StringBuilder("processImage, mediaItems.size = "), "GalleryScan.MultiModalScanner", null);
            this.g = 0;
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                xbd xbd = (xbd) it2.next();
                if (!isInterrupt()) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    String a2 = que.b.a(xbd.f);
                    if (hashMap2.containsKey(xbd.f)) {
                        String str = xbd.f;
                        it = it2;
                        Intrinsics.checkNotNullExpressionValue(str, "mFilePath");
                        z2 = ((Boolean) MapsKt.getValue(hashMap2, str)).booleanValue();
                        kg8.e("GalleryScan.MultiModalScanner", "processImage, mFilePath[ " + a2 + " ], hasFace = " + z2, null);
                    } else {
                        it = it2;
                        kg8.e("GalleryScan.MultiModalScanner", "processImage, mFilePath[ " + a2 + " ] is not in faceStatusMap", null);
                        z2 = false;
                    }
                    Intrinsics.checkNotNull(e);
                    Iterator<qlc> it3 = e.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            j = currentTimeMillis;
                            arrayList = e;
                            qlc = null;
                            break;
                        }
                        qlc = it3.next();
                        arrayList = e;
                        j = currentTimeMillis;
                        if (((long) qlc.z()) == xbd.f2950a) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            break;
                        }
                        e = arrayList;
                        it3 = it3;
                        currentTimeMillis = j;
                    }
                    long currentTimeMillis3 = System.currentTimeMillis();
                    Bitmap thumbnail = getThumbnail(qlc);
                    this.f = (System.currentTimeMillis() - currentTimeMillis3) + this.f;
                    if (bi8.T()) {
                        this.g = (System.currentTimeMillis() - currentTimeMillis3) + this.g;
                        xn.c(currentTimeMillis3, new StringBuilder("convertImageToVector multimodalScan costTime getThumbTime:"), "GalleryScan.MultiModalScanner", null);
                    }
                    long currentTimeMillis4 = System.currentTimeMillis();
                    if (thumbnail != null) {
                        Intrinsics.checkNotNull(thumbnail);
                        if (uda.B0(xbd.f2950a, thumbnail, z2)) {
                            xbd.m = 1;
                        } else {
                            xbd.m = 2;
                            kg8.s("GalleryScan.MultiModalScanner", 3, null, new mcd(xbd), 4);
                        }
                        thumbnail.recycle();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        if3.b("processImage, bitmap is null, filePath = ", a2, "GalleryScan.MultiModalScanner", null);
                        xbd.m = 2;
                    }
                    this.h = (System.currentTimeMillis() - currentTimeMillis4) + this.h;
                    if (bi8.T()) {
                        xn.c(currentTimeMillis4, new StringBuilder("convertImageToVector multimodalScan costTime processTime:"), "GalleryScan.MultiModalScanner", null);
                    }
                    this.mScanImageCount++;
                    if (bi8.T()) {
                        xn.c(currentTimeMillis2, new StringBuilder("convertImageToVector multimodalScan costTime oneScanTime:"), "GalleryScan.MultiModalScanner", null);
                    }
                } else {
                    j = currentTimeMillis;
                    arrayList = e;
                    it = it2;
                    xbd.m = i3;
                }
                arrayList4.add(xbd);
                i3 = 0;
                hashMap2 = hashMap;
                it2 = it;
                e = arrayList;
                currentTimeMillis = j;
            }
            boolean w = uda.w();
            StringBuilder a3 = ddo.a("doScan, flushResult = ", w, ", convertResultList = ");
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                arrayList5.add(Integer.valueOf(((xbd) it4.next()).m));
            }
            a3.append(arrayList5);
            kg8.e("GalleryScan.MultiModalScanner", a3.toString(), null);
            if (w) {
                long currentTimeMillis5 = System.currentTimeMillis();
                if (z) {
                    lcd lcd = lcd.f6707a;
                    String o = uda.o();
                    lcd.getClass();
                    Intrinsics.checkNotNullParameter(o, "version");
                    if (!arrayList4.isEmpty()) {
                        tg2.a aVar = new tg2.a();
                        aVar.f6623a = 0;
                        aVar.b = 34;
                        aVar.f = new s7a(arrayList4, o) { // from class: com.oplus.aiunit.vision.jcd

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ List f5836a;
                            public final /* synthetic */ String b;

                            {
                                this.f5836a = r1;
                                this.b = r2;
                            }

                            @Override // com.oplus.aiunit.vision.s7a
                            public final Object convert(Object obj) {
                                Void r9 = (Void) obj;
                                String str2 = this.b;
                                ArrayList b2 = vk4.b(str2, "$version");
                                List list2 = this.f5836a;
                                int size = list2.size();
                                for (int i5 = 0; i5 < size; i5++) {
                                    cq1 cq1 = (cq1) list2.get(i5);
                                    if (cq1.m != 0) {
                                        ContentValues contentValues = new ContentValues();
                                        contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(cq1.b));
                                        contentValues.put("local_media_table_id", Long.valueOf(cq1.f2950a));
                                        contentValues.put("_data", cq1.f);
                                        contentValues.put("media_type", Integer.valueOf(cq1.c));
                                        contentValues.put("invalid", Boolean.valueOf(cq1.g));
                                        contentValues.put("is_recycled", Boolean.valueOf(cq1.h));
                                        contentValues.put("version", str2);
                                        contentValues.put("scan_state", Integer.valueOf(cq1.m));
                                        contentValues.put("datetaken", Long.valueOf(cq1.e));
                                        b2.add(contentValues);
                                    }
                                }
                                return (ContentValues[]) b2.toArray(new ContentValues[0]);
                            }
                        };
                        new tg2(aVar).a();
                    }
                } else {
                    h(uda.o(), arrayList4);
                }
                if (bi8.T()) {
                    wy5.a(currentTimeMillis5, new StringBuilder("doScan multimodalScan costTime dbCostTime:"), "ms", "GalleryScan.MultiModalScanner", null);
                }
            }
            Iterator it5 = arrayList4.iterator();
            while (it5.hasNext()) {
                xbd xbd2 = (xbd) it5.next();
                if (xbd2.m == 0) {
                    arrayList2.add(xbd2);
                }
            }
            int size = arrayList3.size();
            boolean c = qz1.c(false);
            Context context = this.f7538a;
            if (!c) {
                an8.v(this.mContext);
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
                m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
                if (m7a != null) {
                    try {
                        Integer d4 = m7a.d4(0, "scan_count_24h");
                        if (d4 != null) {
                            i = d4.intValue();
                        } else {
                            i = 0;
                        }
                        int i5 = i + size;
                        this.b = i5;
                        m7a.z1(i5, "scan_count_24h");
                        Unit unit2 = Unit.INSTANCE;
                        th = null;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            if (at8.i) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
                m7a = (m7a) ((GalleryApplication) applicationContext).a(m7a.class);
                if (m7a != null) {
                    int i6 = 0;
                    try {
                        Integer d42 = m7a.d4(0, "scan_count_all");
                        if (d42 != null) {
                            i6 = d42.intValue();
                        }
                        int i7 = i6 + size;
                        m7a.z1(i7, "scan_count_all");
                        at8.b(this.mContext, "GalleryScan.MultiModalScanner", (long) this.b, (long) i7);
                        Unit unit3 = Unit.INSTANCE;
                        th = null;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            this.c = arrayList3.size() + this.c;
            int size2 = arrayList4.size();
            if (size2 > 0) {
                long currentTimeMillis6 = System.currentTimeMillis() - currentTimeMillis;
                StringBuilder sb = new StringBuilder("doScan multimodalScan costTime batchTotalTime:");
                sb.append(currentTimeMillis6);
                sb.append(", batchTotalCount:");
                sb.append(size2);
                sb.append(", scannedTotalCount:");
                sb.append(this.c);
                sb.append(", perItemTime:");
                float f = (float) size2;
                sb.append(((float) currentTimeMillis6) / f);
                sb.append("ms,perItemGetThumbTime:");
                sb.append(((float) this.g) / f);
                sb.append("ms");
                kg8.e("GalleryScan.MultiModalScanner", sb.toString(), null);
            }
            if (!isInterrupt()) {
                sleep(200);
            }
            bindSmallCore();
            hashMap2 = hashMap;
        }
    }

    public final List<xbd> b() {
        ArrayList<cq1> l = ws8.l(this.mContext);
        Intrinsics.checkNotNullExpressionValue(l, "getAllImageFromFileTable(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(l, 10));
        Iterator<cq1> it = l.iterator();
        while (it.hasNext()) {
            cq1 next = it.next();
            Intrinsics.checkNotNull(next);
            xbd xbd = new xbd();
            xbd.f2950a = next.f2950a;
            xbd.b = next.b;
            xbd.c = next.c;
            xbd.d = next.d;
            xbd.e = next.e;
            xbd.f = next.f;
            xbd.g = next.g;
            xbd.h = next.h;
            xbd.i = next.i;
            xbd.j = next.j;
            xbd.k = next.k;
            xbd.l = next.l;
            xbd.m = next.m;
            arrayList.add(xbd);
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final List<xbd> c() {
        boolean z;
        HashMap d = ym8.d(this.d);
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = ((xbd) obj).f;
            Intrinsics.checkNotNullExpressionValue(str, "mFilePath");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (d.get(lowerCase) == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList2.add(obj);
            }
        }
        List<xbd> mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
        StringBuilder sb = new StringBuilder("getNeedDeleteList, allImageList.size = ");
        nd5.a(this.d, sb, ", lastScannedImageList.size = ");
        sb.append(this.e.size());
        sb.append(", needDeleteList.size = ");
        sb.append(mutableList.size());
        kg8.e("GalleryScan.MultiModalScanner", sb.toString(), null);
        return mutableList;
    }

    public final List<xbd> d(uda uda) {
        boolean z;
        boolean z2;
        boolean z3 = !uda.f();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.e;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (true) {
            boolean z4 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            xbd xbd = (xbd) next;
            if (xbd.c == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && uda.v(xbd.o) && z3) {
                z4 = true;
            }
            if (z4) {
                arrayList3.add(next);
            }
        }
        List<xbd> mutableList = CollectionsKt.toMutableList((Collection) arrayList3);
        if (z3) {
            for (xbd xbd2 : mutableList) {
                xbd2.m = 3;
            }
            h(null, mutableList);
        }
        ArrayList arrayList4 = this.e;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList4) {
            if (((xbd) obj).m == 3) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList5.add(obj);
            }
        }
        arrayList.addAll(arrayList5);
        arrayList.addAll(mutableList);
        kg8.e("GalleryScan.MultiModalScanner", "getNeedReScanList, notDataValid = " + z3 + ", lastScannedImageList.size = " + this.e.size() + ", stateNeedRescanList.size = " + arrayList5.size() + ", notDataValidList.size = " + mutableList.size() + ", result.size = " + CollectionsKt.toMutableList((Collection) CollectionsKt.toMutableSet(arrayList)).size(), null);
        return CollectionsKt.toMutableList((Collection) CollectionsKt.toMutableSet(arrayList));
    }

    public final List<xbd> e() {
        boolean z;
        HashMap d = ym8.d(this.e);
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.d) {
            xbd xbd = (xbd) obj;
            String str = xbd.f;
            Intrinsics.checkNotNullExpressionValue(str, "mFilePath");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolean z2 = false;
            if (d.get(lowerCase) == null) {
                if (xbd.c == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    z2 = true;
                }
            }
            if (z2) {
                arrayList.add(obj);
            }
        }
        List<xbd> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        StringBuilder sb = new StringBuilder("getNeedScanMediaItemList, allImageList.size = ");
        nd5.a(this.d, sb, ", lastScannedImageList.size = ");
        sb.append(this.e.size());
        sb.append(",  needScanImageList.size = ");
        sb.append(mutableList.size());
        kg8.e("GalleryScan.MultiModalScanner", sb.toString(), null);
        return mutableList;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.List, T] */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.util.ArrayList] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01c1 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0181 A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.xbd> f() {
        /*
        // Method dump skipped, instructions count: 475
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ncd.f():java.util.List");
    }

    public final void g(uda uda, List<xbd> list) {
        Object obj;
        ArrayList<Long> t = uda.t(list);
        kg8.e("GalleryScan.MultiModalScanner", "handleDelete, successDeleteList.size = " + t.size(), null);
        lcd.f6707a.getClass();
        if (t.isEmpty()) {
            kg8.e("MultiModalScanProviderHelper", "deleteMultiModalScanData, localMediaTableIds is empty!", null);
        } else {
            try {
                Result.Companion companion = Result.Companion;
                StringBuilder sb = new StringBuilder();
                sb.append("local_media_table_id IN (");
                for (Long l : t) {
                    sb.append(l);
                    sb.append(",");
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(")");
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 0;
                aVar.b = 34;
                aVar.f = sb.toString();
                obj = Result.m99constructorimpl(Integer.valueOf(j35.b.b(new ld5(aVar))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                n4c.b(r4, new StringBuilder("deleteMultiModalScanData, throwable = "), "MultiModalScanProviderHelper", null);
            }
        }
        bindSmallCore();
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 1024;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "MultiModalScanner";
    }

    public final void h(String str, List list) {
        lcd.f6707a.getClass();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                cq1 cq1 = (cq1) list.get(i);
                if (cq1.m != 0) {
                    h6n.a aVar = new h6n.a();
                    aVar.f6623a = 0;
                    aVar.b = 34;
                    aVar.e.put("no-notify", "1");
                    aVar.g = "local_media_table_id = ? ";
                    aVar.h = new String[]{String.valueOf(cq1.f2950a)};
                    aVar.f = new s7a(cq1, str) { // from class: com.oplus.aiunit.vision.icd

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ String f5445a;
                        public final /* synthetic */ cq1 b;

                        {
                            this.f5445a = r2;
                            this.b = r1;
                        }

                        @Override // com.oplus.aiunit.vision.s7a
                        public final Object convert(Object obj) {
                            boolean z;
                            Void r5 = (Void) obj;
                            cq1 cq12 = this.b;
                            Intrinsics.checkNotNullParameter(cq12, "$curImageInfo");
                            ContentValues contentValues = new ContentValues();
                            String str2 = this.f5445a;
                            boolean z2 = false;
                            if (str2 != null) {
                                if (str2.length() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    z2 = true;
                                }
                            }
                            if (z2) {
                                contentValues.put("version", str2);
                            }
                            contentValues.put("scan_state", Integer.valueOf(cq12.m));
                            return contentValues;
                        }
                    };
                    new h6n(aVar).a();
                }
            }
            u7n.b(null, 34, 0);
        }
        bindSmallCore();
    }

    public final void i() {
        Context context = this.f7538a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        m7a m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
        if (m7a != null) {
            try {
                m7a.d0("big_picture_preview_items", "");
                Unit unit = Unit.INSTANCE;
                th = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(m7a, th);
                }
            }
        }
    }

    public final void j() {
        Context context = this.f7538a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        m7a m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
        if (m7a != null) {
            try {
                m7a.w2("is_execute_andes_search", false);
                Unit unit = Unit.INSTANCE;
                th = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(m7a, th);
                }
            }
        }
    }

    public final void k(boolean z) {
        Context context = this.f7538a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        m7a m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
        if (m7a != null) {
            try {
                m7a.w2("ability_is_support_multimodal", z);
                Unit unit = Unit.INSTANCE;
                th = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(m7a, th);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final void onScan(int i, aej aej) {
        boolean z;
        int i2;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        int i3;
        Intrinsics.checkNotNullParameter(aej, "config");
        kg8.K("GalleryScan.MultiModalScanner", "onScan, start scan multimodal triggerType = " + i, null);
        super.onScan(i, aej);
        kg8.e("GalleryScan.MultiModalScanner", "scanData, start, scanTriggerType is " + i, null);
        markConditionsOnStartScan();
        Context context = this.f7538a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        m7a m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
        if (m7a != null) {
            try {
                Boolean l6 = m7a.l6("first_scan", true);
                if (l6 != null) {
                    z = l6.booleanValue();
                } else {
                    z = true;
                }
                this.mIsFirstScan = z;
                if (z) {
                    m7a.w2("first_scan", false);
                }
                Integer d4 = m7a.d4(0, "scan_count_24h");
                if (d4 != null) {
                    i2 = d4.intValue();
                } else {
                    i2 = 0;
                }
                this.b = i2;
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(m7a, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(m7a, th);
                    throw th2;
                }
            }
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(uda.class);
        } else {
            autoCloseable = null;
        }
        uda uda = (uda) autoCloseable;
        if (uda != null) {
            try {
                if (uda.isDownloading()) {
                    kg8.o("GalleryScan.MultiModalScanner", "scanData, multiModalAbility is downloading, return", null);
                    k(false);
                    kg8.e("GalleryScan.MultiModalScanner", "scanData, finally, release and set multiModalAbility is scanning to false", null);
                    uda.release();
                    uda.l();
                    AutoCloseableKt.closeFinally(uda, null);
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    uda.l();
                    List<xbd> b2 = b();
                    this.d = b2;
                    if (b2.isEmpty()) {
                        kg8.K("GalleryScan.MultiModalScanner", "scanData, allImageList is empty", null);
                        kg8.e("GalleryScan.MultiModalScanner", "scanData, finally, release and set multiModalAbility is scanning to false", null);
                        uda.release();
                        uda.l();
                        AutoCloseableKt.closeFinally(uda, null);
                    } else {
                        HashMap j = yn8.j();
                        if (!uda.t7()) {
                            kg8.o("GalleryScan.MultiModalScanner", "scanData, init multi modal engine fail, return", null);
                            k(false);
                            kg8.e("GalleryScan.MultiModalScanner", "scanData, finally, release and set multiModalAbility is scanning to false", null);
                            uda.release();
                            uda.l();
                            AutoCloseableKt.closeFinally(uda, null);
                        } else {
                            if (uda.A()) {
                                boolean z2 = uda.z();
                                if (z2) {
                                    ld5.a aVar = new ld5.a();
                                    aVar.f6623a = 0;
                                    aVar.b = 34;
                                    Integer a2 = new ld5(aVar).a();
                                    Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
                                    i3 = a2.intValue();
                                } else {
                                    i3 = 0;
                                }
                                kg8.b("GalleryScan.MultiModalScanner", 3, "scanData, model change need clear db. removeStatus: " + z2 + ", delCount: " + i3);
                            }
                            k(true);
                            this.c = 0;
                            this.f = 0;
                            this.h = 0;
                            lcd.f6707a.getClass();
                            this.e = lcd.a();
                            List<xbd> e = e();
                            List<xbd> d = d(uda);
                            if (!e.isEmpty() || !d.isEmpty()) {
                                if (qz1.c(false) || this.j) {
                                    a(uda, e, j, true);
                                    a(uda, d, j, false);
                                }
                                if (this.k) {
                                    a(uda, f(), j, true);
                                    i();
                                }
                                j();
                                g(uda, c());
                                updateLastScanTime();
                                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                                if (this.c > 0) {
                                    kg8.K("GalleryScan.MultiModalScanner", "scanData, multimodalScan costTime total: " + currentTimeMillis2 + " ms, scannedTotalCount:" + this.c + ", perItemScanTime:" + (((float) currentTimeMillis2) / ((float) this.c)) + "ms,getThumbTotalTime:" + this.f + ", perItemGetThumbTime:" + (((float) this.f) / ((float) this.c)) + "ms,processTotalTime:" + this.h + ", perItemProcessTime:" + (((float) this.h) / ((float) this.c)) + "ms", null);
                                } else {
                                    kg8.K("GalleryScan.MultiModalScanner", "scanData, scannedTotalCount:" + this.c, null);
                                }
                                kg8.e("GalleryScan.MultiModalScanner", "scanData, finally, release and set multiModalAbility is scanning to false", null);
                                uda.release();
                                uda.l();
                                Unit unit2 = Unit.INSTANCE;
                                AutoCloseableKt.closeFinally(uda, null);
                            } else {
                                kg8.K("GalleryScan.MultiModalScanner", "scanData, needScanMediaList,needOnlyUpdateDbMediaList and needRescanList is empty", null);
                                j();
                                i();
                                updateLastScanTime();
                                kg8.e("GalleryScan.MultiModalScanner", "scanData, finally, release and set multiModalAbility is scanning to false", null);
                                uda.release();
                                uda.l();
                                AutoCloseableKt.closeFinally(uda, null);
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AutoCloseableKt.closeFinally(uda, th3);
                    throw th4;
                }
            }
        }
        kg8.K("GalleryScan.MultiModalScanner", "onScan, multimodal scan end", null);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        boolean z;
        boolean z2;
        boolean z3;
        Context context = this.f7538a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        m7a m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
        if (m7a != null) {
            try {
                boolean z4 = false;
                Boolean l6 = m7a.l6("is_execute_andes_search", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                } else {
                    z = false;
                }
                String R6 = m7a.R6("big_picture_preview_items", "");
                if (R6 == null) {
                    R6 = "";
                }
                if (System.currentTimeMillis() - getLastScanTime() <= TextUtil.ONE_DAY || !z) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                this.j = z2;
                if (Intrinsics.areEqual(R6, "") && !z) {
                    z3 = false;
                    this.k = z3;
                    if (!this.j && !z3) {
                        z4 = true;
                    }
                    this.i = z4;
                    kg8.c("GalleryScan.MultiModalScanner", 3, new b(this, z));
                    Unit unit = Unit.INSTANCE;
                    th = null;
                }
                z3 = true;
                this.k = z3;
                if (!this.j) {
                    z4 = true;
                }
                this.i = z4;
                kg8.c("GalleryScan.MultiModalScanner", 3, new b(this, z));
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return this.i;
    }
}
