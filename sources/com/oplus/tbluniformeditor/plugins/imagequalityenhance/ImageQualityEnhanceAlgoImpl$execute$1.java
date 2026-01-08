package com.oplus.tbluniformeditor.plugins.imagequalityenhance;

import android.graphics.Bitmap;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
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
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* compiled from: ImageQualityEnhanceAlgoImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl$execute$1", f = "ImageQualityEnhanceAlgoImpl.kt", i = {}, l = {EventType.SCENE_MODE_FILE_DOWNLOAD}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageQualityEnhanceAlgoImpl$execute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IPluginArgumentsAccessor $accessor;
    final /* synthetic */ String $command;
    final /* synthetic */ double $digitalZoomRatio;
    final /* synthetic */ double $focalLen;
    final /* synthetic */ double $focalLen35MM;
    final /* synthetic */ String $id;
    final /* synthetic */ Bitmap $image;
    final /* synthetic */ Boolean $isRecommend;
    final /* synthetic */ Boolean[] $success;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ImageQualityEnhanceAlgoImpl this$0;

    /* compiled from: ImageQualityEnhanceAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl$execute$1$1", f = "ImageQualityEnhanceAlgoImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl$execute$1$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
            AnonymousClass1 r15 = new AnonymousClass1(boolArr, str, imageQualityEnhanceAlgoImpl, bitmap, d, d2, d3, bool, str2, iPluginArgumentsAccessor, continuation);
            r15.L$0 = obj2;
            return r15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Boolean[] boolArr = boolArr;
                if (Intrinsics.areEqual(str, Constant.IMAGE_QUALITY_ENHANCE_CMD_ENHANCE)) {
                    ImageQualityEnhanceAlgoImpl imageQualityEnhanceAlgoImpl = imageQualityEnhanceAlgoImpl;
                    Bitmap bitmap = bitmap;
                    double d = d;
                    double d2 = d2;
                    double d3 = d3;
                    Boolean bool = bool;
                    Intrinsics.checkNotNullExpressionValue(bool, "isRecommend");
                    boolean booleanValue = bool.booleanValue();
                    String str = str2;
                    Intrinsics.checkNotNullExpressionValue(str, "id");
                    z = ImageQualityEnhanceAlgoImpl.access$executeEnhance(imageQualityEnhanceAlgoImpl, coroutineScope, bitmap, d, d2, d3, booleanValue, str, iPluginArgumentsAccessor);
                } else {
                    z = false;
                }
                boolArr[0] = Boxing.boxBoolean(z);
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    ImageQualityEnhanceAlgoImpl.access$notifyEnd(imageQualityEnhanceAlgoImpl);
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
    public ImageQualityEnhanceAlgoImpl$execute$1(ImageQualityEnhanceAlgoImpl imageQualityEnhanceAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, Boolean[] boolArr, String str, Bitmap bitmap, double d, double d2, double d3, Boolean bool, String str2, Continuation<? super ImageQualityEnhanceAlgoImpl$execute$1> continuation) {
        super(2, continuation);
        this.this$0 = imageQualityEnhanceAlgoImpl;
        this.$accessor = iPluginArgumentsAccessor;
        this.$success = boolArr;
        this.$command = str;
        this.$image = bitmap;
        this.$focalLen = d;
        this.$focalLen35MM = d2;
        this.$digitalZoomRatio = d3;
        this.$isRecommend = bool;
        this.$id = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageQualityEnhanceAlgoImpl$execute$1 imageQualityEnhanceAlgoImpl$execute$1 = new ImageQualityEnhanceAlgoImpl$execute$1(this.this$0, this.$accessor, this.$success, this.$command, this.$image, this.$focalLen, this.$focalLen35MM, this.$digitalZoomRatio, this.$isRecommend, this.$id, continuation);
        imageQualityEnhanceAlgoImpl$execute$1.L$0 = obj;
        return imageQualityEnhanceAlgoImpl$execute$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ExecutorCoroutineDispatcher access$getAlgorithm = ImageQualityEnhanceAlgoImpl.access$getAlgorithm(this.this$0, Dispatchers.INSTANCE);
            final Boolean[] boolArr = this.$success;
            final String str = this.$command;
            final ImageQualityEnhanceAlgoImpl imageQualityEnhanceAlgoImpl = this.this$0;
            final Bitmap bitmap = this.$image;
            final double d = this.$focalLen;
            final double d2 = this.$focalLen35MM;
            final double d3 = this.$digitalZoomRatio;
            final Boolean bool = this.$isRecommend;
            final String str2 = this.$id;
            final IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            Deferred unused = BuildersKt__Builders_commonKt.async$default(coroutineScope, access$getAlgorithm, null, new AnonymousClass1(null), 2, null);
            ImageQualityEnhanceAlgoImpl imageQualityEnhanceAlgoImpl = this.this$0;
            IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            this.label = 1;
            if (ImageQualityEnhanceAlgoImpl.access$waitForTimeout(imageQualityEnhanceAlgoImpl, coroutineScope, iPluginArgumentsAccessor, this) == coroutine_suspended) {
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
        return ((ImageQualityEnhanceAlgoImpl$execute$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
