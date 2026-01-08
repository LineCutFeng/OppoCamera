package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AddFavoritesOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.AddFavoritesOperation$onRun$1", f = "AddFavoritesOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAddFavoritesOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddFavoritesOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/AddFavoritesOperation$onRun$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
/* loaded from: classes8.dex */
public final class ju extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ku this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ju(ku kuVar, Continuation<? super ju> continuation) {
        super(2, continuation);
        this.this$0 = kuVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ju(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            uwj uwj = uwj.f11008a;
            qlc qlc = this.this$0.i;
            String str = null;
            if (qlc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                qlc = null;
            }
            List listOf = CollectionsKt.listOf(qlc);
            uwj.getClass();
            uwj.a(listOf);
            qlc qlc2 = this.this$0.i;
            if (qlc2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                qlc2 = null;
            }
            String str2 = qlc2.G;
            if (str2 != null) {
                if (str2.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = str2;
                }
                if (str != null) {
                    e01.c().q(CollectionsKt.arrayListOf(str));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ju) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
