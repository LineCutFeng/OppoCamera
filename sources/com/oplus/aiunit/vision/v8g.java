package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuEditActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEditActionRule$trackGroupPhotoHasClicked$1", f = "PhotoMenuEditActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class v8g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ x6g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v8g(x6g x6g, Continuation<? super v8g> continuation) {
        super(2, continuation);
        this.this$0 = x6g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new v8g(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Long value = this.this$0.c.S().Y.getValue();
            if (value != null && value.longValue() == 0) {
                j = this.this$0.x;
            } else {
                Long value2 = this.this$0.c.S().Y.getValue();
                if (value2 == null) {
                    value2 = Boxing.boxLong(this.this$0.x);
                }
                j = value2.longValue();
            }
            h2h a0 = this.this$0.c.a0();
            kg8 kg8 = kg8.f6299a;
            a0.d.b().getClass();
            e9h.c("2006007080", null, new g9h(System.currentTimeMillis() - j), 2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((v8g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
