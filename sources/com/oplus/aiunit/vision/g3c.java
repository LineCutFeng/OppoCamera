package com.oplus.aiunit.vision;

import android.text.format.DateUtils;
import com.coloros.gallery3d.app.MainActivity;
import com.oplus.aiunit.vision.uam;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainActivity.kt */
@DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$initIsFirstColdStartToday$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class g3c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g3c(MainActivity mainActivity, Continuation<? super g3c> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g3c(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (MainActivity.W) {
                MainActivity.W = false;
                long e = r8j.e(this.this$0.getApplicationContext(), "pref_component", "last_foreground_cold_start_time", 0);
                uam.k kVar = uam.f10726a;
                if (!DateUtils.isToday(e)) {
                    MainActivity mainActivity = this.this$0;
                    mainActivity.c = true;
                    r8j.k(mainActivity.getApplicationContext(), "pref_component", "last_foreground_cold_start_time", System.currentTimeMillis());
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((g3c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
