package com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.b9;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionRatioView.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/ui/AiCompositionRatioView;", "Landroid/widget/FrameLayout;", "", "getLayoutResourceId", "", "getCornerRadiusResourceId", "getTopMargin", "textResId", "", "setRatioText", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAiCompositionRatioView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionRatioView.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/ui/AiCompositionRatioView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,264:1\n329#2,4:265\n329#2,4:269\n*S KotlinDebug\n*F\n+ 1 AiCompositionRatioView.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/ui/AiCompositionRatioView\n*L\n140#1:265,4\n214#1:269,4\n*E\n"})
/* loaded from: classes10.dex */
public final class AiCompositionRatioView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f14731a;
    public final boolean b;
    public final AnimatorSet c;
    public final ObjectAnimator d;
    public final ObjectAnimator e;
    public final ObjectAnimator f;
    public AiCompositionBackgroundView g;
    public float h;
    public int i;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiCompositionRatioView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final float getCornerRadiusResourceId() {
        if (this.b) {
            return getContext().getResources().getDimension(R$dimen.photo_editor_ai_composition_ratio_corner_radius_landscape);
        }
        return getContext().getResources().getDimension(R$dimen.photo_editor_ai_composition_ratio_corner_radius);
    }

    private final int getLayoutResourceId() {
        if (this.b) {
            return R$layout.photo_editor_ai_composition_ratio_view_landscape;
        }
        return R$layout.photo_editor_ai_composition_ratio_view;
    }

    private final int getTopMargin() {
        if (this.b) {
            return getContext().getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_ratio_top_margin_landscape);
        }
        return getContext().getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_ratio_top_margin);
    }

    /* access modifiers changed from: private */
    public static final void setRatioText$lambda$2(AiCompositionRatioView aiCompositionRatioView) {
        Intrinsics.checkNotNullParameter(aiCompositionRatioView, "this$0");
        AiCompositionBackgroundView aiCompositionBackgroundView = aiCompositionRatioView.g;
        if (aiCompositionBackgroundView != null) {
            ViewGroup.LayoutParams layoutParams = aiCompositionBackgroundView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = aiCompositionRatioView.f14731a.getWidth();
                aiCompositionBackgroundView.setLayoutParams(layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        AiCompositionBackgroundView aiCompositionBackgroundView2 = aiCompositionRatioView.g;
        if (aiCompositionBackgroundView2 != null) {
            int i = aiCompositionRatioView.i;
            float f = aiCompositionRatioView.h;
            aiCompositionBackgroundView2.c = i;
            aiCompositionBackgroundView2.b = f;
            aiCompositionBackgroundView2.invalidate();
        }
    }

    public final ObjectAnimator b(float f, float f2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", f, f2);
        ofFloat.setInterpolator(new COUIEaseInterpolator());
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }

    public final void c() {
        AnimatorSet animatorSet = this.c;
        if (animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        ObjectAnimator objectAnimator = this.d;
        objectAnimator.setDuration(200L);
        ObjectAnimator objectAnimator2 = this.f;
        objectAnimator2.setDuration(1000L);
        ObjectAnimator objectAnimator3 = this.e;
        objectAnimator3.setDuration(200L);
        animatorSet.playSequentially(objectAnimator, objectAnimator2, objectAnimator3);
        animatorSet.start();
    }

    public final void d(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "clipRect");
        if (!rectF.isEmpty() && rectF.width() > 0.0f && rectF.height() > 0.0f) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = ((int) rectF.top) + getTopMargin();
                marginLayoutParams.leftMargin = (int) rectF.left;
                ViewParent parent = getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                marginLayoutParams.rightMargin = ((ViewGroup) parent).getWidth() - ((int) rectF.right);
                setLayoutParams(marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.cancel();
    }

    public final void setRatioText(int i) {
        TextView textView = this.f14731a;
        textView.setText(i);
        textView.post(new b9(this, 5));
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiCompositionRatioView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AiCompositionRatioView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.AutoCloseable, android.content.res.TypedArray] */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AiCompositionRatioView(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.<init>(r4, r5, r6)
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            r3.c = r0
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            android.animation.ObjectAnimator r2 = r3.b(r0, r1)
            r3.d = r2
            android.animation.ObjectAnimator r2 = r3.b(r1, r0)
            r3.e = r2
            android.animation.ObjectAnimator r1 = r3.b(r1, r1)
            r3.f = r1
            r3.setAlpha(r0)
            int[] r0 = com.oplus.gallery.photoeditor.R$styleable.AiCompositionRatioView
            r1 = 0
            android.content.res.TypedArray r5 = r4.obtainStyledAttributes(r5, r0, r6, r1)
            int r6 = com.oplus.gallery.photoeditor.R$styleable.AiCompositionRatioView_isSmallLandscape     // Catch: all -> 0x0074
            boolean r6 = r5.getBoolean(r6, r1)     // Catch: all -> 0x0074
            r3.b = r6     // Catch: all -> 0x0074
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0074
            r6 = 0
            kotlin.jdk7.AutoCloseableKt.closeFinally(r5, r6)
            int r5 = r3.getLayoutResourceId()
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            r6 = 1
            r4.inflate(r5, r3, r6)
            int r4 = com.oplus.gallery.photoeditor.R$id.ai_composition_ratio_back_ground_view
            android.view.View r4 = r3.findViewById(r4)
            com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionBackgroundView r4 = (com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionBackgroundView) r4
            r3.g = r4
            float r4 = r3.getCornerRadiusResourceId()
            r3.h = r4
            android.content.Context r4 = r3.getContext()
            int r5 = com.oplus.gallery.photoeditor.R$color.photo_editor_ai_composition_ratio_bg_color
            int r4 = r4.getColor(r5)
            r3.i = r4
            int r4 = com.oplus.gallery.photoeditor.R$id.ai_composition_ratio_text
            android.view.View r4 = r3.findViewById(r4)
            java.lang.String r5 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r3.f14731a = r4
            return
        L_0x0074:
            r3 = move-exception
            throw r3     // Catch: all -> 0x0076
        L_0x0076:
            r4 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r5, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionRatioView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
