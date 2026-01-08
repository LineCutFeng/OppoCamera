package com.oplus.gallery.framework.abilities.ocloudsync.account;

import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AccountManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$postCheckLoginStatus$1", f = "AccountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Boolean $isLogin;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(Boolean bool, Continuation<? super h> continuation) {
        super(2, continuation);
        this.$isLogin = bool;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h(this.$isLogin, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AccountManager accountManager = AccountManager.f14172a;
            Boolean bool = this.$isLogin;
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                AccountManager.d().getClass();
                z = AccountManager.b.d();
            }
            accountManager.b(z, false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
