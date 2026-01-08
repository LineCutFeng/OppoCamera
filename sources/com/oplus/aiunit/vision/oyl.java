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

/* compiled from: TextVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.text.TextVM$notifyConfirm$2$1", f = "TextVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class oyl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ie7 $callback;
    final /* synthetic */ r52 $overlayTexture;
    int label;
    final /* synthetic */ kyl this$0;

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ ie7 $callback;
        final /* synthetic */ r52 $overlayTexture;
        final /* synthetic */ kyl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(kyl kyl, ie7 ie7, r52 r52) {
            super(0);
            this.this$0 = kyl;
            this.$callback = ie7;
            this.$overlayTexture = r52;
        }

        public static final void invoke$lambda$0(r52 r52) {
            Intrinsics.checkNotNullParameter(r52, "$overlayTexture");
            r52.a();
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f9810a.B(new v92(this.$overlayTexture, 4));
            this.$callback.a(true, true);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oyl(kyl kyl, r52 r52, ie7 ie7, Continuation<? super oyl> continuation) {
        super(2, continuation);
        this.this$0 = kyl;
        this.$overlayTexture = r52;
        this.$callback = ie7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new oyl(this.this$0, this.$overlayTexture, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.d(new oxl(this.$overlayTexture.getTextureId()), OperatingType.RECORD_AND_EFFECT, null, new a(this.this$0, this.$callback, this.$overlayTexture));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((oyl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
