package com.oplus.aiunit.vision;

import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CastServiceOs13.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.CastServiceOs13$release$1", f = "CastServiceOs13.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCastServiceOs13.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$release$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,342:1\n1855#2,2:343\n*S KotlinDebug\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$release$1\n*L\n177#1:343,2\n*E\n"})
/* loaded from: classes9.dex */
public final class c83 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ x73 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c83(x73 x73, Continuation<? super c83> continuation) {
        super(1, continuation);
        this.this$0 = x73;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new c83(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            it = x73.a(this.this$0).iterator();
        } else if (i == 1) {
            it = (Iterator) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            this.L$0 = it;
            this.label = 1;
            if (((p5a) it.next()).y(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((c83) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
