package com.oplus.aiunit.vision;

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
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.inputarguments.InputArgumentsVM$updateWatermarkAddress$1", f = "InputArgumentsVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class s2b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $address;
    final /* synthetic */ con $cameraAddress;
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
            return "[updateWatermarkAddress]";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s2b(f2b f2b, String str, con con, Continuation<? super s2b> continuation) {
        super(2, continuation);
        this.this$0 = f2b;
        this.$address = str;
        this.$cameraAddress = con;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s2b(this.this$0, this.$address, this.$cameraAddress, continuation);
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
            jsn jsn = z86.b;
            jsn jsn2 = null;
            opn opn = null;
            if (jsn != null) {
                opn opn2 = jsn.e;
                if (opn2 != null) {
                    opn = opn.a(opn2, null, this.$address, null, null, this.$cameraAddress, 59);
                }
                jsn2 = jsn.a(jsn, null, null, null, null, opn, null, null, null, null, null, null, false, 8175);
            }
            z86.b = jsn2;
            k8i<jsn> k8i = this.this$0.y;
            if (k8i != null) {
                k8i.a(jsn2);
            }
            kg8.c("InputArgumentsVM", 3, a.INSTANCE);
            jsn jsn3 = z86.b;
            if (jsn3 != null) {
                jsn3.n();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((s2b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
