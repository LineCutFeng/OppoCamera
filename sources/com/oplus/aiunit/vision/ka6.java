package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.e;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.EditingVM$notifyCreateSink$2$1", f = "EditingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ka6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ e $it;
    int label;
    final /* synthetic */ EditingVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ka6(EditingVM editingVM, e eVar, Continuation<? super ka6> continuation) {
        super(2, continuation);
        this.this$0 = editingVM;
        this.$it = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ka6(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            a0k a0k = this.this$0.b;
            this.$it.getClass();
            a0k.b(IAvSink.AvSinkType.PREVIEW, this.$it, true);
            EditingVM editingVM = this.this$0;
            x45 x45 = editingVM.o;
            if (x45 == null) {
                x45 = new x45();
                editingVM.o = x45;
            }
            EditingVM editingVM2 = this.this$0;
            a5c a5c = new a5c(editingVM2.d);
            editingVM2.l = a5c;
            Unit unit = Unit.INSTANCE;
            Intrinsics.checkNotNullParameter(a5c, "dataProcess");
            Set<f8a<Object>> set = x45.f11965a.get(0);
            if (set != null) {
                set.add(a5c);
            }
            EditingVM editingVM3 = this.this$0;
            x45 x452 = editingVM3.o;
            if (x452 == null) {
                x452 = new x45();
                editingVM3.o = x452;
            }
            ds9 ds9 = new ds9(this.this$0.e);
            Intrinsics.checkNotNullParameter(ds9, "dataProcess");
            Set<f8a<Object>> set2 = x452.f11965a.get(0);
            if (set2 != null) {
                set2.add(ds9);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ka6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
