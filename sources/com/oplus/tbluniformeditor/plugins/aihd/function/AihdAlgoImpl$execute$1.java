package com.oplus.tbluniformeditor.plugins.aihd.function;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.cj0;
import com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdV1Engine;
import com.oplus.tbluniformeditor.plugins.aihd.engine.AihdV1Engine;
import com.oplus.tbluniformeditor.plugins.aihd.engine.AihdV2Engine;
import com.oplus.tbluniformeditor.plugins.aihd.engine.IAihdEngine;
import com.oplus.tbluniformeditor.plugins.aihd.engine.UploadParams;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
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

/* compiled from: AihdAlgoImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.aihd.function.AihdAlgoImpl$execute$1", f = "AihdAlgoImpl.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AihdAlgoImpl$execute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IPluginArgumentsAccessor $accessor;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AihdAlgoImpl this$0;

    /* compiled from: AihdAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.aihd.function.AihdAlgoImpl$execute$1$1", f = "AihdAlgoImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.tbluniformeditor.plugins.aihd.function.AihdAlgoImpl$execute$1$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
            return new AnonymousClass1(iPluginArgumentsAccessor, aihdAlgoImpl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IAihdEngine iAihdEngine;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object arg = iPluginArgumentsAccessor.getArg("host", "");
                Intrinsics.checkNotNullExpressionValue(arg, "accessor.getArg(HOST, EMPTY_STRING)");
                String str = (String) arg;
                Object arg2 = iPluginArgumentsAccessor.getArg("telephoto", Boxing.boxFloat(1.0f));
                Intrinsics.checkNotNullExpressionValue(arg2, "accessor.getArg(TELEPHOTO, 1f)");
                float floatValue = ((Number) arg2).floatValue();
                Object arg3 = iPluginArgumentsAccessor.getArg("img", null);
                Intrinsics.checkNotNullExpressionValue(arg3, "accessor.getArg<Bitmap>(IMG, null)");
                Bitmap bitmap = (Bitmap) arg3;
                Object arg4 = iPluginArgumentsAccessor.getArg(Constant.UP_SCALE, Boxing.boxFloat(1.0f));
                Intrinsics.checkNotNullExpressionValue(arg4, "accessor.getArg(UP_SCALE, 1f)");
                float floatValue2 = ((Number) arg4).floatValue();
                Object arg5 = iPluginArgumentsAccessor.getArg("width", Boxing.boxInt(1));
                Intrinsics.checkNotNullExpressionValue(arg5, "accessor.getArg(Constant.WIDTH, 1)");
                int intValue = ((Number) arg5).intValue();
                Object arg6 = iPluginArgumentsAccessor.getArg("height", Boxing.boxInt(1));
                Intrinsics.checkNotNullExpressionValue(arg6, "accessor.getArg(Constant.HEIGHT, 1)");
                int intValue2 = ((Number) arg6).intValue();
                Object arg7 = iPluginArgumentsAccessor.getArg("product_id", "");
                Intrinsics.checkNotNullExpressionValue(arg7, "accessor.getArg(PRODUCT_ID, EMPTY_STRING)");
                String str2 = (String) arg7;
                Boolean bool = (Boolean) iPluginArgumentsAccessor.getArg(Constant.IS_FROM_CAMERA, Boxing.boxBoolean(false));
                Object arg8 = iPluginArgumentsAccessor.getArg("iso", "");
                Intrinsics.checkNotNullExpressionValue(arg8, "accessor.getArg(ISO, EMPTY_STRING)");
                String str3 = (String) arg8;
                Object arg9 = iPluginArgumentsAccessor.getArg(Constant.AIHD_FUNCTION_TYPE, Boxing.boxInt(0));
                Intrinsics.checkNotNullExpressionValue(arg9, "accessor.getArg(AIHD_FUNCTION_TYPE, 0)");
                int intValue3 = ((Number) arg9).intValue();
                AihdAlgoImpl aihdAlgoImpl = aihdAlgoImpl;
                if (intValue3 == 1) {
                    Context context = AihdAlgoImpl.access$getContext$p(aihdAlgoImpl).getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context.context");
                    iAihdEngine = new AihdV2Engine(context, str, AihdAlgoImpl.access$aihdResultCallback(aihdAlgoImpl, iPluginArgumentsAccessor));
                } else if (intValue3 != 2) {
                    Context context2 = AihdAlgoImpl.access$getContext$p(aihdAlgoImpl).getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context.context");
                    iAihdEngine = new AihdV1Engine(context2, str, AihdAlgoImpl.access$aihdResultCallback(aihdAlgoImpl, iPluginArgumentsAccessor));
                } else {
                    Context context3 = AihdAlgoImpl.access$getContext$p(aihdAlgoImpl).getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "context.context");
                    iAihdEngine = new AiFaceHdV1Engine(context3, str, AihdAlgoImpl.access$aihdResultCallback(aihdAlgoImpl, iPluginArgumentsAccessor));
                }
                AihdAlgoImpl.access$setAihdEngine$p(aihdAlgoImpl, iAihdEngine);
                cj0.c("AihdAlgoImpl", "[execute] The type of ultra clear function is " + intValue3);
                IAihdEngine access$getAihdEngine$p = AihdAlgoImpl.access$getAihdEngine$p(aihdAlgoImpl);
                if (access$getAihdEngine$p == null) {
                    return null;
                }
                Triple<Float, Integer, Integer> triple = new Triple<>(Boxing.boxFloat(floatValue2), Boxing.boxInt(intValue), Boxing.boxInt(intValue2));
                Intrinsics.checkNotNullExpressionValue(bool, UploadParams.Request.IS_FROM_CAMERA);
                access$getAihdEngine$p.startOptimized(bitmap, floatValue, triple, bool.booleanValue(), str2, str3);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AihdAlgoImpl$execute$1(AihdAlgoImpl aihdAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, Continuation<? super AihdAlgoImpl$execute$1> continuation) {
        super(2, continuation);
        this.this$0 = aihdAlgoImpl;
        this.$accessor = iPluginArgumentsAccessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AihdAlgoImpl$execute$1 aihdAlgoImpl$execute$1 = new AihdAlgoImpl$execute$1(this.this$0, this.$accessor, continuation);
        aihdAlgoImpl$execute$1.L$0 = obj;
        return aihdAlgoImpl$execute$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ExecutorCoroutineDispatcher access$getAlgorithm = AihdAlgoImpl.access$getAlgorithm(this.this$0, Dispatchers.INSTANCE);
            final IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            final AihdAlgoImpl aihdAlgoImpl = this.this$0;
            Deferred unused = BuildersKt__Builders_commonKt.async$default(coroutineScope, access$getAlgorithm, null, new AnonymousClass1(null), 2, null);
            AihdAlgoImpl aihdAlgoImpl = this.this$0;
            IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            this.label = 1;
            if (AihdAlgoImpl.access$waitForTimeout(aihdAlgoImpl, coroutineScope, iPluginArgumentsAccessor, this) == coroutine_suspended) {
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
        return ((AihdAlgoImpl$execute$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
