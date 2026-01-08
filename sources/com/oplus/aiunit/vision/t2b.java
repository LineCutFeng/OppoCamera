package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: InputArgumentsVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.inputarguments.InputArgumentsVM$updateWatermarkInfo$1", f = "InputArgumentsVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nInputArgumentsVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputArgumentsVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/InputArgumentsVM$updateWatermarkInfo$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1530:1\n1#2:1531\n*E\n"})
/* loaded from: classes10.dex */
public final class t2b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ b65 $data;
    final /* synthetic */ ioa $texture;
    int label;
    final /* synthetic */ f2b this$0;

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<con, String, Unit> {
        public a(Object obj) {
            super(2, obj, f2b.class, "updateWatermarkAddress", "updateWatermarkAddress(Lcom/oplus/ocs/camera/ipuapi/process/watermark/entity/WatermarkAddressBean;Ljava/lang/String;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(con con, String str) {
            invoke(con, str);
            return Unit.INSTANCE;
        }

        public final void invoke(con con, String str) {
            f2b f2b = (f2b) this.receiver;
            f2b.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(f2b, Dispatchers.getMain().getImmediate(), null, new s2b(f2b, str, con, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t2b(b65 b65, f2b f2b, ioa ioa, Continuation<? super t2b> continuation) {
        super(2, continuation);
        this.$data = b65;
        this.this$0 = f2b;
        this.$texture = ioa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new t2b(this.$data, this.this$0, this.$texture, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: com.oplus.aiunit.vision.f2b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.oplus.aiunit.vision.qlc] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
        // Method dump skipped, instructions count: 572
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t2b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((t2b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
