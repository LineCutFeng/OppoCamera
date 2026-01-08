package com.oplus.tbluniformeditor.plugins.aicomposition;

import android.graphics.Bitmap;
import com.oplus.aiunit.eraser.data.AICompositionResult;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.cj0;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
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
import kotlinx.coroutines.Job;

/* compiled from: AiCompositionAlgoImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl$execute$1", f = "AiCompositionAlgoImpl.kt", i = {}, l = {EventType.SCENE_MODE_FILE_DOWNLOAD}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes12.dex */
public final class AiCompositionAlgoImpl$execute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IPluginArgumentsAccessor $accessor;
    final /* synthetic */ Bitmap $image;
    final /* synthetic */ Boolean[] $success;
    final /* synthetic */ Integer $tiltVersion;
    final /* synthetic */ Boolean $tiltXEnable;
    final /* synthetic */ Boolean $tiltYEnable;
    final /* synthetic */ Long $timeout;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AiCompositionAlgoImpl this$0;

    /* compiled from: AiCompositionAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl$execute$1$1", f = "AiCompositionAlgoImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl$execute$1$1  reason: invalid class name */
    /* loaded from: classes12.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(IPluginArgumentsAccessor iPluginArgumentsAccessor2, AiCompositionAlgoImpl aiCompositionAlgoImpl2, Bitmap bitmap2, AICompositionResult aICompositionResult) {
            if (aICompositionResult != null) {
                AiCompositionAlgoImpl.setResult$default(aiCompositionAlgoImpl2, iPluginArgumentsAccessor2, bitmap2, aICompositionResult, false, 8, null);
            } else {
                iPluginArgumentsAccessor2.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 301);
            }
            cj0.c(AiCompositionAlgoImpl.access$getTAG$cp(), "[execute] execute algo done");
            Job access$getCurrentJob$p = AiCompositionAlgoImpl.access$getCurrentJob$p(aiCompositionAlgoImpl2);
            boolean z = false;
            if (access$getCurrentJob$p != null && access$getCurrentJob$p.isActive()) {
                z = true;
            }
            if (z) {
                cj0.c(AiCompositionAlgoImpl.access$getTAG$cp(), "[execute] execute algo done --> notify");
                AiCompositionAlgoImpl.access$notifyEnd(aiCompositionAlgoImpl2);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
            return new AnonymousClass1(boolArr, aiCompositionAlgoImpl, bitmap, num, bool, bool2, iPluginArgumentsAccessor, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean[] boolArr = boolArr;
                AiCompositionAlgoImpl$algoClientWrapper$1 access$getAlgoClientWrapper$p = AiCompositionAlgoImpl.access$getAlgoClientWrapper$p(aiCompositionAlgoImpl);
                Bitmap bitmap = bitmap;
                Integer num = num;
                Intrinsics.checkNotNullExpressionValue(num, "tiltVersion");
                int intValue = num.intValue();
                Boolean bool = bool;
                Intrinsics.checkNotNullExpressionValue(bool, "tiltXEnable");
                boolean booleanValue = bool.booleanValue();
                Boolean bool2 = bool2;
                Intrinsics.checkNotNullExpressionValue(bool2, "tiltYEnable");
                boolArr[0] = Boxing.boxBoolean(access$getAlgoClientWrapper$p.process(bitmap, intValue, booleanValue, bool2.booleanValue(), new a(iPluginArgumentsAccessor, aiCompositionAlgoImpl, bitmap)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiCompositionAlgoImpl$execute$1(AiCompositionAlgoImpl aiCompositionAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, Long l, Boolean[] boolArr, Bitmap bitmap, Integer num, Boolean bool, Boolean bool2, Continuation<? super AiCompositionAlgoImpl$execute$1> continuation) {
        super(2, continuation);
        this.this$0 = aiCompositionAlgoImpl;
        this.$accessor = iPluginArgumentsAccessor;
        this.$timeout = l;
        this.$success = boolArr;
        this.$image = bitmap;
        this.$tiltVersion = num;
        this.$tiltXEnable = bool;
        this.$tiltYEnable = bool2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AiCompositionAlgoImpl$execute$1 aiCompositionAlgoImpl$execute$1 = new AiCompositionAlgoImpl$execute$1(this.this$0, this.$accessor, this.$timeout, this.$success, this.$image, this.$tiltVersion, this.$tiltXEnable, this.$tiltYEnable, continuation);
        aiCompositionAlgoImpl$execute$1.L$0 = obj;
        return aiCompositionAlgoImpl$execute$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ExecutorCoroutineDispatcher access$getAlgorithm = AiCompositionAlgoImpl.access$getAlgorithm(this.this$0, Dispatchers.INSTANCE);
            final Boolean[] boolArr = this.$success;
            final AiCompositionAlgoImpl aiCompositionAlgoImpl = this.this$0;
            final Bitmap bitmap = this.$image;
            final Integer num = this.$tiltVersion;
            final Boolean bool = this.$tiltXEnable;
            final Boolean bool2 = this.$tiltYEnable;
            final IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            Deferred unused = BuildersKt__Builders_commonKt.async$default(coroutineScope, access$getAlgorithm, null, new AnonymousClass1(null), 2, null);
            AiCompositionAlgoImpl aiCompositionAlgoImpl = this.this$0;
            IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            Long l = this.$timeout;
            Intrinsics.checkNotNullExpressionValue(l, RequestParamConstant.PARAM_KEY_TIME_OUT);
            long longValue = l.longValue();
            this.label = 1;
            if (AiCompositionAlgoImpl.access$waitForTimeout(aiCompositionAlgoImpl, iPluginArgumentsAccessor, longValue, this) == coroutine_suspended) {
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
        return ((AiCompositionAlgoImpl$execute$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
