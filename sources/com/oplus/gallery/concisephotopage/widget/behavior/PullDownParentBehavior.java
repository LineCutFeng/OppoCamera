package com.oplus.gallery.concisephotopage.widget.behavior;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.q8i;
import com.oplus.aiunit.vision.r8i;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.concisephotopage.widget.behavior.PullDownParentBehavior;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PullDownParentBehavior.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\t\n\u000bB!\b\u0007\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/concisephotopage/widget/behavior/PullDownParentBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", com.baidu.mapauto.auth.net.a.b, "b", "State", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPullDownParentBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullDownParentBehavior.kt\ncom/oplus/gallery/concisephotopage/widget/behavior/PullDownParentBehavior\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,397:1\n32#2:398\n95#2,14:399\n*S KotlinDebug\n*F\n+ 1 PullDownParentBehavior.kt\ncom/oplus/gallery/concisephotopage/widget/behavior/PullDownParentBehavior\n*L\n275#1:398\n275#1:399,14\n*E\n"})
/* loaded from: classes8.dex */
public final class PullDownParentBehavior extends CoordinatorLayout.Behavior<View> {
    public static final COUIInEaseInterpolator f = new COUIInEaseInterpolator();
    public static final COUIOutEaseInterpolator g = new COUIOutEaseInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public a f13903a;
    public b b;
    public State c;
    public boolean d;
    public ValueAnimator e;

    /* compiled from: PullDownParentBehavior.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/concisephotopage/widget/behavior/PullDownParentBehavior$State;", "", "(Ljava/lang/String;I)V", "DRAGGING", "SETTLING", "SHOWED", "HIDDEN", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class State extends Enum<State> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State DRAGGING = new State("DRAGGING", 0);
        public static final State SETTLING = new State("SETTLING", 1);
        public static final State SHOWED = new State("SHOWED", 2);
        public static final State HIDDEN = new State("HIDDEN", 3);

        private static final /* synthetic */ State[] $values() {
            return new State[]{DRAGGING, SETTLING, SHOWED, HIDDEN};
        }

