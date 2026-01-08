package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: CloudPageHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$checkEnoughDiskSpaceToDownload$1", f = "CloudPageHelper.kt", i = {}, l = {570}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class eo3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ long $needDownloadSize;
    final /* synthetic */ Function0<Unit> $onEnough;
    int label;

    /* compiled from: CloudPageHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$checkEnoughDiskSpaceToDownload$1$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        public static final void invokeSuspend$lambda$0(Activity activity, DialogInterface dialogInterface, int i) {
            wcl.d(activity);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (yt4.a(this.$activity)) {
                    kg8.e("CloudPageHelper", "checkEnoughDiskSpaceToDownload, activity is invalid", null);
                    return Unit.INSTANCE;
                }
                er4.a aVar = new er4.a(this.$activity);
                int i = R$string.cloudsync_sync_state_clean;
                nld nld = new nld(this.$activity, 2);
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                cOUIAlertDialogBuilder.setPositiveButton(i, (DialogInterface.OnClickListener) nld);
                cOUIAlertDialogBuilder.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) null);
                cOUIAlertDialogBuilder.setMessage(R$string.cloud_setting_no_space_for_download_tips);
                aVar.e(false);
                aVar.i(R$string.cloud_setting_no_space_for_download_button);
                aVar.a().k();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eo3(long j, Function0<Unit> function0, Activity activity, Continuation<? super eo3> continuation) {
        super(2, continuation);
        this.$needDownloadSize = j;
        this.$onEnough = function0;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new eo3(this.$needDownloadSize, this.$onEnough, this.$activity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, this.$needDownloadSize)) {
                kg8.e("CloudPageHelper", "checkEnoughDiskSpaceToDownload, the disk space is not enough", null);
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                a aVar = new a(this.$activity, null);
                this.label = 1;
                if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.$onEnough.invoke();
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((eo3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
