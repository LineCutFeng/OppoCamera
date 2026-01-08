package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment;
import kotlin.Result;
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

/* compiled from: SendByOShareFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$startOshareUi$2", f = "SendByOShareFragment.kt", i = {}, l = {398}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class vvj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Intent $intent;
    final /* synthetic */ jkd $loadingHelper;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SendByOShareFragment this$0;

    /* compiled from: SendByOShareFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$startOshareUi$2$3", f = "SendByOShareFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ jkd $loadingHelper;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jkd jkd, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$loadingHelper = jkd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$loadingHelper, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                jkd jkd = this.$loadingHelper;
                if (jkd != null) {
                    jkd.a(0);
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
    public vvj(SendByOShareFragment sendByOShareFragment, Intent intent, jkd jkd, Continuation<? super vvj> continuation) {
        super(2, continuation);
        this.this$0 = sendByOShareFragment;
        this.$intent = intent;
        this.$loadingHelper = jkd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        vvj vvj = new vvj(this.this$0, this.$intent, this.$loadingHelper, continuation);
        vvj.L$0 = obj;
        return vvj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            SendByOShareFragment sendByOShareFragment = this.this$0;
            Intent intent = this.$intent;
            try {
                Result.Companion companion = Result.Companion;
                sendByOShareFragment.startActivity(intent);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r6 = Result.m102exceptionOrNullimpl(obj2);
            if (r6 != null) {
                kg8.o("SendByOShareFragment", "startOshareUi error = ", r6);
            }
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.$loadingHelper, null);
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((vvj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
