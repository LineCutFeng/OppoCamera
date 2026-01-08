package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.tg2;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: HealthDBTableHelper.kt */
@SourceDebugExtension({"SMAP\nHealthDBTableHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthDBTableHelper.kt\ncom/oplus/gallery/business_lib/model/data/health/HealthDBTableHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,509:1\n1855#2,2:510\n1855#2,2:512\n1549#2:514\n1620#2,3:515\n13309#3,2:518\n1#4:520\n37#5,2:521\n*S KotlinDebug\n*F\n+ 1 HealthDBTableHelper.kt\ncom/oplus/gallery/business_lib/model/data/health/HealthDBTableHelper\n*L\n172#1:510,2\n322#1:512,2\n405#1:514\n405#1:515,3\n438#1:518,2\n226#1:521,2\n*E\n"})
/* loaded from: classes8.dex */
public final class tv9 {

    /* renamed from: a  reason: collision with root package name */
    public static final tv9 f10545a = new tv9();
    public static final String[] b = {e("_data", "scan_health"), e("media_type", "scan_health"), e("is_manual", "scan_health"), e("manual_date", "scan_health"), e("scan_date", "scan_health"), e(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "local_media")};
    public static final String c = m65.m("scan_health") + " AND scan_health.is_recycled = 0  AND scan_health.is_health = 1 ";

    /* compiled from: HealthDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "insertDataByManual newList is empty";
        }
    }

    /* compiled from: HealthDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends mz1<gw9> {
        public b(List<gw9> list) {
            super(list, 400);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.gw9>] */
        @Override // com.oplus.aiunit.vision.mz1
        public final List<gw9> b(List<? extends gw9> list) {
            Intrinsics.checkNotNullParameter(list, "items");
            tv9 tv9 = tv9.f10545a;
            tv9.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            List<? extends gw9> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (gw9 gw9 : list2) {
                fw9 fw9 = new fw9();
                fw9.f = gw9.f4817a;
                fw9.c = gw9.b;
                fw9.o = true;
                fw9.p = true;
                fw9.h = false;
                fw9.g = false;
                fw9.q = Long.valueOf(currentTimeMillis);
                arrayList.add(fw9);
            }
            tv9.c(arrayList);
            return CollectionsKt.emptyList();
        }
    }

    /* compiled from: HealthDBTableHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ List<gw9> $newList;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<gw9> list, long j) {
            super(0);
            this.$newList = list;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("insertDataByManual, insert ");
            nd5.a(this.$newList, sb, " items, cost time = ");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    public static String a(String str, Boolean bool, int i, int i2, boolean z, String str2) {
        String str3;
        StringBuilder a2 = yxh.a(" SELECT ", str, " FROM scan_health INNER JOIN local_media ON ");
        a2.append(f(f10545a, "_data"));
        a2.append(" = ");
        a2.append(e("_data", "local_media"));
        a2.append(" WHERE ");
        a2.append(c);
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            a2.append(" AND ");
            a2.append(e("is_manual", "scan_health"));
            a2.append(" = ");
            a2.append(booleanValue ? 1 : 0);
        }
        mu4.c(a2, " AND ", str2, " ORDER BY ");
        a2.append(e("scan_date", "scan_health"));
        if (z) {
            str3 = " DESC ";
        } else {
            str3 = " ASC ";
        }
        a2.append(str3);
        a2.append(",");
        a2.append(e("manual_date", "scan_health"));
        a2.append(str3);
        a2.append(" LIMIT ");
        a2.append(i);
        a2.append(",");
        a2.append(i2);
        String sb = a2.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }

    public static void b(List list) {
        Intrinsics.checkNotNullParameter(list, "newList");
        if (list.isEmpty()) {
            kg8.c("HealthDBTableHelper", 3, a.INSTANCE);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        new b(list).a();
        u7n.b(null, 53, 0);
        kg8.c("HealthDBTableHelper", 3, new c(list, currentTimeMillis));
    }

    public static void d(ArrayList arrayList, boolean z) {
        Intrinsics.checkNotNullParameter(arrayList, "updateList");
        if (arrayList.isEmpty()) {
            kg8.c("HealthDBTableHelper", 3, bw9.INSTANCE);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        new dw9(arrayList, z, currentTimeMillis).a();
        if (z) {
            u7n.b(null, 53, 0);
        }
        kg8.c("HealthDBTableHelper", 3, new ew9(arrayList, currentTimeMillis));
    }

    public static String e(String str, String str2) {
        return mu4.b(str2, FilenameUtils.EXTENSION_SEPARATOR, str);
    }

    public static /* synthetic */ String f(tv9 tv9, String str) {
        tv9.getClass();
        return e(str, "scan_health");
    }

    public final void c(ArrayList arrayList) {
        Object obj;
        Intrinsics.checkNotNullParameter(arrayList, "list");
        if (arrayList.isEmpty()) {
            kg8.c("HealthDBTableHelper", 3, uv9.INSTANCE);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            tg2.a aVar = new tg2.a();
            aVar.f6623a = 0;
            aVar.b = 53;
            aVar.f = new s7a(this, arrayList) { // from class: com.oplus.aiunit.vision.ov9

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ List f8237a;
                public final /* synthetic */ tv9 b;

                {
                    this.f8237a = r2;
                    this.b = r1;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj2) {
                    Void r10 = (Void) obj2;
                    List list = this.f8237a;
                    Intrinsics.checkNotNullParameter(list, "$list");
                    tv9 tv9 = this.b;
                    Intrinsics.checkNotNullParameter(tv9, "$this_runCatching");
                    ArrayList arrayList2 = new ArrayList();
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        fw9 fw9 = (fw9) list.get(i);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("_data", fw9.f);
                        contentValues.put("media_type", Integer.valueOf(fw9.c));
                        boolean z = fw9.o;
                        tv9.getClass();
                        contentValues.put("is_health", Integer.valueOf(z ? 1 : 0));
                        contentValues.put("invalid", Integer.valueOf(fw9.g ? 1 : 0));
                        contentValues.put("is_recycled", Integer.valueOf(fw9.h ? 1 : 0));
                        contentValues.put("is_manual", Integer.valueOf(fw9.p ? 1 : 0));
                        Long l = fw9.q;
                        if (l != null) {
                            contentValues.put("manual_date", Long.valueOf(l.longValue()));
                        }
                        Long l2 = fw9.r;
                        if (l2 != null) {
                            contentValues.put("scan_date", Long.valueOf(l2.longValue()));
                        }
                        String str = fw9.s;
                        if (str != null) {
                            contentValues.put("model_version", str);
                        }
                        arrayList2.add(contentValues);
                    }
                    return (ContentValues[]) arrayList2.toArray(new ContentValues[0]);
                }
            };
            obj = Result.m99constructorimpl(new tg2(aVar).a());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.s("HealthDBTableHelper", 3, null, new vv9(r6), 4);
        }
        kg8.c("HealthDBTableHelper", 3, new wv9(arrayList, currentTimeMillis));
    }
}
