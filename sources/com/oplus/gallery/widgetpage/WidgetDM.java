package com.oplus.gallery.widgetpage;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.util.Pair;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.a2o;
import com.oplus.aiunit.vision.a65;
import com.oplus.aiunit.vision.b2o;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.cg2;
import com.oplus.aiunit.vision.cm5;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.g2o;
import com.oplus.aiunit.vision.gc7;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.gw4;
import com.oplus.aiunit.vision.h2o;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.j3o;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.k73;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.loi;
import com.oplus.aiunit.vision.m3o;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.mli;
import com.oplus.aiunit.vision.qci;
import com.oplus.aiunit.vision.qjb;
import com.oplus.aiunit.vision.s7a;
import com.oplus.aiunit.vision.tg2;
import com.oplus.aiunit.vision.ut4;
import com.oplus.aiunit.vision.v1o;
import com.oplus.aiunit.vision.vv7;
import com.oplus.aiunit.vision.w1o;
import com.oplus.aiunit.vision.w8k;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.xp4;
import com.oplus.aiunit.vision.y1o;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zo5;
import com.oplus.aiunit.vision.zr7;
import com.oplus.gallery.business_lib.api.IWidgetDM;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: WidgetDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/widgetpage/WidgetDM;", "Lcom/oplus/gallery/business_lib/api/IWidgetDM;", "<init>", "()V", "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class WidgetDM implements IWidgetDM {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15921a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: WidgetDM.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<g2o> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final g2o invoke() {
            return new g2o();
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        new g2o();
        g2o.f(str);
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final Integer b() {
        w().getClass();
        return Integer.valueOf(g2o.e("recommended"));
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final void c(String str, String str2, String str3) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(str2, "displayListId");
        w().getClass();
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        ContentValues contentValues = new ContentValues();
        contentValues.put("dirty", (Integer) 0);
        contentValues.put("last_display_data", str3);
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 25;
        aVar.f = new String[]{"display_count_info"};
        aVar.g = "widget_code = ?";
        aVar.h = new String[]{str};
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        th = null;
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                if (cursor3.moveToNext()) {
                    String string = cursor3.getString(0);
                    if (string != null) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    String format = new SimpleDateFormat("yyyyMMdd").format(new Date());
                    jSONObject.put(format, jSONObject.optInt(format) + 1);
                    while (jSONObject.length() > 2) {
                        jSONObject.remove(jSONObject.keys().next());
                    }
                    contentValues.put("display_count_info", jSONObject.toString());
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        h6n.a aVar2 = new h6n.a();
        aVar2.f6623a = 0;
        aVar2.b = 25;
        aVar2.g = "widget_code = ?";
        aVar2.h = new String[]{str};
        aVar2.f = new ut4(contentValues);
        new h6n(aVar2).a();
        Intrinsics.checkNotNullParameter(str2, "displayListId");
        gfi.a aVar3 = new gfi.a();
        aVar3.f6623a = 0;
        aVar3.b = 20;
        aVar3.h = new vv7();
        aVar3.f = MediaSetUtils.c(new String[]{"_data"}, "widget_display_list", gc7.a("display_list_id = '", str2, '\''), null, -1, -1);
        ArrayList arrayList = (ArrayList) cg2.a(aVar3);
        String b = k73.b("display_list_id = '", str2, "' AND ((invalid = 1) OR (", m65.H(arrayList.size(), "_data"), "))");
        ld5.a aVar4 = new ld5.a();
        aVar4.f6623a = 0;
        aVar4.b = 26;
        aVar4.f = b;
        Intrinsics.checkNotNull(arrayList);
        aVar4.g = (String[]) arrayList.toArray(new String[0]);
        Integer a2 = new ld5(aVar4).a();
        kg8.e("WidgetDatabaseHelper", "deleteInvalidDisplayList: " + a2, th);
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final String d() {
        new a2o();
        JSONObject jSONObject = new JSONObject();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 25;
        aVar.m = new y1o();
        Object a2 = aVar.b().a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        jSONObject.put("widget_set", (JSONArray) a2);
        ebi.a aVar2 = new ebi.a();
        aVar2.f6623a = 0;
        aVar2.b = 26;
        aVar2.g = "((display_list_id != 'recommended') AND (invalid != 1)) OR (invalid = 2)";
        aVar2.k = "_id ASC";
        aVar2.m = new zr7(1);
        Object a3 = aVar2.b().a();
        Intrinsics.checkNotNullExpressionValue(a3, "exec(...)");
        jSONObject.put("widget_display_list", (JSONArray) a3);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        return jSONObject2;
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final Integer e(String str, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "galleryIds");
        Intrinsics.checkNotNullParameter(str, "displayListId");
        w().getClass();
        Intrinsics.checkNotNullParameter(arrayList, "galleryIds");
        Intrinsics.checkNotNullParameter(str, "displayListId");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"_id", "_data"};
        aVar.g = m65.E("_id", arrayList);
        aVar.m = new zo5();
        Map map = (Map) qci.a(aVar);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) map.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (str2 != null) {
                arrayList2.add(str2);
            }
        }
        return Integer.valueOf(g2o.a(str, arrayList2));
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final ExtraMap f(Context context, fue fue) {
        v1o v1o;
        int i;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fue, "path");
        wmc h = j45.h(fue);
        ExtraMap extraMap = null;
        if (h instanceof v1o) {
            v1o = (v1o) h;
        } else {
            v1o = null;
        }
        if (v1o != null) {
            Lazy lazy = w1o.f11526a;
            Intrinsics.checkNotNullParameter(v1o, "<this>");
            extraMap = new ExtraMap();
            String str2 = v1o.A;
            extraMap.put("widget_code", str2);
            int i2 = v1o.B;
            if (i2 == 1) {
                str2 = "recommended";
            }
            extraMap.put("display_list_id", str2);
            extraMap.put("widget_mode", Integer.valueOf(i2));
            Lazy lazy2 = w1o.f11526a;
            xp4 xp4 = (xp4) ((Map) lazy2.getValue()).get(Integer.valueOf(i2));
            int i3 = 0;
            if (xp4 != null) {
                i = xp4.getTextResIdOfRemoveFromListMenu();
            } else {
                i = 0;
            }
            extraMap.put("text_of_remove_from_list_menu", Integer.valueOf(i));
            xp4 xp42 = (xp4) ((Map) lazy2.getValue()).get(Integer.valueOf(i2));
            if (xp42 != null) {
                i3 = xp42.getToastResIdAfterAllRemoved();
            }
            extraMap.put("toast_after_all_removed", Integer.valueOf(i3));
            xp4 xp43 = (xp4) ((Map) lazy2.getValue()).get(Integer.valueOf(i2));
            if (xp43 == null || (str = xp43.getTrackModeName()) == null) {
                str = "";
            }
            extraMap.put("widget_track_mode_name", str);
        }
        return extraMap;
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final void g() {
        g2o g2o = new g2o();
        if (g2o.c() == 0) {
            kg8.e("WidgetDatabaseHelper", "generateRecommendedDisplayListIfNeeded: no recommended widget", null);
            return;
        }
        Intrinsics.checkNotNullExpressionValue("display_list_id = 'recommended' AND invalid != 2", "toString(...)");
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = 26;
        aVar.f = "display_list_id = 'recommended' AND invalid != 2";
        Integer a2 = new ld5(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        int intValue = a2.intValue();
        int b = g2o.b(20);
        h6n.a aVar2 = new h6n.a();
        aVar2.f6623a = 0;
        aVar2.b = 25;
        aVar2.g = "mode = 1";
        ContentValues contentValues = new ContentValues();
        contentValues.put("dirty", (Integer) 1);
        aVar2.f = new ut4(contentValues);
        new h6n(aVar2).a();
        kg8.e("WidgetDatabaseHelper", "generateRecommendedDisplayListIfNeeded: deleteCount=" + intValue + " insertCount=" + b, null);
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final List<Integer> h() {
        w().getClass();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = " SELECT  COUNT(widget_set.widget_code)  FROM widget_set INNER JOIN widget_display_list ON widget_set.widget_code = widget_display_list.display_list_id WHERE widget_set.mode = 2 GROUP BY widget_set.widget_code";
        aVar.h = new w8k();
        Object a2 = new gfi(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        return (List) a2;
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final int i() {
        w().getClass();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 26;
        aVar.f = m65.l();
        aVar.g = "display_list_id = 'recommended'  AND invalid = 2";
        aVar.m = new gw4();
        return ((Number) loi.a(aVar, "exec(...)")).intValue();
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final boolean j(String str, ArrayList arrayList) {
        int i;
        String str2;
        Intrinsics.checkNotNullParameter(arrayList, "filePathList");
        Intrinsics.checkNotNullParameter(str, "displayListId");
        g2o w = w();
        w.getClass();
        Intrinsics.checkNotNullParameter(arrayList, "filePathList");
        Intrinsics.checkNotNullParameter(str, "displayListId");
        StringBuilder sb = new StringBuilder();
        sb.append("display_list_id = '" + str + '\'');
        sb.append(" AND ");
        sb.append(m65.G(arrayList.size(), "_data"));
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        String[] strArr = b2o.f2199a;
        if (ArraysKt.contains(strArr, str)) {
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 26;
            aVar.g = sb2;
            aVar.h = (String[]) arrayList.toArray(new String[0]);
            ContentValues contentValues = new ContentValues();
            contentValues.put("invalid", (Integer) 2);
            aVar.f = new ut4(contentValues);
            Integer a2 = new h6n(aVar).a();
            Intrinsics.checkNotNull(a2);
            i = a2.intValue();
        } else {
            ld5.a aVar2 = new ld5.a();
            aVar2.f6623a = 0;
            aVar2.b = 26;
            aVar2.f = sb2;
            aVar2.g = (String[]) arrayList.toArray(new String[0]);
            Integer a3 = new ld5(aVar2).a();
            Intrinsics.checkNotNull(a3);
            i = a3.intValue();
        }
        if (i > 0 && Intrinsics.areEqual(str, "recommended")) {
            w.b(i);
        }
        if (ArraysKt.contains(strArr, str)) {
            str2 = "mode = '" + (Intrinsics.areEqual(str, "recommended") ? 1 : 0) + '\'';
        } else {
            str2 = gc7.a("widget_code = '", str, '\'');
        }
        h6n.a aVar3 = new h6n.a();
        aVar3.f6623a = 0;
        aVar3.b = 25;
        aVar3.g = str2;
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("dirty", (Integer) 1);
        aVar3.f = new ut4(contentValues2);
        Integer a4 = new h6n(aVar3).a();
        Intrinsics.checkNotNullExpressionValue(a4, "exec(...)");
        kg8.e("WidgetDatabaseHelper", cfi.a("removeFromDisplayList: itemCount=", i, " dirtyWidgetCount=", a4.intValue()), null);
        if (i > 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final void k(Application application, String str) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        m3o.f7029a.getClass();
        m3o.a(application, str).b();
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final Integer l(String str) {
        Intrinsics.checkNotNullParameter(str, "displayListId");
        w().getClass();
        return Integer.valueOf(g2o.e(str));
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final void m() {
        w().getClass();
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 25;
        ContentValues contentValues = new ContentValues();
        contentValues.put("dirty", (Integer) 1);
        aVar.f = new ut4(contentValues);
        new h6n(aVar).a();
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final boolean n(String str) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(str, "json");
        new a2o();
        Intrinsics.checkNotNullParameter(str, "json");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.e("WidgetBackupRestore", "restore, no data to restore, skip", null);
        } else {
            try {
                Result.Companion companion = Result.Companion;
                JSONObject jSONObject = new JSONObject(str);
                JSONArray jSONArray = jSONObject.getJSONArray("widget_set");
                Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                a2o.b(jSONArray);
                JSONArray jSONArray2 = jSONObject.getJSONArray("widget_display_list");
                Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
                a2o.a(jSONArray2);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.o("WidgetBackupRestore", "restore: failed ", r4);
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final int o(int i) {
        w().getClass();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 25;
        aVar.f = m65.l();
        aVar.g = bic.a("mode = ", i);
        aVar.m = new gw4();
        return ((Number) loi.a(aVar, "exec(...)")).intValue();
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final int p(String str) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        return a65.c(str);
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final boolean q(String str) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        w().getClass();
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        x2b.a aVar = new x2b.a();
        boolean z = false;
        aVar.f6623a = 0;
        aVar.b = 25;
        aVar.f = new mli(str, 1);
        if (new x2b(aVar).a() != null) {
            z = true;
        }
        kg8.e("WidgetDatabaseHelper", "addWidget: widgetCode:" + str + ", isSuccess:" + z, null);
        return z;
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final List r() {
        w().getClass();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 25;
        aVar.f = new String[]{"display_count_info"};
        aVar.m = new g2o.b();
        return (List) loi.a(aVar, "exec(...)");
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final Boolean s(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        w().getClass();
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        h6n.a aVar = new h6n.a();
        boolean z = false;
        aVar.f6623a = 0;
        aVar.b = 25;
        aVar.g = gc7.a("widget_code = '", str, '\'');
        ContentValues contentValues = new ContentValues();
        contentValues.put(RequestParamConstant.RSP_KEY_MODE, Integer.valueOf(i));
        contentValues.put("dirty", (Integer) 1);
        aVar.f = new ut4(contentValues);
        Integer a2 = new h6n(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        if (a2.intValue() > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final void t(int i, fue fue) {
        Intrinsics.checkNotNullParameter(fue, "itemPath");
        Intrinsics.checkNotNullParameter(fue, "itemPath");
        ynm.c(kom.b, "2006020003", "2006020", null, false, new j3o(i, fue), 12);
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final boolean u(String str, String str2) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "newWidgetCode");
        Intrinsics.checkNotNullParameter(str2, "oldWidgetCode");
        w().getClass();
        Intrinsics.checkNotNullParameter(str, "newWidgetCode");
        Intrinsics.checkNotNullParameter(str2, "oldWidgetCode");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        boolean z3 = true;
        if (g2o.d(str) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            g2o.f(str);
        }
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 25;
        aVar.f = new String[]{"display_count_info", "last_display_data"};
        aVar.g = gc7.a("widget_code = '", str2, '\'');
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        if (cursor == null || cursor.getCount() <= 0) {
            StringBuilder sb = new StringBuilder("updateWidgetCode: isExistOldWidgetCode:false, isExistNewWidgetCode:");
            Intrinsics.checkNotNullParameter(str, "widgetCode");
            if (g2o.d(str) <= 0) {
                z3 = false;
            }
            k3c.a(sb, z3, "WidgetDatabaseHelper", null);
        } else {
            cursor.moveToFirst();
            String string = cursor.getString(cursor.getColumnIndex("last_display_data"));
            String string2 = cursor.getString(cursor.getColumnIndex("display_count_info"));
            x2b.a aVar2 = new x2b.a();
            aVar2.f6623a = 0;
            aVar2.b = 25;
            aVar2.f = new s7a(str, string, string2) { // from class: com.oplus.aiunit.vision.e2o

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f3522a;
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;

                {
                    this.f3522a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj) {
                    Void r3 = (Void) obj;
                    String str3 = this.f3522a;
                    Intrinsics.checkNotNullParameter(str3, "$newWidgetCode");
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("widget_code", str3);
                    contentValues.put(RequestParamConstant.RSP_KEY_MODE, Integer.valueOf(a65.c(str3)));
                    contentValues.put("dirty", (Integer) 1);
                    contentValues.put("last_display_data", this.b);
                    contentValues.put("display_count_info", this.c);
                    return contentValues;
                }
            };
            if (new x2b(aVar2).a() == null) {
                StringBuilder sb2 = new StringBuilder("updateWidgetCode: insert fail, isExistNewWidgetCode:");
                Intrinsics.checkNotNullParameter(str, "widgetCode");
                if (g2o.d(str) <= 0) {
                    z3 = false;
                }
                k3c.a(sb2, z3, "WidgetDatabaseHelper", null);
            } else if (a65.c(str) == 1) {
                return true;
            } else {
                ebi.a aVar3 = new ebi.a();
                aVar3.f6623a = 0;
                aVar3.b = 26;
                aVar3.g = "display_list_id = ?";
                aVar3.h = new String[]{str2};
                aVar3.m = new qjb(1);
                List<cm5> list = (List) qci.a(aVar3);
                List list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if3.b("updateDisplayListId: old widget display list is empty, widgetCode: ", str2, "WidgetDatabaseHelper", null);
                    return true;
                }
                ebi.a aVar4 = new ebi.a();
                aVar4.f6623a = 0;
                aVar4.b = 26;
                aVar4.f = m65.l();
                aVar4.g = "display_list_id = ?";
                aVar4.h = new String[]{str};
                aVar4.m = new gw4();
                if (((Number) loi.a(aVar4, "exec(...)")).intValue() > 0) {
                    kg8.e("WidgetDatabaseHelper", "updateDisplayListId: new widget display list is exist, widgetCode: ".concat(str), null);
                    return true;
                }
                ArrayList arrayList = new ArrayList();
                Intrinsics.checkNotNull(list);
                for (cm5 cm5 : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_data", cm5.f2893a);
                    contentValues.put("invalid", Integer.valueOf(cm5.b));
                    contentValues.put("display_list_id", str);
                    arrayList.add(contentValues);
                }
                tg2.a aVar5 = new tg2.a();
                aVar5.f6623a = 0;
                aVar5.b = 26;
                aVar5.f = new s7a(arrayList) { // from class: com.oplus.aiunit.vision.f2o

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ List f3943a;

                    {
                        this.f3943a = r1;
                    }

                    @Override // com.oplus.aiunit.vision.s7a
                    public final Object convert(Object obj) {
                        Void r1 = (Void) obj;
                        List list3 = this.f3943a;
                        Intrinsics.checkNotNullParameter(list3, "$values");
                        return (ContentValues[]) list3.toArray(new ContentValues[0]);
                    }
                };
                Integer a2 = new tg2(aVar5).a();
                Intrinsics.checkNotNull(a2);
                a2.intValue();
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.api.IWidgetDM
    public final void v(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "filePathList");
        g2o w = w();
        w.getClass();
        if (g2o.c() == 0) {
            kg8.e("WidgetDatabaseHelper", "notifyFileRemoved: no recommended widget", null);
            return;
        }
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new gw4();
        aVar.f = m65.t("count(*)", new Pair("local_media", "widget_display_list"), new Pair("_data", "_data"), "display_list_id = 'recommended' AND (widget_display_list.invalid = 0)", null, null, -1, -1);
        Integer num = (Integer) cg2.a(aVar);
        kg8.c("WidgetDatabaseHelper", 3, new h2o(num));
        Intrinsics.checkNotNull(num);
        int intValue = 20 - num.intValue();
        if (intValue > 0) {
            w.b(intValue);
        }
    }

    public final g2o w() {
        return (g2o) this.f15921a.getValue();
    }
}
