package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.selects.SelectInstance;

/* compiled from: BroadcastChannel.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2", f = "BroadcastChannel.kt", i = {}, l = {291}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$registerSelectForSend$2\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,414:1\n15#2:415\n1#3:416\n*S KotlinDebug\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$registerSelectForSend$2\n*L\n304#1:415\n*E\n"})
/* loaded from: classes2.dex */
public final class BroadcastChannelImpl$registerSelectForSend$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $element;
    final /* synthetic */ SelectInstance<?> $select;
    int label;
    final /* synthetic */ BroadcastChannelImpl<E> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BroadcastChannelImpl$registerSelectForSend$2(BroadcastChannelImpl<E> broadcastChannelImpl, Object obj, SelectInstance<?> selectInstance, Continuation<? super BroadcastChannelImpl$registerSelectForSend$2> continuation) {
        super(2, continuation);
        this.this$0 = broadcastChannelImpl;
        this.$element = obj;
        this.$select = selectInstance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BroadcastChannelImpl$registerSelectForSend$2(this.this$0, this.$element, this.$select, continuation);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x0007 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: java.util.HashMap */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0051 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:21:0x004b, B:23:0x0051, B:24:0x0054, B:25:0x0058, B:27:0x0070), top: B:34:0x004b }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0054 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:21:0x004b, B:23:0x0051, B:24:0x0054, B:25:0x0058, B:27:0x0070), top: B:34:0x004b }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0070 A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #0 {all -> 0x007b, blocks: (B:21:0x004b, B:23:0x0051, B:24:0x0054, B:25:0x0058, B:27:0x0070), top: B:34:0x004b }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x0019
            if (r1 != r2) goto L_0x0011
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: all -> 0x000f
            goto L_0x003e
        L_0x000f:
            r5 = move-exception
            goto L_0x0029
        L_0x0011:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0019:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r5 = r4.this$0     // Catch: all -> 0x000f
            java.lang.Object r1 = r4.$element     // Catch: all -> 0x000f
            r4.label = r2     // Catch: all -> 0x000f
            java.lang.Object r5 = r5.send(r1, r4)     // Catch: all -> 0x000f
            if (r5 != r0) goto L_0x003e
            return r0
        L_0x0029:
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r4.this$0
            boolean r0 = r0.isClosedForSend()
            if (r0 == 0) goto L_0x0080
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.ClosedSendChannelException
            if (r0 != 0) goto L_0x003d
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r4.this$0
            java.lang.Throwable r0 = r0.getSendException()
            if (r0 != r5) goto L_0x0080
        L_0x003d:
            r2 = 0
        L_0x003e:
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r5 = r4.this$0
            java.util.concurrent.locks.ReentrantLock r5 = kotlinx.coroutines.channels.BroadcastChannelImpl.access$getLock$p(r5)
            kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r4.this$0
            kotlinx.coroutines.selects.SelectInstance<?> r4 = r4.$select
            r5.lock()
            java.util.HashMap r1 = kotlinx.coroutines.channels.BroadcastChannelImpl.access$getOnSendInternalResult$p(r0)     // Catch: all -> 0x007b
            if (r2 == 0) goto L_0x0054
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x007b
            goto L_0x0058
        L_0x0054:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()     // Catch: all -> 0x007b
        L_0x0058:
            r1.put(r4, r2)     // Catch: all -> 0x007b
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r1)     // Catch: all -> 0x007b
            r1 = r4
            kotlinx.coroutines.selects.SelectImplementation r1 = (kotlinx.coroutines.selects.SelectImplementation) r1     // Catch: all -> 0x007b
            r1 = r4
            kotlinx.coroutines.selects.SelectImplementation r1 = (kotlinx.coroutines.selects.SelectImplementation) r1     // Catch: all -> 0x007b
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x007b
            kotlinx.coroutines.selects.TrySelectDetailedResult r1 = r1.trySelectDetailed(r0, r2)     // Catch: all -> 0x007b
            kotlinx.coroutines.selects.TrySelectDetailedResult r3 = kotlinx.coroutines.selects.TrySelectDetailedResult.REREGISTER     // Catch: all -> 0x007b
            if (r1 == r3) goto L_0x0077
            java.util.HashMap r0 = kotlinx.coroutines.channels.BroadcastChannelImpl.access$getOnSendInternalResult$p(r0)     // Catch: all -> 0x007b
            r0.remove(r4)     // Catch: all -> 0x007b
        L_0x0077:
            r5.unlock()
            return r2
        L_0x007b:
            r4 = move-exception
            r5.unlock()
            throw r4
        L_0x0080:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BroadcastChannelImpl$registerSelectForSend$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
