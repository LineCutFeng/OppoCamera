package com.oplus.gallery.framework.abilities.scan2.googlepassscan;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.c89;
import com.oplus.aiunit.vision.i3c;
import com.oplus.aiunit.vision.kg8;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ContentSuggestionsHelper.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$doDetect$2", f = "ContentSuggestionsHelper.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ContentSuggestionsHelper$doDetect$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Context $context;
    final /* synthetic */ AtomicBoolean $isDone;
    final /* synthetic */ Ref.ObjectRef<c89> $result;
    final /* synthetic */ long $start;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: ContentSuggestionsHelper.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Result;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$doDetect$2$1", f = "ContentSuggestionsHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$doDetect$2$1  reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
            AnonymousClass1 r7 = new AnonymousClass1(context, bitmap, atomicBoolean, objectRef, job, continuation);
            r7.L$0 = obj2;
            return r7;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Context context = context;
                Bitmap bitmap = bitmap;
                AtomicBoolean atomicBoolean = atomicBoolean;
                Ref.ObjectRef<c89> objectRef = objectRef;
                Job job = job;
                try {
                    Result.Companion companion = Result.Companion;
                    ContentSuggestionsHelper.INSTANCE.detectAction(context, bitmap, new ContentSuggestionsHelper$doDetect$2$1$1$1(atomicBoolean, objectRef, job, coroutineScope));
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r7 = Result.m102exceptionOrNullimpl(obj2);
                if (r7 != null) {
                    kg8.s("ContentSuggestionsHelper", 3, null, new ContentSuggestionsHelper$doDetect$2$1$2$1(r7), 4);
                }
                return Result.m98boximpl(obj2);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ContentSuggestionsHelper$doDetect$2(Context context, Bitmap bitmap, AtomicBoolean atomicBoolean, Ref.ObjectRef<c89> objectRef, long j, Continuation<? super ContentSuggestionsHelper$doDetect$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$bitmap = bitmap;
        this.$isDone = atomicBoolean;
        this.$result = objectRef;
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContentSuggestionsHelper$doDetect$2 contentSuggestionsHelper$doDetect$2 = new ContentSuggestionsHelper$doDetect$2(this.$context, this.$bitmap, this.$isDone, this.$result, this.$start, continuation);
        contentSuggestionsHelper$doDetect$2.L$0 = obj;
        return contentSuggestionsHelper$doDetect$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            final Job job = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new ContentSuggestionsHelper$doDetect$2$waitingJob$1(null), 2, null);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            final Context context = this.$context;
            final Bitmap bitmap = this.$bitmap;
            final AtomicBoolean atomicBoolean = this.$isDone;
            final Ref.ObjectRef<c89> objectRef = this.$result;
            Deferred unused = BuildersKt__Builders_commonKt.async$default(coroutineScope, io2, null, new AnonymousClass1(null), 2, null);
            this.label = 1;
            if (job.join(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        final long j = this.$start;
        kg8.c("ContentSuggestionsHelper", 3, new Function0<String>() { // from class: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$doDetect$2.2
            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[doDetect] done, cost time:");
                long j2 = j;
                kg8 kg8 = kg8.f6299a;
                return i3c.a(j2, sb, "ms");
            }
        });
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContentSuggestionsHelper$doDetect$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
