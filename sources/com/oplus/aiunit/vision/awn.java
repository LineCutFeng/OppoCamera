package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class awn extends Lambda implements Function1<NotificationAction, Unit> {
    final /* synthetic */ boolean $needSilence;
    final /* synthetic */ g this$0;

    /* compiled from: WatermarkMasterVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$singleDownloadMaterial$2$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ NotificationAction $action;
        int label;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(g gVar, NotificationAction notificationAction, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = gVar;
            this.$action = notificationAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                g gVar = this.this$0;
                int i = g.v0;
                xpa xpa = gVar.c;
                if (xpa != null) {
                    han.e(xpa, "NotificationVM/NotificationAction", this.$action);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public awn(boolean z, g gVar) {
        super(1);
        this.$needSilence = z;
        this.this$0 = gVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
        invoke(notificationAction);
        return Unit.INSTANCE;
    }

    public final void invoke(NotificationAction notificationAction) {
        Intrinsics.checkNotNullParameter(notificationAction, TrackHelper.KEY_ACTION_NAME);
        StringBuilder sb = new StringBuilder("[singleDownloadMaterial] action: ");
        sb.append(notificationAction);
        sb.append(", needSilence: ");
        sb.append(this.$needSilence);
        sb.append(", isDestroyed: ");
        g gVar = this.this$0;
        int i = g.v0;
        sb.append(gVar.e);
        kg8.w("WatermarkMasterVM", 3, sb.toString());
        if (!this.$needSilence) {
            g gVar2 = this.this$0;
            if (!gVar2.e) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(gVar2, tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, notificationAction, null), 2, null);
                return;
            }
        }
        this.this$0.u.destroy();
    }
}
