package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.b31;
import com.oplus.aiunit.vision.dx0;
import com.oplus.aiunit.vision.fx0;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.q7a;
import com.oplus.aiunit.vision.tue;
import com.oplus.gallery.basebiz.widget.AnimatedReplacementView;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AnimatedReplacementView.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u001d\u001eR\u001a\u0010\b\u001a\u00020\u00038\u0014X\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R(\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@BX\u000e¢\u0006\f\n\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@BX\u000e¢\u0006\f\n\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\u00138BX\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138BX\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/AnimatedReplacementView;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/q7a;", "Lcom/oplus/gallery/basebiz/widget/AnimatedReplacementView$ShowDirection;", "c", "Lcom/oplus/gallery/basebiz/widget/AnimatedReplacementView$ShowDirection;", "getShowDirection", "()Lcom/oplus/gallery/basebiz/widget/AnimatedReplacementView$ShowDirection;", "showDirection", "Lcom/coui/appcompat/animation/dynamicanimation/COUISpringAnimation;", "value", "d", "Lcom/coui/appcompat/animation/dynamicanimation/COUISpringAnimation;", "setHideAnimation", "(Lcom/coui/appcompat/animation/dynamicanimation/COUISpringAnimation;)V", "hideAnimation", "f", "setShowAnimation", "showAnimation", "", "getOldestIndex", "()I", "oldestIndex", "getIndexToAddContent", "indexToAddContent", "Landroid/view/View;", "getCurrentContent", "()Landroid/view/View;", "currentContent", com.baidu.mapauto.auth.net.a.b, "ShowDirection", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAnimatedReplacementView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedReplacementView.kt\ncom/oplus/gallery/basebiz/widget/AnimatedReplacementView\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,278:1\n316#2,7:279\n179#2,2:286\n48#3:288\n48#3:289\n*S KotlinDebug\n*F\n+ 1 AnimatedReplacementView.kt\ncom/oplus/gallery/basebiz/widget/AnimatedReplacementView\n*L\n57#1:279,7\n58#1:286,2\n65#1:288\n75#1:289\n*E\n"})
/* loaded from: classes8.dex */
public class AnimatedReplacementView extends FrameLayout implements q7a {
    public static final a g = new a(0.3f);

    /* renamed from: a  reason: collision with root package name */
    public final a f13502a;
    public final a b;
    public final ShowDirection c;
    public COUISpringAnimation d;
    public View e;
    public COUISpringAnimation f;

    /* compiled from: AnimatedReplacementView.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/AnimatedReplacementView$ShowDirection;", "", "(Ljava/lang/String;I)V", "SHOW_AT_TOP", "SHOW_AT_BOTTOM", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ShowDirection extends Enum<ShowDirection> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ShowDirection[] $VALUES;
        public static final ShowDirection SHOW_AT_TOP = new ShowDirection("SHOW_AT_TOP", 0);
        public static final ShowDirection SHOW_AT_BOTTOM = new ShowDirection("SHOW_AT_BOTTOM", 1);

        private static final /* synthetic */ ShowDirection[] $values() {
            return new ShowDirection[]{SHOW_AT_TOP, SHOW_AT_BOTTOM};
        }

