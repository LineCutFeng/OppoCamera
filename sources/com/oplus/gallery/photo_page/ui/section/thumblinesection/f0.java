package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.qi8;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ThumbLineWindowLoadingStrategy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineWindowLoadingStrategy$ClimberWindowCallback$onDestroySlot$1", f = "ThumbLineWindowLoadingStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class f0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    final /* synthetic */ b $slot;
    int label;
    final /* synthetic */ j0 this$0;

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ b $slot;
        final /* synthetic */ j0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(j0 j0Var, b bVar) {
            super(0);
            this.this$0 = j0Var;
            this.$slot = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.u(this.$slot);
            this.this$0.e.remove(this.$slot);
            this.this$0.g.remove(this.$slot);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f0(int i, j0 j0Var, b bVar, Continuation<? super f0> continuation) {
        super(2, continuation);
        this.$position = i;
        this.this$0 = j0Var;
        this.$slot = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f0(this.$position, this.this$0, this.$slot, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            StringBuilder b = kj1.b(obj, "ThumbLineWindowLoadingStrategy.onDestroySlot.");
            b.append(this.$position);
            qi8.b(b.toString(), new a(this.this$0, this.$slot));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((f0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
