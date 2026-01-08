package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ulh;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$recoverCollageDataListOnReplaceFailure$1", f = "CollageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ki4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CollageViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ki4(CollageViewModel collageViewModel, Continuation<? super ki4> continuation) {
        super(2, continuation);
        this.this$0 = collageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ki4(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        fue fue;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.x.isEmpty()) {
                CollageViewModel collageViewModel = this.this$0;
                int[] z = CollageViewModel.z(collageViewModel.x, collageViewModel.w, collageViewModel);
                this.this$0.L().d(z, false);
                this.this$0.w.clear();
                CollageViewModel collageViewModel2 = this.this$0;
                collageViewModel2.w.addAll(collageViewModel2.x);
                this.this$0.L().e(z, new ulh.d(this.this$0.w.size()));
                CollageInputArgumentViewModel I = this.this$0.I();
                if (!(I.h == -1 || (fue = I.f) == null)) {
                    MutableStateFlow<List<fue>> mutableStateFlow = I.c;
                    List<fue> mutableList = CollectionsKt.toMutableList((Collection) mutableStateFlow.getValue());
                    mutableList.set(I.h, fue);
                    mutableStateFlow.setValue(mutableList);
                    MutableStateFlow<List<Long>> mutableStateFlow2 = I.d;
                    List<Long> mutableList2 = CollectionsKt.toMutableList((Collection) mutableStateFlow2.getValue());
                    mutableList2.set(I.h, Long.valueOf(I.g));
                    mutableStateFlow2.setValue(mutableList2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ki4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