        static {
            State[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private State(String str, int i) {
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    /* compiled from: PullDownParentBehavior.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(float f, float f2);
    }

    /* compiled from: PullDownParentBehavior.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void a(State state);
    }

    /* compiled from: PullDownParentBehavior.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ CoordinatorLayout $coordinatorLayout;
        final /* synthetic */ boolean $shouldHide;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, CoordinatorLayout coordinatorLayout) {
            super(0);
            this.$shouldHide = z;
            this.$coordinatorLayout = coordinatorLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[dispatchStopPullDown] shouldHide=" + this.$shouldHide + ", view=" + this.$coordinatorLayout;
        }
    }

    @JvmOverloads
    public PullDownParentBehavior() {
        this(null, null);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:6:0x0011 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.view.View] */
    public final void b(CoordinatorLayout coordinatorLayout) {
        CoordinatorLayout coordinatorLayout2;
        boolean z;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        ViewParent parent = coordinatorLayout.getParent();
        if (parent instanceof View) {
            coordinatorLayout2 = (View) parent;
        } else {
            coordinatorLayout2 = null;
        }
        if (coordinatorLayout2 == null) {
            coordinatorLayout2 = coordinatorLayout;
        }
        float height = (float) coordinatorLayout2.getHeight();
        float f2 = 1.0f;
        if (height > 0.0f) {
            f2 = RangesKt.coerceIn((coordinatorLayout.getTranslationY() / height) + 0.0f, 0.0f, 1.0f);
        }
        if (f2 > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        kg8.i("PullDownParentBehavior", new c(z, coordinatorLayout), 2);
        c(coordinatorLayout, true, z, 0.0f);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x0018 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [android.view.View] */
    public final boolean c(CoordinatorLayout coordinatorLayout, boolean z, boolean z2, float f2) {
        float f3;
        TimeInterpolator timeInterpolator;
        CoordinatorLayout coordinatorLayout2;
        if (!this.d) {
            return false;
        }
        float translationY = coordinatorLayout.getTranslationY();
        if (z2) {
            ViewParent parent = coordinatorLayout.getParent();
            if (parent instanceof View) {
                coordinatorLayout2 = (View) parent;
            } else {
                coordinatorLayout2 = null;
            }
            if (coordinatorLayout2 == null) {
                coordinatorLayout2 = coordinatorLayout;
            }
            f3 = (float) coordinatorLayout2.getHeight();
        } else {
            f3 = 0.0f;
        }
        float f4 = f3 - translationY;
        if (z2) {
            timeInterpolator = g;
        } else {
            timeInterpolator = f;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        this.d = z;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        State state = State.SETTLING;
        this.c = state;
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(state);
        }
        coordinatorLayout.setTranslationY(translationY);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration(300L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(translationY, f4, uptimeMillis, f2, this, coordinatorLayout) { // from class: com.oplus.aiunit.vision.p8i

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ float f8382a;
            public final /* synthetic */ float b;
            public final /* synthetic */ long c;
            public final /* synthetic */ float d;
            public final /* synthetic */ PullDownParentBehavior e;
            public final /* synthetic */ CoordinatorLayout f;

            {
                this.f8382a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r5;
                this.e = r6;
                this.f = r7;
            }

            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:6:0x0059 */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v14, types: [android.view.View] */
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                CoordinatorLayout coordinatorLayout3;
                COUIInEaseInterpolator cOUIInEaseInterpolator = PullDownParentBehavior.f;
                PullDownParentBehavior pullDownParentBehavior = this.e;
                Intrinsics.checkNotNullParameter(pullDownParentBehavior, "this$0");
                CoordinatorLayout coordinatorLayout4 = this.f;
                Intrinsics.checkNotNullParameter(coordinatorLayout4, "$coordinatorLayout");
                Intrinsics.checkNotNullParameter(valueAnimator2, "animator");
                Object animatedValue = valueAnimator2.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = (((Float) animatedValue).floatValue() * this.b) + this.f8382a;
                pullDownParentBehavior.getClass();
                float coerceAtLeast = RangesKt.coerceAtLeast(((((float) (SystemClock.uptimeMillis() - this.c)) / ((float) 1000)) * this.d) + floatValue, 0.0f);
                float translationY2 = coerceAtLeast - coordinatorLayout4.getTranslationY();
                coordinatorLayout4.setTranslationY(coerceAtLeast);
                ViewParent parent2 = coordinatorLayout4.getParent();
                if (parent2 instanceof View) {
                    coordinatorLayout3 = (View) parent2;
                } else {
                    coordinatorLayout3 = null;
                }
                if (coordinatorLayout3 == null) {
                    coordinatorLayout3 = coordinatorLayout4;
                }
                float height = (float) coordinatorLayout3.getHeight();
                float f5 = 1.0f;
                if (height > 0.0f) {
                    f5 = RangesKt.coerceIn((coordinatorLayout4.getTranslationY() / height) + 0.0f, 0.0f, 1.0f);
                }
                PullDownParentBehavior.a aVar = pullDownParentBehavior.f13903a;
                if (aVar != null) {
                    aVar.a(translationY2, f5);
                }
            }
        });
        Intrinsics.checkNotNull(ofFloat);
        ofFloat.addListener(new d(this, z2));
        ofFloat.start();
        this.e = ofFloat;
        return true;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x002e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [android.view.View] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f2, float f3, boolean z) {
        boolean z2;
        CoordinatorLayout coordinatorLayout2;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(view, "child");
        Intrinsics.checkNotNullParameter(view2, TypedValues.AttributesType.S_TARGET);
        float f4 = -f3;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        if (f4 < 5000.0f) {
            float f5 = 0.1f * f4;
            ViewParent parent = coordinatorLayout.getParent();
            if (parent instanceof View) {
                coordinatorLayout2 = (View) parent;
            } else {
                coordinatorLayout2 = null;
            }
            if (coordinatorLayout2 == null) {
                coordinatorLayout2 = coordinatorLayout;
            }
            float height = (float) coordinatorLayout2.getHeight();
            float f6 = 1.0f;
            if (height > 0.0f) {
                f6 = RangesKt.coerceIn((coordinatorLayout.getTranslationY() / height) + f5, 0.0f, 1.0f);
            }
            if (f6 <= 0.5f) {
                z2 = false;
                kg8.i("PullDownParentBehavior", new q8i(z2, coordinatorLayout), 2);
                c(coordinatorLayout, false, z2, f4);
                return true;
            }
        }
        z2 = true;
        kg8.i("PullDownParentBehavior", new q8i(z2, coordinatorLayout), 2);
        c(coordinatorLayout, false, z2, f4);
        return true;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:6:0x0043 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.View] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        CoordinatorLayout coordinatorLayout2;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(view, "child");
        Intrinsics.checkNotNullParameter(view2, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(iArr, Constants.CONSUMED);
        float translationY = coordinatorLayout.getTranslationY() - ((float) i4);
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        kg8.i("PullDownParentBehavior", new r8i(translationY, coordinatorLayout), 2);
        float coerceAtLeast = RangesKt.coerceAtLeast(translationY, 0.0f);
        float translationY2 = coerceAtLeast - coordinatorLayout.getTranslationY();
        coordinatorLayout.setTranslationY(coerceAtLeast);
        ViewParent parent = coordinatorLayout.getParent();
        if (parent instanceof View) {
            coordinatorLayout2 = (View) parent;
        } else {
            coordinatorLayout2 = null;
        }
        if (coordinatorLayout2 == null) {
            coordinatorLayout2 = coordinatorLayout;
        }
        float height = (float) coordinatorLayout2.getHeight();
        float f2 = 1.0f;
        if (height > 0.0f) {
            f2 = RangesKt.coerceIn((coordinatorLayout.getTranslationY() / height) + 0.0f, 0.0f, 1.0f);
        }
        a aVar = this.f13903a;
        if (aVar != null) {
            aVar.a(translationY2, f2);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(view, "child");
        Intrinsics.checkNotNullParameter(view2, "directTargetChild");
        Intrinsics.checkNotNullParameter(view3, TypedValues.AttributesType.S_TARGET);
        if ((i & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            State state = State.DRAGGING;
            this.c = state;
            b bVar = this.b;
            if (bVar != null) {
                bVar.a(state);
            }
        }
        return z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(view, "child");
        Intrinsics.checkNotNullParameter(view2, TypedValues.AttributesType.S_TARGET);
        b(coordinatorLayout);
    }

    @JvmOverloads
    public PullDownParentBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = State.SHOWED;
        this.d = true;
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 PullDownParentBehavior.kt\ncom/oplus/gallery/concisephotopage/widget/behavior/PullDownParentBehavior\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n276#3,4:139\n98#4:143\n97#5:144\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PullDownParentBehavior f13904a;
        public final /* synthetic */ boolean b;

        public d(PullDownParentBehavior pullDownParentBehavior, boolean z) {
            this.f13904a = pullDownParentBehavior;
            this.b = z;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            State state;
            PullDownParentBehavior pullDownParentBehavior = this.f13904a;
            pullDownParentBehavior.e = null;
            pullDownParentBehavior.d = true;
            if (this.b) {
                state = State.HIDDEN;
            } else {
                state = State.SHOWED;
            }
            pullDownParentBehavior.c = state;
            b bVar = pullDownParentBehavior.b;
            if (bVar != null) {
                bVar.a(state);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }
}
