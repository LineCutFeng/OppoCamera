package com.oplus.gallery.photoeditor.widget;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.cwc;
import com.oplus.aiunit.vision.el7;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.p1;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.w52;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BestTakeChoosePopView.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView$ExpressionItemAdapter$onBindViewHolder$1", f = "BestTakeChoosePopView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BestTakeChoosePopView.ExpressionItemAdapter.ItemViewHolder $holder;
    final /* synthetic */ el7 $item;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BestTakeChoosePopView.ExpressionItemAdapter this$0;

    /* compiled from: BestTakeChoosePopView.kt */
    /* renamed from: com.oplus.gallery.photoeditor.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0969a extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ BestTakeChoosePopView.ExpressionItemAdapter.ItemViewHolder $holder;

        /* compiled from: BestTakeChoosePopView.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView$ExpressionItemAdapter$onBindViewHolder$1$1$1$1", f = "BestTakeChoosePopView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.photoeditor.widget.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0970a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ BestTakeChoosePopView.ExpressionItemAdapter.ItemViewHolder $holder;
            final /* synthetic */ Bitmap $it;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0970a(BestTakeChoosePopView.ExpressionItemAdapter.ItemViewHolder itemViewHolder, Bitmap bitmap, Continuation<? super C0970a> continuation) {
                super(2, continuation);
                this.$holder = itemViewHolder;
                this.$it = bitmap;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0970a(this.$holder, this.$it, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$holder.b.setImageBitmap(this.$it);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0970a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0969a(CoroutineScope coroutineScope, BestTakeChoosePopView.ExpressionItemAdapter.ItemViewHolder itemViewHolder) {
            super(1);
            this.$$this$launch = coroutineScope;
            this.$holder = itemViewHolder;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "it");
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.$$this$launch, tfj.i(Dispatchers.INSTANCE), null, new C0970a(this.$holder, bitmap, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(el7 el7, BestTakeChoosePopView.ExpressionItemAdapter expressionItemAdapter, BestTakeChoosePopView.ExpressionItemAdapter.ItemViewHolder itemViewHolder, Continuation<? super a> continuation) {
        super(2, continuation);
        this.$item = el7;
        this.this$0 = expressionItemAdapter;
        this.$holder = itemViewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        a aVar = new a(this.$item, this.this$0, this.$holder, continuation);
        aVar.L$0 = obj;
        return aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap a2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            cwc<Bitmap> cwc = p1.f8306a;
            String str = this.$item.f3741a.d;
            Intrinsics.checkNotNullParameter(str, "cacheKey");
            synchronized (p1.c) {
                a2 = p1.f8306a.a(str);
            }
            if (a2 != null) {
                BestTakeChoosePopView.ExpressionItemAdapter expressionItemAdapter = this.this$0;
                C0969a aVar = new C0969a(coroutineScope, this.$holder);
                expressionItemAdapter.getClass();
                if (a2.getHeight() - ogj.a(5) > ogj.a(48)) {
                    a2 = Bitmap.createBitmap(a2, 0, ogj.a(5), a2.getWidth(), a2.getHeight() - ogj.a(5));
                    Intrinsics.checkNotNullExpressionValue(a2, "createBitmap(...)");
                }
                Bitmap t = w52.t(a2, ogj.a(48), false);
                Intrinsics.checkNotNull(t);
                aVar.invoke((C0969a) t);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
