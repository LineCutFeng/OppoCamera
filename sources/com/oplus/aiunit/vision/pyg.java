package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.SurfaceView;
import android.view.View;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.widget.MagnifierView;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PhotoSuperTextSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection$ensureSelectionLayout$2", f = "PhotoSuperTextSection.kt", i = {}, l = {EventType.SCENE_MODE_GAME}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class pyg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<SuperTextSelectionLayout, Unit> $block;
    final /* synthetic */ Context $context;
    Object L$0;
    int label;
    final /* synthetic */ PhotoSuperTextSection this$0;

    /* compiled from: PhotoSuperTextSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection$ensureSelectionLayout$2$1$1", f = "PhotoSuperTextSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<SuperTextSelectionLayout, Unit> $block;
        final /* synthetic */ SuperTextSelectionLayout $it;
        int label;
        final /* synthetic */ PhotoSuperTextSection this$0;

        /* compiled from: PhotoSuperTextSection.kt */
        /* renamed from: com.oplus.aiunit.vision.pyg$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0404a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function1<SuperTextSelectionLayout, Unit> $block;
            final /* synthetic */ SuperTextSelectionLayout $it;
            final /* synthetic */ PhotoSuperTextSection this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0404a(PhotoSuperTextSection photoSuperTextSection, SuperTextSelectionLayout superTextSelectionLayout, Function1<? super SuperTextSelectionLayout, Unit> function1) {
                super(0);
                this.this$0 = photoSuperTextSection;
                this.$it = superTextSelectionLayout;
                this.$block = function1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                cla<PageArch, PageViewModel> cla;
                PhotoFragment photoFragment;
                View view;
                PhotoPagerSection b0 = this.this$0.b0();
                if (!(b0 == null || (cla = b0.f13946a) == 0 || (photoFragment = (PhotoFragment) cla.w1()) == null || (view = photoFragment.getView()) == null)) {
                    SuperTextSelectionLayout superTextSelectionLayout = this.$it;
                    superTextSelectionLayout.getClass();
                    Intrinsics.checkNotNullParameter(view, "view");
                    MagnifierView magnifierView = superTextSelectionLayout.i;
                    magnifierView.o.clear();
                    magnifierView.a(view, true);
                    if (view instanceof SurfaceView) {
                        magnifierView.a(superTextSelectionLayout.h, false);
                    }
                }
                this.$it.setDoubleClickEnable(false);
                PhotoSuperTextSection photoSuperTextSection = this.this$0;
                PhotoPagerSection b02 = photoSuperTextSection.b0();
                if (b02 != null) {
                    SuperTextSelectionLayout superTextSelectionLayout2 = photoSuperTextSection.d;
                    if (superTextSelectionLayout2 != null) {
                        superTextSelectionLayout2.setInterceptParentMotionCallback(new myg(b02));
                    }
                    SuperTextSelectionLayout superTextSelectionLayout3 = photoSuperTextSection.d;
                    if (superTextSelectionLayout3 != null) {
                        superTextSelectionLayout3.setNegateNextImmersionChangeCallback(new nyg(b02));
                    }
                    SuperTextSelectionLayout superTextSelectionLayout4 = photoSuperTextSection.d;
                    if (superTextSelectionLayout4 != null) {
                        superTextSelectionLayout4.setStateChangedCallback(new oyg(photoSuperTextSection));
                    }
                    b02.v0(photoSuperTextSection.i);
                    b02.u0(photoSuperTextSection.h);
                }
                this.$block.invoke(this.$it);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoSuperTextSection photoSuperTextSection, SuperTextSelectionLayout superTextSelectionLayout, Function1<? super SuperTextSelectionLayout, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = photoSuperTextSection;
            this.$it = superTextSelectionLayout;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$it, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qi8.b("PhotoSuperTextSection.ensureSelectionLayout", new C0404a(this.this$0, this.$it, this.$block));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pyg(Context context, PhotoSuperTextSection photoSuperTextSection, Function1<? super SuperTextSelectionLayout, Unit> function1, Continuation<? super pyg> continuation) {
        super(2, continuation);
        this.$context = context;
        this.this$0 = photoSuperTextSection;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pyg(this.$context, this.this$0, this.$block, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SuperTextSelectionLayout superTextSelectionLayout = new SuperTextSelectionLayout(this.$context);
            PhotoSuperTextSection photoSuperTextSection = this.this$0;
            Function1<SuperTextSelectionLayout, Unit> function1 = this.$block;
            photoSuperTextSection.d = superTextSelectionLayout;
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(photoSuperTextSection, superTextSelectionLayout, function1, null);
            this.L$0 = superTextSelectionLayout;
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            SuperTextSelectionLayout superTextSelectionLayout2 = (SuperTextSelectionLayout) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pyg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
