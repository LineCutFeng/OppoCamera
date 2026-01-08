package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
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
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: ThumbLineAdapter.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter$asyncSetupTalkbackDescription$1", f = "ThumbLineAdapter.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class f1m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhotoItemViewData $viewData;
    final /* synthetic */ RecyclerView.ViewHolder $viewHolder;
    int label;

    /* compiled from: ThumbLineAdapter.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter$asyncSetupTalkbackDescription$1$1", f = "ThumbLineAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $contentDescription;
        final /* synthetic */ int $talkbackPosition;
        final /* synthetic */ PhotoItemViewData $viewData;
        final /* synthetic */ RecyclerView.ViewHolder $viewHolder;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: ThumbLineAdapter.kt */
        /* renamed from: com.oplus.aiunit.vision.f1m$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0174a extends Lambda implements Function0<String> {
            final /* synthetic */ int $talkbackPosition;
            final /* synthetic */ PhotoItemViewData $viewData;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0174a(PhotoItemViewData photoItemViewData, int i) {
                super(0);
                this.$viewData = photoItemViewData;
                this.$talkbackPosition = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[asyncSetupTalkbackDescription] done, id=" + this.$viewData.c + ", talkbackPosition=" + this.$talkbackPosition;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(RecyclerView.ViewHolder viewHolder, String str, PhotoItemViewData photoItemViewData, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$viewHolder = viewHolder;
            this.$contentDescription = str;
            this.$viewData = photoItemViewData;
            this.$talkbackPosition = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$viewHolder, this.$contentDescription, this.$viewData, this.$talkbackPosition, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (CoroutineScopeKt.isActive((CoroutineScope) this.L$0)) {
                    kg8.i("ThumbLineAdapter", new C0174a(this.$viewData, this.$talkbackPosition), 2);
                    this.$viewHolder.itemView.setContentDescription(this.$contentDescription);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f1m(RecyclerView.ViewHolder viewHolder, PhotoItemViewData photoItemViewData, Continuation<? super f1m> continuation) {
        super(2, continuation);
        this.$viewHolder = viewHolder;
        this.$viewData = photoItemViewData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f1m(this.$viewHolder, this.$viewData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int layoutPosition = this.$viewHolder.getLayoutPosition() + 1;
            int coerceAtLeast = RangesKt.coerceAtLeast(layoutPosition, 1);
            PhotoItemViewData photoItemViewData = this.$viewData;
            String b = ghd.b(ExtraMap.getLong$default(photoItemViewData.k, "dateTakenInMs", 0, 2, null), coerceAtLeast, photoItemViewData.i, ExtraMap.getLong$default(this.$viewData.k, "videoDurationInSec", 0, 2, null), false);
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.$viewHolder, b, this.$viewData, layoutPosition, null);
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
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
        return ((f1m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
