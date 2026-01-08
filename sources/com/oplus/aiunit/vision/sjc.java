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

/* compiled from: MediaDataRepository.kt */
@DebugMetadata(c = "com.oplus.andes.photos.kit.search.db.repository.MediaDataRepository$updateAll$1", f = "MediaDataRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMediaDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaDataRepository.kt\ncom/oplus/andes/photos/kit/search/db/repository/MediaDataRepository$updateAll$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,199:1\n17#2,6:200\n*S KotlinDebug\n*F\n+ 1 MediaDataRepository.kt\ncom/oplus/andes/photos/kit/search/db/repository/MediaDataRepository$updateAll$1\n*L\n140#1:200,6\n*E\n"})
/* loaded from: classes7.dex */
public final class sjc extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<gjc> $entries;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ tjc this$0;

    /* compiled from: MediaDataRepository.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function3<Integer, Integer, List<? extends gjc>, Unit> {
        final /* synthetic */ tjc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tjc tjc) {
            super(3);
            this.this$0 = tjc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, List<? extends gjc> list) {
            invoke(num.intValue(), num2.intValue(), (List<gjc>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, int i2, List<gjc> list) {
            Intrinsics.checkNotNullParameter(list, "subEntries");
            this.this$0.f10377a.a(list);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sjc(List<gjc> list, tjc tjc, Continuation<? super sjc> continuation) {
        super(2, continuation);
        this.$entries = list;
        this.this$0 = tjc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        sjc sjc = new sjc(this.$entries, this.this$0, continuation);
        sjc.L$0 = obj;
        return sjc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List<gjc> list = this.$entries;
            tjc tjc = this.this$0;
            long currentTimeMillis = System.currentTimeMillis();
            try {
                Result.Companion companion = Result.Companion;
                uj4.b(list, new a(tjc));
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
            if (r0 != null) {
                int size = list.size();
                yzb.i("MediaDataRepository", "[updateAll] fail, entries.size: " + size, r0);
            }
            String d = yzb.d(System.currentTimeMillis() - currentTimeMillis);
            int size2 = this.$entries.size();
            yzb.a("MediaDataRepository", "[updateAll] finish, " + d + ", entries.size: " + size2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((sjc) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
