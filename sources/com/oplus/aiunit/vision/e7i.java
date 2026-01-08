package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.aiunit.vision.gxc;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ProjectionOperation.kt */
@SourceDebugExtension({"SMAP\nProjectionOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProjectionOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ProjectionOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
/* loaded from: classes8.dex */
public final class e7i extends gxc<Unit> {
    public WeakReference<Activity> i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e7i(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "projection";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        WeakReference<Activity> weakReference;
        Unit unit;
        Integer num;
        Unit unit2;
        Map<String, Object> map = this.b;
        Object obj = map.get("activity_ref");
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
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("ProjectionOperation", "onCheckAndPrepare, Activity is null", null, "failed_param_no_context", null), false, 10);
            return false;
        }
        Object obj2 = map.get("request_code");
        if (obj2 instanceof Integer) {
            num = (Integer) obj2;
        } else {
            num = null;
        }
        if (num != null) {
            num.intValue();
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 != null) {
            return true;
        }
        gxc.m(this, "result_error_no_data", null, wv4.a("ProjectionOperation", "onCheckAndPrepare, request Code is null", null, "failed_param_no_data", null), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Unit unit;
        WeakReference<Activity> weakReference = this.i;
        if (weakReference == null || weakReference.get() == null) {
            unit = null;
        } else {
            gxc.m(this, null, null, null, false, 15);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_context", null), false, 10);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
