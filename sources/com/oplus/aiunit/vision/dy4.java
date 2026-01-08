package com.oplus.aiunit.vision;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CreateShareAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class dy4 extends gxc<Unit> {
    public WeakReference<Activity> i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dy4(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        HashMap hashMap = new HashMap();
        hashMap.put("target_album_set_name", null);
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "create_share_album";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        WeakReference<Activity> weakReference;
        Unit unit;
        Object obj = this.b.get("activity_ref");
        if (obj instanceof WeakReference) {
            weakReference = (WeakReference) obj;
        } else {
            weakReference = null;
        }
        if (weakReference != null) {
            this.i = weakReference;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit != null) {
            return true;
        }
        gxc.m(this, "result_error_no_data", null, wv4.a("MenuOperation", "onCheckAndPrepare, WeakReference<Activity> is null", null, "failed_param_no_context", null), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new cy4(this, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
