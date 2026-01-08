package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SDCardMediaCacheManager.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.cache.diskcache.SDCardMediaCacheManager$clearCacheData$2", f = "SDCardMediaCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class i8j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public i8j(Continuation<? super i8j> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i8j(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedList<ojc> linkedList = j8j.f5803a;
            synchronized (linkedList) {
                if (linkedList.size() > 0) {
                    kg8.e("SDCardMediaCacheManager", "clearCacheData size=" + linkedList.size(), null);
                    long currentTimeMillis = System.currentTimeMillis();
                    Iterator<ojc> it = linkedList.iterator();
                    while (it.hasNext()) {
                        ojc next = it.next();
                        LinkedList<ojc> linkedList2 = j8j.f5803a;
                        Intrinsics.checkNotNull(next);
                        j8j.a(currentTimeMillis, next);
                    }
                    j8j.f5803a.clear();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((i8j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
