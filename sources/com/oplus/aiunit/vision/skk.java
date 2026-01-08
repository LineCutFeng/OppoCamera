package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShowGroupOperation.kt */
@SourceDebugExtension({"SMAP\nShowGroupOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShowGroupOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ShowGroupOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,130:1\n1855#2:131\n1856#2:146\n1549#2:148\n1620#2,3:149\n372#3,7:132\n372#3,7:139\n215#4:147\n216#4:152\n*S KotlinDebug\n*F\n+ 1 ShowGroupOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ShowGroupOperation\n*L\n80#1:131\n80#1:146\n92#1:148\n92#1:149,3\n82#1:132,7\n83#1:139,7\n91#1:147\n91#1:152\n*E\n"})
/* loaded from: classes8.dex */
public final class skk extends gxc<Unit> {
    public boolean j;
    public final ArrayList<fue> i = new ArrayList<>();
    public final LinkedHashMap k = new LinkedHashMap();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public skk(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        Boolean bool;
        HashMap hashMap = new HashMap();
        Object obj = this.b.get("show_enable");
        String str = null;
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        if (bool != null) {
            str = bool.toString();
        }
        hashMap.put("show_enable", str);
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        Boolean bool;
        Object obj = this.b.get("show_enable");
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        if (bool == null || bool.booleanValue()) {
            return "remove_from_other_group";
        }
        return "move_to_other_group";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List list;
        boolean z;
        Boolean bool;
        Unit unit;
        Map<String, Object> map = this.b;
        Object obj = map.get("path_list");
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", "paths = null"), false, 10);
            kg8.e("ShowGroupOperation", "onCheckAndPrepare, paths = null", null);
            return false;
        }
        this.i.addAll(list2);
        Object obj2 = map.get("show_enable");
        if (obj2 instanceof Boolean) {
            bool = (Boolean) obj2;
        } else {
            bool = null;
        }
        if (bool != null) {
            this.j = bool.booleanValue();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit != null) {
            return true;
        }
        gxc.m(this, "result_error_no_data", null, iu.a("ShowGroupOperation", "onCheckAndPrepare, showEnable = null", null, "failed_param_no_data", "showEnable = null"), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        LinkedHashMap linkedHashMap;
        Object obj;
        wmc wmc;
        Iterator<fue> it = this.i.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            linkedHashMap = this.k;
            if (hasNext) {
                fue next = it.next();
                MediaObject f = next.f();
                if (f instanceof wmc) {
                    wmc = (wmc) f;
                } else {
                    wmc = null;
                }
                if (wmc instanceof uwe) {
                    Object obj2 = linkedHashMap.get(0);
                    if (obj2 == null) {
                        obj2 = new ArrayList();
                        linkedHashMap.put(0, obj2);
                    }
                    ((ArrayList) obj2).add(next);
                } else if (wmc instanceof l3f) {
                    Object obj3 = linkedHashMap.get(1);
                    if (obj3 == null) {
                        obj3 = new ArrayList();
                        linkedHashMap.put(1, obj3);
                    }
                    ((ArrayList) obj3).add(next);
                }
            } else {
                try {
                    break;
                } catch (Throwable th) {
                    Result.Companion companion = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        Result.Companion companion2 = Result.Companion;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            ArrayList<fue> arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            for (fue fue : arrayList) {
                String str = fue.b;
                Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
                arrayList2.add(Long.valueOf(Long.parseLong(str)));
            }
            ((IScanDM) u6j.b.b(IScanDM.class, ga5.f4494a)).J(intValue, arrayList2, this.j);
        }
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        if (Result.m106isSuccessimpl(obj)) {
            Unit unit = (Unit) obj;
            this.e.post(new z11(this, 2));
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
