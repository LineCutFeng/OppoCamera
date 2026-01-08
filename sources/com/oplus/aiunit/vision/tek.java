package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ld5;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumModule.kt */
/* loaded from: classes10.dex */
public final class tek implements AccountManager.e {

    /* compiled from: SharedAlbumModule.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.SharedAlbumModule$onCPUIdle$1$1$onLogout$1", f = "SharedAlbumModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                new zdk();
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 0;
                aVar.b = 29;
                aVar.a().a();
                new ConcurrentLinkedQueue();
                ld5.a aVar2 = new ld5.a();
                aVar2.f6623a = 0;
                aVar2.b = 28;
                aVar2.a().a();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.e
    public final void r(boolean z) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(null), 2, null);
    }

    @Override // com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.e
    public final void m() {
    }
}
