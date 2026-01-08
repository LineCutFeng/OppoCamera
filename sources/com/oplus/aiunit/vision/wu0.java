package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AndesPrivateRepository.kt */
@DebugMetadata(c = "com.oplus.andes.photos.kit.search.db.repository.AndesPrivateRepository$delete$3", f = "AndesPrivateRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAndesPrivateRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndesPrivateRepository.kt\ncom/oplus/andes/photos/kit/search/db/repository/AndesPrivateRepository$delete$3\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,163:1\n17#2,6:164\n*S KotlinDebug\n*F\n+ 1 AndesPrivateRepository.kt\ncom/oplus/andes/photos/kit/search/db/repository/AndesPrivateRepository$delete$3\n*L\n108#1:164,6\n*E\n"})
/* loaded from: classes7.dex */
public final class wu0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ j4i $entry;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ yu0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wu0(yu0 yu0, j4i j4i, Continuation<? super wu0> continuation) {
        super(2, continuation);
        this.this$0 = yu0;
        this.$entry = j4i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        wu0 wu0 = new wu0(this.this$0, this.$entry, continuation);
        wu0.L$0 = obj;
        return wu0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            yu0 yu0 = this.this$0;
            j4i j4i = this.$entry;
            System.currentTimeMillis();
            try {
                Result.Companion companion = Result.Companion;
                yu0.f12715a.c(j4i.b, j4i.c, j4i.d);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj2);
            if (r4 != null) {
                String str = j4i.b;
                yzb.i("AndesPrivateRepository", "[delete] fail, entry.type: " + str + ".", r4);
            }
            System.currentTimeMillis();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wu0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
