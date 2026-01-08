package com.oplus.gallery.olivesdk.view;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.a7e;
import com.oplus.aiunit.vision.b7e;
import com.oplus.aiunit.vision.c7e;
import com.oplus.aiunit.vision.cga;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.d7e;
import com.oplus.aiunit.vision.ega;
import com.oplus.aiunit.vision.hbo;
import com.oplus.aiunit.vision.hn9;
import com.oplus.aiunit.vision.ijl;
import com.oplus.aiunit.vision.k1e;
import com.oplus.aiunit.vision.kl2;
import com.oplus.aiunit.vision.pco;
import com.oplus.aiunit.vision.q5j;
import com.oplus.aiunit.vision.uii;
import com.oplus.aiunit.vision.wih;
import com.oplus.aiunit.vision.xma;
import com.oplus.aiunit.vision.z6e;
import com.oplus.gallery.olivesdk.util.GLog;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes9.dex */
public final class OliveView extends FrameLayout {
    public static final /* synthetic */ int j = 0;

    /* renamed from: a  reason: collision with root package name */
    public k1e f14271a;
    public final hbo b;
    public final PathInterpolator c;
    public final PathInterpolator d;
    public final PathInterpolator e;
    public AnimatorSet f;
    public AnimatorSet g;
    public final m h;
    public AnimationStrategy i;

    @Keep
    /* loaded from: classes9.dex */
    public static class AnimationStrategy {

        /* loaded from: classes9.dex */
        public enum a {
            ALPHA,
            SCALE
        }

        /* loaded from: classes9.dex */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14273a;

            static {
                int[] iArr = new int[a.values().length];
                iArr[a.ALPHA.ordinal()] = 1;
                iArr[a.SCALE.ordinal()] = 2;
                f14273a = iArr;
            }
        }

        public void onImageAlphaChanged(float f, View view) {
            if (view != null) {
                view.setAlpha(f);
            }
        }

