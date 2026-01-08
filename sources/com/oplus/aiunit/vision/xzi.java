package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapController;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.ld5;
import com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType;
import com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkUpdateType;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: RestrictWatermarkDBHelper.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkDBHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkDBHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkDBHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,2356:1\n766#2:2357\n857#2,2:2358\n1726#2,3:2360\n766#2:2364\n857#2,2:2365\n1963#2,14:2367\n1855#2,2:2381\n1855#2,2:2383\n1855#2,2:2385\n1855#2,2:2387\n1855#2,2:2389\n1855#2,2:2391\n1855#2:2393\n1855#2,2:2394\n1856#2:2396\n1194#2,2:2397\n1222#2,4:2399\n1855#2,2:2403\n1855#2,2:2412\n1855#2,2:2414\n1194#2,2:2416\n1222#2,4:2418\n1360#2:2422\n1446#2,2:2423\n1549#2:2425\n1620#2,3:2426\n1448#2,3:2429\n1855#2:2432\n1855#2,2:2433\n1856#2:2435\n1855#2,2:2438\n1855#2,2:2440\n1855#2,2:2442\n1855#2,2:2444\n1855#2,2:2446\n1855#2,2:2448\n1855#2,2:2450\n1855#2:2452\n1855#2,2:2453\n1856#2:2455\n1855#2,2:2456\n1855#2,2:2458\n1855#2,2:2460\n1855#2,2:2462\n1855#2,2:2464\n1194#2,2:2466\n1222#2,4:2468\n1855#2,2:2472\n1855#2,2:2474\n1855#2,2:2476\n1855#2:2478\n1855#2,2:2479\n1856#2:2481\n1855#2,2:2482\n1194#2,2:2484\n1222#2,4:2486\n1855#2,2:2494\n1855#2,2:2496\n1855#2,2:2498\n1855#2:2500\n1855#2,2:2501\n1855#2,2:2503\n1856#2:2505\n1194#2,2:2506\n1222#2,4:2508\n1855#2,2:2512\n1855#2,2:2514\n1855#2,2:2516\n1855#2,2:2518\n1855#2,2:2520\n1855#2,2:2522\n1855#2,2:2524\n1#3:2363\n551#4:2405\n536#4,6:2406\n215#5,2:2436\n13309#6,2:2490\n13309#6,2:2492\n*S KotlinDebug\n*F\n+ 1 RestrictWatermarkDBHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkDBHelper\n*L\n161#1:2357\n161#1:2358,2\n170#1:2360,3\n186#1:2364\n186#1:2365,2\n188#1:2367,14\n196#1:2381,2\n211#1:2383,2\n237#1:2385,2\n293#1:2387,2\n343#1:2389,2\n392#1:2391,2\n422#1:2393\n426#1:2394,2\n422#1:2396\n556#1:2397,2\n556#1:2399,4\n568#1:2403,2\n582#1:2412,2\n592#1:2414,2\n612#1:2416,2\n612#1:2418,4\n614#1:2422\n614#1:2423,2\n614#1:2425\n614#1:2426,3\n614#1:2429,3\n616#1:2432\n620#1:2433,2\n616#1:2435\n785#1:2438,2\n1013#1:2440,2\n1195#1:2442,2\n1278#1:2444,2\n1488#1:2446,2\n1590#1:2448,2\n1596#1:2450,2\n1602#1:2452\n1617#1:2453,2\n1602#1:2455\n1631#1:2456,2\n1966#1:2458,2\n1973#1:2460,2\n1988#1:2462,2\n1995#1:2464,2\n2004#1:2466,2\n2004#1:2468,4\n2005#1:2472,2\n2051#1:2474,2\n2055#1:2476,2\n2060#1:2478\n2065#1:2479,2\n2060#1:2481\n2072#1:2482,2\n2093#1:2484,2\n2093#1:2486,4\n2141#1:2494,2\n2148#1:2496,2\n2156#1:2498,2\n2162#1:2500\n2169#1:2501,2\n2172#1:2503,2\n2162#1:2505\n2178#1:2506,2\n2178#1:2508,4\n2181#1:2512,2\n2199#1:2514,2\n2213#1:2516,2\n2227#1:2518,2\n2240#1:2520,2\n2254#1:2522,2\n2269#1:2524,2\n582#1:2405\n582#1:2406,6\n647#1:2436,2\n2094#1:2490,2\n2122#1:2492,2\n*E\n"})
/* loaded from: classes9.dex */
public final class xzi {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<RestrictWatermarkUpdateType> f12335a = new ArrayList<>();

