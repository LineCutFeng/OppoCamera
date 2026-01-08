package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import com.oplus.gallery.basebiz.widget.MainTabToolbar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MainTopAndBottomTabFadeInOutAnimator.kt */
@SourceDebugExtension({"SMAP\nMainTopAndBottomTabFadeInOutAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTopAndBottomTabFadeInOutAnimator.kt\ncom/coloros/gallery3d/app/anim/MainTopAndBottomTabFadeInOutAnimator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,202:1\n1#2:203\n262#3,2:204\n*S KotlinDebug\n*F\n+ 1 MainTopAndBottomTabFadeInOutAnimator.kt\ncom/coloros/gallery3d/app/anim/MainTopAndBottomTabFadeInOutAnimator\n*L\n183#1:204,2\n*E\n"})
/* loaded from: classes5.dex */
public final class h5c {

    /* renamed from: a  reason: collision with root package name */
    public boolean f4923a;
    public boolean b;
    public boolean c;
    public MainTabToolbar d;
    public List<? extends View> e;
    public ViewGroup f;
    public View g;
    public Function0<Unit> h;
    public View i;
    public final Lazy j;
    public final ValueAnimator k;
    public final ValueAnimator l;

    /* compiled from: MainTopAndBottomTabFadeInOutAnimator.kt */
    @SourceDebugExtension({"SMAP\nMainTopAndBottomTabFadeInOutAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTopAndBottomTabFadeInOutAnimator.kt\ncom/coloros/gallery3d/app/anim/MainTopAndBottomTabFadeInOutAnimator$fadeUpdateListener$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,202:1\n1855#2,2:203\n1855#2,2:205\n*S KotlinDebug\n*F\n+ 1 MainTopAndBottomTabFadeInOutAnimator.kt\ncom/coloros/gallery3d/app/anim/MainTopAndBottomTabFadeInOutAnimator$fadeUpdateListener$2\n*L\n91#1:203,2\n95#1:205,2\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<ValueAnimator.AnimatorUpdateListener> {
        final /* synthetic */ h5c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h5c h5c) {
            super(0);
            this.this$0 = h5c;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$2(h5c h5c, ValueAnimator valueAnimator) {
            List<View> list;
            Intrinsics.checkNotNullParameter(h5c, "this$0");
            Intrinsics.checkNotNullParameter(valueAnimator, "anim");
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float floatValue = ((Float) animatedValue).floatValue();
            MainTabToolbar mainTabToolbar = h5c.d;
            View view = null;
            if (mainTabToolbar != null) {
                list = mainTabToolbar.a(h5c.f4923a);
            } else {
                list = null;
            }
            if (list != null) {
                for (View view2 : list) {
                    boolean z = h5c.b;
                    if (view2 instanceof BlurButtonWrapperView) {
                        ((BlurButtonWrapperView) view2).a(floatValue, z);
                    } else {
                        view2.setAlpha(floatValue);
                    }
                }
            }
            if (h5c.f4923a) {
                if (h5c.i == null) {
                    ViewGroup viewGroup = h5c.f;
                    if (viewGroup != null) {
                        view = viewGroup.findViewById(R$id.bottomMenuBlurLayer);
                    }
                    h5c.i = view;
                }
                View view3 = h5c.i;
                if (view3 != null) {
                    nln.e(view3, floatValue, true);
                }
                View view4 = h5c.g;
                if (view4 != null) {
                    view4.setAlpha(floatValue);
                    return;
                }
                return;
            }
            List<? extends View> list2 = h5c.e;
            if (list2 != null) {
                for (View view5 : list2) {
                    boolean z2 = h5c.c;
                    if (view5 instanceof BlurButtonWrapperView) {
                        ((BlurButtonWrapperView) view5).a(floatValue, z2);
                    } else {
                        view5.setAlpha(floatValue);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final ValueAnimator.AnimatorUpdateListener invoke() {
            return new g5c(this.this$0);
        }
    }

    public h5c() {
        Lazy lazy = LazyKt.lazy(new a(this));
        this.j = lazy;
        ValueAnimator f = s3c.f();
        f.addUpdateListener((ValueAnimator.AnimatorUpdateListener) lazy.getValue());
        this.k = f;
        ValueAnimator g = s3c.g();
        g.addUpdateListener((ValueAnimator.AnimatorUpdateListener) lazy.getValue());
        this.l = g;
    }
}
