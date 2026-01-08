package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MergeGroupOperation.kt */
@SourceDebugExtension({"SMAP\nMergeGroupOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MergeGroupOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MergeGroupOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1549#2:122\n1620#2,3:123\n1#3:126\n*S KotlinDebug\n*F\n+ 1 MergeGroupOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MergeGroupOperation\n*L\n77#1:122\n77#1:123,3\n*E\n"})
/* loaded from: classes8.dex */
public final class fyc extends gxc<Unit> {
    public boolean j;
    public final ArrayList<fue> i = new ArrayList<>();
    public int k = -1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fyc(HashMap hashMap, Function2 function2) {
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
        if (bool == null || !bool.booleanValue()) {
            return "merge_group";
        }
        return "merge_group_and_remove_from_other_group";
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
            gxc.m(this, "result_error_no_data", null, iu.a("MergeGroupOperation", "onCheckAndPrepare, paths = null", null, "failed_param_no_data", null), false, 10);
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
        gxc.m(this, "result_error_no_data", null, iu.a("MergeGroupOperation", "onCheckAndPrepare, showEnable = null", null, "failed_param_no_data", "showEnable = null"), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0150  */
    @Override // com.oplus.aiunit.vision.gxc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Unit j() {
        /*
        // Method dump skipped, instructions count: 355
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fyc.j():java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
