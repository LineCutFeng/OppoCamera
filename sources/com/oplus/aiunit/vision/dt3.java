package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CloudSyncPermissionHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.CloudSyncPermissionHelper$showCloudFunctionDisabledDialog$1", f = "CloudSyncPermissionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class dt3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ Context $context;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dt3(Context context, Function0<Unit> function0, Continuation<? super dt3> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$callback = function0;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(Function0 function0, DialogInterface dialogInterface, int i) {
        function0.invoke();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new dt3(this.$context, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            er4.a aVar = new er4.a(this.$context);
            int i = R$string.cloudsync_function_disabled_dialog_desc;
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setMessage(i);
            cOUIAlertDialogBuilder.setNeutralButton(com.oplus.gallery.foundation.ui.R$string.common_action_open, (DialogInterface.OnClickListener) new ct3(this.$callback, 0));
            cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.basebiz.R$string.common_cancel, (DialogInterface.OnClickListener) null);
            aVar.i(R$string.cloudsync_function_disabled_dialog_title);
            aVar.e(false);
            aVar.a().k();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((dt3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
