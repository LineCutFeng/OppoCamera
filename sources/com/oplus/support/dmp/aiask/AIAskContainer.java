package com.oplus.support.dmp.aiask;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RuntimeShader;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.google.android.material.chip.ChipGroup;
import com.oplus.aiunit.vision.a0;
import com.oplus.aiunit.vision.b0;
import com.oplus.aiunit.vision.bfi;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.c0;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.d0;
import com.oplus.aiunit.vision.dmn;
import com.oplus.aiunit.vision.e0;
import com.oplus.aiunit.vision.e8j;
import com.oplus.aiunit.vision.ez0;
import com.oplus.aiunit.vision.f0;
import com.oplus.aiunit.vision.fz0;
import com.oplus.aiunit.vision.g0;
import com.oplus.aiunit.vision.hnk;
import com.oplus.aiunit.vision.i0;
import com.oplus.aiunit.vision.j4j;
import com.oplus.aiunit.vision.k;
import com.oplus.aiunit.vision.l;
import com.oplus.aiunit.vision.l0;
import com.oplus.aiunit.vision.m4j;
import com.oplus.aiunit.vision.n;
import com.oplus.aiunit.vision.o;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.ow;
import com.oplus.aiunit.vision.p0;
import com.oplus.aiunit.vision.q3c;
import com.oplus.aiunit.vision.rln;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.w;
import com.oplus.aiunit.vision.wr4;
import com.oplus.aiunit.vision.y1n;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.aiask.AIAskState;
import com.oplus.dmp.sdk.aiask.ExceptionState;
import com.oplus.dmp.sdk.aiask.NotSupportState;
import com.oplus.dmp.sdk.aiask.PrepareState;
import com.oplus.dmp.sdk.aiask.ReadyState;
import com.oplus.dmp.sdk.aiask.RuntimeState;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.dmp.sdk.aiask.util.TraceEventProcessor;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import com.oplus.support.dmp.aiask.anima.AnimType;
import com.oplus.support.dmp.aiask.anima.AnimationState;
import com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel;
import com.oplus.support.dmp.aiask.widget.COUIAnimateTextView;
import com.oplus.support.dmp.aiask.widget.COUIChip;
import com.oplus.vfxsdk.rsview.COERuntimeShaderView;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: AIAskContainer.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0011\b\u0016\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&B\u001b\b\u0016\u0012\u0006\u0010$\u001a\u00020#\u0012\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b%\u0010)B#\b\u0016\u0012\u0006\u0010$\u001a\u00020#\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b%\u0010,J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0007\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0007J\b\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0007J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\rH\u0007J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0007J\b\u0010\u0014\u001a\u00020\rH\u0007J\u001a\u0010\u0017\u001a\u00020\t2\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0015H\u0002R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!¨\u0006-"}, d2 = {"Lcom/oplus/support/dmp/aiask/AIAskContainer;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Landroid/view/View$OnLayoutChangeListener;", "Lcom/oplus/aiunit/vision/p0;", "getAIAskPanel", "Lcom/oplus/aiunit/vision/ow;", "getAIAskData", "aiData", "", "setAIAskData", "Landroidx/lifecycle/ViewModelStore;", "getViewModelStore", "", "marginH", "setMarginH", StoryBoardUtils.VALUE_RADIUS, "setCornerRadius", "iconMarginStart", "setIconMarginStart", "getIconMarginStart", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "viewState", "setEffect", "Lcom/oplus/support/dmp/aiask/viewmodel/AIAskViewModel;", "x", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/oplus/support/dmp/aiask/viewmodel/AIAskViewModel;", "mViewModel", "Lcom/oplus/aiunit/vision/rln;", "y", "getMViewControl", "()Lcom/oplus/aiunit/vision/rln;", "mViewControl", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
@TargetApi(33)
@SourceDebugExtension({"SMAP\nAIAskContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIAskContainer.kt\ncom/oplus/support/dmp/aiask/AIAskContainer\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SpannableString.kt\nandroidx/core/text/SpannableStringKt\n*L\n1#1,1992:1\n177#2,2:1993\n260#2:2004\n260#2:2005\n260#2:2006\n260#2:2007\n133#3,2:1995\n1855#4,2:1997\n1855#4,2:1999\n1855#4,2:2002\n1855#4,2:2008\n1#5:2001\n30#6:2010\n*S KotlinDebug\n*F\n+ 1 AIAskContainer.kt\ncom/oplus/support/dmp/aiask/AIAskContainer\n*L\n309#1:1993,2\n1602#1:2004\n1603#1:2005\n1609#1:2006\n1610#1:2007\n458#1:1995,2\n1240#1:1997,2\n1341#1:1999,2\n1567#1:2002,2\n1721#1:2008,2\n1881#1:2010\n*E\n"})
/* loaded from: classes8.dex */
public class AIAskContainer extends ConstraintLayout implements ViewModelStoreOwner, View.OnLayoutChangeListener {
    public static final /* synthetic */ int B = 0;
    public volatile Float A;
    @DimenRes

    /* renamed from: a  reason: collision with root package name */
    public final int f16030a;
    public float b;
    public final float c;
    public final int d;
    public int e;
    public COERuntimeShaderView f;
    public final int g;
    public volatile boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final int n;
    public int o;
    public int p;
    public final CoroutineScope q;
    public AnimationState r;
    public final ArrayList s;
    public final LinkedHashMap t;
    public q3c u;
    public p0 v;
    public final ViewModelStore w;
    public final Lazy x;
    public final Lazy y;
    public final com.oplus.aiunit.vision.h z;

