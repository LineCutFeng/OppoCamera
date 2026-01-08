package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.a7l;
import com.oplus.gallery.basebiz.R$string;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GoToSettingOperation.kt */
/* loaded from: classes8.dex */
public final class p79 extends gxc<Unit> {
    public WeakReference<Activity> i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p79(HashMap hashMap, Function2 function2) {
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
        return "go_to_settings";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Object obj2 = this.b.get("activity");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.ref.WeakReference<android.app.Activity>");
            this.i = (WeakReference) obj2;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("GoToSettingOperation", "onCheckAndPrepare :", r1, "failed_param_no_context", null), false, 10);
        }
        return Result.m106isSuccessimpl(obj);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Unit unit;
        WeakReference<Activity> weakReference = this.i;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityRef");
            weakReference = null;
        }
        Activity activity = weakReference.get();
        if (activity != null) {
            Bundle bundle = new Bundle();
            bundle.putString("navigate_parent_package", activity.getPackageName());
            bundle.putString("navigate_title_text", activity.getString(R$string.common_back));
            bundle.putInt("activity-animation", 3);
            bundle.putBoolean("open_setting_from_gallery", true);
            new a7l.a((Object) activity, bundle, new pkh("router://setting/settings_activity"), (Integer) null, (Bundle) null, true, false, (Function1) null, 472).a();
            gxc.m(this, null, null, null, false, 15);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("GoToSettingOperation", "onRun :activity is null", null, "failed_param_no_context", null), false, 10);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
