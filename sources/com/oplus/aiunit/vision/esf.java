package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.PhotoFragment$logCurrentTemperature$1", f = "PhotoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class esf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $tag;
    int label;
    final /* synthetic */ PhotoFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public esf(PhotoFragment photoFragment, String str, Continuation<? super esf> continuation) {
        super(2, continuation);
        this.this$0 = photoFragment;
        this.$tag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new esf(this.this$0, this.$tag, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                String str = this.$tag;
                float a2 = uul.a();
                String i = uam.i();
                kg8.K("PhotoFragment", str + ": currentTemperature = " + a2 + ", batteryLevel = " + ((int) (qz1.a(activity) * 100.0f)) + ", currentTime = " + i, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((esf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
