package com.oplus.gallery.photoeditor.editingvvm.operating;

import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.oa3;
import com.oplus.aiunit.vision.xpa;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.OriginThumbnailParseState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OperatingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.OperatingVM$recoverPreviewManager$1$onFinish$1", f = "OperatingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class n extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ oa3 $checkResult;
    final /* synthetic */ boolean $result;
    int label;
    final /* synthetic */ f this$0;

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<OriginThumbnailParseState, Unit> {
        final /* synthetic */ oa3 $checkResult;
        final /* synthetic */ boolean $result;
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(f fVar, boolean z, oa3 oa3) {
            super(1);
            this.this$0 = fVar;
            this.$result = z;
            this.$checkResult = oa3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OriginThumbnailParseState originThumbnailParseState) {
            invoke(originThumbnailParseState);
            return Unit.INSTANCE;
        }

        public final void invoke(OriginThumbnailParseState originThumbnailParseState) {
            Intrinsics.checkNotNullParameter(originThumbnailParseState, "it");
            f.r(this.this$0, this.$result, this.$checkResult);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n(f fVar, boolean z, oa3 oa3, Continuation<? super n> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
        this.$result = z;
        this.$checkResult = oa3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n(this.this$0, this.$result, this.$checkResult, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OriginThumbnailParseState originThumbnailParseState;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            xpa xpa = this.this$0.c;
            if (xpa != null) {
                originThumbnailParseState = (OriginThumbnailParseState) han.b(xpa, "InputArgumentsVM/OriginFileParseState");
            } else {
                originThumbnailParseState = null;
            }
            if (originThumbnailParseState == OriginThumbnailParseState.HAS_PARSE) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                f.r(this.this$0, this.$result, this.$checkResult);
            } else {
                f fVar = this.this$0;
                xpa xpa2 = fVar.c;
                if (xpa2 != null) {
                    han.j(xpa2, "InputArgumentsVM/OriginFileParseState", new a(fVar, this.$result, this.$checkResult));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
