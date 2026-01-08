package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.wn2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExportCShotOperation.kt */
@SourceDebugExtension({"SMAP\nExportCShotOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportCShotOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ExportCShotOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"})
/* loaded from: classes8.dex */
public final class ch7 extends gxc<Unit> {
    public int i = -1;
    public long j = -1;
    public ArrayList<fue> k = new ArrayList<>();
    public boolean l;
    public String m;

    /* compiled from: ExportCShotOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCheckAndPrepare] id is null";
        }
    }

    /* compiled from: ExportCShotOperation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCheckAndPrepare] cshotId is null";
        }
    }

    /* compiled from: ExportCShotOperation.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCheckAndPrepare] paths is null";
        }
    }

    /* compiled from: ExportCShotOperation.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCheckAndPrepare] inLockedMode is null";
        }
    }

    /* compiled from: ExportCShotOperation.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCheckAndPrepare] originSetPath is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ch7(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    public static void n(ch7 ch7, String str, String str2) {
        ch7.getClass();
        gxc.m(ch7, "result_error_no_data", null, new gxc.c(str, str2), false, 10);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        HashMap hashMap = new HashMap();
        hashMap.put("is_lock_mode", String.valueOf(this.l));
        hashMap.put("origin_album_set_path", this.m);
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.k);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "export_cshot";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Integer num;
        Unit unit;
        Long l;
        Unit unit2;
        ArrayList<fue> arrayList;
        boolean z;
        Boolean bool;
        Unit unit3;
        String str;
        Map<String, Object> map = this.b;
        Object obj = map.get("id");
        Unit unit4 = null;
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num != null) {
            this.i = num.intValue();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.i("ExportCShotOperation", a.INSTANCE, 2);
            n(this, "failed_param_no_data", "id is null");
            return false;
        }
        Object obj2 = map.get("cshot_id");
        if (obj2 instanceof Long) {
            l = (Long) obj2;
        } else {
            l = null;
        }
        if (l != null) {
            this.j = l.longValue();
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 == null) {
            kg8.i("ExportCShotOperation", b.INSTANCE, 2);
            n(this, "failed_param_no_data", "cshotId is null");
            return false;
        }
        Object obj3 = map.get("paths");
        if (obj3 instanceof ArrayList) {
            arrayList = (ArrayList) obj3;
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.i("ExportCShotOperation", c.INSTANCE, 2);
            n(this, "failed_param_no_data", "paths is null");
            return false;
        }
        this.k = arrayList;
        Object obj4 = map.get("in_locked_mode");
        if (obj4 instanceof Boolean) {
            bool = (Boolean) obj4;
        } else {
            bool = null;
        }
        if (bool != null) {
            this.l = bool.booleanValue();
            unit3 = Unit.INSTANCE;
        } else {
            unit3 = null;
        }
        if (unit3 == null) {
            kg8.i("ExportCShotOperation", d.INSTANCE, 2);
            n(this, "failed_param_no_data", "inLockedMode is null");
            return false;
        }
        Object obj5 = map.get("origin_set_path");
        if (obj5 instanceof String) {
            str = (String) obj5;
        } else {
            str = null;
        }
        if (str != null) {
            this.m = str;
            unit4 = Unit.INSTANCE;
        }
        if (unit4 != null) {
            return true;
        }
        kg8.i("ExportCShotOperation", e.INSTANCE, 2);
        n(this, "failed_param_no_data", "originSetPath is null");
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        vh7 vh7;
        String str;
        wn2 wn2 = wn2.f11773a;
        int i = this.i;
        wn2.getClass();
        wn2.b e2 = wn2.e(i);
        if (e2 == null) {
            kg8.i("ExportCShotOperation", eh7.INSTANCE, 2);
            n(this, "failed_process_data_invalid", "getInfoForReleaseCShot, null");
        } else {
            wni wni = new wni(this.j, this.k, this.i, e2, this.l, this.m, true);
            hoi hoi = hoi.f5160a;
            dh7 dh7 = new dh7(this);
            hoi.getClass();
            Intrinsics.checkNotNullParameter(wni, "releaseCShotData");
            Intrinsics.checkNotNullParameter(dh7, "onResult");
            xni xni = new xni(dh7);
            wn2.b bVar = wni.d;
            if (bVar == null) {
                kg8.s("ReleaseCShotHelper", 3, null, aoi.INSTANCE, 4);
            } else {
                List<fue> list = wni.b;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (fue fue : list) {
                    String str2 = fue.b;
                    Intrinsics.checkNotNullExpressionValue(str2, "getSuffix(...)");
                    arrayList.add(Integer.valueOf(Integer.parseInt(str2)));
                }
                if (arrayList.isEmpty()) {
                    kg8.s("ReleaseCShotHelper", 3, null, boi.INSTANCE, 4);
                } else {
                    ArrayList b2 = hoi.b(arrayList);
                    if (b2.isEmpty()) {
                        kg8.s("ReleaseCShotHelper", 3, null, coi.INSTANCE, 4);
                    } else {
                        boolean M = m65.M(com.oplus.gallery.standard_lib.file.utils.a.t(((cq1) b2.get(0)).f, true));
                        boolean z = bVar.f11775a;
                        if (M) {
                            vh7 = new gi7(wni, arrayList, b2, z);
                        } else {
                            vh7 = new hi7(wni, arrayList, b2, z);
                        }
                        vh7.run();
                        ArrayList arrayList2 = new ArrayList(vh7.f.entrySet());
                        if (arrayList2.isEmpty()) {
                            str = "";
                        } else {
                            CollectionsKt.sortWith(arrayList2, new Comparator(uh7.INSTANCE) { // from class: com.oplus.aiunit.vision.fh7

                                /* renamed from: a  reason: collision with root package name */
                                public final /* synthetic */ Function2 f4136a;

                                {
                                    this.f4136a = r1;
                                }

                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    Function2 function2 = this.f4136a;
                                    Intrinsics.checkNotNullParameter(function2, "$tmp0");
                                    return ((Number) function2.invoke(obj, obj2)).intValue();
                                }
                            });
                            Object key = ((Map.Entry) arrayList2.get(0)).getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                            str = (String) key;
                        }
                        xni.invoke((xni) str);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
