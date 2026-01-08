package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InputArgumentsVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.inputarguments.InputArgumentsVM$updateWatermark$1", f = "InputArgumentsVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class r2b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $capture;
    final /* synthetic */ jsn $watermarkInfo;
    int label;
    final /* synthetic */ f2b this$0;

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateWatermark]";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r2b(f2b f2b, Bitmap bitmap, jsn jsn, Continuation<? super r2b> continuation) {
        super(2, continuation);
        this.this$0 = f2b;
        this.$capture = bitmap;
        this.$watermarkInfo = jsn;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r2b(this.this$0, this.$capture, this.$watermarkInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        z86 z86;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            xpa xpa = this.this$0.c;
            if (xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null) {
                z86 = new z86(0);
            }
            z86.f12888a = this.$capture;
            jsn jsn = this.$watermarkInfo;
            z86.b = jsn;
            k8i<jsn> k8i = this.this$0.x;
            if (k8i != null) {
                k8i.a(jsn);
            }
            xpa xpa2 = this.this$0.c;
            if (xpa2 != null) {
                han.e(xpa2, "OperatingVM/ImagePack", z86);
            }
            kg8.c("InputArgumentsVM", 3, a.INSTANCE);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((r2b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
