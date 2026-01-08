package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShareInnerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$loadSelectData$1", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class t7k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ShareInnerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t7k(ShareInnerViewModel shareInnerViewModel, Continuation<? super t7k> continuation) {
        super(2, continuation);
        this.this$0 = shareInnerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new t7k(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Set<fue> selectedItems = this.this$0.getSelectedItems();
            int size = selectedItems.size();
            ShareInnerViewModel shareInnerViewModel = this.this$0;
            int i = ShareInnerViewModel.h0;
            shareInnerViewModel.getClass();
            int i2 = 0;
            int i3 = 0;
            for (fue fue : selectedItems) {
                int j = j45.j(fue);
                if (j == 3) {
                    i2++;
                }
                if (j == 1) {
                    i3++;
                }
            }
            int[] iArr = {i2, i3};
            this.this$0.B.postValue(new jsj(size, iArr[0], iArr[1]));
            jce jce = this.this$0.T;
            Set<fue> selectedItems2 = jce.f5837a.getSelectedItems();
            OneTouchShareController oneTouchShareController = jce.c;
            if (oneTouchShareController != null) {
                oneTouchShareController.j(selectedItems2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((t7k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
