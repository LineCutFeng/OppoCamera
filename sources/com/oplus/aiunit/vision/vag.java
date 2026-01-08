package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PhotoMenuGooglePassScanActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuGooglePassScanActionRule$updateMediaItemStatus$2", f = "PhotoMenuGooglePassScanActionRule.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class vag extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ c89 $scanInfo;
    int label;
    final /* synthetic */ sag this$0;

    /* compiled from: PhotoMenuGooglePassScanActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMediaItemStatus] pre updateClickedMediaExtCache";
        }
    }

    /* compiled from: PhotoMenuGooglePassScanActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuGooglePassScanActionRule$updateMediaItemStatus$2$2$1", f = "PhotoMenuGooglePassScanActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ sag this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(sag sag, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = sag;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                c T = this.this$0.c.T();
                T.getClass();
                kg8.c("PhotoFuncViewModel", 3, btf.INSTANCE);
                bd2.f(T.r, Boolean.TRUE);
                List emptyList = CollectionsKt.emptyList();
                kg8.c("PhotoFuncViewModel", 3, new ctf(T, emptyList));
                fw4.d(new dtf(T, emptyList));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vag(sag sag, qlc qlc, c89 c89, Continuation<? super vag> continuation) {
        super(2, continuation);
        this.this$0 = sag;
        this.$mediaItem = qlc;
        this.$scanInfo = c89;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vag(this.this$0, this.$mediaItem, this.$scanInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.H("PhotoMenuGooglePassScanActionRule", 3, a.INSTANCE);
            jba jba = (jba) this.this$0.k.getValue();
            if (jba != null) {
                boolean L7 = jba.L7(this.$mediaItem, this.$scanInfo);
                sag sag = this.this$0;
                if (!L7) {
                    return Unit.INSTANCE;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                b bVar = new b(sag, null);
                this.label = 1;
                if (BuildersKt.withContext(main, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((vag) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
