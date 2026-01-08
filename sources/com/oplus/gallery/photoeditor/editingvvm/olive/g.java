package com.oplus.gallery.photoeditor.editingvvm.olive;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.isj;
import com.oplus.aiunit.vision.vpa;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveSlowMotionBar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveSlowMotionAnimation.kt */
@SourceDebugExtension({"SMAP\nOliveSlowMotionAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveSlowMotionAnimation.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSlowMotionAnimation\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,198:1\n260#2:199\n260#2:200\n337#3:201\n*S KotlinDebug\n*F\n+ 1 OliveSlowMotionAnimation.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSlowMotionAnimation\n*L\n158#1:199\n165#1:200\n119#1:201\n*E\n"})
/* loaded from: classes10.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f14885a;
    public final vpa b;
    public final View c;
    public final View d;
    public final OLiveSlowMotionBar e;
    public OLiveSlowMotionState f = OLiveSlowMotionState.CLOSED;
    public final Lazy g = LazyKt.lazy(new c(this));
    public final ValueAnimator h;

    /* compiled from: OliveSlowMotionAnimation.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14886a;

        static {
            int[] iArr = new int[OLiveSlowMotionState.values().length];
            try {
                iArr[OLiveSlowMotionState.OPENING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OLiveSlowMotionState.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OLiveSlowMotionState.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14886a = iArr;
        }
    }

    /* compiled from: OliveSlowMotionAnimation.kt */
    @SourceDebugExtension({"SMAP\nOliveSlowMotionAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveSlowMotionAnimation.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSlowMotionAnimation$anim$1$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,198:1\n262#2,2:199\n262#2,2:201\n*S KotlinDebug\n*F\n+ 1 OliveSlowMotionAnimation.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSlowMotionAnimation$anim$1$2\n*L\n128#1:199,2\n135#1:201,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f14887a;

        public b(g gVar) {
            this.f14887a = gVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            if (z) {
                this.f14887a.e.setVisibility(8);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator, boolean z) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            if (!z) {
                g gVar = this.f14887a;
                gVar.e.setVisibility(0);
                gVar.e.setAlpha(0.0f);
            }
        }
    }

    /* compiled from: OliveSlowMotionAnimation.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<View> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.c.findViewById(R$id.default_preview_area);
        }
    }

    public g(BaseActivity baseActivity, vpa vpa, View view, View view2, OLiveSlowMotionBar oLiveSlowMotionBar) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(vpa, "vBus");
        Intrinsics.checkNotNullParameter(view, "rootView");
        Intrinsics.checkNotNullParameter(view2, "toolbarLayout");
        Intrinsics.checkNotNullParameter(oLiveSlowMotionBar, "oliveSlowMotionView");
        this.f14885a = baseActivity;
        this.b = vpa;
        this.c = view;
        this.d = view2;
        this.e = oLiveSlowMotionBar;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new isj(this, 1));
        ofFloat.addListener(new b(this));
        this.h = ofFloat;
    }

    public final a a() {
        a aVar = (a) han.b(this.b, "OliveVM/UiConfig");
        if (aVar == null) {
            return a.C0935a.a(this.f14885a.k());
        }
        return aVar;
    }
}
