package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SidePaneFragment.kt */
@DebugMetadata(c = "com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment$refreshRecycleAlbumPasswordIfNeed$1", f = "SidePaneFragment.kt", i = {}, l = {390}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class xlk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SidePaneFragment this$0;

    /* compiled from: SidePaneFragment.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment$refreshRecycleAlbumPasswordIfNeed$1$1", f = "SidePaneFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes5.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $verifyPassword;
        int label;
        final /* synthetic */ SidePaneFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SidePaneFragment sidePaneFragment, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = sidePaneFragment;
            this.$verifyPassword = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$verifyPassword, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.T0 = this.$verifyPassword;
                kg8.b("SidePaneFragment", 3, "has pwd is different,refresh");
                this.this$0.O3().notifyDataSetChanged();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xlk(SidePaneFragment sidePaneFragment, Continuation<? super xlk> continuation) {
        super(2, continuation);
        this.this$0 = sidePaneFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xlk(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean d = kh0.d(this.this$0.getContext());
            if (d == this.this$0.T0) {
                kg8.b("SidePaneFragment", 3, "has pwd is same");
            } else {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                a aVar = new a(this.this$0, d, null);
                this.label = 1;
                if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xlk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
