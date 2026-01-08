package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AndesPrivateRepository.kt */
@DebugMetadata(c = "com.oplus.andes.photos.kit.search.db.repository.AndesPrivateRepository$insertAll$1", f = "AndesPrivateRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAndesPrivateRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndesPrivateRepository.kt\ncom/oplus/andes/photos/kit/search/db/repository/AndesPrivateRepository$insertAll$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,163:1\n17#2,6:164\n*S KotlinDebug\n*F\n+ 1 AndesPrivateRepository.kt\ncom/oplus/andes/photos/kit/search/db/repository/AndesPrivateRepository$insertAll$1\n*L\n37#1:164,6\n*E\n"})
/* loaded from: classes7.dex */
public final class xu0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<j4i> $entries;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ yu0 this$0;

    /* compiled from: AndesPrivateRepository.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function3<Integer, Integer, List<? extends j4i>, Unit> {
        final /* synthetic */ yu0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yu0 yu0) {
            super(3);
            this.this$0 = yu0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, List<? extends j4i> list) {
            invoke(num.intValue(), num2.intValue(), (List<j4i>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, int i2, List<j4i> list) {
            Intrinsics.checkNotNullParameter(list, "subEntries");
            this.this$0.f12715a.b(list);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xu0(List<j4i> list, yu0 yu0, Continuation<? super xu0> continuation) {
        super(2, continuation);
        this.$entries = list;
        this.this$0 = yu0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        xu0 xu0 = new xu0(this.$entries, this.this$0, continuation);
        xu0.L$0 = obj;
        return xu0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List<j4i> list = this.$entries;
            yu0 yu0 = this.this$0;
            long currentTimeMillis = System.currentTimeMillis();
            try {
                Result.Companion companion = Result.Companion;
                uj4.b(list, new a(yu0));
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
            if (r0 != null) {
                int size = list.size();
                yzb.i("AndesPrivateRepository", "[insertAll] fail, entries.size: " + size, r0);
            }
            int size2 = this.$entries.size();
            String d = yzb.d(System.currentTimeMillis() - currentTimeMillis);
            yzb.a("AndesPrivateRepository", "[insertAll] finish, entries.size: " + size2 + ", " + d);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xu0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
