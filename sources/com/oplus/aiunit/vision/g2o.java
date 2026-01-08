package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.tg2;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* compiled from: WidgetDatabaseHelper.kt */
@SourceDebugExtension({"SMAP\nWidgetDatabaseHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetDatabaseHelper.kt\ncom/oplus/gallery/widgetpage/helper/WidgetDatabaseHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,841:1\n1855#2,2:842\n1855#2:844\n1856#2:846\n1855#2,2:847\n1#3:845\n37#4,2:849\n37#4,2:851\n37#4,2:853\n37#4,2:855\n37#4,2:857\n*S KotlinDebug\n*F\n+ 1 WidgetDatabaseHelper.kt\ncom/oplus/gallery/widgetpage/helper/WidgetDatabaseHelper\n*L\n195#1:842,2\n463#1:844\n463#1:846\n477#1:847,2\n523#1:849,2\n533#1:851,2\n648#1:853,2\n207#1:855,2\n488#1:857,2\n*E\n"})
/* loaded from: classes11.dex */
public final class g2o {

    /* renamed from: a  reason: collision with root package name */
    public final String[] f4398a = {"/DCIM/Camera"};

    /* compiled from: WidgetDatabaseHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    /* compiled from: WidgetDatabaseHelper.kt */
    /* loaded from: classes11.dex */
    public static final class b implements s7a<Cursor, List<? extends Integer>> {

        /* renamed from: a  reason: collision with root package name */
        public final int f4399a = -1;

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s7a
        public final List<? extends Integer> convert(Cursor cursor) {
            JSONObject jSONObject;
            Cursor cursor2 = cursor;
            Intrinsics.checkNotNullParameter(cursor2, "cursor");
            Calendar instance = Calendar.getInstance();
            instance.add(6, this.f4399a);
            String format = new SimpleDateFormat("yyyyMMdd").format(instance.getTime());
            ArrayList arrayList = new ArrayList();
            while (cursor2.moveToNext()) {
                String string = cursor2.getString(0);
                if (string != null) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = new JSONObject();
                }
                arrayList.add(Integer.valueOf(jSONObject.optInt(format)));
            }
            return arrayList;
        }
    }

    static {
        new a();
    }

    public static int a(String str, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_data", (String) it.next());
            contentValues.put("display_list_id", str);
            arrayList2.add(contentValues);
        }
        tg2.a aVar = new tg2.a();
        aVar.f6623a = 0;
        aVar.b = 26;
        aVar.f = new emi(arrayList2, 1);
        Integer a2 = new tg2(aVar).a();
        kg8.e("WidgetDatabaseHelper", "addToDisplayList: displayListId=" + str + " count=" + a2, null);
        Intrinsics.checkNotNull(a2);
        return a2.intValue();
    }

    public static int c() {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 25;
        aVar.f = m65.l();
        aVar.g = "mode = 1";
        aVar.m = new gw4();
        return ((Number) loi.a(aVar, "exec(...)")).intValue();
    }

    public static int d(String str) {
        String a2 = gc7.a("widget_code = '", str, '\'');
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 25;
        aVar.f = m65.l();
        aVar.g = a2;
        aVar.m = new gw4();
        return ((Number) loi.a(aVar, "exec(...)")).intValue();
    }

    public static int e(String str) {
        Intrinsics.checkNotNullParameter(str, "displayListId");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 26;
        aVar.f = m65.l();
        aVar.g = if3.a("display_list_id = '", str, "' AND widget_display_list.invalid = 0");
        aVar.m = new gw4();
        return ((Number) loi.a(aVar, "exec(...)")).intValue();
    }

    public static void f(String str) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        if (d(str) > 0) {
            kg8.e("WidgetDatabaseHelper", "removeWidget: widgetCode:" + str, null);
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 25;
            aVar.f = "widget_code = ?";
            aVar.g = new String[]{str};
            new ld5(aVar).a();
            ld5.a aVar2 = new ld5.a();
            aVar2.f6623a = 0;
            aVar2.b = 26;
            aVar2.f = "display_list_id = ?";
            aVar2.g = new String[]{str};
            new ld5(aVar2).a();
        }
    }

    public final int b(int i) {
        List list;
        StringBuilder sb = new StringBuilder();
        sb.append((Object) y4h.a(true, this.f4398a, 0, 4));
        sb.append(" AND local_media._data IN ( SELECT senior_media._data FROM senior_media WHERE senior_score > 0  GROUP BY similar_group_id HAVING senior_score =  MAX (senior_score)) AND height / width <= 2 AND local_media._data NOT IN ( SELECT _data FROM widget_display_list WHERE display_list_id = 'recommended')");
        String c = MediaSetUtils.c(new String[]{"_data", GalleryOpenProvider.COLUMN_SENIOR_SCORE}, "senior_media", sb.toString(), "senior_score DESC", -1, -1);
        Intrinsics.checkNotNull(c);
        String str = StringsKt__StringsJVMKt.replace$default(c, "local_media.senior_score", GalleryOpenProvider.COLUMN_SENIOR_SCORE, false, 4, (Object) null);
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = str;
        aVar.h = new s7a(i) { // from class: com.oplus.aiunit.vision.d2o

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f3099a;

            {
                this.f3099a = r1;
            }

            @Override // com.oplus.aiunit.vision.s7a
            public final Object convert(Object obj) {
                Cursor cursor = (Cursor) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int columnIndex = cursor.getColumnIndex("_data");
                int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_SENIOR_SCORE);
                while (cursor.moveToNext()) {
                    if (cursor.getDouble(columnIndex2) < 3.700000047683716d) {
                        if ((!arrayList2.isEmpty()) || arrayList.size() >= this.f3099a) {
                            break;
                        }
                        String string = cursor.getString(columnIndex);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        arrayList.add(string);
                    } else {
                        String string2 = cursor.getString(columnIndex);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        arrayList2.add(string2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return arrayList;
                }
                return arrayList2;
            }
        };
        Object a2 = new gfi(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        List mutableList = CollectionsKt.toMutableList((Collection) ((List) a2));
        if (mutableList.isEmpty() && bq4.e("feature_is_sell_mode", false, 6)) {
            try {
                Result.Companion companion = Result.Companion;
                List<Integer> b2 = eg2.b();
                String G = m65.G(b2.size(), "bucket_id");
                String[] C = m65.C(b2);
                ebi.a aVar2 = new ebi.a();
                aVar2.f6623a = 3;
                aVar2.b = 1;
                aVar2.f = new String[]{"_data"};
                aVar2.g = G;
                aVar2.h = C;
                aVar2.m = new vv7();
                list = (List) new ebi(aVar2).a();
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c2 = vp1.c(th);
                if (c2 != null) {
                    kg8.o("WidgetDatabaseHelper", "getAvailableItemsForRecommendedModeInSellMode", c2);
                }
                list = null;
            }
            if (list != null) {
                mutableList.addAll(list);
            }
        }
        kg8.e("WidgetDatabaseHelper", "addToRecommendedDisplayList: availableList.size=" + mutableList.size(), null);
        if (mutableList.isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            if (!mutableList.isEmpty()) {
                arrayList.add((String) mutableList.remove(Random.Default.nextInt(mutableList.size())));
            }
        }
        kg8.e("WidgetDatabaseHelper", "addToRecommendedDisplayList: selectedList.size=" + arrayList.size(), null);
        return a("recommended", arrayList);
    }
}
