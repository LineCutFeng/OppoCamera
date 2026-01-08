package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.View;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.dialog.OldHiddenOfflineDialog;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OPOldHiddenCollectionHelper.kt */
/* loaded from: classes8.dex */
public final class urd extends Lambda implements Function0<OldHiddenOfflineDialog> {
    final /* synthetic */ zrd this$0;

    /* compiled from: OPOldHiddenCollectionHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.oldhidden.OPOldHiddenCollectionHelper$offlineDialog$2$1", f = "OPOldHiddenCollectionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                aaj.a();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public urd(zrd zrd) {
        super(0);
        this.this$0 = zrd;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(zrd zrd, View view) {
        Intrinsics.checkNotNullParameter(zrd, "this$0");
        zrd.d = false;
        if (!bq4.e("feature_is_support_user_custom_safe_box", false, 6)) {
            kim.g(R$string.base_feature_is_disabled_tip);
            zrd.i().dismiss();
        } else if (aaj.b().isConfigurationComplete()) {
            kg8.e("OPOldHiddenCollectionHelper", "[offlineDialog] onBottomButtonClick isConfigurationComplete true", null);
            zrd.h = 3;
            zrd.n(3);
            zrd.e();
            if (NetworkMonitor.d) {
                zrd.i().dismiss();
            }
        } else {
            kg8.e("OPOldHiddenCollectionHelper", "[offlineDialog] onBottomButtonClick isConfigurationComplete false", null);
            boolean z = q9j.f8880a;
            q9j.e(zrd.f13110a, "");
            zrd.f = true;
            zrd.i().dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(zrd zrd, View view) {
        Intrinsics.checkNotNullParameter(zrd, "this$0");
        String str = zrd.v;
        zrd.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new hrd(true, zrd, null), 2, null);
        kim.g(R$string.base_old_hidden_toast_removed);
        aaj.d();
        zrd.i().dismiss();
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$2(zrd zrd) {
        Intrinsics.checkNotNullParameter(zrd, "this$0");
        aaj.d();
        zrd.f13110a.finish();
    }

    @Override // kotlin.jvm.functions.Function0
    public final OldHiddenOfflineDialog invoke() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(null), 2, null);
        Activity activity = this.this$0.f13110a;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
        zrd zrd = this.this$0;
        return new OldHiddenOfflineDialog((BaseActivity) activity, new ss7(zrd, 1), new ts7(zrd, 2), new i4b(zrd));
    }
}
