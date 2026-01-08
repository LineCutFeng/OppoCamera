package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.videoeditorpage.video.business.output.task.SaveType;
import java.util.List;
import kotlin.Pair;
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

/* compiled from: ExportVideoTask.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.task.ExportVideoTask$compileCompleted$1", f = "ExportVideoTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class pk7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isCanceled;
    final /* synthetic */ List<o7h> $itemInfoList;
    int label;
    final /* synthetic */ qk7 this$0;

    /* compiled from: ExportVideoTask.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ qk7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qk7 qk7) {
            super(0);
            this.this$0 = qk7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.i);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pk7(qk7 qk7, boolean z, List<o7h> list, Continuation<? super pk7> continuation) {
        super(2, continuation);
        this.this$0 = qk7;
        this.$isCanceled = z;
        this.$itemInfoList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pk7(this.this$0, this.$isCanceled, this.$itemInfoList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.f(null, this.$isCanceled)) {
                this.this$0.h.b(new eme<>(5, v3j.a(5), null));
                return Unit.INSTANCE;
            }
            qk7 qk7 = this.this$0;
            List<o7h> list = this.$itemInfoList;
            qk7.getClass();
            Pair b = yg7.b(list);
            Uri uri = (Uri) b.component1();
            int intValue = ((Number) b.component2()).intValue();
            int c = tgn.e.a().c();
            SaveType saveType = SaveType.VIDEO;
            tt7 tt7 = new tt7(this.this$0.c);
            Integer first = ikn.a(c).getFirst();
            n7h.f7473a.getClass();
            if (n7h.b().size() > 1) {
                z = true;
            } else {
                z = false;
            }
            eme<f4j> a2 = new hbj(new ibj(uri, saveType, tt7, intValue, first, null, z, this.this$0.f.f, null), new a(this.this$0)).a();
            if (aaj.c(uri)) {
                this.this$0.h.b(a2);
                return Unit.INSTANCE;
            } else if (this.this$0.f(null, false)) {
                this.this$0.h.b(new eme<>(5, v3j.a(5), null));
                return Unit.INSTANCE;
            } else {
                this.this$0.h.b(a2);
                return Unit.INSTANCE;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pk7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
