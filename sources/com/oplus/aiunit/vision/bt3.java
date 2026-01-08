package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudSyncPermissionHelper.kt */
/* loaded from: classes9.dex */
public final class bt3 {

    /* compiled from: CloudSyncPermissionHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $callback;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0) {
            super(0);
            this.$callback = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            au3.d().A(true);
            this.$callback.invoke();
        }
    }

    @JvmStatic
    public static final void a(Activity activity, boolean z, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function02, "onComplete");
        au3.d().getClass();
        boolean i = au3.i();
        y41 y41 = y41.f12395a;
        if (!i) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE), null, new et3(activity, z, function02, null), 2, null);
            if (function0 != null) {
                function0.invoke();
            }
        } else if (!vid.d()) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE), null, new it3(activity, z, function02, null), 2, null);
            if (function0 != null) {
                function0.invoke();
            }
        } else if (!z || NetworkMonitor.d) {
            function02.invoke();
        } else {
            Job unused3 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE), null, new ft3(null), 2, null);
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static /* synthetic */ void b(Activity activity, Function0 function0, int i) {
        boolean z;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        a(activity, z, null, function0);
    }

    @JvmStatic
    public static final void c(Context context, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, Constants.METHOD_CALLBACK);
        if (au3.d().j()) {
            function0.invoke();
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new dt3(context, new a(function0), null), 2, null);
    }
}
