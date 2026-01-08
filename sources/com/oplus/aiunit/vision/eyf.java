package com.oplus.aiunit.vision;

import android.view.ViewConfiguration;
import com.oplus.gallery.foundation.tracing.constant.TriggerFuncOnLongPress;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* compiled from: PhotoLnSSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection$onLaunchLnsResultSucceed$2", f = "PhotoLnSSection.kt", i = {}, l = {624}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class eyf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eyf(PhotoLnSSection photoLnSSection, Continuation<? super eyf> continuation) {
        super(2, continuation);
        this.this$0 = photoLnSSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new eyf(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            h2h a0 = this.this$0.D().a0();
            TriggerFuncOnLongPress triggerFuncOnLongPress = TriggerFuncOnLongPress.FUNC_LIFT_SHIFT;
            a0.getClass();
            Intrinsics.checkNotNullParameter(triggerFuncOnLongPress, "func");
            a0.i = triggerFuncOnLongPress;
            this.label = 1;
            if (DelayKt.delay((long) ViewConfiguration.getLongPressTimeout(), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PhotoLnSSection photoLnSSection = this.this$0;
        int i2 = PhotoLnSSection.F;
        if (!photoLnSSection.f0().g) {
            bd2.g(this.this$0.D().K().p, Boolean.TRUE);
            h2h a02 = this.this$0.D().a0();
            TriggerFuncOnLongPress triggerFuncOnLongPress2 = TriggerFuncOnLongPress.FUNC_LIFT_SHIFT_AND_PLAY_OLIVE;
            a02.getClass();
            Intrinsics.checkNotNullParameter(triggerFuncOnLongPress2, "func");
            a02.i = triggerFuncOnLongPress2;
            h2h g0 = this.this$0.g0();
            g0.getClass();
            Intrinsics.checkNotNullParameter(triggerFuncOnLongPress2, "func");
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new q2h(triggerFuncOnLongPress2, g0, null), 3, null);
        } else {
            PhotoPageManagementViewModel.n(this.this$0.D().S(), true, null, 6);
            h2h a03 = this.this$0.D().a0();
            TriggerFuncOnLongPress triggerFuncOnLongPress3 = TriggerFuncOnLongPress.FUNC_LIFT_SHIFT;
            a03.getClass();
            Intrinsics.checkNotNullParameter(triggerFuncOnLongPress3, "func");
            a03.i = triggerFuncOnLongPress3;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((eyf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