        static {
            ShowDirection[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ShowDirection(String str, int i) {
        }

        public static EnumEntries<ShowDirection> getEntries() {
            return $ENTRIES;
        }

        public static ShowDirection valueOf(String str) {
            return (ShowDirection) Enum.valueOf(ShowDirection.class, str);
        }

        public static ShowDirection[] values() {
            return (ShowDirection[]) $VALUES.clone();
        }
    }

    /* compiled from: AnimatedReplacementView.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f13503a = 0.0f;
        public final float b;

        public a(float f) {
            this.b = f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f13503a, aVar.f13503a) == 0 && Float.compare(this.b, aVar.b) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.b) + (Float.hashCode(this.f13503a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AnimationParam(bounce=");
            sb.append(this.f13503a);
            sb.append(", response=");
            return tue.b(sb, this.b, ')');
        }
    }

    /* compiled from: AnimatedReplacementView.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13504a;

        static {
            int[] iArr = new int[ShowDirection.values().length];
            try {
                iArr[ShowDirection.SHOW_AT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShowDirection.SHOW_AT_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13504a = iArr;
        }
    }

    /* compiled from: AnimatedReplacementView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ View $child;
        final /* synthetic */ Function0<Unit> $onContentShown;
        final /* synthetic */ float $showAlphaValue;
        final /* synthetic */ AnimatedReplacementView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AnimatedReplacementView animatedReplacementView, View view, float f, Function0<Unit> function0) {
            super(0);
            this.this$0 = animatedReplacementView;
            this.$child = view;
            this.$showAlphaValue = f;
            this.$onContentShown = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AnimatedReplacementView animatedReplacementView = this.this$0;
            AnimatedReplacementView.e(animatedReplacementView, this.$child, animatedReplacementView.f13502a, this.$showAlphaValue, this.$onContentShown);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatedReplacementView(Context context) {
        this(context, null, 0, null, null, 30);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void b(AnimatedReplacementView animatedReplacementView, Function0 function0) {
        Intrinsics.checkNotNullParameter(animatedReplacementView, "this$0");
        animatedReplacementView.setShowAnimation(null);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static void c(AnimatedReplacementView animatedReplacementView, View view, Function0 function0) {
        Intrinsics.checkNotNullParameter(animatedReplacementView, "this$0");
        Intrinsics.checkNotNullParameter(view, "$this_hideWithAnimation");
        animatedReplacementView.e = null;
        animatedReplacementView.setHideAnimation(null);
        animatedReplacementView.removeView(view);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void e(AnimatedReplacementView animatedReplacementView, View view, a aVar, float f, Function0 function0) {
        animatedReplacementView.getClass();
        COUISpringAnimation f2 = f(view, f, aVar.f13503a, aVar.b);
        animatedReplacementView.setShowAnimation(f2);
        f2.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener(function0) { // from class: com.oplus.aiunit.vision.ex0
            public final /* synthetic */ Function0 b;

            {
                this.b = r2;
            }

            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f3, float f4) {
                AnimatedReplacementView.b(AnimatedReplacementView.this, this.b);
            }
        });
        f2.start();
    }

    public static COUISpringAnimation f(View view, float f, float f2, float f3) {
        COUISpringAnimation spring = new COUISpringAnimation(view, COUIDynamicAnimation.ALPHA).setSpring(new COUISpringForce(f).setBounce(f2).setResponse(f3));
        Intrinsics.checkNotNullExpressionValue(spring, "setSpring(...)");
        return spring;
    }

    private final int getIndexToAddContent() {
        int i = b.f13504a[getShowDirection().ordinal()];
        boolean z = true;
        if (i == 1) {
            return -1;
        }
        if (i == 2) {
            if (getChildCount() != 0) {
                z = false;
            }
            if (z) {
                return -1;
            }
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* access modifiers changed from: private */
    public final int getOldestIndex() {
        int i = b.f13504a[getShowDirection().ordinal()];
        boolean z = true;
        if (i == 1) {
            if (getChildCount() != 0) {
                z = false;
            }
            if (z) {
                return -1;
            }
            return 0;
        } else if (i == 2) {
            return getChildCount() - 1;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    private final void setHideAnimation(COUISpringAnimation cOUISpringAnimation) {
        COUISpringAnimation cOUISpringAnimation2;
        COUISpringAnimation cOUISpringAnimation3 = this.d;
        boolean z = false;
        if (cOUISpringAnimation3 != null && cOUISpringAnimation3.isRunning()) {
            z = true;
        }
        if (z && (cOUISpringAnimation2 = this.d) != null) {
            cOUISpringAnimation2.cancel();
        }
        this.d = cOUISpringAnimation;
    }

    private final void setShowAnimation(COUISpringAnimation cOUISpringAnimation) {
        COUISpringAnimation cOUISpringAnimation2;
        COUISpringAnimation cOUISpringAnimation3 = this.f;
        boolean z = false;
        if (cOUISpringAnimation3 != null && cOUISpringAnimation3.isRunning()) {
            z = true;
        }
        if (z && (cOUISpringAnimation2 = this.f) != null) {
            cOUISpringAnimation2.cancel();
        }
        this.f = cOUISpringAnimation;
    }

    @Override // com.oplus.aiunit.vision.q7a
    public final void a(Function0 function0, boolean z) {
        View currentContent = getCurrentContent();
        if (currentContent != null) {
            a aVar = this.b;
            COUISpringAnimation f = f(currentContent, 0.0f, aVar.f13503a, aVar.b);
            setHideAnimation(f);
            this.e = currentContent;
            f.addEndListener(new dx0(this, currentContent, function0));
            f.start();
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    public final void g(View view, boolean z, float f, Function0<Unit> function0, long j) {
        Intrinsics.checkNotNullParameter(view, "child");
        float f2 = 0.0f;
        if (!z || Intrinsics.areEqual(view, this.e)) {
            setShowAnimation(null);
            setHideAnimation(null);
            super.removeAllViews();
        } else {
            View currentContent = getCurrentContent();
            if (currentContent != null) {
                a aVar = this.b;
                COUISpringAnimation f3 = f(currentContent, 0.0f, aVar.f13503a, aVar.b);
                setHideAnimation(f3);
                this.e = currentContent;
                f3.addEndListener(new dx0(this, currentContent, null));
                f3.start();
            }
        }
        if (!z) {
            f2 = f;
        }
        view.setAlpha(f2);
        while (true) {
            boolean z2 = true;
            if (getChildCount() + 1 <= 2) {
                break;
            }
            int childCount = getChildCount();
            int oldestIndex = getOldestIndex();
            if (oldestIndex < 0 || oldestIndex >= childCount) {
                z2 = false;
            }
            if (!z2) {
                kg8.s("AnimatedReplacementView", 3, null, new fx0(this), 4);
                break;
            }
            super.removeViewAt(getOldestIndex());
        }
        super.addView(view, getIndexToAddContent());
        if (z) {
            c cVar = new c(this, view, f, function0);
            if (j <= 0) {
                cVar.invoke();
            } else {
                postDelayed(new b31(cVar, 4), j);
            }
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    public final View getCurrentContent() {
        int i = b.f13504a[getShowDirection().ordinal()];
        View view = null;
        if (i == 1) {
            for (View view2 : ViewGroupKt.getChildren(this)) {
                if (!Intrinsics.areEqual(view2, this.e)) {
                    view = view2;
                }
            }
            return view;
        } else if (i == 2) {
            Iterator<View> it = ViewGroupKt.getChildren(this).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                View next = it.next();
                if (!Intrinsics.areEqual(next, this.e)) {
                    view = next;
                    break;
                }
            }
            return view;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public ShowDirection getShowDirection() {
        return this.c;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatedReplacementView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, null, 28);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatedReplacementView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null, null, 24);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AnimatedReplacementView(android.content.Context r3, android.util.AttributeSet r4, int r5, com.oplus.gallery.basebiz.widget.AnimatedReplacementView.a r6, com.oplus.gallery.basebiz.widget.AnimatedReplacementView.a r7, int r8) {
        /*
            r2 = this;
            r0 = r8 & 2
            if (r0 == 0) goto L_0x0005
            r4 = 0
        L_0x0005:
            r0 = r8 & 4
            if (r0 == 0) goto L_0x000a
            r5 = 0
        L_0x000a:
            r0 = r8 & 8
            com.oplus.gallery.basebiz.widget.AnimatedReplacementView$a r1 = com.oplus.gallery.basebiz.widget.AnimatedReplacementView.g
            if (r0 == 0) goto L_0x0011
            r6 = r1
        L_0x0011:
            r8 = r8 & 16
            if (r8 == 0) goto L_0x0016
            r7 = r1
        L_0x0016:
            java.lang.String r8 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r8)
            java.lang.String r8 = "showAnimationParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r8)
            java.lang.String r8 = "hideAnimationParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r8)
            r2.<init>(r3, r4, r5)
            r2.f13502a = r6
            r2.b = r7
            com.oplus.gallery.basebiz.widget.AnimatedReplacementView$ShowDirection r3 = com.oplus.gallery.basebiz.widget.AnimatedReplacementView.ShowDirection.SHOW_AT_BOTTOM
            r2.c = r3
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            r4 = -2
            r3.<init>(r4, r4)
            r2.setLayoutParams(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.widget.AnimatedReplacementView.<init>(android.content.Context, android.util.AttributeSet, int, com.oplus.gallery.basebiz.widget.AnimatedReplacementView$a, com.oplus.gallery.basebiz.widget.AnimatedReplacementView$a, int):void");
    }
}
