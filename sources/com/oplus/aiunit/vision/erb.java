package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.photo_page.ui.section.liftandshift.EffectState;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: LnSEffectImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.liftandshift.LnSEffectImpl$show$3$1", f = "LnSEffectImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class erb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ tkb $launchParams;
    final /* synthetic */ LifecycleCoroutineScope $lifecycleScope;
    final /* synthetic */ boolean $needStructureAnimator;
    final /* synthetic */ tkk $responseCallback;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ rqb this$0;

    /* compiled from: LnSEffectImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.liftandshift.LnSEffectImpl$show$3$1$1$3", f = "LnSEffectImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ tkb $launchParams;
        final /* synthetic */ boolean $needStructureAnimator;
        int label;
        final /* synthetic */ rqb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rqb rqb, tkb tkb, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = rqb;
            this.$launchParams = tkb;
            this.$needStructureAnimator = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$launchParams, this.$needStructureAnimator, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.i(this.$launchParams, this.$needStructureAnimator);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public erb(rqb rqb, tkk tkk, LifecycleCoroutineScope lifecycleCoroutineScope, tkb tkb, boolean z, Continuation<? super erb> continuation) {
        super(2, continuation);
        this.this$0 = rqb;
        this.$responseCallback = tkk;
        this.$lifecycleScope = lifecycleCoroutineScope;
        this.$launchParams = tkb;
        this.$needStructureAnimator = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        erb erb = new erb(this.this$0, this.$responseCallback, this.$lifecycleScope, this.$launchParams, this.$needStructureAnimator, continuation);
        erb.L$0 = obj;
        return erb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            rqb rqb = this.this$0;
            ReentrantLock reentrantLock = rqb.s;
            tkk tkk = this.$responseCallback;
            LifecycleCoroutineScope lifecycleCoroutineScope = this.$lifecycleScope;
            tkb tkb = this.$launchParams;
            boolean z = this.$needStructureAnimator;
            reentrantLock.lock();
            try {
                if (rqb.p != EffectState.INIT_FINISHED) {
                    Result.Companion companion = Result.Companion;
                    Throwable r4 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Boxing.boxBoolean(rqb.t.await(100, TimeUnit.MILLISECONDS))));
                    if (r4 != null) {
                        kg8.K("LnSEffectImpl_Domestic", "[show] error: ", r4);
                        ((lxf) tkk).a(false);
                        return Unit.INSTANCE;
                    }
                }
                if (rqb.p != EffectState.INIT_FINISHED) {
                    kg8.K("LnSEffectImpl_Domestic", "[show] has not init finished,wait too long,return", null);
                    ((lxf) tkk).a(false);
                    return Unit.INSTANCE;
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, tfj.i(Dispatchers.INSTANCE), null, new a(rqb, tkb, z, null), 2, null);
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                return Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((erb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
