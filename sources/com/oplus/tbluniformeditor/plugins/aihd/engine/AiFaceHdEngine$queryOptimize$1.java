package com.oplus.tbluniformeditor.plugins.aihd.engine;

import com.android.providers.downloads.Downloads;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* compiled from: AiFaceHdEngine.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine$queryOptimize$1", f = "AiFaceHdEngine.kt", i = {0, 0, 0, 0, 0}, l = {251}, m = "invokeSuspend", n = {Downloads.Impl.RequestHeaders.URI_SEGMENT, "requestJson", "index", "timeoutSum", "waitTime"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1"})
/* loaded from: classes2.dex */
public final class AiFaceHdEngine$queryOptimize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<JSONObject, Integer, Unit> $operator;
    final /* synthetic */ String $requestId;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AiFaceHdEngine this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super org.json.JSONObject, ? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiFaceHdEngine$queryOptimize$1(AiFaceHdEngine aiFaceHdEngine, String str, Function2<? super JSONObject, ? super Integer, Unit> function2, Continuation<? super AiFaceHdEngine$queryOptimize$1> continuation) {
        super(2, continuation);
        this.this$0 = aiFaceHdEngine;
        this.$requestId = str;
        this.$operator = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiFaceHdEngine$queryOptimize$1(this.this$0, this.$requestId, this.$operator, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008b A[Catch: UnknownHostException -> 0x0032, SocketTimeoutException -> 0x002d, IOException -> 0x0028, Exception -> 0x0024, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0024, blocks: (B:6:0x0020, B:23:0x006f, B:24:0x0071, B:27:0x0082, B:30:0x008b, B:32:0x00a1, B:34:0x00a9, B:36:0x00b6, B:38:0x00bc, B:40:0x00c4, B:41:0x00c8, B:43:0x00d0, B:44:0x00d6, B:46:0x015c, B:48:0x0162, B:51:0x016a, B:57:0x0176, B:67:0x01a1, B:69:0x01c0, B:71:0x01ee, B:73:0x021b, B:75:0x0242, B:76:0x0269), top: B:100:0x0020 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a1 A[Catch: UnknownHostException -> 0x02a3, SocketTimeoutException -> 0x029f, IOException -> 0x029b, Exception -> 0x0024, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0024, blocks: (B:6:0x0020, B:23:0x006f, B:24:0x0071, B:27:0x0082, B:30:0x008b, B:32:0x00a1, B:34:0x00a9, B:36:0x00b6, B:38:0x00bc, B:40:0x00c4, B:41:0x00c8, B:43:0x00d0, B:44:0x00d6, B:46:0x015c, B:48:0x0162, B:51:0x016a, B:57:0x0176, B:67:0x01a1, B:69:0x01c0, B:71:0x01ee, B:73:0x021b, B:75:0x0242, B:76:0x0269), top: B:100:0x0020 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0176 A[Catch: UnknownHostException -> 0x02a3, SocketTimeoutException -> 0x029f, IOException -> 0x029b, Exception -> 0x0024, TRY_LEAVE, TryCatch #7 {Exception -> 0x0024, blocks: (B:6:0x0020, B:23:0x006f, B:24:0x0071, B:27:0x0082, B:30:0x008b, B:32:0x00a1, B:34:0x00a9, B:36:0x00b6, B:38:0x00bc, B:40:0x00c4, B:41:0x00c8, B:43:0x00d0, B:44:0x00d6, B:46:0x015c, B:48:0x0162, B:51:0x016a, B:57:0x0176, B:67:0x01a1, B:69:0x01c0, B:71:0x01ee, B:73:0x021b, B:75:0x0242, B:76:0x0269), top: B:100:0x0020 }] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x02f9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 780
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine$queryOptimize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiFaceHdEngine$queryOptimize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
