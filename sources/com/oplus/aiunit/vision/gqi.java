package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.business_lib.api.IScanDM;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RemoveFromLabelOperation.kt */
@SourceDebugExtension({"SMAP\nRemoveFromLabelOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoveFromLabelOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/RemoveFromLabelOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n1549#2:93\n1620#2,3:94\n*S KotlinDebug\n*F\n+ 1 RemoveFromLabelOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/RemoveFromLabelOperation\n*L\n75#1:93\n75#1:94,3\n*E\n"})
/* loaded from: classes8.dex */
public final class gqi extends gxc<Unit> {
    public final ArrayList<fue> i = new ArrayList<>();
    public int j = -1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gqi(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.i);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "remove_from_label";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List list;
        boolean z;
        Integer num;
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
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_invalid", null), false, 10);
            kg8.e("RemoveFromLabelOperation", "onCheckAndPrepare, paths = null", null);
            return false;
        }
        Object obj2 = map.get("label_id");
        if (obj2 instanceof Integer) {
            num = (Integer) obj2;
        } else {
            num = null;
        }
        if (num == null || num.intValue() < 0) {
            gxc.m(this, "result_failed_unknown", null, new gxc.c("failed_param_no_data", null), false, 10);
            kg8.e("RemoveFromLabelOperation", "onCheckAndPrepare, label id invalid", null);
            return false;
        }
        this.j = num.intValue();
        this.i.addAll(list2);
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        ArrayList<fue> arrayList = this.i;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<fue> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(fwb.i(it.next(), false, false));
        }
        if (((IScanDM) u6j.b.b(IScanDM.class, ga5.f4494a)).I(this.j, arrayList2)) {
            gxc.m(this, "result_success", null, null, false, 14);
        } else {
            gxc.m(this, "result_failed", null, new gxc.c("failed_unknown", null), false, 10);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