    /* compiled from: RestrictWatermarkDBHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ WatermarkMasterStyle.Thumbnail $thumbnail;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(WatermarkMasterStyle.Thumbnail thumbnail) {
            super(0);
            this.$thumbnail = thumbnail;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkThumbnailIsDownload] md5 is null, url" + this.$thumbnail.getBitmap();
        }
    }

    /* compiled from: RestrictWatermarkDBHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ n3j $styleMetadata;
        final /* synthetic */ String $titleTextMd5;
        final /* synthetic */ f3j $titleTransFileEntity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(n3j n3j, String str, f3j f3j) {
            super(0);
            this.$styleMetadata = n3j;
            this.$titleTextMd5 = str;
            this.$titleTransFileEntity = f3j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("checkStyleTransFileIsDownload, styleId:");
            sb.append(this.$styleMetadata.d());
            sb.append(", titleTextMd5");
            sb.append(this.$titleTextMd5);
            sb.append(", resMd5 ");
            return vdo.a(sb, this.$titleTransFileEntity.e, " title md5 not match ");
        }
    }

    /* compiled from: RestrictWatermarkDBHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ n3j $styleMetadata;
        final /* synthetic */ f3j $titleTransFileEntity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(n3j n3j, f3j f3j) {
            super(0);
            this.$styleMetadata = n3j;
            this.$titleTransFileEntity = f3j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("checkStyleTransFileIsDownload, styleId:");
            sb.append(this.$styleMetadata.d());
            sb.append(", titleTextTransFilePath:");
            return vdo.a(sb, this.$titleTransFileEntity.f, " file not exists");
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 RestrictWatermarkDBHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkDBHelper\n*L\n1#1,328:1\n163#2:329\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((l3j) t2).d, ((l3j) t).d);
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 RestrictWatermarkDBHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkDBHelper\n*L\n1#1,328:1\n163#2:329\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class e<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Comparator f12336a;

        public e(d dVar) {
            this.f12336a = dVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int compare = this.f12336a.compare(t, t2);
            if (compare != 0) {
                return compare;
            }
            return ComparisonsKt.compareValues(((l3j) t).f6604a, ((l3j) t2).f6604a);
        }
    }

    /* compiled from: RestrictWatermarkDBHelper.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ String $seriesId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.$seriesId = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[isSeriesDataAllDownloaded] seriesId"), this.$seriesId, ", series data not all downloaded");
        }
    }

    /* compiled from: RestrictWatermarkDBHelper.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ l3j $seriesEntity;
        final /* synthetic */ String $seriesId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, l3j l3j) {
            super(0);
            this.$seriesId = str;
            this.$seriesEntity = l3j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[isSeriesDataAllDownloaded] seriesId");
            sb.append(this.$seriesId);
            sb.append(", greetingId");
            return vdo.a(sb, this.$seriesEntity.i, " greeting data not all downloaded");
        }
    }

    public static void A(xzi xzi, l3j l3j, String str, int i, int i2) {
        l3j l3j2;
        Unit unit = null;
        if ((i2 & 1) != 0) {
            l3j = null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        xzi.getClass();
        if (l3j != null) {
            l3j2 = l3j.a(l3j, 0, 2047);
        } else {
            l3j2 = null;
        }
        if (l3j2 == null && str != null) {
            k2j.f6135a.getClass();
            l3j b2 = k2j.b(str);
            if (b2 != null) {
                l3j2 = l3j.a(b2, 0, 2047);
            } else {
                l3j2 = null;
            }
        }
        if (l3j2 != null) {
            if (l3j2.k != i) {
                kg8.c("RestrictWatermarkDBHelper", 3, new m1j(l3j2, i));
                k2j k2j = k2j.f6135a;
                l3j a2 = l3j.a(l3j2, i, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES);
                k2j.getClass();
                Intrinsics.checkNotNullParameter(a2, Downloads.Impl.COLUMN_APP_DATA);
                String str2 = a2.f6604a;
                if (str2 != null) {
                    if (k2j.b(str2) != null) {
                        k2j.e(k2j, a2);
                    } else {
                        new j2j(a2);
                    }
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.c("RestrictWatermarkDBHelper", 3, n1j.INSTANCE);
        }
    }

    public static boolean b(WatermarkMasterStyle.Thumbnail thumbnail) {
        if (thumbnail == null) {
            return true;
        }
        String md5 = thumbnail.getMd5();
        Unit unit = null;
        if (md5 != null) {
            f3j f2 = h2j.f(h2j.f4894a, md5, null, false, 6);
            if (f2 == null) {
                return false;
            }
            if (new tt7(f2.f).e()) {
                return true;
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.c("RestrictWatermarkDBHelper", 3, new a(thumbnail));
        }
        return false;
    }

    public static void c(String str, String str2, ArrayList arrayList) {
        f3j g2;
        String str3;
        f3j f2;
        String str4;
        if (str != null && (f2 = h2j.f(h2j.f4894a, str, null, false, 6)) != null && (str4 = f2.f) != null && (!StringsKt.isBlank(str4)) && d61.c(str4)) {
            arrayList.add(ooe.d(str4));
            arrayList.add(ooe.a(str4));
        } else if (str2 != null && (g2 = h2j.f4894a.g(str2)) != null && (str3 = g2.f) != null && (!StringsKt.isBlank(str3)) && d61.c(str3)) {
            arrayList.add(ooe.d(str3));
            arrayList.add(ooe.a(str3));
        }
    }

    public static boolean d(q1j q1j, String str) {
        String a2;
        if (q1j == null || (a2 = q1j.a()) == null) {
            return true;
        }
        String b2 = q1j.b();
        f3j b3 = h2j.f4894a.b(a2);
        if (b3 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(b2, b3.e)) {
            kg8.c("RestrictWatermarkDBHelper", 3, new q0j(str, b2, b3));
            return false;
        } else if (new tt7(b3.f).e()) {
            return true;
        } else {
            kg8.c("RestrictWatermarkDBHelper", 3, new r0j(str, b3));
            return false;
        }
    }

    public static boolean e(n3j n3j) {
        String a2;
        q1j g2;
        String b2;
        q1j g3 = n3j.g();
        if (!(g3 == null || (a2 = g3.a()) == null || (g2 = n3j.g()) == null || (b2 = g2.b()) == null)) {
            f3j b3 = h2j.f4894a.b(a2);
            if (b3 == null) {
                return false;
            }
            if (!Intrinsics.areEqual(b2, b3.e)) {
                kg8.c("RestrictWatermarkDBHelper", 3, new b(n3j, b2, b3));
                return false;
            } else if (!new tt7(b3.f).e()) {
                kg8.c("RestrictWatermarkDBHelper", 3, new c(n3j, b3));
                return false;
            } else if (!d(n3j.a(), n3j.d())) {
                return false;
            } else {
                if (!d(n3j.b(), n3j.d())) {
                    return false;
                }
                if (!d(n3j.c(), n3j.d())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:160:0x0460  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x046b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void g(com.oplus.aiunit.vision.tt7 r16) {
        /*
        // Method dump skipped, instructions count: 1135
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xzi.g(com.oplus.aiunit.vision.tt7):void");
    }

    /* JADX INFO: finally extract failed */
    public static void h(tt7 tt7) {
        Object obj;
        int i;
        Object obj2;
        int i2;
        Object obj3;
        Object obj4;
        int i3;
        Object obj5;
        Object obj6;
        int i4;
        Object obj7;
        Object obj8;
        int i5;
        Object obj9;
        Object obj10;
        int i6;
        Object obj11;
        int i7;
        for (l3j l3j : n()) {
            if (Intrinsics.areEqual(l3j.e, "1970-01-01")) {
                kg8.c("RestrictWatermarkDBHelper", 3, new e1j(l3j));
                k2j.f6135a.getClass();
                Intrinsics.checkNotNullParameter(l3j, Downloads.Impl.COLUMN_APP_DATA);
                try {
                    Result.Companion companion = Result.Companion;
                    ld5.a aVar = new ld5.a();
                    aVar.f6623a = 5;
                    aVar.b = 1;
                    aVar.f = "series_id = ? ";
                    aVar.g = new String[]{l3j.f6604a};
                    Integer a2 = new ld5(aVar).a();
                    if (a2 == null) {
                        i7 = 0;
                    } else {
                        i7 = a2.intValue();
                    }
                    obj11 = Result.m99constructorimpl(Integer.valueOf(i7));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj11 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r5 = Result.m102exceptionOrNullimpl(obj11);
                if (r5 != null) {
                    kg8.s("RestrictWatermarkMasterSeriesDataHelper", 3, null, new i2j(r5), 4);
                }
                boolean r3 = Result.m105isFailureimpl(obj11);
                Integer num = obj11;
                if (r3) {
                    num = 0;
                }
                ((Number) num).intValue();
            }
        }
        r2j.f9255a.getClass();
        for (szi szi : r2j.e(null, null)) {
            Iterator it = n().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj9 = null;
                    break;
                }
                obj9 = it.next();
                if (Intrinsics.areEqual(((l3j) obj9).f, szi.f10156a)) {
                    break;
                }
            }
            if (((l3j) obj9) == null) {
                kg8.c("RestrictWatermarkDBHelper", 3, new g1j(szi));
                r2j.f9255a.getClass();
                Intrinsics.checkNotNullParameter(szi, Downloads.Impl.COLUMN_APP_DATA);
                try {
                    Result.Companion companion3 = Result.Companion;
                    ld5.a aVar2 = new ld5.a();
                    aVar2.f6623a = 5;
                    aVar2.b = 2;
                    aVar2.f = "type_button_id = ? ";
                    aVar2.g = new String[]{szi.f10156a};
                    Integer a3 = new ld5(aVar2).a();
                    if (a3 == null) {
                        i6 = 0;
                    } else {
                        i6 = a3.intValue();
                    }
                    obj10 = Result.m99constructorimpl(Integer.valueOf(i6));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj10 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable r10 = Result.m102exceptionOrNullimpl(obj10);
                if (r10 != null) {
                    kg8.s("RestrictWatermarkMasterTypeButtonDataHelper", 3, null, new q2j(r10), 4);
                }
                boolean r11 = Result.m105isFailureimpl(obj10);
                Integer num2 = obj10;
                if (r11) {
                    num2 = 0;
                }
                ((Number) num2).intValue();
            }
        }
        z1j.f12808a.getClass();
        for (s1j s1j : z1j.c(null, null)) {
            Iterator it2 = n().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj7 = null;
                    break;
                }
                obj7 = it2.next();
                if (Intrinsics.areEqual(((l3j) obj7).i, s1j.f9722a)) {
                    break;
                }
            }
            if (((l3j) obj7) == null) {
                kg8.c("RestrictWatermarkDBHelper", 3, new y0j(s1j));
                z1j.f12808a.getClass();
                Intrinsics.checkNotNullParameter(s1j, "greeting");
                try {
                    Result.Companion companion5 = Result.Companion;
                    ld5.a aVar3 = new ld5.a();
                    aVar3.f6623a = 5;
                    aVar3.b = 6;
                    aVar3.f = "greeting_id = ? ";
                    aVar3.g = new String[]{s1j.f9722a};
                    Integer a4 = new ld5(aVar3).a();
                    if (a4 == null) {
                        i5 = 0;
                    } else {
                        i5 = a4.intValue();
                    }
                    obj8 = Result.m99constructorimpl(Integer.valueOf(i5));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.Companion;
                    obj8 = Result.m99constructorimpl(ResultKt.createFailure(th3));
                }
                Throwable r52 = Result.m102exceptionOrNullimpl(obj8);
                if (r52 != null) {
                    kg8.s("RestrictWatermarkMasterGreetingDataHelper", 3, null, new y1j(r52), 4);
                }
                boolean r102 = Result.m105isFailureimpl(obj8);
                Integer num3 = obj8;
                if (r102) {
                    num3 = 0;
                }
                ((Number) num3).intValue();
            }
        }
        b2j.f2196a.getClass();
        for (v1j v1j : b2j.c()) {
            Iterator it3 = n().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj5 = null;
                    break;
                }
                obj5 = it3.next();
                if (Intrinsics.areEqual(((l3j) obj5).g, v1j.f11068a)) {
                    break;
                }
            }
            if (((l3j) obj5) == null) {
                kg8.c("RestrictWatermarkDBHelper", 3, new z0j(v1j));
                b2j.f2196a.getClass();
                Intrinsics.checkNotNullParameter(v1j, MapController.POPUP_LAYER_TAG);
                try {
                    Result.Companion companion7 = Result.Companion;
                    ld5.a aVar4 = new ld5.a();
                    aVar4.f6623a = 5;
                    aVar4.b = 3;
                    aVar4.f = "guide_pop_id = ? ";
                    aVar4.g = new String[]{v1j.f11068a};
                    Integer a5 = new ld5(aVar4).a();
                    if (a5 == null) {
                        i4 = 0;
                    } else {
                        i4 = a5.intValue();
                    }
                    obj6 = Result.m99constructorimpl(Integer.valueOf(i4));
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.Companion;
                    obj6 = Result.m99constructorimpl(ResultKt.createFailure(th4));
                }
                Throwable r53 = Result.m102exceptionOrNullimpl(obj6);
                if (r53 != null) {
                    kg8.s("RestrictWatermarkMasterGuidePopDataHelper", 3, null, new a2j(r53), 4);
                }
                boolean r103 = Result.m105isFailureimpl(obj6);
                Integer num4 = obj6;
                if (r103) {
                    num4 = 0;
                }
                ((Number) num4).intValue();
            }
        }
        x1j.f11936a.getClass();
        for (tzi tzi : x1j.c(null, null)) {
            Iterator it4 = n().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it4.next();
                if (Intrinsics.areEqual(((l3j) obj3).h, tzi.f10594a)) {
                    break;
                }
            }
            if (((l3j) obj3) == null) {
                kg8.c("RestrictWatermarkDBHelper", 3, new x0j(tzi));
                x1j.f11936a.getClass();
                Intrinsics.checkNotNullParameter(tzi, "cornerMark");
                try {
                    Result.Companion companion9 = Result.Companion;
                    ld5.a aVar5 = new ld5.a();
                    aVar5.f6623a = 5;
                    aVar5.b = 7;
                    aVar5.f = "corner_id = ? ";
                    aVar5.g = new String[]{tzi.f10594a};
                    Integer a6 = new ld5(aVar5).a();
                    if (a6 == null) {
                        i3 = 0;
                    } else {
                        i3 = a6.intValue();
                    }
                    obj4 = Result.m99constructorimpl(Integer.valueOf(i3));
                } catch (Throwable th5) {
                    Result.Companion companion10 = Result.Companion;
                    obj4 = Result.m99constructorimpl(ResultKt.createFailure(th5));
                }
                Throwable r54 = Result.m102exceptionOrNullimpl(obj4);
                if (r54 != null) {
                    kg8.s("RestrictWatermarkMasterCornerMarkDataHelper", 3, null, new w1j(r54), 4);
                }
                boolean r104 = Result.m105isFailureimpl(obj4);
                Integer num5 = obj4;
                if (r104) {
                    num5 = 0;
                }
                ((Number) num5).intValue();
            }
        }
        n2j.f7416a.getClass();
        for (p2j p2j : n2j.c()) {
            String str = p2j.h;
            if (StringsKt.isBlank(str) || !d61.c(str)) {
                kg8.c("RestrictWatermarkDBHelper", 3, new f1j(p2j));
                n2j.f7416a.getClass();
                Intrinsics.checkNotNullParameter(p2j, TtmlNode.TAG_STYLE);
                try {
                    Result.Companion companion11 = Result.Companion;
                    ld5.a aVar6 = new ld5.a();
                    aVar6.f6623a = 5;
                    aVar6.b = 4;
                    aVar6.f = "style_id = ? ";
                    aVar6.g = new String[]{p2j.f8324a};
                    Integer a7 = new ld5(aVar6).a();
                    if (a7 == null) {
                        i2 = 0;
                    } else {
                        i2 = a7.intValue();
                    }
                    obj2 = Result.m99constructorimpl(Integer.valueOf(i2));
                } catch (Throwable th6) {
                    Result.Companion companion12 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th6));
                }
                Throwable r105 = Result.m102exceptionOrNullimpl(obj2);
                if (r105 != null) {
                    kg8.s("WatermarkMasterResourceDataHelper", 3, null, new m2j(r105), 4);
                }
                boolean r112 = Result.m105isFailureimpl(obj2);
                Integer num6 = obj2;
                if (r112) {
                    num6 = 0;
                }
                ((Number) num6).intValue();
            }
        }
        ArrayList arrayList = new ArrayList();
        z1j.f12808a.getClass();
        for (s1j s1j2 : z1j.c(null, null)) {
            arrayList.add(s1j2.b);
            arrayList.add(s1j2.c);
        }
        b2j.f2196a.getClass();
        for (v1j v1j2 : b2j.c()) {
            arrayList.add(v1j2.e);
            arrayList.add(v1j2.f);
            arrayList.add(v1j2.g);
        }
        r2j.f9255a.getClass();
        for (szi szi2 : r2j.e(null, null)) {
            arrayList.add(szi2.b);
        }
        n2j.f7416a.getClass();
        for (p2j p2j2 : n2j.c()) {
            arrayList.add(p2j2.b);
            arrayList.add(p2j2.c);
            arrayList.add(p2j2.d);
            arrayList.add(p2j2.e);
            String str2 = p2j2.h;
            Intrinsics.checkNotNullParameter(str2, "filePath");
            FileInputStream fileInputStream = new FileInputStream(str2);
            try {
                WatermarkMasterStyle watermarkMasterStyle = (WatermarkMasterStyle) new Gson().fromJson((Reader) new InputStreamReader(fileInputStream), (Class<Object>) WatermarkMasterStyle.class);
                CloseableKt.closeFinally(fileInputStream, null);
                Intrinsics.checkNotNullExpressionValue(watermarkMasterStyle, "use(...)");
                for (WatermarkMasterStyle.StyleLogo styleLogo : watermarkMasterStyle.getSupportLogos()) {
                    String titleId = styleLogo.getTitleId();
                    if (titleId != null) {
                        arrayList.add(titleId);
                    }
                }
                for (WatermarkMasterStyle.SupportBackground supportBackground : watermarkMasterStyle.getSupportBg()) {
                    String titleId2 = supportBackground.getTitleId();
                    if (titleId2 != null) {
                        arrayList.add(titleId2);
                    }
                }
            } catch (Throwable th7) {
                try {
                    throw th7;
                } catch (Throwable th8) {
                    CloseableKt.closeFinally(fileInputStream, th7);
                    throw th8;
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            linkedHashMap.put((String) next, next);
        }
        t2j t2j = t2j.f10193a;
        t2j.getClass();
        String str3 = "";
        for (p3j p3j : t2j.f(t2j, null, null, 7)) {
            String str4 = p3j.f8329a;
            if (str4 != null && !linkedHashMap.containsKey(str4) && !Intrinsics.areEqual(str4, str3)) {
                t2j.f10193a.getClass();
                Intrinsics.checkNotNullParameter(p3j, "text");
                try {
                    Result.Companion companion13 = Result.Companion;
                    ld5.a aVar7 = new ld5.a();
                    aVar7.f6623a = 5;
                    aVar7.b = 8;
                    aVar7.f = "word_id = ? ";
                    aVar7.g = new String[]{p3j.f8329a};
                    Integer a8 = new ld5(aVar7).a();
                    if (a8 == null) {
                        i = 0;
                    } else {
                        i = a8.intValue();
                    }
                    obj = Result.m99constructorimpl(Integer.valueOf(i));
                } catch (Throwable th9) {
                    Result.Companion companion14 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th9));
                }
                Throwable r12 = Result.m102exceptionOrNullimpl(obj);
                if (r12 != null) {
                    kg8.s("RestrictWatermarkMasterWordDataHelper", 3, null, new s2j(r12), 4);
                }
                boolean r13 = Result.m105isFailureimpl(obj);
                Integer num7 = obj;
                if (r13) {
                    num7 = 0;
                }
                if (((Number) num7).intValue() > 0) {
                    kg8.c("RestrictWatermarkDBHelper", 3, new b1j(str4));
                    str3 = str4;
                }
            }
        }
        if (tt7 != null) {
            g(tt7);
        }
    }

    public static s1j i(t1j t1j) {
        String str;
        String a2;
        String c2 = t1j.c();
        q1j b2 = t1j.b();
        String str2 = "";
        if (b2 == null || (str = b2.a()) == null) {
            str = str2;
        }
        q1j a3 = t1j.a();
        if (!(a3 == null || (a2 = a3.a()) == null)) {
            str2 = a2;
        }
        return new s1j(c2, str, str2, t1j.d());
    }

    public static v1j j(e3j e3j, String str, int i) {
        String str2;
        String str3;
        String str4;
        String a2;
        String a3;
        String a4;
        String c2 = e3j.c();
        String e2 = e3j.e();
        String d2 = e3j.d();
        q1j f2 = e3j.f();
        String str5 = "";
        if (f2 == null || (a4 = f2.a()) == null) {
            str2 = str5;
        } else {
            str2 = a4;
        }
        q1j b2 = e3j.b();
        if (b2 == null || (a3 = b2.a()) == null) {
            str3 = str5;
        } else {
            str3 = a3;
        }
        q1j a5 = e3j.a();
        if (a5 == null || (a2 = a5.a()) == null) {
            str4 = str5;
        } else {
            str4 = a2;
        }
        String g2 = e3j.g();
        if (str != null) {
            str5 = str;
        }
        return new v1j(c2, e2, str5, d2, str2, str3, str4, g2, i, 512);
    }

    public static void k(p2j p2j, ArrayList arrayList) {
        String str = p2j.f8324a;
        if (str != null) {
            f3j f3j = new f3j(RestrictWatermarkResourceType.JSON.getValue(), 0, 162, str, null, p2j.f, p2j.g, null, str, p2j.j);
            h2j h2j = h2j.f4894a;
            if (!h2j.e(f3j)) {
                f3j = null;
            }
            if (f3j != null) {
                arrayList.add(f3j);
                return;
            }
            String n = h2j.n(p2j.g, str);
            if (n != null) {
                n2j.h(n2j.f7416a, p2j.a(p2j, null, null, n, 0, 1919));
            }
        }
    }

    public static szi l(o3j o3j, kh2 kh2, String str, String str2, String str3) {
        String str4;
        int i;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String a2;
        String c2;
        String a3;
        String d2 = o3j.d();
        q1j f2 = o3j.f();
        if (f2 == null || (a3 = f2.a()) == null) {
            str4 = "";
        } else {
            str4 = a3;
        }
        if (kh2 == null) {
            i = -1;
        } else {
            i = kh2.f();
        }
        if (kh2 == null || (str5 = kh2.a()) == null) {
            str5 = o3j.a();
        }
        if (kh2 == null || (str6 = kh2.c()) == null) {
            str6 = o3j.c();
        }
        if (kh2 == null || (str7 = kh2.b()) == null) {
            str7 = o3j.b();
        }
        if (kh2 == null || (str8 = kh2.e()) == null) {
            str8 = o3j.h();
        }
        if (kh2 == null || (str9 = kh2.d()) == null) {
            str9 = o3j.g();
        }
        if (kh2 == null || (str10 = kh2.g()) == null) {
            str10 = o3j.i();
        }
        r1j j = o3j.j();
        if (j == null || (c2 = j.c()) == null) {
            str11 = "";
        } else {
            str11 = c2;
        }
        if (o3j.j() == null || str3 == null) {
            str12 = "";
        } else {
            str12 = str3;
        }
        r1j j2 = o3j.j();
        if (j2 == null || (a2 = j2.a()) == null) {
            str13 = "";
        } else {
            str13 = a2;
        }
        return new szi(d2, str4, i, str5, str6, str, str7, str8, str2, str9, str10, str11, str12, str13, o3j.k());
    }

    public static Set n() {
        k2j.f6135a.getClass();
        return CollectionsKt.toSet(k2j.d(null, null));
    }

    public static String o(List list) {
        String str;
        boolean z;
        if (list != null) {
            StringBuffer stringBuffer = new StringBuffer();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                n3j n3j = (n3j) it.next();
                if (stringBuffer.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    stringBuffer.append(",");
                }
                stringBuffer.append(n3j.d());
            }
            str = stringBuffer.toString();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX INFO: finally extract failed */
    public static ArrayList p(xzi xzi, p2j p2j) {
        f3j q;
        f3j q2;
        f3j q3;
        xzi.getClass();
        Intrinsics.checkNotNullParameter(p2j, "styleEntity");
        ArrayList arrayList = new ArrayList();
        String str = p2j.h;
        if (!StringsKt.isBlank(str)) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                WatermarkMasterStyle watermarkMasterStyle = (WatermarkMasterStyle) new Gson().fromJson((Reader) new InputStreamReader(fileInputStream), (Class<Object>) WatermarkMasterStyle.class);
                CloseableKt.closeFinally(fileInputStream, null);
                Intrinsics.checkNotNullExpressionValue(watermarkMasterStyle, "use(...)");
                ArrayList arrayList2 = new ArrayList();
                WatermarkMasterStyle.Thumbnail thumbnail = watermarkMasterStyle.getThumbnail();
                String str2 = p2j.j;
                if (!(thumbnail == null || (q3 = xzi.q(thumbnail, watermarkMasterStyle.getStyleId(), str2, RestrictWatermarkResourceType.SMALL_THUMBNAIL)) == null)) {
                    arrayList2.add(q3);
                }
                WatermarkMasterStyle.Thumbnail largeThumbnail = watermarkMasterStyle.getLargeThumbnail();
                if (!(largeThumbnail == null || (q2 = xzi.q(largeThumbnail, watermarkMasterStyle.getStyleId(), str2, RestrictWatermarkResourceType.LARGE_THUMBNAIL)) == null)) {
                    arrayList2.add(q2);
                }
                WatermarkMasterStyle.Thumbnail cameraThumbnail = watermarkMasterStyle.getCameraThumbnail();
                if (!(cameraThumbnail == null || (q = xzi.q(cameraThumbnail, watermarkMasterStyle.getStyleId(), str2, RestrictWatermarkResourceType.CAMERA_THUMBNAIL)) == null)) {
                    arrayList2.add(q);
                }
                arrayList.addAll(arrayList2);
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        }
        return arrayList;
    }

    public static f3j r(String str, String str2, String str3, RestrictWatermarkResourceType restrictWatermarkResourceType, String str4, String str5, int i) {
        f3j f3j = new f3j(restrictWatermarkResourceType.getValue(), i, 34, str, null, str2, str3, null, str4, str5);
        if (h2j.f4894a.e(f3j)) {
            return f3j;
        }
        return null;
    }

    public static /* synthetic */ f3j s(xzi xzi, String str, String str2, String str3, RestrictWatermarkResourceType restrictWatermarkResourceType, String str4, String str5) {
        xzi.getClass();
        return r(str, str2, str3, restrictWatermarkResourceType, str4, str5, 1);
    }

    public static void t(ArrayList arrayList) {
        String str;
        String str2;
        String str3;
        String str4;
        String c2;
        String a2;
        String c3;
        String d2;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m3j m3j = (m3j) it.next();
            k2j k2j = k2j.f6135a;
            String h = m3j.h();
            String i = m3j.i();
            String a3 = m3j.a();
            String f2 = m3j.f();
            String e2 = m3j.e();
            o3j c4 = m3j.c();
            if (c4 == null || (d2 = c4.d()) == null) {
                str = "";
            } else {
                str = d2;
            }
            e3j g2 = m3j.g();
            if (g2 == null || (c3 = g2.c()) == null) {
                str2 = "";
            } else {
                str2 = c3;
            }
            uzi d3 = m3j.d();
            if (d3 == null || (a2 = d3.a()) == null) {
                str3 = "";
            } else {
                str3 = a2;
            }
            t1j b2 = m3j.b();
            if (b2 == null || (c2 = b2.c()) == null) {
                str4 = "";
            } else {
                str4 = c2;
            }
            l3j l3j = new l3j(h, i, a3, f2, e2, str, str2, str3, str4, o(m3j.j()), 1024);
            k2j.getClass();
            k2j.c(l3j);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0055 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean u() {
        /*
            java.util.Set r0 = n()
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 1
            if (r1 == 0) goto L_0x0010
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0010
            goto L_0x0056
        L_0x0010:
            java.util.Iterator r0 = r0.iterator()
        L_0x0014:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0056
            java.lang.Object r1 = r0.next()
            com.oplus.aiunit.vision.l3j r1 = (com.oplus.aiunit.vision.l3j) r1
            java.lang.String r1 = r1.e
            java.util.Date r3 = new java.util.Date
            r3.<init>()
            r4 = 0
            if (r1 == 0) goto L_0x0033
            int r5 = r1.length()
            if (r5 != 0) goto L_0x0031
            goto L_0x0033
        L_0x0031:
            r5 = r4
            goto L_0x0034
        L_0x0033:
            r5 = r2
        L_0x0034:
            if (r5 == 0) goto L_0x0037
            goto L_0x0052
        L_0x0037:
            java.text.SimpleDateFormat r5 = new java.text.SimpleDateFormat
            java.lang.String r6 = "yyyy-MM-dd"
            r5.<init>(r6)
            java.util.Date r1 = r5.parse(r1)
            if (r1 == 0) goto L_0x004a
            java.util.Date r1 = com.oplus.aiunit.vision.cj0.b(r1)
            goto L_0x004b
        L_0x004a:
            r1 = 0
        L_0x004b:
            if (r1 == 0) goto L_0x0052
            boolean r1 = r1.before(r3)
            goto L_0x0053
        L_0x0052:
            r1 = r4
        L_0x0053:
            if (r1 != 0) goto L_0x0014
            r2 = r4
        L_0x0056:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xzi.u():boolean");
    }

    public static boolean v(xzi xzi, String str, String str2) {
        Date date;
        Date date2 = new Date();
        xzi.getClass();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date parse = simpleDateFormat.parse(str);
        Date date3 = null;
        if (parse != null) {
            date = cj0.b(parse);
        } else {
            date = null;
        }
        Date parse2 = simpleDateFormat.parse(str2);
        if (parse2 != null) {
            date3 = cj0.b(parse2);
        }
        if (!date2.after(date) || !date2.before(date3)) {
            return false;
        }
        return true;
    }

    public static void x(l3j l3j) {
        Intrinsics.checkNotNullParameter(l3j, Downloads.Impl.COLUMN_APP_DATA);
        l3j.getClass();
        Intrinsics.checkNotNullParameter("1970-01-01", "<set-?>");
        l3j.d = "1970-01-01";
        Intrinsics.checkNotNullParameter("1970-01-01", "<set-?>");
        l3j.e = "1970-01-01";
        k2j k2j = k2j.f6135a;
        k2j.getClass();
        Intrinsics.checkNotNullParameter(l3j, Downloads.Impl.COLUMN_APP_DATA);
        if (l3j.f6604a != null) {
            k2j.e(k2j, l3j);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b8, code lost:
        if (r3.equals("jpg") == false) goto L_0x00ba;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void y(com.oplus.aiunit.vision.f3j r12) {
        /*
        // Method dump skipped, instructions count: 346
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xzi.y(com.oplus.aiunit.vision.f3j):void");
    }

    public final void a(RestrictWatermarkUpdateType restrictWatermarkUpdateType) {
        ArrayList<RestrictWatermarkUpdateType> arrayList = this.f12335a;
        if (!arrayList.contains(restrictWatermarkUpdateType)) {
            arrayList.add(restrictWatermarkUpdateType);
        }
    }

    public final f3j f(q1j q1j, String str) {
        String a2;
        f3j f3j;
        String str2;
        if (q1j == null || (a2 = q1j.a()) == null) {
            return null;
        }
        String c2 = q1j.c();
        String b2 = q1j.b();
        String a3 = q1j.a();
        if (a3 != null) {
            f3j = h2j.f4894a.b(a3);
        } else {
            f3j = null;
        }
        if (f3j != null) {
            str2 = f3j.i;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, str) || !Intrinsics.areEqual(f3j.e, b2)) {
            return s(this, a2, c2, b2, RestrictWatermarkResourceType.TRANS_FILE, a2, str);
        }
        if (!new tt7(f3j.f).e()) {
            return s(this, a2, c2, b2, RestrictWatermarkResourceType.TRANS_FILE, a2, str);
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0027, code lost:
        if (r3.k == 1) goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.l3j> m() {
        /*
            r6 = this;
            java.util.Set r0 = n()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x000d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0031
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.oplus.aiunit.vision.l3j r3 = (com.oplus.aiunit.vision.l3j) r3
            java.lang.String r4 = r3.d
            java.lang.String r5 = r3.e
            boolean r4 = v(r6, r4, r5)
            if (r4 == 0) goto L_0x002a
            int r3 = r3.k
            r4 = 1
            if (r3 != r4) goto L_0x002a
            goto L_0x002b
        L_0x002a:
            r4 = 0
        L_0x002b:
            if (r4 == 0) goto L_0x000d
            r1.add(r2)
            goto L_0x000d
        L_0x0031:
            com.oplus.aiunit.vision.xzi$d r6 = new com.oplus.aiunit.vision.xzi$d
            r6.<init>()
            com.oplus.aiunit.vision.xzi$e r0 = new com.oplus.aiunit.vision.xzi$e
            r0.<init>(r6)
            java.util.List r6 = kotlin.collections.CollectionsKt.sortedWith(r1, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xzi.m():java.util.List");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0031, code lost:
        if (com.oplus.aiunit.vision.d61.c(r0) != false) goto L_0x0083;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.f3j q(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle.Thumbnail r14, java.lang.String r15, java.lang.String r16, com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType r17) {
        /*
            r13 = this;
            java.lang.String r0 = r14.getBitmap()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0011
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 == 0) goto L_0x000f
            goto L_0x0011
        L_0x000f:
            r0 = r2
            goto L_0x0012
        L_0x0011:
            r0 = r1
        L_0x0012:
            r3 = 0
            if (r0 != 0) goto L_0x0083
            java.lang.String r0 = r14.getBitmap()
            if (r0 == 0) goto L_0x0022
            com.oplus.aiunit.vision.h2j r4 = com.oplus.aiunit.vision.h2j.f4894a
            com.oplus.aiunit.vision.f3j r0 = r4.l(r0, r2)
            goto L_0x0023
        L_0x0022:
            r0 = r3
        L_0x0023:
            if (r0 == 0) goto L_0x0033
            java.lang.String r0 = r0.f
            boolean r4 = kotlin.text.StringsKt.isBlank(r0)
            if (r4 != 0) goto L_0x0033
            boolean r0 = com.oplus.aiunit.vision.d61.c(r0)
            if (r0 != 0) goto L_0x0083
        L_0x0033:
            java.lang.String r0 = r14.getBitmapResName()
            java.lang.String r4 = r14.getBitmap()
            java.lang.String r5 = r14.getMd5()
            if (r0 == 0) goto L_0x004a
            boolean r6 = kotlin.text.StringsKt.isBlank(r0)
            if (r6 == 0) goto L_0x0048
            goto L_0x004a
        L_0x0048:
            r6 = r2
            goto L_0x004b
        L_0x004a:
            r6 = r1
        L_0x004b:
            if (r6 != 0) goto L_0x0083
            if (r4 == 0) goto L_0x0058
            boolean r6 = kotlin.text.StringsKt.isBlank(r4)
            if (r6 == 0) goto L_0x0056
            goto L_0x0058
        L_0x0056:
            r6 = r2
            goto L_0x0059
        L_0x0058:
            r6 = r1
        L_0x0059:
            if (r6 != 0) goto L_0x0083
            if (r5 == 0) goto L_0x0065
            boolean r6 = kotlin.text.StringsKt.isBlank(r5)
            if (r6 == 0) goto L_0x0064
            goto L_0x0065
        L_0x0064:
            r1 = r2
        L_0x0065:
            if (r1 != 0) goto L_0x0083
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x006d
            r7 = r1
            goto L_0x006e
        L_0x006d:
            r7 = r0
        L_0x006e:
            if (r4 != 0) goto L_0x0072
            r8 = r1
            goto L_0x0073
        L_0x0072:
            r8 = r4
        L_0x0073:
            if (r5 != 0) goto L_0x0077
            r9 = r1
            goto L_0x0078
        L_0x0077:
            r9 = r5
        L_0x0078:
            r6 = r13
            r10 = r17
            r11 = r15
            r12 = r16
            com.oplus.aiunit.vision.f3j r0 = s(r6, r7, r8, r9, r10, r11, r12)
            return r0
        L_0x0083:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xzi.q(com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$Thumbnail, java.lang.String, java.lang.String, com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType):com.oplus.aiunit.vision.f3j");
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x01ae  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0270  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x027d  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x0398  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x03a2  */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x0457  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x0461  */
    /* JADX WARNING: Removed duplicated region for block: B:255:0x026b A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01a4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean w(com.oplus.aiunit.vision.m3j r18) {
        /*
        // Method dump skipped, instructions count: 1130
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xzi.w(com.oplus.aiunit.vision.m3j):boolean");
    }

    public final boolean z(m3j m3j) {
        return v(this, m3j.f(), m3j.e());
    }
}