    /* compiled from: AIAskContainer.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f16031a;

        static {
            int[] iArr = new int[RuntimeState.RuntimeStateEnum.values().length];
            try {
                iArr[RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RuntimeState.RuntimeStateEnum.STATE_LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RuntimeState.RuntimeStateEnum.STATE_FINISH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16031a = iArr;
        }
    }

    /* compiled from: AIAskContainer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<rln> {
        final /* synthetic */ AIAskContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AIAskContainer aIAskContainer) {
            super(0);
            this.this$0 = aIAskContainer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final rln invoke() {
            View findViewById = this.this$0.findViewById(R$id.ai_ask_root_content);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            ConstraintLayout constraintLayout = (ConstraintLayout) findViewById;
            View findViewById2 = this.this$0.findViewById(R$id.ai_ask_animation_controls);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            FrameLayout frameLayout = (FrameLayout) findViewById2;
            View findViewById3 = this.this$0.findViewById(R$id.ai_ask_bg_one);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            RoundFrameLayout roundFrameLayout = (RoundFrameLayout) findViewById3;
            View findViewById4 = this.this$0.findViewById(R$id.ai_ask_logo_iv);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById4;
            View findViewById5 = this.this$0.findViewById(R$id.ai_ask_title_tv);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
            TextView textView = (TextView) findViewById5;
            View findViewById6 = this.this$0.findViewById(R$id.ai_ask_stop_iv);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
            ImageView imageView = (ImageView) findViewById6;
            View findViewById7 = this.this$0.findViewById(R$id.ai_ask_rich_tv);
            Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
            COUIAnimateTextView cOUIAnimateTextView = (COUIAnimateTextView) findViewById7;
            View findViewById8 = this.this$0.findViewById(R$id.ai_ask_rich_expand);
            Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
            ImageView imageView2 = (ImageView) findViewById8;
            View findViewById9 = this.this$0.findViewById(R$id.ai_ask_operate_bt);
            Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
            Button button = (Button) findViewById9;
            View findViewById10 = this.this$0.findViewById(R$id.ai_ask_rich_operate_container);
            Intrinsics.checkNotNullExpressionValue(findViewById10, "findViewById(...)");
            View findViewById11 = this.this$0.findViewById(R$id.ai_ask_disclaimer_tv);
            Intrinsics.checkNotNullExpressionValue(findViewById11, "findViewById(...)");
            TextView textView2 = (TextView) findViewById11;
            View findViewById12 = this.this$0.findViewById(R$id.ai_ask_result_rv);
            Intrinsics.checkNotNullExpressionValue(findViewById12, "findViewById(...)");
            View findViewById13 = this.this$0.findViewById(R$id.ai_ask_suggest_chip_group);
            Intrinsics.checkNotNullExpressionValue(findViewById13, "findViewById(...)");
            return new rln(new dmn(constraintLayout, frameLayout, roundFrameLayout, effectiveAnimationView, textView, imageView, cOUIAnimateTextView, imageView2, button, findViewById10, textView2, (LinearLayout) findViewById12, (ChipGroup) findViewById13));
        }
    }

    /* compiled from: AIAskContainer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<AIAskViewModel> {
        final /* synthetic */ AIAskContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AIAskContainer aIAskContainer) {
            super(0);
            this.this$0 = aIAskContainer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AIAskViewModel invoke() {
            ViewModel viewModel = new ViewModelProvider(this.this$0).get(AIAskViewModel.class);
            Intrinsics.checkNotNullExpressionValue(viewModel, "get(...)");
            return (AIAskViewModel) viewModel;
        }
    }

    /* compiled from: AIAskContainer.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$notifyRequestStageChanged$2", f = "AIAskContainer.kt", i = {}, l = {1078}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AIAskContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AIAskContainer aIAskContainer, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = aIAskContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<ow> mutableSharedFlow = this.this$0.getMViewModel().b;
                ow owVar = this.this$0.getMViewModel().c;
                this.label = 1;
                if (mutableSharedFlow.emit(owVar, this) == coroutine_suspended) {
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
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIAskContainer.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$onAttachedToWindow$1", f = "AIAskContainer.kt", i = {}, l = {1893}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AIAskContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(AIAskContainer aIAskContainer, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = aIAskContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<ow> mutableSharedFlow = this.this$0.getMViewModel().b;
                ow owVar = this.this$0.getMViewModel().c;
                this.label = 1;
                if (mutableSharedFlow.emit(owVar, this) == coroutine_suspended) {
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
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIAskContainer.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$pauseAiAsk$1", f = "AIAskContainer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AIAskContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(AIAskContainer aIAskContainer, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = aIAskContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.getMViewControl().f9531a.g.a();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIAskContainer.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$refreshFullScreen$1", f = "AIAskContainer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AIAskState<?, ?> $currentState;
        final /* synthetic */ boolean $isNotSupport;
        final /* synthetic */ boolean $isShowStage;
        int label;
        final /* synthetic */ AIAskContainer this$0;

        /* compiled from: AIAskContainer.kt */
        @SourceDebugExtension({"SMAP\nAIAskContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIAskContainer.kt\ncom/oplus/support/dmp/aiask/AIAskContainer$refreshFullScreen$1$15\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1992:1\n1#2:1993\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class f extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskState<?, ?> $currentState;
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(AIAskState<?, ?> aIAskState, AIAskContainer aIAskContainer) {
                super(1);
                this.$currentState = aIAskState;
                this.this$0 = aIAskContainer;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                if (this.$currentState.getProgress() == null) {
                    dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_parsing_local_file_need_long_time));
                    return;
                }
                Integer progress = this.$currentState.getProgress();
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_to_initialization_percentage, NumberFormat.getPercentInstance().format(progress != null ? ((double) progress.intValue()) / 100.0d : 0.0d)));
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class j extends Lambda implements Function0<Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public j(AIAskContainer aIAskContainer) {
                super(0);
                this.this$0 = aIAskContainer;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.r = AnimationState.EXPANDED;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class j0 {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f16032a;
            public static final /* synthetic */ int[] b;

            static {
                int[] iArr = new int[PrepareState.PrepareStateEnum.values().length];
                try {
                    iArr[PrepareState.PrepareStateEnum.STATE_NOT_AGREE_AI_ASK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PrepareState.PrepareStateEnum.STATE_NOT_AGREE_AI_UNIT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PrepareState.PrepareStateEnum.STATE_NO_MODEL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PrepareState.PrepareStateEnum.STATE_MODEL_DOWNLOADING.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[PrepareState.PrepareStateEnum.STATE_NOT_INSTALL.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[PrepareState.PrepareStateEnum.STATE_INSTALLING.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[PrepareState.PrepareStateEnum.STATE_NO_PERMISSION.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[PrepareState.PrepareStateEnum.STATE_NO_INDEX.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[PrepareState.PrepareStateEnum.STATE_INDEXING.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[PrepareState.PrepareStateEnum.STATE_REQUIRE_LOGIN.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                f16032a = iArr;
                int[] iArr2 = new int[RuntimeState.RuntimeStateEnum.values().length];
                try {
                    iArr2[RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_1.ordinal()] = 1;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr2[RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_2.ordinal()] = 2;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr2[RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_3.ordinal()] = 3;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr2[RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_4.ordinal()] = 4;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr2[RuntimeState.RuntimeStateEnum.STATE_LOADING.ordinal()] = 5;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr2[RuntimeState.RuntimeStateEnum.STATE_FINISH.ordinal()] = 6;
                } catch (NoSuchFieldError unused16) {
                }
                b = iArr2;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class u extends Lambda implements Function0<Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public u(AIAskContainer aIAskContainer) {
                super(0);
                this.this$0 = aIAskContainer;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                AIAskContainer aIAskContainer = this.this$0;
                aIAskContainer.r = AnimationState.COLLAPSED;
                ReadyState readyState = ReadyState.INSTANCE;
                aIAskContainer.setEffect(readyState);
                AIAskState<?, ?> aIAskState = this.this$0.getMViewModel().c.f8247a;
                AIAskContainer aIAskContainer2 = this.this$0;
                if ((aIAskState instanceof ReadyState) || (aIAskState instanceof RuntimeState) || (aIAskState instanceof ExceptionState)) {
                    aIAskContainer2.getMViewModel().C(readyState);
                }
                this.this$0.y();
                this.this$0.h = false;
                this.this$0.getMViewControl().f9531a.h.setAlpha(1.0f);
                this.this$0.getMViewControl().f9531a.g.b();
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class y extends Lambda implements Function0<Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public y(AIAskContainer aIAskContainer) {
                super(0);
                this.this$0 = aIAskContainer;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.getMViewControl().f9531a.g.b();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z2, boolean z3, AIAskContainer aIAskContainer, AIAskState<?, ?> aIAskState, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$isShowStage = z2;
            this.$isNotSupport = z3;
            this.this$0 = aIAskContainer;
            this.$currentState = aIAskState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.$isShowStage, this.$isNotSupport, this.this$0, this.$currentState, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:52:0x0119  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x0130  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
            // Method dump skipped, instructions count: 1618
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.support.dmp.aiask.AIAskContainer.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_exception_downloading));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class a0 extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a0(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.e.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_title_stage_2));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_exception_not_install));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class b0 extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b0(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.e.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_title_stage_3));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_exception_installing));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class c0 extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c0(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.e.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_title_stage_4));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class k extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public k(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_low_battery));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class l extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public l(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_system_load_too_high));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class n extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public n(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_query_is_meaningless));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class o extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public o(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_query_is_risky));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class p extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public p(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_content_is_risky));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class q extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public q(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_llm_answer_is_risky));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class s extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public s(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_content_no_reference));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class x extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public x(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_service_error));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class z extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public z(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.e.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_title_default));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_cannot_be_used_permission));
                dmn.i.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_go_to_authorization));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class e extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_has_not_been_initialized));
                dmn.i.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_to_initialization));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* renamed from: com.oplus.support.dmp.aiask.AIAskContainer$g$g  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C1059g extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1059g(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_have_not_logged_account));
                dmn.i.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_go_to_login));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class h extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public h(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_no_network_connection));
                dmn.i.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_retry));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class h0 extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public h0(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_please_agree));
                dmn.i.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_go_to_agree));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class i extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public i(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_insufficient_storage_space));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class i0 extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public i0(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_exception_no_model));
                dmn.i.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_bt_download));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class m extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public m(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_device_temperature_too_high));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class r extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public r(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_llm_timeout));
                dmn.i.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_retry));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class t extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public t(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_insufficient_storage_space));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class w extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public w(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_service_error));
                dmn.i.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_retry));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class g0 extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g0(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.g.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_try_search, this.this$0.getContext().getResources().getString(R$string.ai_ask_guide_words)));
                dmn.i.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_to_ues));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class d0 extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ ow $aiAskData;
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d0(AIAskContainer aIAskContainer, ow owVar) {
                super(1);
                this.this$0 = aIAskContainer;
                this.$aiAskData = owVar;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.e.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_title_default));
                dmn.g.setAnimateText(wr4.k(StringsKt.trim(this.$aiAskData.j)));
                AIAskContainer.k(this.this$0, dmn.m, dmn.l, dmn.k);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class f0 extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* compiled from: AIAskContainer.kt */
            /* loaded from: classes8.dex */
            public static final class a extends Lambda implements Function0<Unit> {
                final /* synthetic */ AIAskContainer this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(AIAskContainer aIAskContainer) {
                    super(0);
                    this.this$0 = aIAskContainer;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.getMViewControl().f9531a.g.b();
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f0(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.e.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_title_default));
                AIAskContainer aIAskContainer = this.this$0;
                aIAskContainer.l(aIAskContainer.getMViewControl().f9531a.g, this.this$0.getMViewControl().f9531a.m, this.this$0.getMViewControl().f9531a.l, this.this$0.getMViewControl().f9531a.k, true, new a(this.this$0));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class v extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ AIAskContainer this$0;

            /* compiled from: AIAskContainer.kt */
            /* loaded from: classes8.dex */
            public static final class a extends Lambda implements Function0<Unit> {
                final /* synthetic */ AIAskContainer this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(AIAskContainer aIAskContainer) {
                    super(0);
                    this.this$0 = aIAskContainer;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.getMViewControl().f9531a.g.b();
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public v(AIAskContainer aIAskContainer) {
                super(1);
                this.this$0 = aIAskContainer;
            }

            public final void invoke(dmn dmn) {
                Intrinsics.checkNotNullParameter(dmn, "it");
                dmn.e.setText(this.this$0.getContext().getResources().getString(R$string.ai_ask_title_default));
                AIAskContainer aIAskContainer = this.this$0;
                aIAskContainer.l(aIAskContainer.getMViewControl().f9531a.g, this.this$0.getMViewControl().f9531a.m, this.this$0.getMViewControl().f9531a.l, this.this$0.getMViewControl().f9531a.k, true, new a(this.this$0));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: AIAskContainer.kt */
        /* loaded from: classes8.dex */
        public static final class e0 extends Lambda implements Function1<dmn, Unit> {
            final /* synthetic */ ow $aiAskData;
            final /* synthetic */ AIAskContainer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e0(AIAskContainer aIAskContainer, ow owVar) {
                super(1);
                this.this$0 = aIAskContainer;
                this.$aiAskData = owVar;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:119:0x0388, code lost:
                if (r4 == null) goto L_0x038d;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void invoke(com.oplus.aiunit.vision.dmn r21) {
                /*
                // Method dump skipped, instructions count: 1126
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.support.dmp.aiask.AIAskContainer.g.e0.invoke(com.oplus.aiunit.vision.dmn):void");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(dmn dmn) {
                invoke(dmn);
                return Unit.INSTANCE;
            }
        }
    }

    /* compiled from: AIAskContainer.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$setAIAskData$2", f = "AIAskContainer.kt", i = {}, l = {1200}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AIAskContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AIAskContainer aIAskContainer, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = aIAskContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<ow> mutableSharedFlow = this.this$0.getMViewModel().b;
                ow owVar = this.this$0.getMViewModel().c;
                this.label = 1;
                if (mutableSharedFlow.emit(owVar, this) == coroutine_suspended) {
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
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIAskContainer.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$stopAiAsk$1", f = "AIAskContainer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AIAskContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(AIAskContainer aIAskContainer, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = aIAskContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                COUIAnimateTextView cOUIAnimateTextView = this.this$0.getMViewControl().f9531a.g;
                cOUIAnimateTextView.a();
                cOUIAnimateTextView.b();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AIAskContainer(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void a(AIAskContainer aIAskContainer) {
        Intrinsics.checkNotNullParameter(aIAskContainer, "this$0");
        System.out.println((Object) ">>> mRichExpand setOnClickListener");
        aIAskContainer.A(true, !aIAskContainer.getMViewControl().f9531a.g.w);
        TraceEventProcessor.Companion.getInstance().getResultResponseEvent().setExpand(true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0160 A[Catch: UnsupportedOperationException -> 0x02d9, TryCatch #1 {UnsupportedOperationException -> 0x02d9, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x0019, B:8:0x001f, B:9:0x0029, B:10:0x002c, B:12:0x004a, B:13:0x005b, B:15:0x00c1, B:18:0x00c7, B:20:0x00da, B:25:0x010c, B:30:0x011f, B:35:0x0132, B:43:0x014b, B:48:0x0160, B:53:0x0173, B:58:0x0186, B:68:0x01a5), top: B:94:0x000d }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01e9  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01ec  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01f6 A[Catch: UnsupportedOperationException -> 0x0231, TryCatch #0 {UnsupportedOperationException -> 0x0231, blocks: (B:70:0x01d9, B:79:0x01f6, B:83:0x023b, B:85:0x0252, B:87:0x0287), top: B:92:0x01d9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0234  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0252 A[Catch: UnsupportedOperationException -> 0x0231, TryCatch #0 {UnsupportedOperationException -> 0x0231, blocks: (B:70:0x01d9, B:79:0x01f6, B:83:0x023b, B:85:0x0252, B:87:0x0287), top: B:92:0x01d9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0283  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void d(com.oplus.support.dmp.aiask.AIAskContainer r30, com.oplus.support.dmp.aiask.AIAskContainer.g.u r31) {
        /*
        // Method dump skipped, instructions count: 742
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.support.dmp.aiask.AIAskContainer.d(com.oplus.support.dmp.aiask.AIAskContainer, com.oplus.support.dmp.aiask.AIAskContainer$g$u):void");
    }

    public static final void e(AIAskContainer aIAskContainer) {
        EffectiveAnimationView effectiveAnimationView = aIAskContainer.getMViewControl().f9531a.d;
        effectiveAnimationView.cancelAnimation();
        effectiveAnimationView.setMinAndMaxFrame(160, 287);
        effectiveAnimationView.setRepeatCount(-1);
        effectiveAnimationView.playAnimation();
    }

    public static final void f(AIAskContainer aIAskContainer) {
        EffectiveAnimationView effectiveAnimationView = aIAskContainer.getMViewControl().f9531a.d;
        effectiveAnimationView.cancelAnimation();
        effectiveAnimationView.setMinAndMaxFrame(20, 159);
        effectiveAnimationView.setRepeatCount(0);
        effectiveAnimationView.playAnimation();
        effectiveAnimationView.addAnimatorListener(new a0(effectiveAnimationView, aIAskContainer));
    }

    /* access modifiers changed from: private */
    public final rln getMViewControl() {
        return (rln) this.y.getValue();
    }

    /* access modifiers changed from: private */
    public final AIAskViewModel getMViewModel() {
        return (AIAskViewModel) this.x.getValue();
    }

    public static final void h(AIAskContainer aIAskContainer, g.j jVar) {
        String str;
        UnsupportedOperationException e2;
        ViewGroup viewGroup;
        int i2;
        ObjectAnimator a2;
        ObjectAnimator a3;
        ObjectAnimator b2;
        ObjectAnimator a4;
        ObjectAnimator a5;
        ObjectAnimator a6;
        ObjectAnimator a7;
        ObjectAnimator a8;
        boolean z;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        ObjectAnimator a9;
        float f2 = aIAskContainer.c;
        ArrayList<Animator> arrayList = aIAskContainer.s;
        try {
            if (!arrayList.isEmpty()) {
                for (Animator animator : arrayList) {
                    animator.cancel();
                }
                arrayList.clear();
            }
            aIAskContainer.r = AnimationState.EXPANDING;
            Logger.e("AIAskContainer", ">>> showAndExpand", new Object[0]);
            aIAskContainer.setVisibility(0);
            if (Intrinsics.areEqual(aIAskContainer.getMViewModel().c.d, Boolean.TRUE)) {
                aIAskContainer.j(f2);
                aIAskContainer.setCornerRadius(f2);
                jVar.invoke();
                return;
            }
            aIAskContainer.getMViewControl().f9531a.e.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            ViewGroup.LayoutParams layoutParams = aIAskContainer.getMViewControl().f9531a.f3337a.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i3 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            ViewGroup.LayoutParams layoutParams2 = aIAskContainer.getMViewControl().f9531a.e.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            int measuredHeight = aIAskContainer.getMViewControl().f9531a.e.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin + i3;
            ViewParent parent = aIAskContainer.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                i2 = (viewGroup.getWidth() - viewGroup.getPaddingStart()) - viewGroup.getPaddingEnd();
            } else {
                i2 = 0;
            }
            LinkedHashMap linkedHashMap = aIAskContainer.t;
            AnimType animType = AnimType.MARGIN_H;
            float floatValue = ((Number) linkedHashMap.getOrDefault(animType, Float.valueOf((float) ((i2 - measuredHeight) / 2)))).floatValue();
            int c2 = ((measuredHeight - wr4.c(24)) - i3) / 2;
            int c3 = wr4.c(16);
            Logger.d("AIAskContainer", ">>> showAndExpand fromMargin=" + floatValue + " toMargin=0.0", new Object[0]);
            Logger.d("AIAskContainer", ">>> showAndExpand targetWidth=" + i2 + " targetHeight=" + measuredHeight, new Object[0]);
            Logger.d("AIAskContainer", ">>> showAndExpand fromIStart=" + c2 + " toIcStart=" + c3, new Object[0]);
            ViewGroup.LayoutParams layoutParams3 = aIAskContainer.getLayoutParams();
            AnimType animType2 = AnimType.HEIGHT;
            layoutParams3.height = ((Number) linkedHashMap.getOrDefault(animType2, 0)).intValue();
            aIAskContainer.setLayoutParams(layoutParams3);
            ViewGroup.LayoutParams layoutParams4 = aIAskContainer.getMViewControl().f9531a.j.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
            int c4 = wr4.c(15);
            int i4 = marginLayoutParams3.bottomMargin;
            marginLayoutParams3.height = 0;
            marginLayoutParams3.topMargin = 0;
            marginLayoutParams3.bottomMargin = 0;
            aIAskContainer.getMViewControl().f9531a.g.setAlpha(0.0f);
            aIAskContainer.getMViewControl().f9531a.i.setAlpha(0.0f);
            aIAskContainer.getMViewControl().f9531a.h.setAlpha(0.0f);
            aIAskContainer.getMViewControl().f9531a.j.setLayoutParams(marginLayoutParams3);
            try {
                arrayList.add(fz0.d(aIAskContainer, ((Number) linkedHashMap.getOrDefault(animType2, 0)).intValue(), measuredHeight, 0, new COUIMoveEaseInterpolator(), new b0(aIAskContainer), new c0(aIAskContainer, layoutParams3)));
                aIAskContainer.setScaleX(0.8f);
                aIAskContainer.setScaleY(0.8f);
                AnimType animType3 = AnimType.ALPHA;
                aIAskContainer.setAlpha(((Number) linkedHashMap.getOrDefault(animType3, Float.valueOf(0.0f))).floatValue());
                a2 = fz0.a(aIAskContainer, "scaleX", 0.8f, 1.0f, 250, 317, new COUISpringInterpolator(0.4d, 0.15d));
                a3 = fz0.a(aIAskContainer, "scaleY", 0.8f, 1.0f, 250, 317, new COUISpringInterpolator(0.4d, 0.15d));
                b2 = fz0.b(aIAskContainer, "alpha", ((Number) linkedHashMap.getOrDefault(animType3, Float.valueOf(0.0f))).floatValue(), 1.0f, 250, 400, new COUIMoveEaseInterpolator(), new e0(aIAskContainer));
                aIAskContainer.setMarginH(((Number) linkedHashMap.getOrDefault(animType, Float.valueOf(floatValue))).floatValue());
                float f3 = (float) c2;
                aIAskContainer.setIconMarginStart(f3);
                a4 = fz0.a(aIAskContainer.getMViewControl().f9531a.d, "scaleX", 1.0f, 1.7f, 250, 300, new COUISpringInterpolator(0.4d, 0.15d));
                a5 = fz0.a(aIAskContainer.getMViewControl().f9531a.d, "scaleY", 1.0f, 1.7f, 250, 300, new COUISpringInterpolator(0.4d, 0.15d));
                a6 = fz0.a(aIAskContainer.getMViewControl().f9531a.d, "scaleX", 1.7f, 1.0f, 667, 533, new COUISpringInterpolator(0.4d, 0.15d));
                a7 = fz0.a(aIAskContainer.getMViewControl().f9531a.d, "scaleY", 1.7f, 1.0f, 667, 533, new COUISpringInterpolator(0.4d, 0.15d));
                a8 = fz0.a(aIAskContainer, "iconMarginStart", f3, (float) c3, 667, 400, new COUIMoveEaseInterpolator());
                Integer valueOf = Integer.valueOf(i2);
                if (valueOf.intValue() > measuredHeight) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    valueOf.intValue();
                    objectAnimator = fz0.b(aIAskContainer, "marginH", ((Number) linkedHashMap.getOrDefault(animType, Float.valueOf(floatValue))).floatValue(), 0.0f, 650, 600, new COUISpringInterpolator(0.65d, 0.15d), new f0(aIAskContainer));
                } else {
                    objectAnimator = null;
                }
                aIAskContainer.setCornerRadius(wr4.b(26.0f));
                if (aIAskContainer.f != null) {
                    objectAnimator2 = fz0.b(aIAskContainer, "CornerRadius", ((Number) linkedHashMap.getOrDefault(AnimType.CORNER_RADIUS, Float.valueOf(wr4.b(26.0f)))).floatValue(), aIAskContainer.c, 650, 600, new COUISpringInterpolator(0.65d, 0.15d), new g0(aIAskContainer));
                } else {
                    objectAnimator2 = null;
                }
                aIAskContainer.getMViewControl().f9531a.e.setAlpha(0.0f);
                a9 = fz0.a(aIAskContainer.getMViewControl().f9531a.e, "alpha", 0.0f, 1.0f, 850, 400, new COUIMoveEaseInterpolator());
                str = "AIAskContainer";
            } catch (UnsupportedOperationException e3) {
                e2 = e3;
                str = "AIAskContainer";
            }
            try {
                arrayList.add(fz0.c(new Animator[]{b2, a2, a3, a4, a5, objectAnimator, objectAnimator2, a8, a6, a7, a9}, ez0.INSTANCE, new d0(b2, aIAskContainer, a2, a3, a4, a5, a6, a7, a8, c3, objectAnimator, layoutParams3, 0.0f, marginLayoutParams3, c4, i4, jVar, objectAnimator2, a9)));
            } catch (UnsupportedOperationException e4) {
                e2 = e4;
                Logger.e(str, e2.getMessage(), e2);
            }
        } catch (UnsupportedOperationException e5) {
            e2 = e5;
            str = "AIAskContainer";
        }
    }

    public static final void i(AIAskContainer aIAskContainer, String str, long j, boolean z) {
        aIAskContainer.getClass();
        int length = str.length();
        int hashCode = aIAskContainer.hashCode();
        Logger.d("AIAskContainer", ">>> startAIAskInner: [" + length + "][queryId=" + j + "][" + hashCode + "]", new Object[0]);
        Job unused = BuildersKt__Builders_commonKt.launch$default(aIAskContainer.getMViewModel().h, null, null, new i0(aIAskContainer, str, j, z, null), 3, null);
    }

    public static void k(AIAskContainer aIAskContainer, ChipGroup chipGroup, LinearLayout linearLayout, TextView textView) {
        if (!aIAskContainer.getMViewModel().c.e) {
            chipGroup.setVisibility(8);
            linearLayout.setVisibility(8);
            textView.setVisibility(8);
        } else if (aIAskContainer.getVisibility() != 0) {
            chipGroup.setVisibility(8);
            linearLayout.setVisibility(8);
            textView.setVisibility(8);
        } else if (chipGroup.getVisibility() == 0 || linearLayout.getVisibility() == 0 || textView.getVisibility() == 0) {
            aIAskContainer.z.b(new m4j(chipGroup, linearLayout, textView));
        }
    }

    /* access modifiers changed from: private */
    public final void setEffect(AIAskState<?, ?> aIAskState) {
        boolean z;
        if (aIAskState instanceof ReadyState) {
            EffectiveAnimationView effectiveAnimationView = getMViewControl().f9531a.d;
            LinkedHashMap linkedHashMap = wr4.f11820a;
            Intrinsics.checkNotNullParameter(effectiveAnimationView, "<this>");
            if (!effectiveAnimationView.isAnimating()) {
                effectiveAnimationView.playAnimation();
            }
            COERuntimeShaderView cOERuntimeShaderView = this.f;
            if (cOERuntimeShaderView != null) {
                RuntimeShader shader = cOERuntimeShaderView.getShader();
                if (shader != null) {
                    shader.setFloatUniform("marginAlpha", 0.25f);
                }
                RuntimeShader shader2 = cOERuntimeShaderView.getShader();
                if (shader2 != null) {
                    shader2.setFloatUniform("viewAlpha", 1.0f);
                }
                cOERuntimeShaderView.d();
                return;
            }
            return;
        }
        if (aIAskState instanceof PrepareState) {
            z = true;
        } else {
            z = aIAskState instanceof ExceptionState;
        }
        if (z) {
            wr4.h(getMViewControl().f9531a.d);
            COERuntimeShaderView cOERuntimeShaderView2 = this.f;
            if (cOERuntimeShaderView2 != null) {
                RuntimeShader shader3 = cOERuntimeShaderView2.getShader();
                if (shader3 != null) {
                    shader3.setFloatUniform("marginAlpha", 0.4f);
                }
                RuntimeShader shader4 = cOERuntimeShaderView2.getShader();
                if (shader4 != null) {
                    shader4.setFloatUniform("viewAlpha", 0.7f);
                }
                if (cOERuntimeShaderView2.c) {
                    cOERuntimeShaderView2.c = false;
                }
            }
        } else if (aIAskState instanceof RuntimeState) {
            int i2 = a.f16031a[((RuntimeState) aIAskState).getState().ordinal()];
            if (i2 == 1) {
                EffectiveAnimationView effectiveAnimationView2 = getMViewControl().f9531a.d;
                LinkedHashMap linkedHashMap2 = wr4.f11820a;
                Intrinsics.checkNotNullParameter(effectiveAnimationView2, "<this>");
                if (!effectiveAnimationView2.isAnimating()) {
                    effectiveAnimationView2.playAnimation();
                }
                COERuntimeShaderView cOERuntimeShaderView3 = this.f;
                if (cOERuntimeShaderView3 != null) {
                    RuntimeShader shader5 = cOERuntimeShaderView3.getShader();
                    if (shader5 != null) {
                        shader5.setFloatUniform("marginAlpha", 0.25f);
                    }
                    RuntimeShader shader6 = cOERuntimeShaderView3.getShader();
                    if (shader6 != null) {
                        shader6.setFloatUniform("viewAlpha", 1.0f);
                    }
                    cOERuntimeShaderView3.d();
                }
            } else if (i2 == 2) {
                EffectiveAnimationView effectiveAnimationView3 = getMViewControl().f9531a.d;
                LinkedHashMap linkedHashMap3 = wr4.f11820a;
                Intrinsics.checkNotNullParameter(effectiveAnimationView3, "<this>");
                if (!effectiveAnimationView3.isAnimating()) {
                    effectiveAnimationView3.playAnimation();
                }
                COERuntimeShaderView cOERuntimeShaderView4 = this.f;
                if (cOERuntimeShaderView4 != null) {
                    RuntimeShader shader7 = cOERuntimeShaderView4.getShader();
                    if (shader7 != null) {
                        shader7.setFloatUniform("marginAlpha", 0.25f);
                    }
                    RuntimeShader shader8 = cOERuntimeShaderView4.getShader();
                    if (shader8 != null) {
                        shader8.setFloatUniform("viewAlpha", 1.0f);
                    }
                    cOERuntimeShaderView4.d();
                }
            } else if (i2 == 3) {
                wr4.h(getMViewControl().f9531a.d);
                COERuntimeShaderView cOERuntimeShaderView5 = this.f;
                if (cOERuntimeShaderView5 != null) {
                    RuntimeShader shader9 = cOERuntimeShaderView5.getShader();
                    if (shader9 != null) {
                        shader9.setFloatUniform("marginAlpha", 0.35f);
                    }
                    RuntimeShader shader10 = cOERuntimeShaderView5.getShader();
                    if (shader10 != null) {
                        shader10.setFloatUniform("viewAlpha", 1.0f);
                    }
                    if (cOERuntimeShaderView5.c) {
                        cOERuntimeShaderView5.c = false;
                    }
                }
            }
        }
    }

    public static void u(AIAskContainer aIAskContainer, TextView textView, LinearLayout linearLayout, ChipGroup chipGroup) {
        hnk hnk;
        boolean z;
        boolean z2 = aIAskContainer.getMViewModel().c.e;
        com.oplus.aiunit.vision.h hVar = aIAskContainer.z;
        if (!z2 || !aIAskContainer.getMViewModel().c.f) {
            if (!aIAskContainer.getMViewModel().c.f) {
                hVar.getClass();
                Intrinsics.checkNotNullParameter("TvToResultAnimaScene", "sceneName");
                Iterator<hnk> it = hVar.f4871a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        hnk = null;
                        break;
                    }
                    hnk = it.next();
                    if (Intrinsics.areEqual(hnk.c, "TvToResultAnimaScene")) {
                        break;
                    }
                }
                if (hnk != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Logger.d("AIAskContainer", "TvToResultAnimaScene is running", new Object[0]);
                    return;
                }
            }
            if (chipGroup != null) {
                chipGroup.setVisibility(0);
            }
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            if (textView != null) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        aIAskContainer.getMViewModel().c.f = false;
        hVar.b(new y1n(textView, linearLayout, chipGroup));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0076, code lost:
        if (r0 == false) goto L_0x0078;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void v(com.oplus.support.dmp.aiask.AIAskContainer r11, java.lang.String r12, boolean r13, boolean r14, int r15) {
        /*
            r0 = r15 & 2
            r1 = 0
            if (r0 == 0) goto L_0x000c
            long r3 = java.lang.System.currentTimeMillis()
            r8 = r3
            goto L_0x000d
        L_0x000c:
            r8 = r1
        L_0x000d:
            r0 = r15 & 4
            r3 = 0
            if (r0 == 0) goto L_0x0013
            r13 = r3
        L_0x0013:
            r15 = r15 & 8
            if (r15 == 0) goto L_0x0019
            r10 = r3
            goto L_0x001a
        L_0x0019:
            r10 = r14
        L_0x001a:
            java.lang.String r14 = "startAIAsk: ["
            monitor-enter(r11)
            java.lang.String r15 = "query"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r15)     // Catch: all -> 0x00b6
            java.lang.String r15 = "AIAskContainer"
            int r0 = r12.length()     // Catch: all -> 0x00b6
            int r4 = r11.hashCode()     // Catch: all -> 0x00b6
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x00b6
            r5.<init>(r14)     // Catch: all -> 0x00b6
            r5.append(r0)     // Catch: all -> 0x00b6
            java.lang.String r14 = "][queryId="
            r5.append(r14)     // Catch: all -> 0x00b6
            r5.append(r8)     // Catch: all -> 0x00b6
            java.lang.String r14 = "]["
            r5.append(r14)     // Catch: all -> 0x00b6
            r5.append(r4)     // Catch: all -> 0x00b6
            java.lang.String r14 = "]"
            r5.append(r14)     // Catch: all -> 0x00b6
            java.lang.String r14 = r5.toString()     // Catch: all -> 0x00b6
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch: all -> 0x00b6
            com.oplus.dmp.sdk.common.log.Logger.d(r15, r14, r0)     // Catch: all -> 0x00b6
            java.lang.System.currentTimeMillis()     // Catch: all -> 0x00b6
            com.oplus.dmp.sdk.aiask.util.TraceEventProcessor$Companion r14 = com.oplus.dmp.sdk.aiask.util.TraceEventProcessor.Companion     // Catch: all -> 0x00b6
            long r4 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x00b6
            r14.setStartAiAskTime(r4)     // Catch: all -> 0x00b6
            r11.p()     // Catch: all -> 0x00b6
            int r14 = r11.d     // Catch: all -> 0x00b6
            if (r14 <= 0) goto L_0x0068
            goto L_0x006a
        L_0x0068:
            int r14 = r11.e     // Catch: all -> 0x00b6
        L_0x006a:
            r15 = 1
            if (r13 == 0) goto L_0x0078
            int r0 = r12.length()     // Catch: all -> 0x00b6
            if (r0 <= 0) goto L_0x0075
            r0 = r15
            goto L_0x0076
        L_0x0075:
            r0 = r3
        L_0x0076:
            if (r0 != 0) goto L_0x007e
        L_0x0078:
            int r0 = r12.length()     // Catch: all -> 0x00b6
            if (r0 < r14) goto L_0x00b1
        L_0x007e:
            com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel r14 = r11.getMViewModel()     // Catch: all -> 0x00b6
            com.oplus.aiunit.vision.ow r14 = r14.c     // Catch: all -> 0x00b6
            com.oplus.dmp.sdk.aiask.AIAskState<?, ?> r14 = r14.f8247a     // Catch: all -> 0x00b6
            com.oplus.dmp.sdk.aiask.NotSupportState r0 = com.oplus.dmp.sdk.aiask.NotSupportState.INSTANCE     // Catch: all -> 0x00b6
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r0)     // Catch: all -> 0x00b6
            if (r14 != 0) goto L_0x00b4
            com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel r14 = r11.getMViewModel()     // Catch: all -> 0x00b6
            com.oplus.dmp.sdk.aiask.ReadyState r0 = com.oplus.dmp.sdk.aiask.ReadyState.INSTANCE     // Catch: all -> 0x00b6
            r14.C(r0)     // Catch: all -> 0x00b6
            com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel r14 = r11.getMViewModel()     // Catch: all -> 0x00b6
            kotlinx.coroutines.CoroutineScope r14 = r14.h     // Catch: all -> 0x00b6
            if (r13 == 0) goto L_0x00a0
            goto L_0x00a2
        L_0x00a0:
            r1 = 500(0x1f4, double:2.47E-321)
        L_0x00a2:
            com.oplus.aiunit.vision.h0 r13 = new com.oplus.aiunit.vision.h0     // Catch: all -> 0x00b6
            r5 = r13
            r6 = r11
            r7 = r12
            r5.<init>(r6, r7, r8, r10)     // Catch: all -> 0x00b6
            com.oplus.aiunit.vision.bfi.b(r14, r1, r3, r13)     // Catch: all -> 0x00b6
            r11.o(r15)     // Catch: all -> 0x00b6
            goto L_0x00b4
        L_0x00b1:
            r11.o(r3)     // Catch: all -> 0x00b6
        L_0x00b4:
            monitor-exit(r11)
            return
        L_0x00b6:
            r12 = move-exception
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.support.dmp.aiask.AIAskContainer.v(com.oplus.support.dmp.aiask.AIAskContainer, java.lang.String, boolean, boolean, int):void");
    }

    public final void A(boolean z, boolean z2) {
        int i2 = this.g;
        if (z) {
            if (z2) {
                getMViewControl().f9531a.g.setMaxLines(Integer.MAX_VALUE);
                if (!getMViewControl().f9531a.g.getAnimatorStatus().booleanValue()) {
                    w();
                }
            } else {
                getMViewControl().f9531a.g.setMaxLines(i2);
                if (!getMViewControl().f9531a.g.getAnimatorStatus().booleanValue()) {
                    s();
                }
            }
            getMViewControl().f9531a.h.setVisibility(0);
            return;
        }
        getMViewControl().f9531a.g.setMaxLines(i2);
        getMViewControl().f9531a.h.setVisibility(8);
        if (z2) {
            if (!getMViewControl().f9531a.g.getAnimatorStatus().booleanValue()) {
                w();
            }
        } else if (!getMViewControl().f9531a.g.getAnimatorStatus().booleanValue()) {
            z();
        }
    }

    @Deprecated(message = "允许外部获取具体的数据，但不支持进行修改后回放")
    public final ow getAIAskData() {
        Logger.d("AIAskContainer", onb.a(">>> getAIAskData[", hashCode(), "]"), new Object[0]);
        ow owVar = getMViewModel().c;
        return new ow(owVar.f8247a, owVar.c, owVar.g, new StringBuilder(owVar.j), owVar.k, new CopyOnWriteArrayList(owVar.l), new CopyOnWriteArrayList(owVar.m), 442);
    }

    public final p0 getAIAskPanel() {
        return this.v;
    }

    @Keep
    public final float getIconMarginStart() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = getMViewControl().f9531a.d.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            return (float) marginLayoutParams.getMarginStart();
        }
        return 0.0f;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        ViewModelStoreOwner viewModelStoreOwner;
        ContextWrapper contextWrapper;
        Context context;
        ContextWrapper contextWrapper2;
        Context context2;
        Class<?> cls = null;
        if (getContext() instanceof ViewModelStoreOwner) {
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
            viewModelStoreOwner = (ViewModelStoreOwner) context3;
        } else {
            Context context4 = getContext();
            if (context4 instanceof ContextWrapper) {
                contextWrapper = (ContextWrapper) context4;
            } else {
                contextWrapper = null;
            }
            if (contextWrapper != null) {
                context = contextWrapper.getBaseContext();
            } else {
                context = null;
            }
            if (context instanceof ViewModelStoreOwner) {
                Context context5 = getContext();
                if (context5 instanceof ContextWrapper) {
                    contextWrapper2 = (ContextWrapper) context5;
                } else {
                    contextWrapper2 = null;
                }
                if (contextWrapper2 != null) {
                    context2 = contextWrapper2.getBaseContext();
                } else {
                    context2 = null;
                }
                if (context2 instanceof ViewModelStoreOwner) {
                    viewModelStoreOwner = (ViewModelStoreOwner) context2;
                }
            }
            viewModelStoreOwner = null;
        }
        if (viewModelStoreOwner != null) {
            cls = viewModelStoreOwner.getClass();
        }
        StringBuilder sb = new StringBuilder(">>> getViewModelStore [");
        boolean z = this.l;
        sb.append(z);
        sb.append("][");
        sb.append(cls);
        sb.append("]");
        System.out.println((Object) sb.toString());
        if (!z || viewModelStoreOwner == null) {
            return this.w;
        }
        ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
        Intrinsics.checkNotNull(viewModelStore);
        return viewModelStore;
    }

    public final void j(float f2) {
        LinkedHashMap linkedHashMap = this.t;
        Float f3 = (Float) linkedHashMap.remove(AnimType.HEIGHT);
        if (f3 != null) {
            f3.floatValue();
            getLayoutParams().height = -2;
            setLayoutParams(getLayoutParams());
        }
        Float f4 = (Float) linkedHashMap.remove(AnimType.ALPHA);
        if (f4 != null) {
            f4.floatValue();
            setAlpha(1.0f);
        }
        Float f5 = (Float) linkedHashMap.remove(AnimType.MARGIN_H);
        if (f5 != null) {
            f5.floatValue();
            getLayoutParams().width = -1;
            setLayoutParams(getLayoutParams());
            setMarginH(0.0f);
        }
        Float f6 = (Float) linkedHashMap.remove(AnimType.CORNER_RADIUS);
        if (f6 != null) {
            f6.floatValue();
            setCornerRadius(f2);
        }
    }

    public final void l(COUIAnimateTextView cOUIAnimateTextView, ChipGroup chipGroup, LinearLayout linearLayout, TextView textView, boolean z, Function0 function0) {
        if (!getMViewModel().c.e || !z) {
            wr4.j(8, getMViewControl().f9531a.j);
            cOUIAnimateTextView.setVisibility(8);
            linearLayout.setVisibility(8);
            textView.setVisibility(8);
            chipGroup.setVisibility(8);
            function0.invoke();
        } else if (getVisibility() != 0) {
            wr4.j(8, getMViewControl().f9531a.j);
            cOUIAnimateTextView.setVisibility(8);
            linearLayout.setVisibility(8);
            textView.setVisibility(8);
            chipGroup.setVisibility(8);
            function0.invoke();
        } else if (linearLayout.getVisibility() == 0 || textView.getVisibility() == 0 || chipGroup.getVisibility() == 0 || cOUIAnimateTextView.getVisibility() == 0) {
            this.z.b(new j4j(getMViewControl().f9531a.f3337a, getMViewControl(), new w(function0)));
        }
    }

    public final void n(AIAskState<?, ?> aIAskState) {
        boolean z;
        float f2;
        getMViewControl().f9531a.b.removeAllViews();
        if (this.b == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ViewGroup.LayoutParams layoutParams = getMViewControl().f9531a.f3337a.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            int i2 = ((int) this.b) - 1;
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i2, i2, i2, i2);
            if (Build.VERSION.SDK_INT > 33) {
                this.f = new COERuntimeShaderView(getContext());
            }
            COERuntimeShaderView cOERuntimeShaderView = this.f;
            if (cOERuntimeShaderView != null) {
                Intrinsics.checkNotNullParameter("AIAskGlowingRect.coz", "assetsFile");
                cOERuntimeShaderView.b("AIAskGlowingRect.coz", true, true, new e8j(31));
                cOERuntimeShaderView.getPaint().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                Float f3 = this.A;
                if (f3 != null) {
                    f2 = f3.floatValue();
                } else {
                    f2 = wr4.b(26.0f);
                }
                RuntimeShader shader = cOERuntimeShaderView.getShader();
                if (shader != null) {
                    shader.setFloatUniform("rectCorner", new float[]{f2, f2, f2, f2});
                }
                RuntimeShader shader2 = cOERuntimeShaderView.getShader();
                if (shader2 != null) {
                    shader2.setFloatUniform("rotateSpeed", 200.0f);
                }
                RuntimeShader shader3 = cOERuntimeShaderView.getShader();
                if (shader3 != null) {
                    shader3.setFloatUniform("lineWidth", wr4.b(1.0f));
                }
                RuntimeShader shader4 = cOERuntimeShaderView.getShader();
                if (shader4 != null) {
                    shader4.setFloatUniform("lineAlpha", 1.0f);
                }
                RuntimeShader shader5 = cOERuntimeShaderView.getShader();
                if (shader5 != null) {
                    shader5.setFloatUniform("marginAlpha", 0.4f);
                }
                RuntimeShader shader6 = cOERuntimeShaderView.getShader();
                if (shader6 != null) {
                    shader6.setFloatUniform("viewAlpha", 1.0f);
                }
                RuntimeShader shader7 = cOERuntimeShaderView.getShader();
                if (shader7 != null) {
                    shader7.setFloatUniform("contentColor", new float[]{0.0f, 0.0f, 0.0f, 0.0f});
                }
                cOERuntimeShaderView.d();
                cOERuntimeShaderView.e = true;
            }
            COERuntimeShaderView cOERuntimeShaderView2 = this.f;
            if (cOERuntimeShaderView2 != null) {
                getMViewControl().f9531a.b.addOnLayoutChangeListener(this);
                getMViewControl().f9531a.b.addView(cOERuntimeShaderView2, -1, -1);
            }
            setEffect(aIAskState);
        }
    }

    public final void o(boolean z) {
        int hashCode = hashCode();
        Logger.d("AIAskContainer", ">>> notifyRequestStageChanged: [" + z + "] [" + hashCode + "]", new Object[0]);
        ow owVar = getMViewModel().c;
        owVar.d = Boolean.valueOf(owVar.c);
        owVar.c = z;
        Job unused = BuildersKt__Builders_commonKt.launch$default(getMViewModel().h, null, null, new d(this, null), 3, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Logger.d("AIAskContainer", onb.a(">>> onAttachedToWindow [", hashCode(), "]"), new Object[0]);
        Job unused = BuildersKt__Builders_commonKt.launch$default(getMViewModel().h, null, null, new e(this, null), 3, null);
        n(getMViewModel().c.f8247a);
        if (this.j) {
            getMViewControl().f9531a.m.addOnLayoutChangeListener(this);
        }
        getMViewControl().f9531a.g.addOnLayoutChangeListener(this);
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(this.q, Dispatchers.getMain(), null, new k(this, null), 2, null);
        Job unused3 = BuildersKt__Builders_commonKt.launch$default(this.q, Dispatchers.getMain(), null, new l(this, null), 2, null);
        Job unused4 = BuildersKt__Builders_commonKt.launch$default(this.q, Dispatchers.getMain(), null, new n(this, null), 2, null);
        Job unused5 = BuildersKt__Builders_commonKt.launch$default(this.q, Dispatchers.getMain(), null, new o(this, null), 2, null);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i2;
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        int i3 = configuration.screenWidthDp;
        int i4 = configuration.screenHeightDp;
        int i5 = this.o;
        boolean z = false;
        if (!(i3 == i5 || i4 == (i2 = this.p) || i3 == i2 || i4 == i5)) {
            int hashCode = hashCode();
            int i6 = this.o;
            int i7 = this.p;
            StringBuilder a2 = bl2.a("[", hashCode, "]onConfigurationChanged oldWidth=", i6, " newWidth=");
            u61.b(a2, i3, " oldHeight=", i7, " newHeight=");
            a2.append(i4);
            Logger.d("AIAskContainer", a2.toString(), new Object[0]);
            this.o = i3;
            this.p = i4;
            p0 p0Var = this.v;
            if (p0Var != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Intrinsics.checkNotNullParameter(context, "context");
                int integer = context.getResources().getInteger(R$integer.ai_ask_picture_panel_column);
                COUIRecyclerView cOUIRecyclerView = p0Var.c;
                GridLayoutManager gridLayoutManager = null;
                if (cOUIRecyclerView != null) {
                    layoutManager = cOUIRecyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if (layoutManager instanceof GridLayoutManager) {
                    gridLayoutManager = (GridLayoutManager) layoutManager;
                }
                if (gridLayoutManager != null) {
                    gridLayoutManager.setSpanCount(integer);
                }
            }
        }
        if (!getMViewControl().f9531a.g.getAnimatorStatus().booleanValue()) {
            s();
        }
        this.e = getContext().getResources().getInteger(R$integer.ai_ask_count_ask_begin_char);
        getMViewModel().getClass();
        AIAskManager.Companion.getInstance().checkAIAskState();
        int i8 = this.f16030a;
        if (i8 != 0) {
            float dimension = getContext().getResources().getDimension(i8);
            if (dimension == this.b) {
                z = true;
            }
            if (!z) {
                this.b = dimension;
                n(getMViewModel().c.f8247a);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Logger.d("AIAskContainer", onb.a(">>> onDetachedFromWindow [", hashCode(), "]"), new Object[0]);
        TraceEventProcessor.Companion companion = TraceEventProcessor.Companion;
        companion.getInstance().setPageEndTime(System.currentTimeMillis());
        companion.getInstance().pushResultResponse();
        getMViewControl().f9531a.b.removeOnLayoutChangeListener(this);
        getMViewControl().f9531a.m.removeOnLayoutChangeListener(this);
        getMViewControl().f9531a.g.removeOnLayoutChangeListener(this);
        JobKt__JobKt.cancelChildren$default(this.q.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        ViewModelStore viewModelStore = getViewModelStore();
        ViewModelStore viewModelStore2 = this.w;
        if (Intrinsics.areEqual(viewModelStore, viewModelStore2)) {
            viewModelStore2.clear();
        }
        com.oplus.aiunit.vision.h hVar = this.z;
        hVar.b.a();
        hVar.f4871a.clear();
        COERuntimeShaderView cOERuntimeShaderView = this.f;
        if (cOERuntimeShaderView != null && cOERuntimeShaderView.c) {
            cOERuntimeShaderView.c = false;
        }
        this.f = null;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (Intrinsics.areEqual(view, getMViewControl().f9531a.b)) {
            COERuntimeShaderView cOERuntimeShaderView = this.f;
            if (cOERuntimeShaderView != null) {
                RuntimeShader shader = cOERuntimeShaderView.getShader();
                if (shader != null) {
                    shader.setFloatUniform("rectCenter", ((float) (i2 + i4)) / 2.0f, ((float) (i3 + i5)) / 2.0f);
                }
                float f2 = (float) 2;
                float f3 = this.b;
                float f4 = ((float) (i5 - i3)) - (f2 * f3);
                float f5 = this.c;
                t(new float[]{f5, f5, f5, f5}, ((float) (i4 - i2)) - (f2 * f3), f4);
                RuntimeShader shader2 = cOERuntimeShaderView.getShader();
                if (shader2 != null) {
                    shader2.setFloatUniform("margin", this.b);
                }
                RuntimeShader shader3 = cOERuntimeShaderView.getShader();
                if (shader3 != null) {
                    shader3.setFloatUniform("lineAlpha", 0.7f);
                }
            }
        } else if (Intrinsics.areEqual(view, getMViewControl().f9531a.m)) {
            if (!(i2 == i6 && i3 == i7 && i4 == i8 && i5 == i9)) {
                ChipGroup chipGroup = getMViewControl().f9531a.m;
                int width = chipGroup.getWidth();
                int childCount = chipGroup.getChildCount();
                int i10 = 0;
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = chipGroup.getChildAt(i11);
                    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.oplus.support.dmp.aiask.widget.COUIChip");
                    COUIChip cOUIChip = (COUIChip) childAt;
                    cOUIChip.measure(0, 0);
                    i10 += chipGroup.getChipSpacingHorizontal() + cOUIChip.getMeasuredWidth();
                    if (i10 <= width) {
                        cOUIChip.setVisibility(0);
                    } else if (i11 != 0) {
                        cOUIChip.setVisibility(8);
                    }
                    cOUIChip.requestLayout();
                }
            }
        }
    }

    public final void p() {
        Logger.d("AIAskContainer", onb.a("pauseAiAsk[", hashCode(), "]"), new Object[0]);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.q, Dispatchers.getMain(), null, new f(this, null), 2, null);
        bfi.a(false);
        getMViewModel().D();
    }

    public final void q() {
        Integer num;
        AIAskState<?, ?> aIAskState = getMViewModel().c.f8247a;
        boolean z = getMViewModel().c.c;
        boolean z2 = aIAskState instanceof NotSupportState;
        if (aIAskState != null) {
            num = Integer.valueOf(aIAskState.stateCode());
        } else {
            num = null;
        }
        int hashCode = hashCode();
        Logger.d("AIAskContainer", ">>> refreshFullScreen: [" + num + "][" + hashCode + "][" + z + "][" + z2 + "]", new Object[0]);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.q, Dispatchers.getMain(), null, new g(z, z2, this, aIAskState, null), 2, null);
    }

    public final void r(l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "aiAskInterface");
        AIAskViewModel mViewModel = getMViewModel();
        mViewModel.getClass();
        Intrinsics.checkNotNullParameter(l0Var, "aiAskInterface");
        mViewModel.f16049a = l0Var;
    }

    public final void s() {
        z();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getMViewControl().f9531a.g.getText());
        COUIAnimateTextView cOUIAnimateTextView = getMViewControl().f9531a.g;
        SpannableString valueOf = SpannableString.valueOf(spannableStringBuilder);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(this)");
        cOUIAnimateTextView.setText(valueOf);
    }

    @Deprecated(message = "允许外部获取具体的数据，但不支持进行修改后回放")
    public final void setAIAskData(ow owVar) {
        Intrinsics.checkNotNullParameter(owVar, "aiData");
        int length = owVar.j.length();
        int size = owVar.l.size();
        Logger.d("AIAskContainer", cic.a(bl2.a(">>> setAIAskData[content=", length, " references=", size, "]["), hashCode(), "]"), new Object[0]);
        ow owVar2 = getMViewModel().c;
        owVar2.d = Boolean.TRUE;
        owVar2.e = false;
        owVar2.c = owVar.c;
        owVar2.f8247a = owVar.f8247a;
        owVar2.g = owVar.g;
        StringBuilder sb = owVar.j;
        Intrinsics.checkNotNullParameter(sb, "<set-?>");
        owVar2.j = sb;
        CopyOnWriteArrayList<Reference> copyOnWriteArrayList = owVar.l;
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<set-?>");
        owVar2.l = copyOnWriteArrayList;
        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = owVar.m;
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList2, "<set-?>");
        owVar2.m = copyOnWriteArrayList2;
        owVar2.k = owVar.k;
        Job unused = BuildersKt__Builders_commonKt.launch$default(getMViewModel().h, null, null, new h(this, null), 3, null);
        q();
    }

    @Keep
    public final void setCornerRadius(float f2) {
        RuntimeShader shader;
        this.A = Float.valueOf(f2);
        COERuntimeShaderView cOERuntimeShaderView = this.f;
        if (cOERuntimeShaderView != null) {
            float[] fArr = {f2, f2, f2, f2};
            if (!(cOERuntimeShaderView == null || (shader = cOERuntimeShaderView.getShader()) == null)) {
                shader.setFloatUniform("rectCorner", fArr);
            }
            float f3 = (float) 2;
            t(fArr, ((float) (cOERuntimeShaderView.getRight() - cOERuntimeShaderView.getLeft())) - (this.b * f3), ((float) (cOERuntimeShaderView.getBottom() - cOERuntimeShaderView.getTop())) - (f3 * this.b));
        }
        getMViewControl().f9531a.c.setRadius(f2);
    }

    @Keep
    public final void setIconMarginStart(float f2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = getMViewControl().f9531a.d.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart((int) f2);
            getMViewControl().f9531a.d.setLayoutParams(marginLayoutParams);
        }
    }

    @Keep
    public final void setMarginH(float f2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            int i2 = (int) f2;
            marginLayoutParams.setMarginStart(i2);
            marginLayoutParams.setMarginEnd(i2);
            setLayoutParams(marginLayoutParams);
        }
    }

    public final void t(float[] fArr, float f2, float f3) {
        int i2;
        float f4;
        Number number;
        Number number2;
        RuntimeShader shader;
        RuntimeShader shader2;
        RuntimeShader shader3;
        RuntimeShader shader4;
        RuntimeShader shader5;
        RuntimeShader shader6;
        RuntimeShader shader7;
        RuntimeShader shader8;
        float f5 = (float) 2;
        int i3 = (int) (f2 / f5);
        int i4 = (int) (f3 / f5);
        if (i3 < i4) {
            i2 = i3;
        } else {
            i2 = i4;
        }
        boolean z = false;
        if (i2 == ((int) fArr[0]) && i2 == ((int) fArr[1]) && i2 == ((int) fArr[2]) && i2 == ((int) fArr[3])) {
            z = true;
        }
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        COERuntimeShaderView cOERuntimeShaderView = this.f;
        if (!(cOERuntimeShaderView == null || (shader8 = cOERuntimeShaderView.getShader()) == null)) {
            shader8.setFloatUniform("rectSize", ((float) (getRight() - getLeft())) - (this.b * f5), ((float) (getBottom() - getTop())) - (f5 * this.b));
        }
        COERuntimeShaderView cOERuntimeShaderView2 = this.f;
        if (!(cOERuntimeShaderView2 == null || (shader7 = cOERuntimeShaderView2.getShader()) == null)) {
            shader7.setFloatUniform("preCalcIsFC", f4);
        }
        COERuntimeShaderView cOERuntimeShaderView3 = this.f;
        if (!(cOERuntimeShaderView3 == null || (shader6 = cOERuntimeShaderView3.getShader()) == null)) {
            shader6.setFloatUniform("preCalcMS", (float) i2);
        }
        float f6 = f2 * 0.5f * 1.1f;
        float f7 = f3 * 0.5f * 1.1f;
        COERuntimeShaderView cOERuntimeShaderView4 = this.f;
        if (!(cOERuntimeShaderView4 == null || (shader5 = cOERuntimeShaderView4.getShader()) == null)) {
            shader5.setFloatUniform("preCalcB110", f6, f7);
        }
        if (i3 > i4) {
            number = Integer.valueOf(i3);
        } else {
            number = Double.valueOf(((double) i3) * 0.5d);
        }
        if (i3 > i4) {
            number2 = Double.valueOf(((double) i4) * 0.5d);
        } else {
            number2 = Integer.valueOf(i4);
        }
        COERuntimeShaderView cOERuntimeShaderView5 = this.f;
        if (!(cOERuntimeShaderView5 == null || (shader4 = cOERuntimeShaderView5.getShader()) == null)) {
            shader4.setFloatUniform("preCalcMA", number.floatValue(), number2.floatValue());
        }
        COERuntimeShaderView cOERuntimeShaderView6 = this.f;
        if (!(cOERuntimeShaderView6 == null || (shader3 = cOERuntimeShaderView6.getShader()) == null)) {
            shader3.setFloatUniform("weight", 1.168f);
        }
        COERuntimeShaderView cOERuntimeShaderView7 = this.f;
        if (!(cOERuntimeShaderView7 == null || (shader2 = cOERuntimeShaderView7.getShader()) == null)) {
            shader2.setFloatUniform("preCalcN1Delta", 5.86992f);
        }
        COERuntimeShaderView cOERuntimeShaderView8 = this.f;
        if (cOERuntimeShaderView8 != null && (shader = cOERuntimeShaderView8.getShader()) != null) {
            shader.setFloatUniform("preCalcN2Delta", 4.89992f);
        }
    }

    public final void w() {
        getMViewControl().f9531a.g.setTextIsSelectable(true);
    }

    public final synchronized void x() {
        int hashCode = hashCode();
        Logger.d("AIAskContainer", "stopAiAsk[" + hashCode + "]", new Object[0]);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.q, Dispatchers.getMain(), null, new i(this, null), 2, null);
        bfi.a(false);
        getMViewModel().D();
        o(false);
    }

    public final void y() {
        EffectiveAnimationView effectiveAnimationView = getMViewControl().f9531a.d;
        effectiveAnimationView.cancelAnimation();
        effectiveAnimationView.setMinAndMaxFrame(0, 0);
        effectiveAnimationView.setRepeatCount(0);
    }

    public final void z() {
        getMViewControl().f9531a.g.setTextIsSelectable(false);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AIAskContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r7v46, types: [java.lang.AutoCloseable, android.content.res.TypedArray] */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AIAskContainer(android.content.Context r6, android.util.AttributeSet r7, int r8) {
        /*
        // Method dump skipped, instructions count: 633
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.support.dmp.aiask.AIAskContainer.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Deprecated(message = "宿主接入时，可以继承AIAskContainer，重写getViewModelStore方法")
    private static /* synthetic */ void getAutoFollowVMStore$annotations() {
    }
}
