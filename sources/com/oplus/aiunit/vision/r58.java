package com.oplus.aiunit.vision;

import android.view.animation.Animation;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FragmentTransitionAnimation.kt */
@SourceDebugExtension({"SMAP\nFragmentTransitionAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentTransitionAnimation.kt\ncom/oplus/gallery/basebiz/uikit/fragment/transition/FragmentTransitionAnimation$prepareAnimation$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n1855#2,2:233\n1855#2,2:235\n*S KotlinDebug\n*F\n+ 1 FragmentTransitionAnimation.kt\ncom/oplus/gallery/basebiz/uikit/fragment/transition/FragmentTransitionAnimation$prepareAnimation$2\n*L\n93#1:233,2\n99#1:235,2\n*E\n"})
/* loaded from: classes8.dex */
public final class r58 implements Animation.AnimationListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p58 f9285a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;

    /* compiled from: FragmentTransitionAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isEnter;
        final /* synthetic */ p58 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, p58 p58) {
            super(0);
            this.$isEnter = z;
            this.this$0 = p58;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAnimationEnd: isEnter=" + this.$isEnter + ", " + this.this$0.f8347a.getClass();
        }
    }

    /* compiled from: FragmentTransitionAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isEnter;
        final /* synthetic */ p58 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, p58 p58) {
            super(0);
            this.$isEnter = z;
            this.this$0 = p58;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAnimationStart: isEnter=" + this.$isEnter + ", " + this.this$0.f8347a.getClass();
        }
    }

    public r58(p58 p58, int i, boolean z) {
        this.f9285a = p58;
        this.b = i;
        this.c = z;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        boolean z = this.c;
        p58 p58 = this.f9285a;
        kg8.c("FragmentTransitionAnimation", 3, new a(z, p58));
        int i = this.b;
        p58.q0(animation, i);
        Iterator it = p58.c.iterator();
        while (it.hasNext()) {
            ((cae) it.next()).q0(animation, i);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        boolean z = this.c;
        p58 p58 = this.f9285a;
        kg8.c("FragmentTransitionAnimation", 3, new b(z, p58));
        int i = this.b;
        p58.t1(animation, i);
        Iterator it = p58.c.iterator();
        while (it.hasNext()) {
            ((cae) it.next()).t1(animation, i);
        }
    }
}
