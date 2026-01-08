package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditingVM.kt */
/* loaded from: classes10.dex */
public final class ja6 extends Lambda implements Function2<IAvSink.b, Integer, Unit> {
    final /* synthetic */ EditingVM this$0;

    /* compiled from: EditingVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.EditingVM$notifyCreateSink$1$1", f = "EditingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ IAvSink.b $frame;
        int label;
        final /* synthetic */ EditingVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditingVM editingVM, IAvSink.b bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = editingVM;
            this.$frame = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$frame, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EditingVM editingVM = this.this$0;
                x45 x45 = editingVM.o;
                if (x45 == null) {
                    x45 = new x45();
                    editingVM.o = x45;
                }
                IAvSink.b bVar = this.$frame;
                Intrinsics.checkNotNullParameter(bVar, "data");
                Set<f8a<Object>> set = x45.f11965a.get(0);
                if (set != null) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        ((f8a) it.next()).a(bVar);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ja6(EditingVM editingVM) {
        super(2);
        this.this$0 = editingVM;
    }

    public final void invoke(IAvSink.b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, TypedValues.AttributesType.S_FRAME);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, Dispatchers.getMain().getImmediate(), null, new a(this.this$0, bVar, null), 2, null);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(IAvSink.b bVar, Integer num) {
        invoke(bVar, num.intValue());
        return Unit.INSTANCE;
    }
}
