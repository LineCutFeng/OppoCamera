package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wn2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ReleaseCShotOperation.kt */
@SourceDebugExtension({"SMAP\nReleaseCShotOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReleaseCShotOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ReleaseCShotOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
/* loaded from: classes8.dex */
public final class ioi extends gxc<Unit> {
    public int i = -1;
    public long j = -1;
    public ArrayList<fue> k = new ArrayList<>();
    public boolean l;
    public String m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ioi(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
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
        return "release_cshot";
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
        Unit unit4;
        Map<String, Object> map = this.b;
        Object obj = map.get("id");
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
            gxc.m(this, "result_error_no_data", null, iu.a("ReleaseCShotOperation", "onCheckAndPrepare, id is null", null, "failed_param_no_data", "id is null"), false, 10);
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
            gxc.m(this, "result_error_no_data", null, iu.a("ReleaseCShotOperation", "onCheckAndPrepare, cshotId is null", null, "failed_param_no_data", "cshotId is null"), false, 10);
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
            gxc.m(this, "result_error_no_data", null, iu.a("ReleaseCShotOperation", "onCheckAndPrepare, paths is null", null, "failed_param_no_data", "paths is null"), false, 10);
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
            gxc.m(this, "result_error_no_data", null, iu.a("ReleaseCShotOperation", "onCheckAndPrepare, inLockedMode is null", null, "failed_param_no_data", "inLockedMode is null"), false, 10);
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
        } else {
            unit4 = null;
        }
        if (unit4 != null) {
            return true;
        }
        gxc.m(this, "result_error_no_data", null, iu.a("ReleaseCShotOperation", "onCheckAndPrepare, originSetPath is null", null, "failed_param_no_data", "originSetPath is null"), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        wn2 wn2 = wn2.f11773a;
        int i = this.i;
        wn2.getClass();
        wn2.b e = wn2.e(i);
        if (e == null) {
            gxc.m(this, "result_error_no_data", null, iu.a("ReleaseCShotOperation", "getInfoForReleaseCShot, null", null, "failed_process_data_invalid", "getInfoForReleaseCShot, null"), false, 10);
        } else {
            wni wni = new wni(this.j, this.k, this.i, e, this.l, this.m, true);
            hoi hoi = hoi.f5160a;
            List listOf = CollectionsKt.listOf(wni);
            hoi.getClass();
            hoi.c(listOf);
            gxc.m(this, null, null, null, false, 15);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
