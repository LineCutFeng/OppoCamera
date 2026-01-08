package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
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
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.CloudSyncPermissionHelper$showNetworkPermissionDialog$1", f = "CloudSyncPermissionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class it3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ boolean $checkNetworkConnected;
    final /* synthetic */ Function0<Unit> $onComplete;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public it3(Activity activity, boolean z, Function0<Unit> function0, Continuation<? super it3> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$checkNetworkConnected = z;
        this.$onComplete = function0;
    }

    public static final void invokeSuspend$lambda$0(boolean z, Function0 function0, DialogInterface dialogInterface, int i) {
        vid.h(true);
        dialogInterface.dismiss();
        if (!z || NetworkMonitor.d) {
            function0.invoke();
        } else {
            kim.g(R$string.common_network_disconnected);
        }
    }

    public static final void invokeSuspend$lambda$1(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new it3(this.$activity, this.$checkNetworkConnected, this.$onComplete, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            er4.a aVar = new er4.a(this.$activity);
            int i = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_allow;
            gt3 gt3 = new DialogInterface.OnClickListener(this.$onComplete, this.$checkNetworkConnected) { // from class: com.oplus.aiunit.vision.gt3

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f4731a;
                public final /* synthetic */ Function0 b;

                {
                    this.f4731a = r2;
                    this.b = r1;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    it3.invokeSuspend$lambda$0(this.f4731a, this.b, dialogInterface, i2);
                }
            };
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setPositiveButton(i, (DialogInterface.OnClickListener) gt3);
            cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_refuse, (DialogInterface.OnClickListener) new ht3(0));
            cOUIAlertDialogBuilder.setMessage(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_cloud_sync);
            aVar.i(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_title);
            aVar.e(false);
            aVar.a().k();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((it3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
