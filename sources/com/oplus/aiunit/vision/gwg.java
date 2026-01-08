package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.vvg;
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

/* compiled from: PhotoSlotLoadingProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoSlotLoadingProxy$setAlternativeThumbnailToSlotIfNeed$3", f = "PhotoSlotLoadingProxy.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class gwg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhotoItemViewData $itemViewData;
    final /* synthetic */ t7l $reply;
    final /* synthetic */ Drawable $transitionThumbnail;
    int label;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $itemViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoItemViewData photoItemViewData) {
            super(0);
            this.$itemViewData = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setAlternativeThumbnailToSlotIfNeed] set alterThumb to photoSlot done. itemViewData=" + this.$itemViewData;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gwg(vvg vvg, t7l t7l, Drawable drawable, PhotoItemViewData photoItemViewData, Continuation<? super gwg> continuation) {
        super(2, continuation);
        this.this$0 = vvg;
        this.$reply = t7l;
        this.$transitionThumbnail = drawable;
        this.$itemViewData = photoItemViewData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new gwg(this.this$0, this.$reply, this.$transitionThumbnail, this.$itemViewData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("PhotoSlotLoadingProxy.shouldPrepareThumbnail.setAlternativeThumbnailToSlotIfNeed");
            vvg vvg = this.this$0;
            t7l t7l = this.$reply;
            vvg.e eVar = vvg.e.PREPARE_THUMBNAIL;
            vvg.getClass();
            vvg.z(eVar, t7l);
            vvg vvg2 = this.this$0;
            t7l t7l2 = this.$reply;
            Drawable drawable = this.$transitionThumbnail;
            this.label = 1;
            if (vvg.e(vvg2, t7l2, drawable, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        vvg vvg3 = this.this$0;
        t7l t7l3 = this.$reply;
        Drawable drawable2 = this.$transitionThumbnail;
        vvg3.getClass();
        vvg.B(t7l3, drawable2);
        qi8.g();
        kg8.i("PhotoSlotLoadingProxy", new a(this.$itemViewData), 2);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((gwg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