        public final void onImageAnimUpdate$olive_viewplayer_release(a aVar, float f, View view) {
            Intrinsics.checkNotNullParameter(aVar, "type");
            int i = b.f14273a[aVar.ordinal()];
            if (i == 1) {
                onImageAlphaChanged(f, view);
            } else if (i == 2) {
                onImageScaleChanged(f, view);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }

        public void onImageScaleChanged(float f, View view) {
            if (view != null) {
                view.setScaleX(f);
            }
            if (view != null) {
                view.setScaleY(f);
            }
        }

        public void onVideoAlphaChanged(float f, View view) {
            if (view != null) {
                view.setAlpha(f);
            }
        }

        public final void onVideoAnimUpdate$olive_viewplayer_release(a aVar, float f, View view) {
            Intrinsics.checkNotNullParameter(aVar, "type");
            int i = b.f14273a[aVar.ordinal()];
            if (i == 1) {
                onVideoAlphaChanged(f, view);
            } else if (i == 2) {
                onVideoScaleChanged(f, view);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }

        public void onVideoScaleChanged(float f, View view) {
            if (view != null) {
                view.setScaleX(f);
            }
            if (view != null) {
                view.setScaleY(f);
            }
        }
    }

    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14274a;

        /* renamed from: com.oplus.gallery.olivesdk.view.OliveView$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0830a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public static final C0830a f14275a = new C0830a();

            public C0830a() {
                super(0);
            }

            /* renamed from: a */
            public final String invoke() {
                return "handle: 调用封面到视频过渡";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(OliveView oliveView) {
            super(0);
            this.f14274a = oliveView;
        }

        public final void a() {
            GLog.b(C0830a.f14275a);
            OliveView.c(this.f14274a);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14276a;

        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14277a = new a();

            public a() {
                super(0);
            }

            /* renamed from: a */
            public final String invoke() {
                return "handle: 调用封面显示视频消失COVER_TO_VIDEO->COVER";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(OliveView oliveView) {
            super(0);
            this.f14276a = oliveView;
        }

        public final void a() {
            GLog.b(a.f14277a);
            OliveView oliveView = this.f14276a;
            int i = OliveView.j;
            oliveView.a(true);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14278a;

        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14279a = new a();

            public a() {
                super(0);
            }

            /* renamed from: a */
            public final String invoke() {
                return "handle: 调用封面显示视频消失COVER->COVER";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(OliveView oliveView) {
            super(0);
            this.f14278a = oliveView;
        }

        public final void a() {
            GLog.b(a.f14279a);
            OliveView oliveView = this.f14278a;
            int i = OliveView.j;
            oliveView.a(true);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14280a;

        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14281a = new a();

            public a() {
                super(0);
            }

            /* renamed from: a */
            public final String invoke() {
                return "handle: 调用封面到视频过渡VIDEO_TO_COVER->COVER_TO_VIDEO";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(OliveView oliveView) {
            super(0);
            this.f14280a = oliveView;
        }

        public final void a() {
            GLog.b(a.f14281a);
            OliveView.c(this.f14280a);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14282a;

        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14283a = new a();

            public a() {
                super(0);
            }

            /* renamed from: a */
            public final String invoke() {
                return "handle: 调用视频显示";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(OliveView oliveView) {
            super(0);
            this.f14282a = oliveView;
        }

        public final void a() {
            GLog.b(a.f14283a);
            OliveView oliveView = this.f14282a;
            int i = OliveView.j;
            oliveView.d(false);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14284a;

        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14285a = new a();

            public a() {
                super(0);
            }

            /* renamed from: a */
            public final String invoke() {
                return "handle: 处理视频到封面过渡";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(OliveView oliveView) {
            super(0);
            this.f14284a = oliveView;
        }

        public final void a() {
            GLog.b(a.f14285a);
            OliveView.b(this.f14284a);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14286a;

        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14287a = new a();

            public a() {
                super(0);
            }

            /* renamed from: a */
            public final String invoke() {
                return "handle: 处理视频到封面过渡COVER_TO_VIDEO->VIDEO_TO_COVER";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(OliveView oliveView) {
            super(0);
            this.f14286a = oliveView;
        }

        public final void a() {
            GLog.b(a.f14287a);
            OliveView.b(this.f14286a);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14288a;

        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14289a = new a();

            public a() {
                super(0);
            }

            /* renamed from: a */
            public final String invoke() {
                return "handle: 调用图片显示";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(OliveView oliveView) {
            super(0);
            this.f14288a = oliveView;
        }

        public final void a() {
            GLog.b(a.f14289a);
            OliveView oliveView = this.f14288a;
            int i = OliveView.j;
            oliveView.a(false);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14290a;

        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14291a = new a();

            public a() {
                super(0);
            }

            /* renamed from: a */
            public final String invoke() {
                return "handle: 调用封面隐藏视频显示COVER->VIDEO";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(OliveView oliveView) {
            super(0);
            this.f14290a = oliveView;
        }

        public final void a() {
            GLog.b(a.f14291a);
            OliveView oliveView = this.f14290a;
            int i = OliveView.j;
            oliveView.d(true);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14292a;

        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14293a = new a();

            public a() {
                super(0);
            }

            /* renamed from: a */
            public final String invoke() {
                return "handle: 调用封面隐藏视频显示VIDEO_TO_COVER->VIDEO";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(OliveView oliveView) {
            super(0);
            this.f14292a = oliveView;
        }

        public final void a() {
            GLog.b(a.f14293a);
            OliveView oliveView = this.f14292a;
            int i = OliveView.j;
            oliveView.d(true);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14294a;

        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f14295a = new a();

            public a() {
                super(0);
            }

            /* renamed from: a */
            public final String invoke() {
                return "handle: 调用封面显示视频消失VIDEO->COVER";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(OliveView oliveView) {
            super(0);
            this.f14294a = oliveView;
        }

        public final void a() {
            GLog.b(a.f14295a);
            OliveView oliveView = this.f14294a;
            int i = OliveView.j;
            oliveView.a(true);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes9.dex */
    public /* synthetic */ class l {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14296a;

        static {
            int[] iArr = new int[AnimateFlag.values().length];
            iArr[AnimateFlag.ALL.ordinal()] = 1;
            iArr[AnimateFlag.SCALE.ordinal()] = 2;
            iArr[AnimateFlag.ALPHA.ordinal()] = 3;
            f14296a = iArr;
        }
    }

    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveView f14297a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(OliveView oliveView) {
            super(0);
            this.f14297a = oliveView;
        }

        public final void a() {
            OliveView.c(this.f14297a);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OliveView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void b(OliveView oliveView) {
        AnimatorSet animatorSet = oliveView.f;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = oliveView.f;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = oliveView.g;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        AnimatorSet animatorSet4 = oliveView.g;
        if (animatorSet4 != null) {
            animatorSet4.addListener(new b7e(oliveView));
        }
        AnimatorSet animatorSet5 = oliveView.g;
        if (animatorSet5 != null) {
            animatorSet5.addListener(new a7e(oliveView));
        }
        AnimatorSet animatorSet6 = oliveView.g;
        if (animatorSet6 != null) {
            animatorSet6.start();
        }
    }

    public static final void c(OliveView oliveView) {
        boolean z;
        ega video = oliveView.getVideo();
        if (video == null) {
            z = false;
        } else {
            z = video.b();
        }
        if (!z) {
            GLog.f14265a.b("OliveView", "video not prepared", (Throwable) null);
            oliveView.post(new hn9(1, oliveView.h));
            return;
        }
        AnimatorSet animatorSet = oliveView.g;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = oliveView.g;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = oliveView.f;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        AnimatorSet animatorSet4 = oliveView.f;
        if (animatorSet4 != null) {
            animatorSet4.addListener(new d7e(oliveView));
        }
        AnimatorSet animatorSet5 = oliveView.f;
        if (animatorSet5 != null) {
            animatorSet5.addListener(new c7e(oliveView));
        }
        AnimatorSet animatorSet6 = oliveView.f;
        if (animatorSet6 != null) {
            animatorSet6.start();
        }
    }

    private final void setShowCoverAnimator(AnimateFlag animateFlag) {
        AnimatorSet animatorSet = this.g;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.05f, 1.0f);
        PathInterpolator pathInterpolator = this.e;
        ofFloat.setInterpolator(pathInterpolator);
        ofFloat.addUpdateListener(new q5j(this, 1));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.setInterpolator(pathInterpolator);
        ofFloat2.addUpdateListener(new z6e(this, 0));
        int i2 = l.f14296a[animateFlag.ordinal()];
        if (i2 == 1) {
            animatorSet2.playTogether(ofFloat2, ofFloat);
        } else if (i2 == 2) {
            animatorSet2.playTogether(ofFloat);
        } else if (i2 == 3) {
            animatorSet2.playTogether(ofFloat2);
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.05f, 1.0f);
        ofFloat3.setInterpolator(pathInterpolator);
        ofFloat3.addUpdateListener(new uii(this, 1));
        if (AnimateFlag.SCALE.include(animateFlag.getValue())) {
            animatorSet2.playTogether(ofFloat3);
        }
        animatorSet2.setDuration(350L);
        this.g = animatorSet2;
    }

    private final void setShowVideoAnimator(AnimateFlag animateFlag) {
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(this.d);
        ofFloat.addUpdateListener(new kl2(this, 1));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 1.05f);
        PathInterpolator pathInterpolator = this.c;
        ofFloat2.setInterpolator(pathInterpolator);
        ofFloat2.addUpdateListener(new cwk(this, 1));
        int i2 = l.f14296a[animateFlag.ordinal()];
        if (i2 == 1) {
            animatorSet2.playTogether(ofFloat, ofFloat2);
        } else if (i2 == 2) {
            animatorSet2.playTogether(ofFloat2);
        } else if (i2 == 3) {
            animatorSet2.playTogether(ofFloat);
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 1.05f);
        ofFloat3.setInterpolator(pathInterpolator);
        ofFloat3.addUpdateListener(new wih(this, 1));
        if (AnimateFlag.SCALE.include(animateFlag.getValue())) {
            animatorSet2.playTogether(ofFloat3);
        }
        animatorSet2.setDuration(350L);
        this.f = animatorSet2;
    }

    public final void a(boolean z) {
        View view;
        View view2;
        removeCallbacks(new ijl(this.h, 2));
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.f;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimationStrategy animationStrategy = this.i;
        AnimationStrategy.a aVar = AnimationStrategy.a.ALPHA;
        ega video = getVideo();
        if (video == null) {
            view = null;
        } else {
            view = video.getView();
        }
        animationStrategy.onVideoAnimUpdate$olive_viewplayer_release(aVar, 0.0f, view);
        cga image = getImage();
        if (image != null && (view2 = image.getView()) != null) {
            view2.setVisibility(0);
            getAnimationStrategy().onImageAnimUpdate$olive_viewplayer_release(aVar, 1.0f, view2);
            view2.setRenderEffect(null);
            if (z) {
                getAnimationStrategy().onImageAnimUpdate$olive_viewplayer_release(AnimationStrategy.a.SCALE, 1.0f, view2);
            }
        }
    }

    public final void d(boolean z) {
        boolean z2;
        View view;
        ega video = getVideo();
        if (video == null) {
            z2 = false;
        } else {
            z2 = video.b();
        }
        View view2 = null;
        if (!z2) {
            GLog.f14265a.b("OliveView", "video not prepared", (Throwable) null);
            return;
        }
        AnimatorSet animatorSet = this.g;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.g;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        cga image = getImage();
        if (image != null) {
            view2 = image.getView();
        }
        if (view2 != null) {
            view2.setVisibility(4);
        }
        ega video2 = getVideo();
        if (video2 != null && (view = video2.getView()) != null) {
            if (z) {
                getAnimationStrategy().onVideoAnimUpdate$olive_viewplayer_release(AnimationStrategy.a.SCALE, 1.0f, view);
            }
            getAnimationStrategy().onVideoAnimUpdate$olive_viewplayer_release(AnimationStrategy.a.ALPHA, 1.0f, view);
        }
    }

    public final void e(k1e k1e) {
        View view;
        Intrinsics.checkNotNullParameter(k1e, "provider");
        cga image = getImage();
        View view2 = null;
        if (image == null) {
            view = null;
        } else {
            view = image.getView();
        }
        removeView(view);
        ega video = getVideo();
        if (video != null) {
            view2 = video.getView();
        }
        removeView(view2);
        this.f14271a = k1e;
        addView(k1e.a().getView());
        addView(k1e.b().getView());
        setOliveAnimator(AnimateFlag.ALL);
        a(false);
    }

    public final void f(Event event) {
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        hbo hbo = this.b;
        hbo.getClass();
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        pco pco = (pco) hbo.c.get(Integer.valueOf(Arrays.hashCode(new Enum[]{hbo.b, event})));
        if (pco == null) {
            pco = null;
        } else {
            OliveState oliveState = pco.b;
            Intrinsics.checkNotNullParameter(oliveState, "value");
            if (oliveState != hbo.b) {
                hbo.b = oliveState;
                for (xma xma : hbo.f3639a) {
                    xma.a(hbo.b);
                }
            }
            pco.d.invoke();
        }
        if (pco == null) {
            GLog.f14265a.c("OliveStateMachine", "onEvent: the event: " + event + " cannot match stateProcess. current state: " + hbo.b, (Throwable) null);
        }
    }

    public final AnimationStrategy getAnimationStrategy() {
        return this.i;
    }

    public final cga getImage() {
        k1e k1e = this.f14271a;
        if (k1e == null) {
            return null;
        }
        return k1e.b();
    }

    public final ega getVideo() {
        k1e k1e = this.f14271a;
        if (k1e == null) {
            return null;
        }
        return k1e.a();
    }

    public final void setAnimationStrategy(AnimationStrategy animationStrategy) {
        Intrinsics.checkNotNullParameter(animationStrategy, "<set-?>");
        this.i = animationStrategy;
    }

    public final void setOliveAnimator(AnimateFlag animateFlag) {
        Intrinsics.checkNotNullParameter(animateFlag, RequestParamConstant.PARAM_KEY_FLAG);
        setShowCoverAnimator(animateFlag);
        setShowVideoAnimator(animateFlag);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OliveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new PathInterpolator(0.0f, 0.0f, 0.5f, 1.0f);
        this.d = new PathInterpolator(0.5f, 0.0f, 0.6f, 1.0f);
        new PathInterpolator(0.0f, 0.0f, 0.5f, 1.0f);
        this.e = new PathInterpolator(0.2f, 0.0f, 0.5f, 1.0f);
        this.h = new m(this);
        this.i = new AnimationStrategy();
        OliveState oliveState = OliveState.COVER;
        hbo hbo = new hbo(oliveState);
        OliveState oliveState2 = OliveState.COVER_TO_VIDEO;
        Event event = Event.COVER_DISAPPEAR_START;
        hbo.a(new pco(oliveState, oliveState2, event, new a(this)));
        OliveState oliveState3 = OliveState.VIDEO_TO_COVER;
        hbo.a(new pco(oliveState3, oliveState2, event, new d(this)));
        OliveState oliveState4 = OliveState.VIDEO;
        hbo.a(new pco(oliveState2, oliveState4, Event.COVER_DISAPPEAR_END, new e(this)));
        Event event2 = Event.VIDEO_DISAPPEAR_START;
        hbo.a(new pco(oliveState4, oliveState3, event2, new f(this)));
        hbo.a(new pco(oliveState2, oliveState3, event2, new g(this)));
        hbo.a(new pco(oliveState3, oliveState, Event.VIDEO_DISAPPEAR_END, new h(this)));
        Event event3 = Event.COVER_DISAPPEAR_DIRECT;
        hbo.a(new pco(oliveState, oliveState4, event3, new i(this)));
        hbo.a(new pco(oliveState3, oliveState4, event3, new j(this)));
        Event event4 = Event.VIDEO_DISAPPEAR_DIRECT;
        hbo.a(new pco(oliveState4, oliveState, event4, new k(this)));
        hbo.a(new pco(oliveState2, oliveState, event4, new b(this)));
        hbo.a(new pco(oliveState, oliveState, event4, new c(this)));
        this.b = hbo;
    }
}
