package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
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
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.CastServiceOs13$startSearch$1", f = "CastServiceOs13.kt", i = {}, l = {Constant.CODE_HIGH_TEMPERATURE_ERROR}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCastServiceOs13.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$startSearch$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,342:1\n1855#2,2:343\n*S KotlinDebug\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$startSearch$1\n*L\n327#1:343,2\n*E\n"})
/* loaded from: classes9.dex */
public final class e83 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $needCheckPermission;
    Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ x73 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e83(x73 x73, boolean z, Continuation<? super e83> continuation) {
        super(1, continuation);
        this.this$0 = x73;
        this.$needCheckPermission = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new e83(this.this$0, this.$needCheckPermission, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            z = this.$needCheckPermission;
            it = x73.a(this.this$0).iterator();
        } else if (i == 1) {
            z = this.Z$0;
            it = (Iterator) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            this.L$0 = it;
            this.Z$0 = z;
            this.label = 1;
            if (((p5a) it.next()).w(z) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((e83) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
