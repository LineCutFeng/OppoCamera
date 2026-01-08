package com.oplus.tbluniformeditor.plugins.ailighting;

import android.graphics.Bitmap;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.Metadata;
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

/* compiled from: AiLightingAlgoImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl$execute$1", f = "AiLightingAlgoImpl.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AiLightingAlgoImpl$execute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IPluginArgumentsAccessor $accessor;
    final /* synthetic */ Bitmap $image;
    final /* synthetic */ boolean $isNeedGainmap;
    final /* synthetic */ AiLightingAlgoImpl$execute$lightingCallBack$1 $lightingCallBack;
    final /* synthetic */ Long $timeout;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AiLightingAlgoImpl this$0;

    /* compiled from: AiLightingAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl$execute$1$1", f = "AiLightingAlgoImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl$execute$1$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
            return new AnonymousClass1(iPluginArgumentsAccessor, aiLightingAlgoImpl, bitmap, l, z, aiLightingAlgoImpl$execute$lightingCallBack$1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean bool = (Boolean) iPluginArgumentsAccessor.getArg(Constant.AI_LIGHTING_RELIGHT_AGAIN, Boxing.boxBoolean(false));
                AiLightingAlgoImpl$algoClientWrapper$1 aiLightingAlgoImpl$algoClientWrapper$1 = aiLightingAlgoImpl.algoClientWrapper;
                Bitmap bitmap = bitmap;
                Long l = l;
                Intrinsics.checkNotNullExpressionValue(l, RequestParamConstant.PARAM_KEY_TIME_OUT);
                long longValue = l.longValue();
                boolean z = z;
                AiLightingAlgoImpl$execute$lightingCallBack$1 aiLightingAlgoImpl$execute$lightingCallBack$1 = aiLightingAlgoImpl$execute$lightingCallBack$1;
                Intrinsics.checkNotNullExpressionValue(bool, com.oplus.aiunit.filllight.data.RequestParamConstant.PARAM_KEY_RELIGHTAGAIN);
                aiLightingAlgoImpl$algoClientWrapper$1.process(bitmap, longValue, z, aiLightingAlgoImpl$execute$lightingCallBack$1, bool.booleanValue());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiLightingAlgoImpl$execute$1(AiLightingAlgoImpl aiLightingAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, Long l, Bitmap bitmap, boolean z, AiLightingAlgoImpl$execute$lightingCallBack$1 aiLightingAlgoImpl$execute$lightingCallBack$1, Continuation<? super AiLightingAlgoImpl$execute$1> continuation) {
        super(2, continuation);
        this.this$0 = aiLightingAlgoImpl;
        this.$accessor = iPluginArgumentsAccessor;
        this.$timeout = l;
        this.$image = bitmap;
        this.$isNeedGainmap = z;
        this.$lightingCallBack = aiLightingAlgoImpl$execute$lightingCallBack$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AiLightingAlgoImpl$execute$1 aiLightingAlgoImpl$execute$1 = new AiLightingAlgoImpl$execute$1(this.this$0, this.$accessor, this.$timeout, this.$image, this.$isNeedGainmap, this.$lightingCallBack, continuation);
        aiLightingAlgoImpl$execute$1.L$0 = obj;
        return aiLightingAlgoImpl$execute$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ExecutorCoroutineDispatcher algorithm = this.this$0.getAlgorithm(Dispatchers.INSTANCE);
            final IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            final AiLightingAlgoImpl aiLightingAlgoImpl = this.this$0;
            final Bitmap bitmap = this.$image;
            final Long l = this.$timeout;
            final boolean z = this.$isNeedGainmap;
            final AiLightingAlgoImpl$execute$lightingCallBack$1 aiLightingAlgoImpl$execute$lightingCallBack$1 = this.$lightingCallBack;
            Deferred unused = BuildersKt__Builders_commonKt.async$default(coroutineScope, algorithm, null, new AnonymousClass1(null), 2, null);
            AiLightingAlgoImpl aiLightingAlgoImpl = this.this$0;
            IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            Long l = this.$timeout;
            Intrinsics.checkNotNullExpressionValue(l, RequestParamConstant.PARAM_KEY_TIME_OUT);
            long longValue = l.longValue();
            this.label = 1;
            if (aiLightingAlgoImpl.waitForTimeout(iPluginArgumentsAccessor, longValue, this) == coroutine_suspended) {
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
        return ((AiLightingAlgoImpl$execute$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
