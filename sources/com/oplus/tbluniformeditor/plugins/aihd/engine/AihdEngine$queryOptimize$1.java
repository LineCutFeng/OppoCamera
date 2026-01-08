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

/* compiled from: AihdEngine.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.aihd.engine.AihdEngine$queryOptimize$1", f = "AihdEngine.kt", i = {0, 0, 0, 0, 0}, l = {249}, m = "invokeSuspend", n = {Downloads.Impl.RequestHeaders.URI_SEGMENT, "requestJson", "index", "timeoutSum", "waitTime"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1"})
/* loaded from: classes2.dex */
public final class AihdEngine$queryOptimize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $bitmapMaxLength;
    final /* synthetic */ Function2<JSONObject, Integer, Unit> $operator;
    final /* synthetic */ String $requestId;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AihdEngine this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super org.json.JSONObject, ? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AihdEngine$queryOptimize$1(AihdEngine aihdEngine, String str, int i, Function2<? super JSONObject, ? super Integer, Unit> function2, Continuation<? super AihdEngine$queryOptimize$1> continuation) {
        super(2, continuation);
        this.this$0 = aihdEngine;
        this.$requestId = str;
        this.$bitmapMaxLength = i;
        this.$operator = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AihdEngine$queryOptimize$1(this.this$0, this.$requestId, this.$bitmapMaxLength, this.$operator, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x02d8  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x009c A[Catch: UnknownHostException -> 0x0033, SocketTimeoutException -> 0x002e, IOException -> 0x0029, Exception -> 0x0025, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x0025, blocks: (B:6:0x0020, B:20:0x0069, B:22:0x006d, B:31:0x0080, B:34:0x0093, B:37:0x009c, B:39:0x00b2, B:41:0x00ba, B:43:0x00c7, B:45:0x00cd, B:47:0x00d5, B:48:0x00d9, B:50:0x00e1, B:51:0x00e7, B:53:0x016d, B:55:0x0173, B:58:0x017b, B:64:0x0187, B:72:0x01ac, B:74:0x01cb, B:76:0x01fa, B:78:0x0221, B:79:0x0248), top: B:103:0x0020 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b2 A[Catch: UnknownHostException -> 0x0282, SocketTimeoutException -> 0x027e, IOException -> 0x027a, Exception -> 0x0025, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x0025, blocks: (B:6:0x0020, B:20:0x0069, B:22:0x006d, B:31:0x0080, B:34:0x0093, B:37:0x009c, B:39:0x00b2, B:41:0x00ba, B:43:0x00c7, B:45:0x00cd, B:47:0x00d5, B:48:0x00d9, B:50:0x00e1, B:51:0x00e7, B:53:0x016d, B:55:0x0173, B:58:0x017b, B:64:0x0187, B:72:0x01ac, B:74:0x01cb, B:76:0x01fa, B:78:0x0221, B:79:0x0248), top: B:103:0x0020 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0187 A[Catch: UnknownHostException -> 0x0282, SocketTimeoutException -> 0x027e, IOException -> 0x027a, Exception -> 0x0025, TRY_LEAVE, TryCatch #9 {Exception -> 0x0025, blocks: (B:6:0x0020, B:20:0x0069, B:22:0x006d, B:31:0x0080, B:34:0x0093, B:37:0x009c, B:39:0x00b2, B:41:0x00ba, B:43:0x00c7, B:45:0x00cd, B:47:0x00d5, B:48:0x00d9, B:50:0x00e1, B:51:0x00e7, B:53:0x016d, B:55:0x0173, B:58:0x017b, B:64:0x0187, B:72:0x01ac, B:74:0x01cb, B:76:0x01fa, B:78:0x0221, B:79:0x0248), top: B:103:0x0020 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 747
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aihd.engine.AihdEngine$queryOptimize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AihdEngine$queryOptimize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
