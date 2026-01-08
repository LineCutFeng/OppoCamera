package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoFuncViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.PhotoFuncViewModel$trackPrivacyWatermarkState$1$1", f = "PhotoFuncViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class jtf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $item;
    int label;
    final /* synthetic */ c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jtf(c cVar, qlc qlc, Continuation<? super jtf> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$item = qlc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jtf(this.this$0, this.$item, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        u3i u3;
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            aqa aqa = (aqa) this.this$0.t.getValue();
            if (!(aqa == null || (u3 = aqa.u3()) == null)) {
                qlc qlc = this.$item;
                c cVar = this.this$0;
                ArrayList e = cjj.e(qlc.w());
                if (e != null) {
                    String string = cVar.c.getContext().getString(R$string.base_join_symbol);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    str = CollectionsKt___CollectionsKt.joinToString$default(e, string, null, null, 0, null, null, 62, null);
                } else {
                    str = null;
                }
                h2h a0 = cVar.c.a0();
                boolean c = u3.c(qlc);
                a0.d.b().getClass();
                e9h.c("2006007063", null, new i9h(str, c, true), 2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jtf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
