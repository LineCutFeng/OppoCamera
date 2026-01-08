package com.oplus.aiunit.vision;

import android.net.Uri;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.aiunit.vision.rcm;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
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

/* compiled from: TimelineModule.kt */
@DebugMetadata(c = "com.oplus.gallery.timelinepage.TimelineModule$onCPUIdle$2", f = "TimelineModule.kt", i = {}, l = {VibrateUtils.TYPE_STEPABLE_REGULATE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class lcm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public lcm(Continuation<? super lcm> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lcm(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(1000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Lazy lazy = rcm.f9373a;
        kg8.c("TimelinePreLoader", 3, scm.INSTANCE);
        ConcurrentHashMap<Integer, rcm.b> concurrentHashMap = rcm.b;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        rcm.e = null;
        rcm.c = 0;
        rcm.d = 0;
        rcm.n = false;
        u7n u7n = u7n.f10691a;
        Uri uri = jt8.b;
        Intrinsics.checkNotNullExpressionValue(uri, "getLocalContentUri(...)");
        u7n.getClass();
        u7n.e(uri, (rcm.d.a) rcm.l.getValue());
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((lcm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
