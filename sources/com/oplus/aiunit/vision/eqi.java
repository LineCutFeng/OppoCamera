package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: RemoveFavoritesOperation.kt */
/* loaded from: classes8.dex */
public final class eqi extends gxc<Unit> {
    public final ArrayList<String> i = new ArrayList<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eqi(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final /* bridge */ /* synthetic */ Map c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "remove_favorites";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List list;
        boolean z;
        Object obj = this.b.get("file_path_list");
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
            gxc.m(this, "result_error_no_data", null, iu.a("RemoveFavoritesOperation", "onCheckAndPrepare, paramFilePaths isNullOrEmpty", null, "failed_param_no_data", null), false, 10);
            return false;
        }
        this.i.addAll(list2);
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        or7 a2 = or7.a();
        ArrayList<String> arrayList = this.i;
        a2.getClass();
        as7.i(arrayList);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new dqi(this, null), 2, null);
        gxc.m(this, null, null, null, false, 15);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
