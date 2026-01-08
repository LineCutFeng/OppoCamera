package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PhotoPlaybackSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection$createOverlay$1", f = "PhotoPlaybackSection.kt", i = {}, l = {868}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class cqg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<kxg, Unit> $callback;
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* compiled from: PhotoPlaybackSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection$createOverlay$1$1", f = "PhotoPlaybackSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<kxg, Unit> $callback;
        final /* synthetic */ View $containerView;
        int label;
        final /* synthetic */ PhotoPlaybackSection this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.kxg, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPlaybackSection photoPlaybackSection, View view, Function1<? super kxg, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = photoPlaybackSection;
            this.$containerView = view;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$containerView, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                cla<PageArch, PageViewModel> cla = this.this$0.f13946a;
                View view = this.$containerView;
                Intrinsics.checkNotNullExpressionValue(view, "$containerView");
                this.$callback.invoke(new PhotoPlaybackOverlay(cla, view));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.kxg, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cqg(Context context, PhotoPlaybackSection photoPlaybackSection, Function1<? super kxg, Unit> function1, Continuation<? super cqg> continuation) {
        super(2, continuation);
        this.$context = context;
        this.this$0 = photoPlaybackSection;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cqg(this.$context, this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("PhotoPlaybackSection.createOverlay");
            View inflate = LayoutInflater.from(this.$context).inflate(R$layout.photo_overlay_playback, (ViewGroup) null);
            qi8.g();
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, inflate, this.$callback, null);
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
        return ((cqg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
