package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.RectF;
import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.nz1;
import com.oplus.gallery.business_lib.model.data.pet.RelationShipType;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PetScanner.kt */
@SourceDebugExtension({"SMAP\nPetScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PetScanner.kt\ncom/oplus/gallery/framework/abilities/scan/pet/PetScanner\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,1236:1\n29#2:1237\n29#2:1311\n81#3:1238\n81#3:1312\n1855#4,2:1239\n1855#4,2:1241\n1855#4,2:1243\n1855#4,2:1245\n1855#4,2:1247\n1864#4,2:1251\n777#4:1253\n788#4:1254\n1864#4,2:1255\n789#4,2:1257\n1866#4:1259\n791#4:1260\n777#4:1261\n788#4:1262\n1864#4,2:1263\n789#4,2:1265\n1866#4:1267\n791#4:1268\n1866#4:1269\n1855#4,2:1270\n1864#4,2:1272\n1866#4:1275\n1864#4,3:1276\n1855#4,2:1282\n1864#4,3:1284\n1855#4,2:1287\n1855#4,2:1289\n1855#4,2:1291\n1855#4,2:1294\n1855#4,2:1297\n1855#4,2:1299\n1855#4,2:1304\n1855#4,2:1309\n1855#4,2:1313\n1855#4,2:1316\n1855#4,2:1318\n215#5,2:1249\n215#5:1293\n216#5:1296\n215#5:1315\n216#5:1320\n1#6:1274\n13404#7,3:1279\n344#8,3:1301\n344#8,3:1306\n*S KotlinDebug\n*F\n+ 1 PetScanner.kt\ncom/oplus/gallery/framework/abilities/scan/pet/PetScanner\n*L\n219#1:1237\n1120#1:1311\n219#1:1238\n1120#1:1312\n307#1:1239,2\n340#1:1241,2\n346#1:1243,2\n453#1:1245,2\n483#1:1247,2\n564#1:1251,2\n575#1:1253\n575#1:1254\n575#1:1255,2\n575#1:1257,2\n575#1:1259\n575#1:1260\n579#1:1261\n579#1:1262\n579#1:1263,2\n579#1:1265,2\n579#1:1267\n579#1:1268\n564#1:1269\n609#1:1270,2\n634#1:1272,2\n634#1:1275\n675#1:1276,3\n696#1:1282,2\n719#1:1284,3\n747#1:1287,2\n758#1:1289,2\n802#1:1291,2\n831#1:1294,2\n880#1:1297,2\n893#1:1299,2\n1024#1:1304,2\n1058#1:1309,2\n1174#1:1313,2\n1190#1:1316,2\n1197#1:1318,2\n504#1:1249,2\n824#1:1293\n824#1:1296\n1186#1:1315\n1186#1:1320\n679#1:1279,3\n1017#1:1301,3\n1033#1:1306,3\n*E\n"})
/* loaded from: classes9.dex */
public final class o4f extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f7886a;
    public int f;
    public int g;
    public long h;
    public float i;
    public float j;
    public int k;
    public y3f n;
    public String b = "";
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public HashMap<String, Integer> e = new HashMap<>();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "group,  start.";
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "group,  had no pet to group.";
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ List<v3f> $petClusterList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<v3f> list) {
            super(0);
            this.$petClusterList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "group,  all scan pet list size " + this.$petClusterList.size() + FilenameUtils.EXTENSION_SEPARATOR;
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "group,  Scan task is interrupt!";
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $id;
        final /* synthetic */ int $index;
        final /* synthetic */ List<v3f> $petClusterList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2, List<v3f> list) {
            super(0);
            this.$index = i;
            this.$id = i2;
            this.$petClusterList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "groups,  cluster [" + this.$index + "] group_id:" + this.$id + ", data:" + this.$petClusterList.get(this.$index).b;
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "group,  Scan task is interrupt!";
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ o4f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(o4f o4f) {
            super(0);
            this.this$0 = o4f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("group,  cost:");
            long j = this.this$0.h;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ v3d $event;
        final /* synthetic */ boolean $reachThreshold;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(v3d v3d, boolean z) {
            super(0);
            this.$event = v3d;
            this.$reachThreshold = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMonitorRecord,  event = " + this.$event + ", reachThreshold = " + this.$reachThreshold;
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $triggerType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i) {
            super(0);
            this.$triggerType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, start pet scan triggerType = " + this.$triggerType;
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, run in low power consumption mode, no need to scan";
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, init fail.";
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, prepare scan data fail.";
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, end";
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "release";
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ vej $scanTrackInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(vej vej) {
            super(0);
            this.$scanTrackInfo = vej;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "trackPetGroup, recordItem = " + this.$scanTrackInfo;
        }
    }

    /* compiled from: PetScanner.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ vej $scanTrackInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(vej vej) {
            super(0);
            this.$scanTrackInfo = vej;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "trackPetScan,  recordItem = " + this.$scanTrackInfo;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o4f(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void g(o4f o4f, List list) {
        o4f.getClass();
        if (list.isEmpty()) {
            kg8.H("GalleryScan.PetScanner", 3, x4f.INSTANCE);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qlc qlc = (qlc) it.next();
            if (qlc instanceof uvb) {
                o4f.mScanImageCount++;
            } else if (qlc instanceof lxb) {
                o4f.mScanVideoCount++;
            }
            o4f.calculateScanFormatCount(qlc);
            String w = qlc.w();
            if (o4f.e.containsKey(w)) {
                kg8.H("GalleryScan.PetScanner", 3, new y4f(qlc));
            } else {
                zc2 zc2 = zc2.f12928a;
                Intrinsics.checkNotNull(w);
                zc2.getClass();
                zc2.d(w);
                ArrayList n2 = o4f.n(currentTimeMillis, qlc);
                if (n2 != null) {
                    arrayList.addAll(n2);
                }
            }
        }
        if (ur8.c(arrayList) != null) {
            t(arrayList);
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r11v0 long), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char)] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0209  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0220  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x02c1  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x02cd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void h(com.oplus.aiunit.vision.o4f r22, java.util.List r23) {
        /*
        // Method dump skipped, instructions count: 1152
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o4f.h(com.oplus.aiunit.vision.o4f, java.util.List):void");
    }

    public static float i(RectF rectF, RectF rectF2, float f2, float f3) {
        RectF m2 = m(f2, f3, rectF);
        RectF m3 = m(f2, f3, rectF2);
        float f4 = m2.bottom - m2.top;
        float f5 = m2.right;
        float f6 = m2.left;
        float f7 = (f5 - f6) * f4;
        float f8 = m3.bottom - m3.top;
        float f9 = m3.right;
        float f10 = m3.left;
        float f11 = (f9 - f10) * f8;
        float max = Math.max(f6, f10);
        float max2 = Math.max(m2.top, m3.top);
        float min = Math.min(m2.right, m3.right);
        float min2 = Math.min(m2.bottom, m3.bottom);
        float max3 = Math.max(0.0f, min2 - max2) * Math.max(0.0f, min - max);
        return Math.max(max3 / f7, max3 / f11);
    }

    public static float j(RectF rectF, ArrayList arrayList, float f2, float f3, boolean z) {
        Iterator it = arrayList.iterator();
        float f4 = 0.0f;
        while (it.hasNext()) {
            float i2 = i(rectF, (RectF) it.next(), f2, f3);
            if (z && i2 > 0.9f) {
                i2 = 0.0f;
            }
            f4 = Math.max(f4, i2);
        }
        return f4;
    }

    public static RectF l(RectF rectF) {
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float f2 = (float) 1;
        float sqrt = ((float) Math.sqrt((double) (Math.abs(rectF.height() + f2) * Math.abs(rectF.width() + f2)))) * ((float) 2);
        float f3 = 0.5f * sqrt;
        return new RectF(centerX - f3, f3 + centerX, centerY - (0.7f * sqrt), (sqrt * 0.3f) + centerX);
    }

    public static RectF m(float f2, float f3, RectF rectF) {
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        double height = (double) (rectF.height() * rectF.width());
        float sqrt = ((float) Math.sqrt(height)) * 2.0f;
        float sqrt2 = ((float) Math.sqrt(height)) * 2.0f * 0.5f;
        float f4 = centerX - sqrt2;
        float f5 = centerX + sqrt2;
        float f6 = centerY - (0.7f * sqrt);
        float f7 = (sqrt * 0.3f) + centerY;
        if (f4 <= 0.0f) {
            f4 = 0.0f;
        }
        if (f6 <= 0.0f) {
            f6 = 0.0f;
        }
        if (f5 < f2) {
            f2 = f5;
        }
        if (f7 < f3) {
            f3 = f7;
        }
        return new RectF(f4, f6, f2, f3);
    }

    public static void t(ArrayList arrayList) {
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((v3f) obj).getClass();
            i2 = i3;
        }
    }

    public static void u(ArrayList arrayList) {
        int i2;
        Object obj;
        v3f v3f;
        float f2;
        int i3;
        kg8.c("GalleryScan.PetScanner", 3, new p5f(arrayList));
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v3f v3f2 = (v3f) it.next();
            Integer num = v3f2.h;
            if (num != null) {
                i3 = num.intValue();
            } else {
                i3 = 0;
            }
            if (i3 >= 3 && i3 < 1073741823) {
                if (!linkedHashMap.containsKey(Integer.valueOf(i3))) {
                    linkedHashMap.put(Integer.valueOf(i3), new ArrayList());
                }
                List list = (List) linkedHashMap.get(Integer.valueOf(i3));
                if (list != null) {
                    list.add(v3f2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            v3f v3f3 = null;
            v3f v3f4 = null;
            v3f v3f5 = null;
            float f3 = 0.0f;
            float f4 = 0.0f;
            for (v3f v3f6 : (List) entry.getValue()) {
                Float f5 = v3f6.o;
                if (f5 != null) {
                    f2 = f5.floatValue();
                } else {
                    f2 = 0.0f;
                }
                Integer num2 = v3f6.c;
                if (num2 != null && num2.intValue() == 1) {
                    if (f3 < f2) {
                        f3 = f2;
                        v3f4 = v3f6;
                    }
                } else if (num2 != null && num2.intValue() == 3 && f4 < f2) {
                    f4 = f2;
                    v3f3 = v3f6;
                }
                if (Intrinsics.areEqual(v3f6.w, Boolean.TRUE)) {
                    v3f5 = v3f6;
                }
            }
            if (v3f3 != null) {
                v3f = v3f3;
            } else {
                v3f = null;
            }
            if (v3f4 == null) {
                v3f4 = v3f;
            }
            if (!Intrinsics.areEqual(v3f5, v3f4)) {
                if (v3f4 != null) {
                    v3f4.w = Boolean.TRUE;
                }
                if (v3f5 != null) {
                    v3f5.w = Boolean.FALSE;
                }
                if (v3f5 != null) {
                    arrayList2.add(v3f5);
                }
                if (v3f4 != null) {
                    arrayList2.add(v3f4);
                }
            }
        }
        kg8.c("GalleryScan.PetScanner", 3, new q5f(linkedHashMap, arrayList2, longRef));
        longRef.element = System.currentTimeMillis();
        ur8 ur8 = ur8.f10949a;
        Intrinsics.checkNotNullParameter(arrayList2, "list");
        if (arrayList2.isEmpty()) {
            kg8.H("GalleryScanPetProviderHelper", 3, as8.INSTANCE);
            i2 = 3;
        } else {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                v3f v3f7 = (v3f) it2.next();
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_default_cover", v3f7.w);
                ur8.f10949a.getClass();
                ur8.a(arrayList3, "_id = " + v3f7.f11088a, contentValues);
            }
            try {
                Result.Companion companion = Result.Companion;
                nz1.a aVar = new nz1.a();
                aVar.f6623a = 0;
                aVar.b(arrayList3);
                new nz1(aVar).a();
                u7n.b(null, 42, 0);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                i2 = 3;
                kg8.s("GalleryScanPetProviderHelper", 3, null, new bs8(r0), 4);
            } else {
                i2 = 3;
            }
        }
        kg8.c("GalleryScan.PetScanner", i2, new r5f(longRef));
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 4194304;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "PetScanner";
    }

    public final v3f k(long j2, qlc qlc) {
        v3f v3f = new v3f();
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        v3f.b = qlc.w();
        v3f.c = Integer.valueOf(qlc.G());
        Boolean bool = Boolean.FALSE;
        v3f.d = bool;
        v3f.e = bool;
        v3f.h = 0;
        v3f.j = Integer.valueOf(RelationShipType.NONE.ordinal());
        v3f.y = Long.valueOf(j2);
        v3f.B = this.b;
        v3f.w = bool;
        return v3f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:163:0x03b9  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x03cd  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x03d3  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x03d8  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x03de  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x03e3  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x03e9  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x03ee  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x03f4  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x03fc  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x0402  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x0407  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x040d  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0422  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0425  */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x0434  */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x0439  */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x043e  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x0443  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x045c  */
    /* JADX WARNING: Removed duplicated region for block: B:218:0x047d  */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x0483  */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x0488  */
    /* JADX WARNING: Removed duplicated region for block: B:223:0x048e  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x0493  */
    /* JADX WARNING: Removed duplicated region for block: B:227:0x0499  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x049e  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x04a4  */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x04ac  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x04b2  */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x04b7  */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x04bd  */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x04d0  */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x04e9  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x04ee  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x04f3  */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x04f8  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x04ff  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x0505  */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x050a  */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x0510  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x0515  */
    /* JADX WARNING: Removed duplicated region for block: B:265:0x051b  */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x0520  */
    /* JADX WARNING: Removed duplicated region for block: B:269:0x0526  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x053a  */
    /* JADX WARNING: Removed duplicated region for block: B:276:0x0543  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x05b0  */
    /* JADX WARNING: Removed duplicated region for block: B:390:0x05ab A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList n(long r27, com.oplus.aiunit.vision.qlc r29) {
        /*
        // Method dump skipped, instructions count: 1719
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o4f.n(long, com.oplus.aiunit.vision.qlc):java.util.ArrayList");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x0221 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARNING: Can't wrap try/catch for region: R(16:310|(8:402|311|312|398|313|314|395|315)|(3:317|318|(12:320|321|348|(4:351|(3:479|353|483)(1:482)|481|349)|480|354|(7:357|(1:359)(1:360)|(1:362)|363|(2:365|485)(2:366|484)|367|355)|382|368|371|(1:373)(1:374)|375)(6:322|(6:325|(1:327)(1:328)|329|(2:331|478)(2:332|477)|333|323)|476|334|335|336))(1:337)|338|345|(1:347)|348|(1:349)|480|354|(1:355)|382|368|371|(0)(0)|375) */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0415, code lost:
        if (r0 == null) goto L_0x0421;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:369:0x08a4, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:370:0x08a5, code lost:
        r1 = kotlin.Result.Companion;
        r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:267:0x05dc  */
    /* JADX WARNING: Removed duplicated region for block: B:306:0x067e A[LOOP:11: B:304:0x0678->B:306:0x067e, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x0699  */
    /* JADX WARNING: Removed duplicated region for block: B:310:0x06a9  */
    /* JADX WARNING: Removed duplicated region for block: B:347:0x07cb  */
    /* JADX WARNING: Removed duplicated region for block: B:351:0x07e0  */
    /* JADX WARNING: Removed duplicated region for block: B:357:0x0802  */
    /* JADX WARNING: Removed duplicated region for block: B:373:0x08b5  */
    /* JADX WARNING: Removed duplicated region for block: B:374:0x08c1  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x023d  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x024b  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x027a  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o() {
        /*
        // Method dump skipped, instructions count: 2277
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o4f.o():void");
    }

    @Override // com.oplus.aiunit.vision.vm8, com.oplus.aiunit.vision.rda
    public final void onMonitorRecord(v3d v3d, boolean z) {
        Intrinsics.checkNotNullParameter(v3d, NotificationCompat.CATEGORY_EVENT);
        super.onMonitorRecord(v3d, z);
        markConditionsOnStartScan();
        kg8.c("GalleryScan.PetScanner", 3, new h(v3d, z));
        if (this.h > 0) {
            r(v3d, true);
        } else {
            s(v3d, true);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Throwable, android.os.Bundle, com.oplus.aiunit.vision.v3d, java.lang.Object, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0514  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x051e  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0198  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01ab  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0251  */
    @Override // com.oplus.aiunit.vision.vm8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScan(int r21, com.oplus.aiunit.vision.aej r22) {
        /*
        // Method dump skipped, instructions count: 1455
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o4f.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    public final int p(ArrayList arrayList, Function1 function1) {
        long j2;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = arrayList.size();
        kg8.c("GalleryScan.PetScanner", 3, new v4f(intRef));
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        while (intRef.element > 0 && isAllowContinueScan(this.f, 5000)) {
            for (int i2 = 0; i2 < 50 && (!arrayList.isEmpty()); i2++) {
                arrayList2.add(arrayList.remove(0));
            }
            intRef.element = arrayList.size();
            function1.invoke(arrayList2);
            int size = arrayList2.size();
            if (!qz1.c(false)) {
                an8.v(this.mContext);
                int c2 = zn4.c(this.mContext, "pet_scan_count_24h", 0) + size;
                this.f = c2;
                zn4.f(this.mContext, "pet_scan_count_24h", c2);
            }
            int size2 = arrayList2.size();
            if (!at8.i) {
                j2 = currentTimeMillis;
            } else {
                int c3 = zn4.c(this.mContext, "pet_scan_count_all", 0) + size2;
                zn4.f(this.mContext, "pet_scan_count_all", c3);
                j2 = currentTimeMillis;
                at8.b(this.mContext, "GalleryScan.PetScanner", (long) this.f, (long) c3);
            }
            bindSmallCore();
            arrayList2.clear();
            currentTimeMillis = j2;
        }
        kg8.c("GalleryScan.PetScanner", 3, new w4f(currentTimeMillis));
        return intRef.element;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable, com.oplus.aiunit.open.aipets.AIPetsClient, com.oplus.aiunit.vision.y3f] */
    public final void q() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        kg8.c("GalleryScan.PetScanner", 3, n.INSTANCE);
        Context applicationContext = this.mContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Context applicationContext2 = applicationContext.getApplicationContext();
        th = 0;
        if (applicationContext2 instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext2;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(m7a.class);
        } else {
            autoCloseable = th;
        }
        m7a m7a = (m7a) autoCloseable;
        if (m7a != null) {
            try {
                m7a.w2("pet_sdk_updated", false);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        y3f y3f = this.n;
        if (y3f != null) {
            y3f.b = th;
        }
        this.n = th;
    }

    public final void r(v3d v3d, boolean z) {
        int reasonType = getReasonType(false, this.f, 5000);
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        HashMap hashMap = new HashMap();
        hashMap.put("group_pet_count", String.valueOf(this.k));
        hashMap.put("is_monitor", String.valueOf(z));
        vej vej = new vej("PetScanner_Group", this.h, System.currentTimeMillis(), this.j, qz1.a(this.mContext), false, this.mScanTriggerType, this.l.size(), this.m.size(), this.i, uul.a(), this.mStartNativeHeapSize, endNativeHeapSize, reasonType, qz1.c(false), an8.q(), hashMap);
        kg8.c("GalleryScan.PetScanner", 3, new o(vej));
        sej.b(vej);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return false;
    }

    public final void s(v3d v3d, boolean z) {
        int reasonType = getReasonType(false, this.f, 5000);
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        HashMap hashMap = new HashMap();
        hashMap.put("scan_pet_count", String.valueOf(this.g));
        hashMap.put("scan_format_count", this.mScanFormatCount.toString());
        hashMap.put("is_monitor", String.valueOf(z));
        vej generateScanTrackItem = generateScanTrackItem("PetScanner", endNativeHeapSize, reasonType, hashMap);
        kg8.c("GalleryScan.PetScanner", 3, new p(generateScanTrackItem));
        Intrinsics.checkNotNull(generateScanTrackItem);
        sej.b(generateScanTrackItem);
    }
}
