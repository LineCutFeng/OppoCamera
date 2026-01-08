package com.oplus.gallery.photo_page.ui.section.thumblinesection.climber;

import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.i4m;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.yge;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.f;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ThumbLineLoadingProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ThumbLineLoadingProxy$updateBindDataRequests$1$1", f = "ThumbLineLoadingProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ i4m $key;
    final /* synthetic */ int $position;
    final /* synthetic */ f.a $requester;
    int label;
    final /* synthetic */ f this$0;

    /* compiled from: ThumbLineLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "ThumbLineLoadingProxy.updateBindDataRequests." + this.$position;
        }
    }

    /* compiled from: ThumbLineLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ i4m $key;
        final /* synthetic */ int $position;
        final /* synthetic */ f.a $requester;
        final /* synthetic */ f this$0;

        /* compiled from: ThumbLineLoadingProxy.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $position;
            final /* synthetic */ int $totalCount;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, int i2) {
                super(0);
                this.$position = i;
                this.$totalCount = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[updateBindDataRequests] can't find data for position ");
                sb.append(this.$position);
                sb.append(", totalCount:");
                return cic.a(sb, this.$totalCount, ", will retry");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(f fVar, int i, f.a aVar, i4m i4m) {
            super(0);
            this.this$0 = fVar;
            this.$position = i;
            this.$requester = aVar;
            this.$key = i4m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoItemViewData a2;
            int j = e7j.j(this.this$0.f14540a.H());
            int i = this.$position;
            if (!(i >= 0 && i < j)) {
                this.$requester.b.invoke(null);
                kg8.w("ThumbLineLoadingProxy", 3, yge.a(new StringBuilder("[updateBindDataRequests] current position "), this.$position, " is not in range[0:", j));
                return;
            }
            v2h i2 = e7j.i(this.this$0.f14540a.H());
            if (i2 == null || (a2 = i2.a(this.$position)) == null) {
                kg8.s("ThumbLineLoadingProxy", 3, null, new a(this.$position, j), 4);
                this.this$0.c.put(this.$key, this.$requester);
                return;
            }
            this.$requester.b.invoke(a2);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i, f fVar, f.a aVar, i4m i4m, Continuation<? super g> continuation) {
        super(2, continuation);
        this.$position = i;
        this.this$0 = fVar;
        this.$requester = aVar;
        this.$key = i4m;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g(this.$position, this.this$0, this.$requester, this.$key, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.c(new a(this.$position), new b(this.this$0, this.$position, this.$requester, this.$key));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
