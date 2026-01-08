package com.oplus.gallery.framework.abilities.ocloudsync.account;

import com.oplus.aiunit.vision.i5i;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AccountManager.kt */
/* loaded from: classes9.dex */
public final class g extends Lambda implements Function1<AccountManager.a, Unit> {
    final /* synthetic */ AccountManager.LifecycleCallbackWrapper $callback;

    /* compiled from: AccountManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$login$1$1", f = "AccountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AccountManager.LifecycleCallbackWrapper $callback;
        final /* synthetic */ AccountManager.a $it;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AccountManager.a aVar, AccountManager.LifecycleCallbackWrapper lifecycleCallbackWrapper, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$it = aVar;
            this.$callback = lifecycleCallbackWrapper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$it, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AccountManager accountManager = AccountManager.f14172a;
                AccountManager.a aVar = this.$it;
                if (aVar == null || !aVar.f14174a) {
                    z = false;
                } else {
                    z = true;
                }
                accountManager.b(z, i5i.c());
                AccountManager.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callback;
                AccountManager.a aVar2 = this.$it;
                Function1<? super AccountManager.a, Unit> function1 = lifecycleCallbackWrapper.f14173a;
                if (function1 != null) {
                    function1.invoke(aVar2);
                }
                AccountManager.g = false;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(AccountManager.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        super(1);
        this.$callback = lifecycleCallbackWrapper;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AccountManager.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(AccountManager.a aVar) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(aVar, this.$callback, null), 2, null);
    }
}
