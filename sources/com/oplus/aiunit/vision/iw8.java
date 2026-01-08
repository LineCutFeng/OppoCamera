package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.tg2;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: GeoConfig.kt */
@SourceDebugExtension({"SMAP\nGeoConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,721:1\n1855#2,2:722\n1855#2,2:724\n1#3:726\n*S KotlinDebug\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig\n*L\n379#1:722,2\n397#1:724,2\n*E\n"})
/* loaded from: classes8.dex */
public final class iw8 extends rk {
    public static final iw8 j = new iw8();
    public static final Pattern k = Pattern.compile("((?<!\\\\)-)");
    public static final Pattern l = Pattern.compile("((?<!\\\\)\\|)");

    /* compiled from: GeoConfig.kt */
    @VisibleForTesting
    @SourceDebugExtension({"SMAP\nGeoConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$LocationBean\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,721:1\n766#2:722\n857#2,2:723\n1855#2,2:725\n*S KotlinDebug\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$LocationBean\n*L\n649#1:722\n649#1:723,2\n650#1:725,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f5657a;
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;
        public final String g;
        public final boolean h;

        public a(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(str, "nameStr");
            Intrinsics.checkNotNullParameter(str2, "matchStr");
            this.f5657a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = str6;
            this.g = str7;
            this.h = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f5657a, aVar.f5657a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f) && Intrinsics.areEqual(this.g, aVar.g) && this.h == aVar.h) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int b = nl.b(this.b, this.f5657a.hashCode() * 31, 31);
            int i5 = 0;
            String str = this.c;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i6 = (b + i) * 31;
            String str2 = this.d;
            if (str2 == null) {
                i2 = 0;
            } else {
                i2 = str2.hashCode();
            }
            int i7 = (i6 + i2) * 31;
            String str3 = this.e;
            if (str3 == null) {
                i3 = 0;
            } else {
                i3 = str3.hashCode();
            }
            int i8 = (i7 + i3) * 31;
            String str4 = this.f;
            if (str4 == null) {
                i4 = 0;
            } else {
                i4 = str4.hashCode();
            }
            int i9 = (i8 + i4) * 31;
            String str5 = this.g;
            if (str5 != null) {
                i5 = str5.hashCode();
            }
            return Boolean.hashCode(this.h) + ((i9 + i5) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LocationBean(nameStr=");
            sb.append(this.f5657a);
            sb.append(", matchStr=");
            sb.append(this.b);
            sb.append(", matchLevelStr=");
            sb.append(this.c);
            sb.append(", transformStr=");
            sb.append(this.d);
            sb.append(", blockStr=");
            sb.append(this.e);
            sb.append(", copyStr=");
            sb.append(this.f);
            sb.append(", moveStr=");
            sb.append(this.g);
            sb.append(", keepShow=");
            return lg2.c(sb, this.h, ')');
        }
    }

    /* compiled from: GeoConfig.kt */
    @VisibleForTesting
    @SourceDebugExtension({"SMAP\nGeoConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$LocationToCVConvert\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,721:1\n26#2:722\n*S KotlinDebug\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$LocationToCVConvert\n*L\n703#1:722\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b implements s7a<Void, ContentValues[]> {

        /* renamed from: a  reason: collision with root package name */
        public final List<a> f5658a;

        public b(ArrayList arrayList) {
            this.f5658a = arrayList;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s7a
        public final ContentValues[] convert(Void r7) {
            String str;
            List<a> list = this.f5658a;
            if (list == null) {
                kg8.o("GeoConfig", "locationBeans is null", null);
                return new ContentValues[0];
            }
            int size = list.size();
            ContentValues[] contentValuesArr = new ContentValues[size];
            for (int i = 0; i < size; i++) {
                ContentValues contentValues = new ContentValues();
                a aVar = list.get(i);
                contentValues.put("name", aVar.f5657a);
                contentValues.put("matchs", aVar.b);
                contentValues.put("match_levels", aVar.c);
                contentValues.put("transforms", aVar.d);
                contentValues.put("block", aVar.e);
                contentValues.put("copy", aVar.f);
                contentValues.put("move", aVar.g);
                if (aVar.h) {
                    str = "1";
                } else {
                    str = "0";
                }
                contentValues.put("keep_show", str);
                Unit unit = Unit.INSTANCE;
                contentValuesArr[i] = contentValues;
            }
            return contentValuesArr;
        }
    }

    /* compiled from: GeoConfig.kt */
    @VisibleForTesting
    @SourceDebugExtension({"SMAP\nGeoConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$ToLocationConvert\n+ 2 Cursor.kt\nandroidx/core/database/CursorKt\n*L\n1#1,721:1\n112#2:722\n112#2:723\n112#2:724\n112#2:725\n112#2:726\n112#2:727\n*S KotlinDebug\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$ToLocationConvert\n*L\n672#1:722\n673#1:723\n674#1:724\n675#1:725\n676#1:726\n677#1:727\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c implements s7a<Cursor, List<? extends a>> {

        /* renamed from: a  reason: collision with root package name */
        public static final String[] f5659a = {"name", "matchs", "match_levels", "transforms", "block", "copy", "move", "keep_show"};

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s7a
        public final List<? extends a> convert(Cursor cursor) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            Cursor cursor2 = cursor;
            if (cursor2 == null) {
                return null;
            }
            List createListBuilder = CollectionsKt.createListBuilder();
            while (cursor2.moveToNext()) {
                String string = cursor2.getString(0);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = cursor2.getString(1);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                if (cursor2.isNull(2)) {
                    str = null;
                } else {
                    str = cursor2.getString(2);
                }
                if (cursor2.isNull(3)) {
                    str2 = null;
                } else {
                    str2 = cursor2.getString(3);
                }
                if (cursor2.isNull(4)) {
                    str3 = null;
                } else {
                    str3 = cursor2.getString(4);
                }
                if (cursor2.isNull(5)) {
                    str4 = null;
                } else {
                    str4 = cursor2.getString(5);
                }
                if (cursor2.isNull(6)) {
                    str5 = null;
                } else {
                    str5 = cursor2.getString(6);
                }
                if (cursor2.isNull(7)) {
                    str6 = null;
                } else {
                    str6 = cursor2.getString(7);
                }
                createListBuilder.add(new a(string, string2, str, str2, Intrinsics.areEqual(str6, "1"), str3, str4, str5));
            }
            return CollectionsKt.build(createListBuilder);
        }
    }

    /* compiled from: GeoConfig.kt */
    @SourceDebugExtension({"SMAP\nGeoConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$loadDefaultConfig$1\n+ 2 CloseableExt.kt\ncom/oplus/gallery/foundation/util/ext/CloseableExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,721:1\n25#2,6:722\n31#2,2:729\n1#3:728\n1#3:731\n*S KotlinDebug\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$loadDefaultConfig$1\n*L\n172#1:722,6\n172#1:729,2\n172#1:728\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            ArrayList arrayList;
            StringBuilder sb = new StringBuilder("loadDefaultConfig: ");
            iw8 iw8 = iw8.j;
            sb.append(iw8.f);
            ArrayList arrayList2 = null;
            kg8.e("GeoConfig", sb.toString(), null);
            InputStream a2 = iw8.a();
            if (a2 != null) {
                try {
                    arrayList = iw8.q(a2);
                    try {
                        Result.Companion companion = Result.Companion;
                        a2.close();
                        Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    try {
                        kg8.o("CloseableExt", "safeUse: ", th2);
                        try {
                            Result.Companion companion3 = Result.Companion;
                            a2.close();
                            Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion4 = Result.Companion;
                            Result.m99constructorimpl(ResultKt.createFailure(th3));
                        }
                        arrayList = null;
                    } catch (Throwable th4) {
                        try {
                            Result.Companion companion5 = Result.Companion;
                            a2.close();
                            Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th5) {
                            Result.Companion companion6 = Result.Companion;
                            Result.m99constructorimpl(ResultKt.createFailure(th5));
                        }
                        throw th4;
                    }
                }
                if (arrayList != null) {
                    iw8.j.getClass();
                    iw8.s(arrayList);
                    arrayList2 = arrayList;
                }
            }
            return Boolean.valueOf(arrayList2 != null);
        }
    }

    /* compiled from: GeoConfig.kt */
    @SourceDebugExtension({"SMAP\nGeoConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$loadRemoteConfig$1\n+ 2 CloseableExt.kt\ncom/oplus/gallery/foundation/util/ext/CloseableExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,721:1\n25#2,6:722\n31#2,2:729\n1#3:728\n1#3:731\n*S KotlinDebug\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$loadRemoteConfig$1\n*L\n167#1:722,6\n167#1:729,2\n167#1:728\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            ArrayList arrayList;
            StringBuilder sb = new StringBuilder("loadRemoteConfig: ");
            iw8 iw8 = iw8.j;
            sb.append(iw8.e);
            ArrayList arrayList2 = null;
            kg8.e("GeoConfig", sb.toString(), null);
            ByteArrayInputStream b = iw8.b();
            if (b != null) {
                try {
                    arrayList = iw8.q(b);
                    try {
                        Result.Companion companion = Result.Companion;
                        b.close();
                        Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    try {
                        kg8.o("CloseableExt", "safeUse: ", th2);
                        try {
                            Result.Companion companion3 = Result.Companion;
                            b.close();
                            Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion4 = Result.Companion;
                            Result.m99constructorimpl(ResultKt.createFailure(th3));
                        }
                        arrayList = null;
                    } catch (Throwable th4) {
                        try {
                            Result.Companion companion5 = Result.Companion;
                            b.close();
                            Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th5) {
                            Result.Companion companion6 = Result.Companion;
                            Result.m99constructorimpl(ResultKt.createFailure(th5));
                        }
                        throw th4;
                    }
                }
                if (arrayList != null) {
                    iw8.j.getClass();
                    iw8.s(arrayList);
                    arrayList2 = arrayList;
                }
            }
            return Boolean.valueOf(arrayList2 != null);
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        List<String> listOf = CollectionsKt.listOf((Object[]) new String[]{"common_area_list_config_xml", "common_area_list_config_version"});
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listOf, "keyList");
        SharedPreferences.Editor edit = r8j.f(context, "pref_component").edit();
        for (String str : listOf) {
            edit.remove(str);
        }
        edit.apply();
        j.e();
    }

    public iw8() {
        super(lw8.f6945a, "geo_config.xml", "geo_config_version");
    }

    public static final eq4 o(iw8 iw8, ArrayList arrayList, eq4 eq4) {
        iw8.getClass();
        eq4 eq42 = null;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pattern pattern = k;
                Intrinsics.checkNotNullExpressionValue(pattern, "REGEX_CONNECT");
                List list = StringsKt__StringsJVMKt.split$default((String) it.next(), pattern, 0, 2, null);
                int parseInt = Integer.parseInt((String) list.get(0));
                int parseInt2 = Integer.parseInt((String) list.get(1));
                j.getClass();
                Map mutableMap = MapsKt.toMutableMap(eq4.b);
                mutableMap.put(Integer.valueOf(parseInt2), mutableMap.get(Integer.valueOf(parseInt)));
                Unit unit = Unit.INSTANCE;
                eq42 = new eq4(mutableMap, eq4.f3800a);
            }
        }
        return eq42;
    }

    public static final eq4 p(iw8 iw8, ArrayList arrayList, eq4 eq4) {
        iw8.getClass();
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        eq4 eq42 = null;
        while (it.hasNext()) {
            Pattern pattern = k;
            Intrinsics.checkNotNullExpressionValue(pattern, "REGEX_CONNECT");
            List list = StringsKt__StringsJVMKt.split$default((String) it.next(), pattern, 0, 2, null);
            int parseInt = Integer.parseInt((String) list.get(0));
            int parseInt2 = Integer.parseInt((String) list.get(1));
            j.getClass();
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < 7; i++) {
                linkedList.add(eq4.b.get(Integer.valueOf(i)));
            }
            for (int i2 = parseInt; i2 < parseInt2; i2++) {
                linkedList.add(i2, null);
            }
            int i3 = (parseInt2 - parseInt) + parseInt;
            while (i3 < linkedList.size()) {
                if (linkedList.get(i3) == null) {
                    linkedList.remove(i3);
                } else {
                    i3++;
                }
            }
            Map createMapBuilder = MapsKt.createMapBuilder();
            for (int i4 = 0; i4 < 7; i4++) {
                createMapBuilder.put(Integer.valueOf(i4), CollectionsKt.getOrNull(linkedList, i4));
            }
            Unit unit = Unit.INSTANCE;
            eq42 = new eq4(MapsKt.build(createMapBuilder), eq4.f3800a);
        }
        return eq42;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.VisibleForTesting
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList q(java.io.InputStream r16) {
        /*
        // Method dump skipped, instructions count: 314
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.iw8.q(java.io.InputStream):java.util.ArrayList");
    }

    @VisibleForTesting
    public static String r(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "\\\\", "\\", false, 4, (Object) null), "\\|", "|", false, 4, (Object) null), "\\-", "-", false, 4, (Object) null);
    }

    @VisibleForTesting
    public static void s(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "locations");
        kg8.e("GeoConfig", "changeDbData: " + arrayList.size(), null);
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 2;
        aVar.b = 6;
        aVar.e.put("no-notify", "1");
        new ld5(aVar).a();
        tg2.a aVar2 = new tg2.a();
        aVar2.f6623a = 2;
        aVar2.b = 6;
        aVar2.e.put("no-notify", "1");
        aVar2.f = new b(arrayList);
        new tg2(aVar2).a();
        u7n.b(null, 6, 2);
    }

    public static String t(String str) {
        return if3.a("%|", str, "|%");
    }

    @Override // com.oplus.aiunit.vision.rk
    public final String c() {
        return "GeoConfig";
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        return ((Boolean) qi8.b("loadDefaultConfig", d.INSTANCE)).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        return ((Boolean) qi8.b("loadRemoteConfig", e.INSTANCE)).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean i() {
        return false;
    }
}
