package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.R$raw;
import com.oplus.gallery.photopagerindicator.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotIndicatorAdapter.kt */
/* loaded from: classes8.dex */
public final class ho2 extends com.oplus.gallery.photopagerindicator.a<a> {
    public final CShotViewModel b;
    public final /* synthetic */ mo2 c;
    public Function1<? super Integer, Unit> d = b.INSTANCE;
    public float e = 1.0f;

    /* compiled from: CShotIndicatorAdapter.kt */
    @SourceDebugExtension({"SMAP\nCShotIndicatorAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotIndicatorAdapter.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotindicatorsection/CShotIndicatorAdapter$CshotIndicatorViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,217:1\n1#2:218\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends a.AbstractC0978a {
        public boolean c;
        public final ImageView f;
        public final EffectiveAnimationView g;
        public final ImageView h;
        public int d = -1;
        public final C0239a e = new C0239a();
        public float i = 1.0f;

        /* compiled from: CShotIndicatorAdapter.kt */
        /* renamed from: com.oplus.aiunit.vision.ho2$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0239a extends AnimatorListenerAdapter {

            /* renamed from: a  reason: collision with root package name */
            public Function0<Unit> f5152a = C0240a.INSTANCE;

            /* compiled from: CShotIndicatorAdapter.kt */
            /* renamed from: com.oplus.aiunit.vision.ho2$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0240a extends Lambda implements Function0<Unit> {
                public static final C0240a INSTANCE = new C0240a();

                public C0240a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                this.f5152a.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                this.f5152a.invoke();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, Function1<? super Integer, Unit> function1) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(function1, "onItemClicked");
            View findViewById = view.findViewById(R$id.cshot_indicator_item);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.f = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.cshot_indicator_item_animation_view);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.g = (EffectiveAnimationView) findViewById2;
            View findViewById3 = view.findViewById(R$id.cshot_indicator_item_bg);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.h = (ImageView) findViewById3;
            view.setOnClickListener(new go2(function1, this));
        }
    }

    /* compiled from: CShotIndicatorAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final void invoke(int i) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    public ho2(LifecycleOwner lifecycleOwner, CShotViewModel cShotViewModel) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cShotViewModel, "viewModel");
        this.b = cShotViewModel;
        this.c = new mo2(lifecycleOwner, cShotViewModel);
    }

    @Override // com.oplus.gallery.photopagerindicator.a
    public final int a() {
        CShotViewModel cShotViewModel = this.b;
        if (cShotViewModel.getTotalSize() < 0) {
            return 0;
        }
        return cShotViewModel.getTotalSize();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.photopagerindicator.a$a, int] */
    @Override // com.oplus.gallery.photopagerindicator.a
    public final void b(a aVar, int i) {
        boolean z;
        int i2;
        int i3;
        a aVar2 = aVar;
        Intrinsics.checkNotNullParameter(aVar2, "holder");
        d(i, new ko2(aVar2));
        float f = this.e;
        boolean z2 = true;
        if (f == aVar2.i) {
            z = true;
        } else {
            z = false;
        }
        EffectiveAnimationView effectiveAnimationView = aVar2.g;
        if (!z) {
            ViewGroup.LayoutParams layoutParams = effectiveAnimationView.getLayoutParams();
            layoutParams.height = (int) (((float) layoutParams.height) * f);
            layoutParams.width = (int) (((float) layoutParams.width) * f);
            effectiveAnimationView.requestLayout();
            aVar2.i = f;
        }
        boolean b2 = this.b.Y().f.b(i);
        if (aVar2.d != i) {
            z2 = false;
        }
        if (aVar2.c != b2) {
            aVar2.c = b2;
            ImageView imageView = aVar2.h;
            if (z2) {
                effectiveAnimationView.cancelAnimation();
                a.C0239a aVar3 = aVar2.e;
                if (b2) {
                    imageView.setSelected(b2);
                    io2 io2 = io2.INSTANCE;
                    aVar3.getClass();
                    Intrinsics.checkNotNullParameter(io2, "<set-?>");
                    aVar3.f5152a = io2;
                } else {
                    jo2 jo2 = new jo2(aVar2, b2);
                    aVar3.getClass();
                    Intrinsics.checkNotNullParameter(jo2, "<set-?>");
                    aVar3.f5152a = jo2;
                    effectiveAnimationView.addAnimatorListener(aVar3);
                }
                if (b2) {
                    i3 = R$raw.photopage_cshot_indicator_item_to_selected;
                } else {
                    i3 = R$raw.photopage_cshot_indicator_item_to_unselected;
                }
                effectiveAnimationView.setAnimation(i3);
                effectiveAnimationView.setMinProgress(0.0f);
                effectiveAnimationView.playAnimation();
            } else {
                imageView.setSelected(b2);
                if (b2) {
                    i2 = R$raw.photopage_cshot_indicator_item_to_selected;
                } else {
                    i2 = R$raw.photopage_cshot_indicator_item_to_unselected;
                }
                effectiveAnimationView.setAnimation(i2);
                effectiveAnimationView.setMinProgress(1.0f);
                effectiveAnimationView.playAnimation();
            }
        }
        aVar2.d = i;
    }

    @Override // com.oplus.gallery.photopagerindicator.a
    public final a.AbstractC0978a c(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.cshot_indicator_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new a(inflate, this.d);
    }

    public final void d(int i, Function1<? super Drawable, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.c.a(i, function1);
    }
}
