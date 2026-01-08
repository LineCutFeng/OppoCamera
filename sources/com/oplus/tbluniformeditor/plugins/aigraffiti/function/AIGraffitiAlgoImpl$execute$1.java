package com.oplus.tbluniformeditor.plugins.aigraffiti.function;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.meowai.client.AIGraffitiClient;
import com.oplus.aiunit.meowai.result.AIGraffitiResult;
import com.oplus.aiunit.vision.cj0;
import com.oplus.tbluniformeditor.plugins.aigraffiti.Constant;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import org.json.JSONObject;

/* compiled from: AIGraffitiAlgoImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.aigraffiti.function.AIGraffitiAlgoImpl$execute$1", f = "AIGraffitiAlgoImpl.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes12.dex */
public final class AIGraffitiAlgoImpl$execute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IPluginArgumentsAccessor $accessor;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AIGraffitiAlgoImpl this$0;

    /* compiled from: AIGraffitiAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.aigraffiti.function.AIGraffitiAlgoImpl$execute$1$1", f = "AIGraffitiAlgoImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.tbluniformeditor.plugins.aigraffiti.function.AIGraffitiAlgoImpl$execute$1$1  reason: invalid class name */
    /* loaded from: classes12.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
            return new AnonymousClass1(iPluginArgumentsAccessor, aIGraffitiAlgoImpl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AIGraffitiResult aIGraffitiResult = null;
                Bitmap bitmap = (Bitmap) iPluginArgumentsAccessor.getArg(Constant.ORIGIN_BITMAP, null);
                Bitmap bitmap2 = (Bitmap) iPluginArgumentsAccessor.getArg(Constant.MASK_BITMAP, null);
                StringBuilder sb = new StringBuilder("[execute] originBitmap:");
                boolean z2 = true;
                if (bitmap == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(" maskBitmap:");
                if (bitmap2 != null) {
                    z2 = false;
                }
                sb.append(z2);
                cj0.c("AIGraffitiAlgoImpl", sb.toString());
                if (bitmap == null) {
                    cj0.c("AIGraffitiAlgoImpl", "[execute] origin bitmap is null");
                    AIGraffitiAlgoImpl.access$setErrorResult(aIGraffitiAlgoImpl, 5, 0, "origin bitmap is null", iPluginArgumentsAccessor);
                } else {
                    AIGraffitiAlgoImpl aIGraffitiAlgoImpl = aIGraffitiAlgoImpl;
                    Context context = AIGraffitiAlgoImpl.access$getContext$p(aIGraffitiAlgoImpl).getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context.context");
                    AIGraffitiAlgoImpl.access$setAiGraffitiClient$p(aIGraffitiAlgoImpl, new AIGraffitiClient(context));
                    AIGraffitiAlgoImpl aIGraffitiAlgoImpl2 = aIGraffitiAlgoImpl;
                    Intrinsics.checkNotNullExpressionValue(bitmap2, "graffitiBitmap");
                    Pair access$sampleInputBitmap = AIGraffitiAlgoImpl.access$sampleInputBitmap(aIGraffitiAlgoImpl2, bitmap, bitmap2);
                    AIGraffitiClient access$getAiGraffitiClient$p = AIGraffitiAlgoImpl.access$getAiGraffitiClient$p(aIGraffitiAlgoImpl);
                    if (access$getAiGraffitiClient$p != null) {
                        Bitmap bitmap3 = (Bitmap) access$sampleInputBitmap.getSecond();
                        String jSONObject = new JSONObject().toString();
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "JSONObject().toString()");
                        aIGraffitiResult = access$getAiGraffitiClient$p.processPhoto((Bitmap) access$sampleInputBitmap.getFirst(), bitmap3, jSONObject, Boxing.boxInt(60), null);
                    }
                    AIGraffitiAlgoImpl.access$processResult(aIGraffitiAlgoImpl, aIGraffitiResult, iPluginArgumentsAccessor);
                }
                AIGraffitiAlgoImpl.access$notifyEnd(aIGraffitiAlgoImpl);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIGraffitiAlgoImpl$execute$1(AIGraffitiAlgoImpl aIGraffitiAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, Continuation<? super AIGraffitiAlgoImpl$execute$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGraffitiAlgoImpl;
        this.$accessor = iPluginArgumentsAccessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGraffitiAlgoImpl$execute$1 aIGraffitiAlgoImpl$execute$1 = new AIGraffitiAlgoImpl$execute$1(this.this$0, this.$accessor, continuation);
        aIGraffitiAlgoImpl$execute$1.L$0 = obj;
        return aIGraffitiAlgoImpl$execute$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ExecutorCoroutineDispatcher access$getAlgorithm = AIGraffitiAlgoImpl.access$getAlgorithm(this.this$0, Dispatchers.INSTANCE);
            final IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            final AIGraffitiAlgoImpl aIGraffitiAlgoImpl = this.this$0;
            Deferred unused = BuildersKt__Builders_commonKt.async$default(coroutineScope, access$getAlgorithm, null, new AnonymousClass1(null), 2, null);
            AIGraffitiAlgoImpl aIGraffitiAlgoImpl = this.this$0;
            IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            this.label = 1;
            if (AIGraffitiAlgoImpl.access$waitForTimeout(aIGraffitiAlgoImpl, coroutineScope, iPluginArgumentsAccessor, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AIGraffitiAlgoImpl$execute$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
