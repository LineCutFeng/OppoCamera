package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.cardview.COUICardView;
import com.oplus.aiunit.vision.saf;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* compiled from: PhotoBubbleWindowDecoration.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoBubbleWindowDecoration$PreviewJob$waitingJob$1", f = "PhotoBubbleWindowDecoration.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class qaf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ saf this$0;
    final /* synthetic */ saf.a this$1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qaf(saf saf, saf.a aVar, Continuation<? super qaf> continuation) {
        super(2, continuation);
        this.this$0 = saf;
        this.this$1 = aVar;
    }

    public static final void invokeSuspend$lambda$0(CoroutineScope coroutineScope, saf.a aVar, View view) {
        if (CoroutineScopeKt.isActive(coroutineScope)) {
            aVar.e.invoke(aVar.c);
            Job.DefaultImpls.cancel$default(aVar.g, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        qaf qaf = new qaf(this.this$0, this.this$1, continuation);
        qaf.L$0 = obj;
        return qaf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            COUICardView cOUICardView = this.this$0.c;
            if (cOUICardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewWindow");
                cOUICardView = null;
            }
            cOUICardView.setOnClickListener(new gzk(1, coroutineScope, this.this$1));
            saf.a aVar = this.this$1;
            aVar.d.invoke(aVar);
            this.this$0.getClass();
            long g = bq4.g("toast_duration", 3000);
            this.label = 1;
            if (DelayKt.delay(g, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((qaf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
