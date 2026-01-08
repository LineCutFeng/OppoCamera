package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: OliveSlowMotionRecommendDialog.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog$setBackgroundPlaceHolder$1", f = "OliveSlowMotionRecommendDialog.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class h3e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onFinish;
    int label;
    final /* synthetic */ OliveSlowMotionRecommendDialog this$0;

    /* compiled from: OliveSlowMotionRecommendDialog.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog$setBackgroundPlaceHolder$1$videoThumb$1", f = "OliveSlowMotionRecommendDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        int label;
        final /* synthetic */ OliveSlowMotionRecommendDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = oliveSlowMotionRecommendDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.this$0.f14392a;
                Uri parse = Uri.parse(OliveSlowMotionRecommendDialog.j);
                Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parse, "uri");
                Bitmap bitmap = null;
                try {
                    Result.Companion companion = Result.Companion;
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(context, parse);
                    Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(1, 2);
                    AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
                    obj2 = Result.m99constructorimpl(frameAtTime);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r5 = Result.m102exceptionOrNullimpl(obj2);
                if (r5 != null) {
                    kg8.m("MediaMetadataRetrieverUtils", 3, r5, bmc.INSTANCE);
                }
                if (!Result.m105isFailureimpl(obj2)) {
                    bitmap = obj2;
                }
                return bitmap;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h3e(OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog, Function0<Unit> function0, Continuation<? super h3e> continuation) {
        super(2, continuation);
        this.this$0 = oliveSlowMotionRecommendDialog;
        this.$onFinish = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h3e(this.this$0, this.$onFinish, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            a aVar = new a(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, aVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Bitmap bitmap = (Bitmap) obj;
        COUIRoundImageView cOUIRoundImageView = this.this$0.g;
        if (cOUIRoundImageView != null) {
            cOUIRoundImageView.setImageBitmap(bitmap);
        }
        this.$onFinish.invoke();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((h3e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
