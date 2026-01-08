package com.oplus.tbluniformeditor.plugins.aieditpicture;

import android.graphics.Bitmap;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* compiled from: AIEditPictureAlgoImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$execute$2", f = "AIEditPictureAlgoImpl.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes12.dex */
public final class AIEditPictureAlgoImpl$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IPluginArgumentsAccessor $accessor;
    final /* synthetic */ String $command;
    final /* synthetic */ Ref.ObjectRef<Bitmap> $image;
    final /* synthetic */ Boolean[] $success;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AIEditPictureAlgoImpl this$0;

    /* compiled from: AIEditPictureAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$execute$2$1", f = "AIEditPictureAlgoImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$execute$2$1  reason: invalid class name */
    /* loaded from: classes12.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
            AnonymousClass1 r7 = new AnonymousClass1(boolArr, str, aIEditPictureAlgoImpl, objectRef, iPluginArgumentsAccessor, continuation);
            r7.L$0 = obj2;
            return r7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Boolean[] boolArr = boolArr;
                if (Intrinsics.areEqual(str, Constant.CMD_DEGLARE)) {
                    z = AIEditPictureAlgoImpl.access$executeDeglare(aIEditPictureAlgoImpl, coroutineScope, objectRef.element, iPluginArgumentsAccessor);
                } else {
                    z = AIEditPictureAlgoImpl.access$executeDefog(aIEditPictureAlgoImpl, coroutineScope, objectRef.element, iPluginArgumentsAccessor);
                }
                boolArr[0] = Boxing.boxBoolean(z);
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    AIEditPictureAlgoImpl.access$notifyEnd(aIEditPictureAlgoImpl);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIEditPictureAlgoImpl$execute$2(AIEditPictureAlgoImpl aIEditPictureAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, Boolean[] boolArr, String str, Ref.ObjectRef<Bitmap> objectRef, Continuation<? super AIEditPictureAlgoImpl$execute$2> continuation) {
        super(2, continuation);
        this.this$0 = aIEditPictureAlgoImpl;
        this.$accessor = iPluginArgumentsAccessor;
        this.$success = boolArr;
        this.$command = str;
        this.$image = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIEditPictureAlgoImpl$execute$2 aIEditPictureAlgoImpl$execute$2 = new AIEditPictureAlgoImpl$execute$2(this.this$0, this.$accessor, this.$success, this.$command, this.$image, continuation);
        aIEditPictureAlgoImpl$execute$2.L$0 = obj;
        return aIEditPictureAlgoImpl$execute$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ExecutorCoroutineDispatcher access$getAlgorithm = AIEditPictureAlgoImpl.access$getAlgorithm(this.this$0, Dispatchers.INSTANCE);
            final Boolean[] boolArr = this.$success;
            final String str = this.$command;
            final AIEditPictureAlgoImpl aIEditPictureAlgoImpl = this.this$0;
            final Ref.ObjectRef<Bitmap> objectRef = this.$image;
            final IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            Deferred unused = BuildersKt__Builders_commonKt.async$default(coroutineScope, access$getAlgorithm, null, new AnonymousClass1(null), 2, null);
            AIEditPictureAlgoImpl aIEditPictureAlgoImpl = this.this$0;
            IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            this.label = 1;
            if (AIEditPictureAlgoImpl.access$waitForTimeout(aIEditPictureAlgoImpl, coroutineScope, iPluginArgumentsAccessor, this) == coroutine_suspended) {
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
        return ((AIEditPictureAlgoImpl$execute$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
