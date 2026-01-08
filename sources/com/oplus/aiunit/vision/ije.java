package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.fje;
import com.oplus.gallery.basebiz.R$string;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OrigDownloadHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.fileprocessor.origdownload.OrigDownloadHelper$showNetworkDisconnectDialog$1", f = "OrigDownloadHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ije extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ fje.a $mediaCount;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ije(fje.a aVar, Context context, Continuation<? super ije> continuation) {
        super(2, continuation);
        this.$mediaCount = aVar;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ije(this.$mediaCount, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            fje.a aVar = this.$mediaCount;
            if (aVar.b == 0) {
                i = R$string.base_can_not_download_original_photo;
            } else if (aVar.f4167a == 0) {
                i = R$string.base_can_not_download_original_video;
            } else {
                i = R$string.base_can_not_download_original_photo_and_video;
            }
            er4.a aVar2 = new er4.a(this.$context);
            int i2 = R$string.base_network_invalid_tips;
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar2.f8573a;
            cOUIAlertDialogBuilder.setMessage(i2);
            cOUIAlertDialogBuilder.setNegativeButton(R$string.common_ok, (DialogInterface.OnClickListener) null);
            aVar2.f(true);
            aVar2.i(i);
            aVar2.a().k();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ije) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
