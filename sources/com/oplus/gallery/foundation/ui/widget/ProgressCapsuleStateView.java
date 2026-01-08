package com.oplus.gallery.foundation.ui.widget;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewGroupKt;
import com.coui.appcompat.button.COUILoadingButton;
import com.coui.appcompat.cardview.COUICardView;
import com.oplus.aiunit.vision.ajd;
import com.oplus.aiunit.vision.d6i;
import com.oplus.aiunit.vision.e6i;
import com.oplus.aiunit.vision.f6i;
import com.oplus.aiunit.vision.g6i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tm2;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.vx0;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.zln;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.foundation.ui.R$color;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.foundation.ui.R$layout;
import com.support.button.R$string;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: ProgressCapsuleStateView.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010I\u001a\u00020H\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\bL\u0010MJ\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004J\u0010\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002R\u001b\u0010\u0014\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0017\u001a\u00020\u00028DX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00028DX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001b\u0010\u001d\u001a\u00020\u00028DX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013R\u001b\u0010!\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u001f\u0010 R*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8DX\u0002¢\u0006\f\n\u0004\b+\u0010\u0011\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8DX\u0002¢\u0006\f\n\u0004\b0\u0010\u0011\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048DX\u0002¢\u0006\f\n\u0004\b5\u0010\u0011\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098DX\u0002¢\u0006\f\n\u0004\b:\u0010\u0011\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8DX\u0002¢\u0006\f\n\u0004\b?\u0010\u0011\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0002¢\u0006\f\n\u0004\bD\u0010\u0011\u001a\u0004\bE\u0010F¨\u0006N"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/ProgressCapsuleStateView;", "Landroid/widget/FrameLayout;", "", "getCancelTextColor", "", "title", "", "setLoadingText", "Landroid/view/View$OnClickListener;", "listener", "setActionNextClickListener", "", "show", "setCancelBntShowOrHide", "setText", "setProgressText", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getLayoutHeight", "()I", "layoutHeight", "b", "getSingleLineTextCapsuleHeight", "singleLineTextCapsuleHeight", "c", "getSingleLineCapsuleRadius", "singleLineCapsuleRadius", "d", "getMultiLineCapsuleRadius", "multiLineCapsuleRadius", "e", "getDotString", "()Ljava/lang/String;", "dotString", "Lkotlin/Function0;", "f", "Lkotlin/jvm/functions/Function0;", "getOnProgressFinishListener", "()Lkotlin/jvm/functions/Function0;", "setOnProgressFinishListener", "(Lkotlin/jvm/functions/Function0;)V", "onProgressFinishListener", "Lcom/oplus/anim/EffectiveAnimationView;", "g", "getLoadingView", "()Lcom/oplus/anim/EffectiveAnimationView;", "loadingView", "Landroid/widget/ImageView;", "h", "getAnimationEndView", "()Landroid/widget/ImageView;", "animationEndView", "Lcom/coui/appcompat/button/COUILoadingButton;", "i", "getTvTitle", "()Lcom/coui/appcompat/button/COUILoadingButton;", "tvTitle", "Landroid/widget/TextView;", "j", "getTvActionNext", "()Landroid/widget/TextView;", "tvActionNext", "Lcom/coui/appcompat/cardview/COUICardView;", "k", "getProgressCapsuleCard", "()Lcom/coui/appcompat/cardview/COUICardView;", "progressCapsuleCard", "Landroidx/constraintlayout/widget/ConstraintLayout;", "l", "getProgressCapsuleContent", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "progressCapsuleContent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nProgressCapsuleStateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressCapsuleStateView.kt\ncom/oplus/gallery/foundation/ui/widget/ProgressCapsuleStateView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,548:1\n1#2:549\n32#3:550\n33#3:555\n379#4,2:551\n392#4,2:553\n260#4:556\n262#4,2:557\n260#4:559\n*S KotlinDebug\n*F\n+ 1 ProgressCapsuleStateView.kt\ncom/oplus/gallery/foundation/ui/widget/ProgressCapsuleStateView\n*L\n348#1:550\n348#1:555\n349#1:551,2\n349#1:553,2\n418#1:556\n440#1:557,2\n449#1:559\n*E\n"})
/* loaded from: classes9.dex */
public class ProgressCapsuleStateView extends FrameLayout {
    public static final /* synthetic */ int r = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14044a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public Function0<Unit> f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public ValueAnimator m;
    public int n;
    public int o;
    public long p;
    public ObjectAnimator q;

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<ImageView> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.progress_capsule_state_loading_animation_end_view);
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $parentWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$parentWidth = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculateMaxWidth] parentWidth:" + this.$parentWidth;
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $childHorizontalMargin;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.IntRef intRef) {
            super(0);
            this.$childHorizontalMargin = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculateMaxWidth] childHorizontalMargin:" + this.$childHorizontalMargin.element;
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $maxWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$maxWidth = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculateMaxWidth] maxWidth:" + this.$maxWidth;
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.loading_button_dots);
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getTvTitle().resetButtonState();
            this.this$0.setVisibility(4);
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.common_progress_capsule_state_layout_parent_height));
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<EffectiveAnimationView> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EffectiveAnimationView invoke() {
            return (EffectiveAnimationView) this.this$0.findViewById(R$id.progress_capsule_state_loading_view);
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Integer> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.common_progress_capsule_state_text_radius));
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<COUICardView> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUICardView invoke() {
            return (COUICardView) this.this$0.findViewById(R$id.progress_capsule_card);
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<ConstraintLayout> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConstraintLayout invoke() {
            return (ConstraintLayout) this.this$0.findViewById(R$id.layout_capsule_content);
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class l implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ProgressCapsuleStateView f14045a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ String d;

        public l(ProgressCapsuleStateView progressCapsuleStateView, int i, int i2, String str) {
            this.f14045a = progressCapsuleStateView;
            this.b = i;
            this.c = i2;
            this.d = str;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            boolean z;
            ProgressCapsuleStateView progressCapsuleStateView = this.f14045a;
            progressCapsuleStateView.getTvTitle().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            int c = progressCapsuleStateView.c();
            int i = this.b;
            if (c >= i || c - this.c <= 0) {
                z = false;
            } else {
                z = true;
            }
            progressCapsuleStateView.getTvTitle().setText(this.d);
            if (!z) {
                c = i;
            }
            ProgressCapsuleStateView.b(progressCapsuleStateView, c);
            progressCapsuleStateView.k(z);
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.setVisibility(0);
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<Integer> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.common_progress_capsule_state_layout_radius));
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<Integer> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.common_progress_capsule_state_layout_height));
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<TextView> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.progress_capsule_tv_cancel);
        }
    }

    /* compiled from: ProgressCapsuleStateView.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<COUILoadingButton> {
        final /* synthetic */ ProgressCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(ProgressCapsuleStateView progressCapsuleStateView) {
            super(0);
            this.this$0 = progressCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUILoadingButton invoke() {
            COUILoadingButton cOUILoadingButton = (COUILoadingButton) this.this$0.findViewById(R$id.progress_capsule_tv_title_loading);
            cOUILoadingButton.setTextSize(1, 12.0f);
            return cOUILoadingButton;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProgressCapsuleStateView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void a(ProgressCapsuleStateView progressCapsuleStateView, String str) {
        Intrinsics.checkNotNullParameter(progressCapsuleStateView, "this$0");
        Intrinsics.checkNotNullParameter(str, "$title");
        progressCapsuleStateView.setProgressText(str);
    }

    public static final void b(ProgressCapsuleStateView progressCapsuleStateView, int i2) {
        progressCapsuleStateView.getTvTitle().measure(View.MeasureSpec.makeMeasureSpec(i2, 1073741824), View.MeasureSpec.makeMeasureSpec(progressCapsuleStateView.getTvTitle().getMeasuredHeight(), 1073741824));
        if (zln.g(progressCapsuleStateView)) {
            progressCapsuleStateView.getTvTitle().layout(progressCapsuleStateView.getTvTitle().getRight() - i2, progressCapsuleStateView.getTvTitle().getTop(), progressCapsuleStateView.getTvTitle().getRight(), progressCapsuleStateView.getTvTitle().getBottom());
        } else {
            progressCapsuleStateView.getTvTitle().layout(progressCapsuleStateView.getTvTitle().getLeft(), progressCapsuleStateView.getTvTitle().getTop(), progressCapsuleStateView.getTvTitle().getLeft() + i2, progressCapsuleStateView.getTvTitle().getBottom());
        }
        progressCapsuleStateView.getTvTitle().invalidate();
    }

    private final String getDotString() {
        return (String) this.e.getValue();
    }

    private final ConstraintLayout getProgressCapsuleContent() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    private final void setProgressText(String str) {
        boolean z;
        String str2 = str;
        float measureText = getTvTitle().getPaint().measureText(str2);
        int measureText2 = (int) getTvTitle().getPaint().measureText(getDotString());
        int paddingEnd = getTvTitle().getPaddingEnd() + getTvTitle().getPaddingStart();
        int ceil = (int) ((float) Math.ceil((double) (measureText + ((float) measureText2) + ((float) paddingEnd) + ((float) 1))));
        int c2 = c();
        int i2 = ((c2 - paddingEnd) - measureText2) - 1;
        int i3 = 0;
        if (c2 >= ceil || i2 <= 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            TextPaint paint = getTvTitle().getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            int i4 = i2 + 1;
            int length = str.length() / 2;
            int i5 = 3;
            if (3 <= length) {
                int i6 = 3;
                while (true) {
                    int i7 = length - i5;
                    if (i7 >= 0) {
                        String o2 = w07.o(i3, i7, str2);
                        int i8 = length + i5;
                        String o3 = w07.o(i8 - 1, str.length(), str2);
                        String o4 = w07.o(i8, str.length(), str2);
                        StringBuilder a2 = wdo.a(o2);
                        a2.append(getDotString());
                        a2.append(o3);
                        float measureText3 = paint.measureText(a2.toString());
                        StringBuilder a3 = wdo.a(o2);
                        a3.append(getDotString());
                        a3.append(o4);
                        float measureText4 = paint.measureText(a3.toString());
                        float f2 = (float) i4;
                        if (measureText3 >= f2) {
                            if (measureText4 >= f2) {
                                i5++;
                                if (i6 == length) {
                                    break;
                                }
                                i6++;
                                i3 = 0;
                            } else {
                                str2 = vdo.a(wdo.a(o2), getDotString(), o4);
                                kg8.c("ProgressCapsuleStateView", 3, new e6i(str2));
                                break;
                            }
                        } else {
                            str2 = vdo.a(wdo.a(o2), getDotString(), o3);
                            kg8.c("ProgressCapsuleStateView", 3, new d6i(str2));
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
        int measureText5 = (int) getTvTitle().getPaint().measureText(str2);
        if (z) {
            ceil = measureText5 + measureText2;
        }
        getProgressCapsuleCard().setCardRoundCornerRadius((float) getSingleLineCapsuleRadius());
        getProgressCapsuleCard().getLayoutParams().height = getSingleLineTextCapsuleHeight();
        getTvTitle().setVisibility(0);
        getTvTitle().switchToLoadingState();
        getTvTitle().setLoadingText(str2);
        if (getTvTitle().getLayoutParams().width != ceil) {
            getTvTitle().getLayoutParams().width = ceil;
            getTvTitle().getViewTreeObserver().addOnGlobalLayoutListener(new f6i(this, ceil));
            getProgressCapsuleContent().requestLayout();
        }
    }

    public final int c() {
        int i2;
        int i3;
        int width = getProgressCapsuleContent().getWidth();
        kg8.c("ProgressCapsuleStateView", 3, new b(width));
        ConstraintLayout progressCapsuleContent = getProgressCapsuleContent();
        int paddingEnd = progressCapsuleContent.getPaddingEnd() + progressCapsuleContent.getPaddingStart();
        Ref.IntRef intRef = new Ref.IntRef();
        int i4 = 0;
        for (View view : ViewGroupKt.getChildren(getProgressCapsuleContent())) {
            int i5 = intRef.element;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                i2 = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
            } else {
                i2 = 0;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                i3 = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams2);
            } else {
                i3 = 0;
            }
            intRef.element = i2 + i3 + i5;
            kg8.c("ProgressCapsuleStateView", 3, new c(intRef));
            if (!(view instanceof COUILoadingButton) && view.getVisibility() != 8) {
                i4 += view.getMeasuredWidth();
            }
        }
        int i6 = ((width - paddingEnd) - intRef.element) - i4;
        kg8.c("ProgressCapsuleStateView", 3, new d(i6));
        return i6;
    }

    public final void d() {
        boolean z;
        ObjectAnimator objectAnimator = this.q;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.q;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        boolean z2 = true;
        if (getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (getAlpha() != 0.0f) {
                z2 = false;
            }
            if (z2) {
                kg8.e("ProgressCapsuleStateView", "[hide] view is already hidden", null);
                return;
            }
        }
        getLoadingView().cancelAnimation();
        j();
        this.q = h(false, 250, vx0.f11449a, new f(this));
    }

    public final void e() {
        ObjectAnimator objectAnimator = this.q;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.q;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        setVisibility(8);
    }

    public String f() {
        return null;
    }

    public final void g() {
        boolean z;
        boolean z2;
        ObjectAnimator objectAnimator = this.q;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.q;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        if (getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (getAlpha() == 1.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                kg8.e("ProgressCapsuleStateView", "[show] view isShowing", null);
                return;
            }
        }
        setVisibility(0);
        this.q = h(true, 300, vx0.f11449a, new m(this));
    }

    public final ImageView getAnimationEndView() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public int getCancelTextColor() {
        return getResources().getColor(R$color.base_editor_theme_color, null);
    }

    public final int getLayoutHeight() {
        return ((Number) this.f14044a.getValue()).intValue();
    }

    public final EffectiveAnimationView getLoadingView() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EffectiveAnimationView) value;
    }

    public final int getMultiLineCapsuleRadius() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final Function0<Unit> getOnProgressFinishListener() {
        return this.f;
    }

    public final COUICardView getProgressCapsuleCard() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUICardView) value;
    }

    public final int getSingleLineCapsuleRadius() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final int getSingleLineTextCapsuleHeight() {
        return ((Number) this.b.getValue()).intValue();
    }

    public final TextView getTvActionNext() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final COUILoadingButton getTvTitle() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUILoadingButton) value;
    }

    public final ObjectAnimator h(boolean z, int i2, PathInterpolator pathInterpolator, Function0 function0) {
        float f2;
        Property property = View.ALPHA;
        float[] fArr = new float[2];
        fArr[0] = getAlpha();
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        fArr[1] = f2;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, property, fArr);
        ofFloat.setDuration((long) i2);
        ofFloat.setInterpolator(pathInterpolator);
        ofFloat.addListener(new g6i(function0));
        ofFloat.start();
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }

    public final void i(int i2, long j2) {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(i2, 100);
        ofInt.setDuration(j2);
        ofInt.addUpdateListener(new tm2(this, 2));
        ofInt.start();
        this.m = ofInt;
    }

    public final void j() {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            this.m = null;
            this.n = 0;
        }
    }

    public void k(boolean z) {
        if (z) {
            getProgressCapsuleCard().setCardRoundCornerRadius((float) getMultiLineCapsuleRadius());
            getProgressCapsuleCard().getLayoutParams().height = getLayoutHeight();
            return;
        }
        getProgressCapsuleCard().setCardRoundCornerRadius((float) getSingleLineCapsuleRadius());
        getProgressCapsuleCard().getLayoutParams().height = getSingleLineTextCapsuleHeight();
    }

    public final void l() {
        Function0<Unit> function0;
        long currentTimeMillis = System.currentTimeMillis() - this.p;
        int min = Math.min(this.n, this.o);
        if (currentTimeMillis >= 300 || min == 100) {
            this.p = System.currentTimeMillis();
            String f2 = f();
            if (f2 != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format(f2, Arrays.copyOf(new Object[]{Integer.valueOf(min)}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                setText(format);
            }
            if (min == 100 && (function0 = this.f) != null) {
                function0.invoke();
            }
        }
    }

    public final void m(int i2) {
        this.n = i2;
        if (this.m != null) {
            l();
        }
    }

    public final void n(boolean z) {
        int i2;
        ConstraintLayout.LayoutParams layoutParams;
        if (z) {
            i2 = getContext().getResources().getDimensionPixelOffset(R$dimen.common_eliminate_state_cancel_button_margin_start);
        } else {
            i2 = 0;
        }
        ViewGroup.LayoutParams layoutParams2 = getTvTitle().getLayoutParams();
        if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.setMarginEnd(i2);
        }
        requestLayout();
    }

    public final void setActionNextClickListener(View.OnClickListener onClickListener) {
        getTvActionNext().setOnClickListener(onClickListener);
    }

    public void setCancelBntShowOrHide(boolean z) {
        int i2;
        ViewGroup.LayoutParams layoutParams = getProgressCapsuleCard().getLayoutParams();
        if (z) {
            i2 = -1;
        } else {
            i2 = -2;
        }
        layoutParams.width = i2;
    }

    public final void setLoadingText(String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        getLoadingView().setVisibility(0);
        getAnimationEndView().setVisibility(8);
        if (!getLoadingView().isAnimating()) {
            getLoadingView().playAnimation();
        }
        if (getProgressCapsuleContent().getWidth() <= 0) {
            getProgressCapsuleContent().post(new ajd(2, this, str));
        } else {
            setProgressText(str);
        }
    }

    public final void setOnProgressFinishListener(Function0<Unit> function0) {
        this.f = function0;
    }

    public void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        getTvTitle().setMaxLines(2);
        float measureText = getTvTitle().getPaint().measureText(str);
        int paddingEnd = getTvTitle().getPaddingEnd() + getTvTitle().getPaddingStart();
        getTvTitle().getViewTreeObserver().addOnGlobalLayoutListener(new l(this, (int) ((float) Math.ceil((double) (measureText + ((float) paddingEnd) + ((float) 1)))), paddingEnd, str));
        getProgressCapsuleContent().requestLayout();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProgressCapsuleStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14044a = LazyKt.lazy(new g(this));
        this.b = LazyKt.lazy(new o(this));
        this.c = LazyKt.lazy(new n(this));
        this.d = LazyKt.lazy(new i(this));
        this.e = LazyKt.lazy(new e(this));
        this.g = LazyKt.lazy(new h(this));
        this.h = LazyKt.lazy(new a(this));
        this.i = LazyKt.lazy(new q(this));
        this.j = LazyKt.lazy(new p(this));
        this.k = LazyKt.lazy(new j(this));
        this.l = LazyKt.lazy(new k(this));
        LayoutInflater.from(context).inflate(R$layout.common_progress_capsule_state_layout, (ViewGroup) this, true);
        getTvActionNext().setTextColor(getCancelTextColor());
    }
}
