package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.IntentFilter;
import com.coloros.gallery3d.app.manager.AppModule;
import com.oplus.aiunit.vision.k9m;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: AppModule.kt */
@DebugMetadata(c = "com.coloros.gallery3d.app.manager.AppModule$onCPUIdle$17$2", f = "AppModule.kt", i = {}, l = {472}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class s41 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AppModule this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s41(AppModule appModule, Continuation<? super s41> continuation) {
        super(2, continuation);
        this.this$0 = appModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s41(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(2000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (z7j.d(this.this$0.f15340a)) {
            e01.f().l();
        }
        e01.i().g(this.this$0.f15340a);
        k9m.a aVar = k9m.f6241a;
        Application application = this.this$0.f15340a;
        Intrinsics.checkNotNullParameter(application, "context");
        kg8.e("TimeChangeReceiver", "register.", null);
        k9m.a aVar2 = k9m.f6241a;
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(application, "context");
        aVar2.f6242a = application;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        nf2.f7573a.getClass();
        nf2.h(application, aVar2, intentFilter);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((s41) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
