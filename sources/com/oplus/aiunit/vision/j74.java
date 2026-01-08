package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.ui.CollageActivity;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.CollageActivity$collectViewState$1$1$1$1", f = "CollageActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class j74 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CollageViewModel.ExecutingState $state;
    int label;
    final /* synthetic */ CollageActivity this$0;

    /* compiled from: CollageActivity.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5787a;

        static {
            int[] iArr = new int[CollageViewModel.ExecutingState.values().length];
            try {
                iArr[CollageViewModel.ExecutingState.QUITED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f5787a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j74(CollageViewModel.ExecutingState executingState, CollageActivity collageActivity, Continuation<? super j74> continuation) {
        super(2, continuation);
        this.$state = executingState;
        this.this$0 = collageActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j74(this.$state, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (a.f5787a[this.$state.ordinal()] == 1) {
                this.this$0.finish();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((j74) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
