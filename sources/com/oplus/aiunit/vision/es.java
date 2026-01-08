package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.abilities.ocloudsync.account.i;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AcVerifyHelper.kt */
/* loaded from: classes9.dex */
public final class es {

    /* compiled from: AcVerifyHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Function0<Unit> $callback;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0) {
            super(1);
            this.$callback = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            Function0<Unit> function0 = this.$callback;
            kg8.c("AcVerifyHelper", 3, new fs(i));
            if (!(i == -5003 || i == -5001 || i == -2001)) {
                if (i == -215) {
                    kim.g(R$string.common_network_disconnected);
                    return;
                } else if (i == -200) {
                    function0.invoke();
                    return;
                } else if (i == 4043 || i == 1112001 || i == 5010000) {
                    kim.g(com.oplus.gallery.framework.abilities.ocloudsync.R$string.cloud_setting_ac_verify_fail_toast);
                    return;
                } else if (i != 5410108) {
                    mq.b("handleAcVerifyResult : code = ", i, "AcVerifyHelper", 3);
                    return;
                }
            }
            kim.g(com.oplus.gallery.framework.abilities.ocloudsync.R$string.cloud_setting_ac_verify_error_toast);
        }
    }

    @JvmStatic
    public static final void a(Activity activity, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function0, Constants.METHOD_CALLBACK);
        if (yt4.a(activity)) {
            kg8.G(3, "AcVerifyHelper", "acVerifyIfNeed : Activity is invalid!");
            return;
        }
        boolean z2 = false;
        if (z && bq4.e("feature_is_support_ac_verify", false, 4)) {
            z2 = true;
        }
        if (z2) {
            AccountManager accountManager = AccountManager.f14172a;
            a aVar = new a(function0);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new i(activity, aVar, null), 2, null);
            return;
        }
        function0.invoke();
    }
}
