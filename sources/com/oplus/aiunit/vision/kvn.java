package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterUiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: WatermarkMasterVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$notifyRestrictTypeVisibilityChanged$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class kvn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $needShow;
    int label;
    final /* synthetic */ g this$0;

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ pun $bean;
        final /* synthetic */ boolean $needShow;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(pun pun, boolean z) {
            super(0);
            this.$bean = pun;
            this.$needShow = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyRestrictTypeVisibilityChanged] lastNeedShow: " + this.$bean.c + ", needShow: " + this.$needShow;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kvn(g gVar, boolean z, Continuation<? super kvn> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$needShow = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kvn(this.this$0, this.$needShow, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        pun pun;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            g gVar = this.this$0;
            int i = g.v0;
            xpa xpa = gVar.c;
            if (xpa == null || (pun = (pun) han.b(xpa, "WatermarkMasterVM/UiBean")) == null) {
                pun = new pun(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
            }
            kg8.x("WatermarkMasterVM", 3, new a(pun, this.$needShow));
            pun.b(WatermarkMasterUiBeanId.RESTRICT_TYPE_VISIBILITY_CHANGED);
            pun.c = this.$needShow;
            pun.k = this.this$0.b0(true);
            k8i<pun> k8i = this.this$0.l;
            if (k8i != null) {
                k8i.a(pun);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kvn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
