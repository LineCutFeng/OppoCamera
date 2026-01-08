package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PhotoMenuGooglePassScanActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuGooglePassScanActionRule$detectImmediately$2", f = "PhotoMenuGooglePassScanActionRule.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class pag extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ jba $ability;
    final /* synthetic */ Function1<c89, Unit> $detectResult;
    final /* synthetic */ qlc $mediaItem;
    int label;

    /* compiled from: PhotoMenuGooglePassScanActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuGooglePassScanActionRule$detectImmediately$2$1", f = "PhotoMenuGooglePassScanActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<c89, Unit> $detectResult;
        final /* synthetic */ c89 $googlePassScanInfo;
        int label;

        /* compiled from: PhotoMenuGooglePassScanActionRule.kt */
        /* renamed from: com.oplus.aiunit.vision.pag$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0385a extends Lambda implements Function0<String> {
            final /* synthetic */ c89 $googlePassScanInfo;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0385a(c89 c89) {
                super(0);
                this.$googlePassScanInfo = c89;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[detectImmediately] detect info: " + this.$googlePassScanInfo;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.c89, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super c89, Unit> function1, c89 c89, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$detectResult = function1;
            this.$googlePassScanInfo = c89;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$detectResult, this.$googlePassScanInfo, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.c("PhotoMenuGooglePassScanActionRule", 3, new C0385a(this.$googlePassScanInfo));
                this.$detectResult.invoke(this.$googlePassScanInfo);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.c89, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pag(jba jba, qlc qlc, Function1<? super c89, Unit> function1, Continuation<? super pag> continuation) {
        super(2, continuation);
        this.$ability = jba;
        this.$mediaItem = qlc;
        this.$detectResult = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pag(this.$ability, this.$mediaItem, this.$detectResult, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c89 q4 = this.$ability.q4(null, this.$mediaItem);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(this.$detectResult, q4, null);
            this.label = 1;
            if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pag) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
