package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: SlidingShowSegmentViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowSegmentViewModel$removeThumbnail$1", f = "SlidingShowSegmentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class uuk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ ruk<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uuk(ruk<Object> ruk, int i, Continuation<? super uuk> continuation) {
        super(2, continuation);
        this.this$0 = ruk;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new uuk(this.this$0, this.$position, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qlc e = this.this$0.e(this.$position);
            if (e != null) {
                ruk<Object> ruk = this.this$0;
                Job job = (Job) ruk.f.remove(e);
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                BitmapDrawable bitmapDrawable = (BitmapDrawable) ruk.e.remove(e);
                if (!(bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null)) {
                    bitmap.recycle();
                }
            }
            d3c.a(new StringBuilder("[removeThumbnail] position: "), this.$position, this.this$0.d(), null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((uuk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
