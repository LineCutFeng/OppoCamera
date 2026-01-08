package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.jtd;
import com.oplus.aiunit.vision.ld5;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrEmbeddingScanner.kt */
@SourceDebugExtension({"SMAP\nOcrEmbeddingScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrEmbeddingScanner.kt\ncom/oplus/gallery/framework/abilities/scan/ocr/OcrEmbeddingScanner\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,549:1\n29#2:550\n81#3:551\n81#3:552\n81#3:553\n81#3:576\n81#3:577\n215#4,2:554\n1855#5,2:556\n766#5:558\n857#5,2:559\n766#5:561\n857#5,2:562\n766#5:564\n857#5,2:565\n1855#5,2:567\n766#5:569\n857#5,2:570\n1855#5,2:572\n1855#5,2:574\n*S KotlinDebug\n*F\n+ 1 OcrEmbeddingScanner.kt\ncom/oplus/gallery/framework/abilities/scan/ocr/OcrEmbeddingScanner\n*L\n113#1:550\n113#1:551\n174#1:552\n187#1:553\n488#1:576\n499#1:577\n204#1:554,2\n224#1:556,2\n241#1:558\n241#1:559,2\n256#1:561\n256#1:562,2\n277#1:564\n277#1:565,2\n286#1:567,2\n297#1:569\n297#1:570,2\n352#1:572,2\n396#1:574,2\n*E\n"})
/* loaded from: classes9.dex */
public final class eud extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3853a;
    public int b;
    public int c;
    public HashMap d = new LinkedHashMap();
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public long g;

    /* compiled from: OcrEmbeddingScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<jtd> $needDeleteList;
        final /* synthetic */ eud this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(eud eud, List<jtd> list) {
            super(0);
            this.this$0 = eud;
            this.$needDeleteList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getNeedDeleteList, allImageList.size = ");
            u4c.b(this.this$0.e, sb, ", lastScannedImageList.size = ");
            u4c.b(this.this$0.f, sb, ", needDeleteList.size = ");
            return dic.a(this.$needDeleteList, sb);
        }
    }

    /* compiled from: OcrEmbeddingScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<jtd> $needRescanList;
        final /* synthetic */ boolean $notDataValid;
        final /* synthetic */ List<jtd> $notDataValidList;
        final /* synthetic */ List<jtd> $stateNeedRescanList;
        final /* synthetic */ eud this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, eud eud, List<jtd> list, List<jtd> list2, List<jtd> list3) {
            super(0);
            this.$notDataValid = z;
            this.this$0 = eud;
            this.$stateNeedRescanList = list;
            this.$notDataValidList = list2;
            this.$needRescanList = list3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getNeedReScanList, notDataValid = ");
            sb.append(this.$notDataValid);
            sb.append(", lastScannedImageList.size = ");
            u4c.b(this.this$0.f, sb, ", stateNeedRescanList.size = ");
            nd5.a(this.$stateNeedRescanList, sb, ", notDataValidList.size = ");
            nd5.a(this.$notDataValidList, sb, ", result.size = ");
            sb.append(CollectionsKt.toMutableList((Collection) CollectionsKt.toMutableSet(this.$needRescanList)).size());
            return sb.toString();
        }
    }

    /* compiled from: OcrEmbeddingScanner.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ List<jtd> $needScanImageList;
        final /* synthetic */ eud this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(eud eud, List<jtd> list) {
            super(0);
            this.this$0 = eud;
            this.$needScanImageList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getNeedScanMediaItemList, allImageList.size = ");
            u4c.b(this.this$0.e, sb, ", lastScannedImageList.size = ");
            u4c.b(this.this$0.f, sb, ",  needScanImageList.size = ");
            return dic.a(this.$needScanImageList, sb);
        }
    }

    /* compiled from: OcrEmbeddingScanner.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ List<Long> $successDeleteList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<Long> list) {
            super(0);
            this.$successDeleteList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$successDeleteList, new StringBuilder("handleDelete, successDeleteList.size = "));
        }
    }

    /* compiled from: OcrEmbeddingScanner.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $triggerType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i) {
            super(0);
            this.$triggerType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, start scan ocr triggerType:" + this.$triggerType;
        }
    }

    /* compiled from: OcrEmbeddingScanner.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, ocr scan end";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eud(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3853a = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x0231 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0218  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x022c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.aiunit.vision.zfa r23, java.util.List r24, boolean r25) {
        /*
        // Method dump skipped, instructions count: 567
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eud.a(com.oplus.aiunit.vision.zfa, java.util.List, boolean):void");
    }

    public final ArrayList b() {
        Cursor cursor;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        qtd.f9158a.getClass();
        ArrayList arrayList2 = new ArrayList();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = bua.c();
        aVar.m = new e93();
        Cursor cursor2 = (Cursor) qci.a(aVar);
        th = null;
        if (cursor2 != null) {
            cursor = cursor2;
            try {
                Cursor cursor3 = cursor;
                if (cursor3.getCount() != 0) {
                    arrayList2.addAll(bua.b(cursor3));
                    CloseableKt.closeFinally(cursor, th);
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        kg8.c("GalleryScan.OcrEmbeddingScanner", 3, new aud(arrayList2));
        HashMap hashMap = new HashMap();
        ebi.a aVar2 = new ebi.a();
        aVar2.f6623a = 0;
        aVar2.b = 15;
        aVar2.f = qtd.c;
        aVar2.m = new e93();
        Cursor cursor4 = (Cursor) qci.a(aVar2);
        if (cursor4 != null) {
            cursor = cursor4;
            try {
                Cursor cursor5 = cursor;
                if (cursor5.getCount() > 0) {
                    int columnIndex = cursor5.getColumnIndex("_data");
                    int columnIndex2 = cursor5.getColumnIndex("content");
                    while (cursor5.moveToNext()) {
                        String string = cursor5.getString(columnIndex);
                        if (string != null) {
                            String string2 = cursor5.getString(columnIndex2);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            hashMap.put(string, string2);
                        }
                    }
                } else {
                    kg8.c("OcrEmbeddingScanProviderHelper", 3, otd.INSTANCE);
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        kg8.c("OcrEmbeddingScanProviderHelper", 3, new ptd(hashMap));
        this.d = hashMap;
        kg8.c("GalleryScan.OcrEmbeddingScanner", 3, new bud(this));
        HashMap d2 = ym8.d(arrayList2);
        for (Map.Entry entry : this.d.entrySet()) {
            String str = (String) entry.getValue();
            String lowerCase = ((String) entry.getKey()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            cq1 cq1 = (cq1) d2.get(lowerCase);
            if (cq1 != null) {
                jtd jtd = new jtd();
                jtd.f2950a = cq1.f2950a;
                jtd.b = cq1.b;
                jtd.c = cq1.c;
                jtd.d = cq1.d;
                jtd.e = cq1.e;
                jtd.f = cq1.f;
                jtd.g = cq1.g;
                jtd.h = cq1.h;
                jtd.i = cq1.i;
                jtd.j = cq1.j;
                jtd.k = cq1.k;
                jtd.l = cq1.l;
                jtd.m = cq1.m;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                jtd.p = str;
                arrayList.add(jtd);
            }
        }
        kg8.c("GalleryScan.OcrEmbeddingScanner", 3, new cud(arrayList, currentTimeMillis));
        return arrayList;
    }

    public final ArrayList c() {
        qtd.f9158a.getClass();
        ArrayList arrayList = new ArrayList();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 39;
        aVar.f = qtd.b;
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                th = null;
                if (cursor3.getCount() != 0) {
                    arrayList.addAll(jtd.a.a(cursor3));
                    CloseableKt.closeFinally(cursor2, th);
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jtd jtd = (jtd) it.next();
            String str = (String) this.d.get(jtd.f);
            if (str != null) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                jtd.p = str;
                arrayList2.add(jtd);
            }
        }
        kg8.c("GalleryScan.OcrEmbeddingScanner", 3, new dud(arrayList2));
        return arrayList2;
    }

    public final List<jtd> d() {
        boolean z;
        HashMap d2 = ym8.d(this.e);
        ArrayList arrayList = this.f;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = ((jtd) obj).f;
            Intrinsics.checkNotNullExpressionValue(str, "mFilePath");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (d2.get(lowerCase) == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList2.add(obj);
            }
        }
        List<jtd> mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
        kg8.c("GalleryScan.OcrEmbeddingScanner", 3, new a(this, mutableList));
        return mutableList;
    }

    public final List<jtd> e(zfa zfa) {
        boolean z;
        boolean z2;
        boolean z3 = !zfa.f();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (true) {
            boolean z4 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            jtd jtd = (jtd) next;
            if (jtd.c == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && zfa.v(jtd.o) && z3) {
                z4 = true;
            }
            if (z4) {
                arrayList3.add(next);
            }
        }
        List<jtd> mutableList = CollectionsKt.toMutableList((Collection) arrayList3);
        if (z3) {
            for (jtd jtd2 : mutableList) {
                jtd2.m = 3;
            }
            qtd.f9158a.getClass();
            qtd.d(null, mutableList);
            bindSmallCore();
        }
        ArrayList arrayList4 = this.f;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList4) {
            if (((jtd) obj).m == 3) {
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
        kg8.c("GalleryScan.OcrEmbeddingScanner", 3, new b(z3, this, arrayList5, mutableList, arrayList));
        return CollectionsKt.toMutableList((Collection) CollectionsKt.toMutableSet(arrayList));
    }

    public final List<jtd> f() {
        boolean z;
        HashMap d2 = ym8.d(this.f);
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            jtd jtd = (jtd) obj;
            String str = jtd.f;
            Intrinsics.checkNotNullExpressionValue(str, "mFilePath");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolean z2 = false;
            if (d2.get(lowerCase) == null) {
                if (jtd.c == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    z2 = true;
                }
            }
            if (z2) {
                arrayList2.add(obj);
            }
        }
        List<jtd> mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
        kg8.c("GalleryScan.OcrEmbeddingScanner", 3, new c(this, mutableList));
        return mutableList;
    }

    public final void g(zfa zfa, List<jtd> list) {
        Object obj;
        ArrayList<Long> t = zfa.t(list);
        kg8.c("GalleryScan.OcrEmbeddingScanner", 3, new d(t));
        qtd.f9158a.getClass();
        if (t == null || t.isEmpty()) {
            kg8.c("OcrEmbeddingScanProviderHelper", 3, mtd.INSTANCE);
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
                aVar.b = 39;
                aVar.f = sb.toString();
                obj = Result.m99constructorimpl(Integer.valueOf(j35.b.b(new ld5(aVar))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.s("OcrEmbeddingScanProviderHelper", 3, null, new ntd(r4), 4);
            }
        }
        bindSmallCore();
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 262144;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "OcrEmbeddingScanner";
    }

    public final void h(boolean z) {
        Context context = this.f3853a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        m7a m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
        if (m7a != null) {
            try {
                m7a.w2("ability_is_support_ocr_embedding", z);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r10v14 */
    @Override // com.oplus.aiunit.vision.vm8
    public final void onScan(int i, aej aej) {
        boolean z;
        int i2;
        GalleryApplication galleryApplication;
        Object obj;
        int i3;
        kg8.H("GalleryScan.OcrEmbeddingScanner", 3, new e(i));
        super.onScan(i, aej);
        markConditionsOnStartScan();
        Context context = this.f3853a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        m7a m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
        Throwable th = null;
        if (m7a != null) {
            try {
                Boolean l6 = m7a.l6("ocr_embedding_first_scan", true);
                if (l6 != null) {
                    z = l6.booleanValue();
                } else {
                    z = true;
                }
                this.mIsFirstScan = z;
                if (z) {
                    m7a.w2("ocr_embedding_first_scan", false);
                }
                Integer d4 = m7a.d4(0, "ocr_embedding_scan_count_24h");
                if (d4 != null) {
                    i2 = d4.intValue();
                } else {
                    i2 = 0;
                }
                this.b = i2;
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(zfa.class);
        } else {
            obj = th;
        }
        zfa zfa = (zfa) obj;
        if (zfa != null) {
            try {
                if (zfa.isDownloading()) {
                    kg8.s("GalleryScan.OcrEmbeddingScanner", 3, th, fud.INSTANCE, 4);
                    h(false);
                    kg8.c("GalleryScan.OcrEmbeddingScanner", 3, jud.INSTANCE);
                    zfa.release();
                    zfa.l();
                } else {
                    zfa.l();
                    ArrayList b2 = b();
                    this.e = b2;
                    if (b2.isEmpty()) {
                        kg8.H("GalleryScan.OcrEmbeddingScanner", 3, gud.INSTANCE);
                        kg8.c("GalleryScan.OcrEmbeddingScanner", 3, jud.INSTANCE);
                        zfa.release();
                        zfa.l();
                        AutoCloseableKt.closeFinally(zfa, th);
                    } else if (!zfa.init()) {
                        kg8.s("GalleryScan.OcrEmbeddingScanner", 3, th, hud.INSTANCE, 4);
                        h(false);
                        kg8.c("GalleryScan.OcrEmbeddingScanner", 3, jud.INSTANCE);
                        zfa.release();
                        zfa.l();
                        AutoCloseableKt.closeFinally(zfa, th);
                    } else {
                        if (zfa.A()) {
                            boolean z2 = zfa.z();
                            if (z2) {
                                ld5.a aVar = new ld5.a();
                                aVar.f6623a = 0;
                                aVar.b = 39;
                                Integer a2 = new ld5(aVar).a();
                                Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
                                i3 = a2.intValue();
                            } else {
                                i3 = 0;
                            }
                            kg8.b("GalleryScan.OcrEmbeddingScanner", 3, "scanData, model change need clear db. removeStatus: " + z2 + ", delCount: " + i3);
                        }
                        h(true);
                        this.c = 0;
                        this.f = c();
                        g(zfa, d());
                        List<jtd> f2 = f();
                        List<jtd> e2 = e(zfa);
                        if (!f2.isEmpty() || !e2.isEmpty()) {
                            a(zfa, f2, true);
                            a(zfa, e2, false);
                            updateLastScanTime();
                            kg8.c("GalleryScan.OcrEmbeddingScanner", 3, jud.INSTANCE);
                            zfa.release();
                            zfa.l();
                            Unit unit2 = Unit.INSTANCE;
                            AutoCloseableKt.closeFinally(zfa, th);
                        } else {
                            kg8.H("GalleryScan.OcrEmbeddingScanner", 3, iud.INSTANCE);
                            updateLastScanTime();
                            kg8.c("GalleryScan.OcrEmbeddingScanner", 3, jud.INSTANCE);
                            zfa.release();
                            zfa.l();
                            AutoCloseableKt.closeFinally(zfa, th);
                        }
                    }
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        kg8.H("GalleryScan.OcrEmbeddingScanner", 3, f.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return true;
    }
}
