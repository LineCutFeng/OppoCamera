package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DoodleVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleVM$notifyGenerateImageSuccess$2$2", f = "DoodleVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class fs5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ r52 $overlayTexture;
    int label;
    final /* synthetic */ ur5 this$0;

    /* compiled from: DoodleVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ r52 $overlayTexture;
        final /* synthetic */ ur5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ur5 ur5, r52 r52) {
            super(0);
            this.this$0 = ur5;
            this.$overlayTexture = r52;
        }

        public static final void invoke$lambda$0(r52 r52) {
            Intrinsics.checkNotNullParameter(r52, "$overlayTexture");
            r52.a();
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f9810a.B(new fmk(this.$overlayTexture, 4));
            ie7 ie7 = this.this$0.g;
            if (ie7 != null) {
                ie7.a(true, true);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fs5(ur5 ur5, r52 r52, Continuation<? super fs5> continuation) {
        super(2, continuation);
        this.this$0 = ur5;
        this.$overlayTexture = r52;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fs5(this.this$0, this.$overlayTexture, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.d(new wq5(this.$overlayTexture.getTextureId()), OperatingType.RECORD_AND_EFFECT, null, new a(this.this$0, this.$overlayTexture));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fs5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
