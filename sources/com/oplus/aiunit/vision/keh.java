package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jeh;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* compiled from: PmStickerResourcesLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerResourcesLoader$getOrLoad$2", f = "PmStickerResourcesLoader.kt", i = {0, 1}, l = {89, 42}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
@SourceDebugExtension({"SMAP\nPmStickerResourcesLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PmStickerResourcesLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerResourcesLoader$getOrLoad$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,83:1\n120#2,10:84\n*S KotlinDebug\n*F\n+ 1 PmStickerResourcesLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerResourcesLoader$getOrLoad$2\n*L\n40#1:84,10\n*E\n"})
/* loaded from: classes10.dex */
public final class keh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<jeh.a>>, Object> {
    final /* synthetic */ CoroutineDispatcher $dispatcher;
    Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public keh(CoroutineDispatcher coroutineDispatcher, Continuation<? super keh> continuation) {
        super(2, continuation);
        this.$dispatcher = coroutineDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new keh(this.$dispatcher, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        CoroutineDispatcher coroutineDispatcher;
        Throwable th;
        Mutex mutex2;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex3 = jeh.b;
                coroutineDispatcher = this.$dispatcher;
                this.L$0 = mutex3;
                this.L$1 = coroutineDispatcher;
                this.label = 1;
                if (mutex3.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex3;
            } else if (i == 1) {
                coroutineDispatcher = (CoroutineDispatcher) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                list = (List) this.L$1;
                mutex2 = (Mutex) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    list.addAll((Collection) obj);
                    ArrayList arrayList = jeh.f5867a;
                    mutex2.unlock(null);
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    mutex = mutex2;
                    mutex.unlock(null);
                    throw th;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList2 = jeh.f5867a;
            if (arrayList2.isEmpty()) {
                this.L$0 = mutex;
                this.L$1 = arrayList2;
                this.label = 2;
                Object withContext = BuildersKt.withContext(coroutineDispatcher, new leh(null), this);
                if (withContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = arrayList2;
                obj = withContext;
                mutex2 = mutex;
                list.addAll((Collection) obj);
                ArrayList arrayList = jeh.f5867a;
                mutex2.unlock(null);
                return arrayList;
            }
            mutex2 = mutex;
            ArrayList arrayList = jeh.f5867a;
            mutex2.unlock(null);
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            mutex.unlock(null);
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<jeh.a>> continuation) {
        return ((keh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
