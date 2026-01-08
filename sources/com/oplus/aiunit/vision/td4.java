package com.oplus.aiunit.vision;

import android.view.TextureView;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.gallery.collagepage.viewmodel.guide.CollageGuideViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollagePopoutGuideViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.guide.CollagePopoutGuideViewBinder$bind$1", f = "CollagePopoutGuideViewBinder.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class td4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ COUIRoundImageView $guideAnimPlaceholder;
    final /* synthetic */ TextureView $guideAnimView;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ COUIButton $okBtn;
    final /* synthetic */ LinearLayout $textContainerView;
    final /* synthetic */ CollageGuideViewModel $viewModel;
    int label;
    final /* synthetic */ vd4 this$0;

    /* compiled from: CollagePopoutGuideViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.guide.CollagePopoutGuideViewBinder$bind$1$1", f = "CollagePopoutGuideViewBinder.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ COUIRoundImageView $guideAnimPlaceholder;
        final /* synthetic */ TextureView $guideAnimView;
        final /* synthetic */ COUIButton $okBtn;
        final /* synthetic */ LinearLayout $textContainerView;
        final /* synthetic */ CollageGuideViewModel $viewModel;
        int label;
        final /* synthetic */ vd4 this$0;

        /* compiled from: CollagePopoutGuideViewBinder.kt */
        /* renamed from: com.oplus.aiunit.vision.td4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0472a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ vd4 f10293a;
            public final /* synthetic */ COUIButton b;
            public final /* synthetic */ LinearLayout c;
            public final /* synthetic */ TextureView d;
            public final /* synthetic */ COUIRoundImageView e;

            public C0472a(vd4 vd4, COUIButton cOUIButton, LinearLayout linearLayout, TextureView textureView, COUIRoundImageView cOUIRoundImageView) {
                this.f10293a = vd4;
                this.b = cOUIButton;
                this.c = linearLayout;
                this.d = textureView;
                this.e = cOUIRoundImageView;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new sd4(this.f10293a, this.b, this.c, (CollageGuideViewModel.b) obj, this.d, this.e, null), continuation);
                if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return withContext;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageGuideViewModel collageGuideViewModel, vd4 vd4, COUIButton cOUIButton, LinearLayout linearLayout, TextureView textureView, COUIRoundImageView cOUIRoundImageView, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$viewModel = collageGuideViewModel;
            this.this$0 = vd4;
            this.$okBtn = cOUIButton;
            this.$textContainerView = linearLayout;
            this.$guideAnimView = textureView;
            this.$guideAnimPlaceholder = cOUIRoundImageView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$viewModel, this.this$0, this.$okBtn, this.$textContainerView, this.$guideAnimView, this.$guideAnimPlaceholder, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<CollageGuideViewModel.b> mutableStateFlow = this.$viewModel.f13880a;
                C0472a aVar = new C0472a(this.this$0, this.$okBtn, this.$textContainerView, this.$guideAnimView, this.$guideAnimPlaceholder);
                this.label = 1;
                if (mutableStateFlow.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public td4(LifecycleOwner lifecycleOwner, CollageGuideViewModel collageGuideViewModel, vd4 vd4, COUIButton cOUIButton, LinearLayout linearLayout, TextureView textureView, COUIRoundImageView cOUIRoundImageView, Continuation<? super td4> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$viewModel = collageGuideViewModel;
        this.this$0 = vd4;
        this.$okBtn = cOUIButton;
        this.$textContainerView = linearLayout;
        this.$guideAnimView = textureView;
        this.$guideAnimPlaceholder = cOUIRoundImageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new td4(this.$lifecycleOwner, this.$viewModel, this.this$0, this.$okBtn, this.$textContainerView, this.$guideAnimView, this.$guideAnimPlaceholder, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.$lifecycleOwner.getLifecycle();
            Lifecycle.State state = Lifecycle.State.RESUMED;
            a aVar = new a(this.$viewModel, this.this$0, this.$okBtn, this.$textContainerView, this.$guideAnimView, this.$guideAnimPlaceholder, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, aVar, this) == coroutine_suspended) {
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
        return ((td4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
