package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FreeFromGroupOperation.kt */
@SourceDebugExtension({"SMAP\nFreeFromGroupOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FreeFromGroupOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/FreeFromGroupOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1549#2:113\n1620#2,3:114\n*S KotlinDebug\n*F\n+ 1 FreeFromGroupOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/FreeFromGroupOperation\n*L\n86#1:113\n86#1:114,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ac8 extends gxc<Unit> {
    public final ArrayList<fue> i = new ArrayList<>();
    public long j = -1;
    public int k = -1;

    /* compiled from: FreeFromGroupOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, albumSetType invalid";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ac8(HashMap hashMap, Function2 function2) {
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
        return "free_from_group";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List list;
        boolean z;
        Long l;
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
            kg8.e("FreeFromGroupOperation", "onCheckAndPrepare, paths = null", null);
            return false;
        }
        Object obj2 = map.get("group_id");
        if (obj2 instanceof Long) {
            l = (Long) obj2;
        } else {
            l = null;
        }
        if (l == null || l.longValue() < 0) {
            gxc.m(this, "result_failed_unknown", null, new gxc.c("failed_param_no_data", null), false, 10);
            kg8.e("FreeFromGroupOperation", "onCheckAndPrepare, groupId invalid", null);
            return false;
        }
        this.j = l.longValue();
        Object obj3 = map.get("album_set_type");
        if (obj3 instanceof Integer) {
            num = (Integer) obj3;
        } else {
            num = null;
        }
        if (num == null || num.intValue() == -1) {
            gxc.m(this, "result_failed_unknown", null, new gxc.c("failed_param_no_data", null), false, 10);
            kg8.c("FreeFromGroupOperation", 3, a.INSTANCE);
            return false;
        }
        this.k = num.intValue();
        this.i.addAll(list2);
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        qlc qlc;
        qwb z;
        ArrayList<fue> arrayList = this.i;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<fue> it = arrayList.iterator();
        while (it.hasNext()) {
            fue next = it.next();
            MediaObject f = next.f();
            if (f instanceof qlc) {
                qlc = (qlc) f;
            } else {
                qlc = null;
            }
            if (qlc == null || (z = vlc.z(qlc)) == null) {
                kg8.o("FreeFromGroupOperation", "onRun, error path:" + next, null);
                break;
            }
            arrayList2.add(Long.valueOf((long) z.z()));
        }
        if (((IScanDM) u6j.b.b(IScanDM.class, ga5.f4494a)).T(this.k, this.j, arrayList2)) {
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
