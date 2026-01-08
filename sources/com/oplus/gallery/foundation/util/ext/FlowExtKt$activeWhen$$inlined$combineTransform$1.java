package com.oplus.gallery.foundation.util.ext;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: Zip.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H@¨\u0006\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/FlowCollector;", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combineTransform$6", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.foundation.util.ext.FlowExtKt$activeWhen$$inlined$combineTransform$1", f = "FlowExt.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransform$6\n*L\n1#1,332:1\n*E\n"})
/* loaded from: classes9.dex */
public final class FlowExtKt$activeWhen$$inlined$combineTransform$1 extends SuspendLambda implements Function2<FlowCollector<Object>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow[] $flows;
    final /* synthetic */ Function1 $timingTransformer$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: Zip.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H@¨\u0006\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combineTransform$6$2", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.oplus.gallery.foundation.util.ext.FlowExtKt$activeWhen$$inlined$combineTransform$1$2", f = "FlowExt.kt", i = {}, l = {Constant.CODE_PASSERBY_DETECT_NOT_SUPPORT_IMAGE_SIZE}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransform$6$2\n+ 2 FlowExt.kt\ncom/oplus/gallery/foundation/util/ext/FlowExtKt\n*L\n1#1,332:1\n117#2,5:333\n*E\n"})
    /* renamed from: com.oplus.gallery.foundation.util.ext.FlowExtKt$activeWhen$$inlined$combineTransform$1$2  reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<Object>, Object[], Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj2) {
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Object[] objArr = (Object[]) this.L$1;
                Object obj3 = objArr[0];
                if (((Boolean) r4.invoke(objArr)).booleanValue()) {
                    this.label = 1;
                    if (flowCollector.emit(obj3, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                }
            } else if (i2 == 1) {
                ResultKt.throwOnFailure(obj2);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invokeSuspend$$forInline(Object obj2) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            Object obj3 = objArr[0];
            if (((Boolean) r4.invoke(objArr)).booleanValue()) {
                InlineMarker.mark(0);
                flowCollector.emit(obj3, this);
                InlineMarker.mark(1);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(FlowCollector<Object> flowCollector, Object[] objArr, Continuation<? super Unit> continuation) {
            AnonymousClass2 r0 = new AnonymousClass2(continuation, r4);
            r0.L$0 = flowCollector;
            r0.L$1 = objArr;
            return r0.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FlowExtKt$activeWhen$$inlined$combineTransform$1(Flow[] flowArr, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.$flows = flowArr;
        this.$timingTransformer$inlined = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlowExtKt$activeWhen$$inlined$combineTransform$1 flowExtKt$activeWhen$$inlined$combineTransform$1 = new FlowExtKt$activeWhen$$inlined$combineTransform$1(this.$flows, continuation, this.$timingTransformer$inlined);
        flowExtKt$activeWhen$$inlined$combineTransform$1.L$0 = obj;
        return flowExtKt$activeWhen$$inlined$combineTransform$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Flow[] flowArr = this.$flows;
            AnonymousClass1 r3 = new Function0<Object[]>() { // from class: com.oplus.gallery.foundation.util.ext.FlowExtKt$activeWhen$$inlined$combineTransform$1.1
                @Override // kotlin.jvm.functions.Function0
                public final Object[] invoke() {
                    return new Object[r0.length];
                }
            };
            final Function1 function1 = this.$timingTransformer$inlined;
            AnonymousClass2 r4 = new AnonymousClass2(null);
            this.label = 1;
            if (CombineKt.combineInternal((FlowCollector) this.L$0, flowArr, r3, r4, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        final Flow[] flowArr = this.$flows;
        AnonymousClass1 r1 = new Function0<Object[]>() { // from class: com.oplus.gallery.foundation.util.ext.FlowExtKt$activeWhen$$inlined$combineTransform$1.1
            @Override // kotlin.jvm.functions.Function0
            public final Object[] invoke() {
                return new Object[flowArr.length];
            }
        };
        final Function1 function1 = this.$timingTransformer$inlined;
        AnonymousClass2 r2 = new AnonymousClass2(null);
        InlineMarker.mark(0);
        CombineKt.combineInternal((FlowCollector) this.L$0, flowArr, r1, r2, this);
        InlineMarker.mark(1);
        return Unit.INSTANCE;
    }

    public final Object invoke(FlowCollector<Object> flowCollector, Continuation<? super Unit> continuation) {
        return ((FlowExtKt$activeWhen$$inlined$combineTransform$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
