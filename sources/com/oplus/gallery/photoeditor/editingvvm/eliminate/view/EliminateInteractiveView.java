package com.oplus.gallery.photoeditor.editingvvm.eliminate.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.StringRes;
import com.coui.appcompat.cardview.COUICardView;
import com.oplus.aiunit.vision.b17;
import com.oplus.aiunit.vision.c17;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.vx0;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EliminateInteractiveView.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR#\u0010\u0011\u001a\n \r*\u0004\u0018\u00010\f0\f8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0016\u001a\n \r*\u0004\u0018\u00010\u00120\u00128BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178F@FX\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateInteractiveView;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "listener", "", "setOnTipsClickListener", "Landroid/widget/ImageButton;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getEliminateTipsButton", "()Landroid/widget/ImageButton;", "eliminateTipsButton", "Lcom/oplus/gallery/standard_lib/ui/SuitableSizeTextView;", "kotlin.jvm.PlatformType", "b", "getEliminateTipsTextView", "()Lcom/oplus/gallery/standard_lib/ui/SuitableSizeTextView;", "eliminateTipsTextView", "Lcom/coui/appcompat/cardview/COUICardView;", "c", "getEliminateTipsCardView", "()Lcom/coui/appcompat/cardview/COUICardView;", "eliminateTipsCardView", "", "value", "isTipsButtonEnable", "()Z", "setTipsButtonEnable", "(Z)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEliminateInteractiveView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateInteractiveView.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateInteractiveView\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,168:1\n43#2:169\n95#2,14:170\n32#2:184\n95#2,14:185\n260#3:199\n*S KotlinDebug\n*F\n+ 1 EliminateInteractiveView.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateInteractiveView\n*L\n107#1:169\n107#1:170,14\n108#1:184\n108#1:185,14\n121#1:199\n*E\n"})
/* loaded from: classes10.dex */
public final class EliminateInteractiveView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14810a;
    public final Lazy b;
    public final Lazy c;
    public boolean d;
    public AnimatorSet e;

    /* compiled from: EliminateInteractiveView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ImageButton> {
        final /* synthetic */ EliminateInteractiveView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EliminateInteractiveView eliminateInteractiveView) {
            super(0);
            this.this$0 = eliminateInteractiveView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageButton invoke() {
            return (ImageButton) this.this$0.findViewById(R$id.eliminate_tips_button);
        }
    }

    /* compiled from: EliminateInteractiveView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<COUICardView> {
        final /* synthetic */ EliminateInteractiveView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EliminateInteractiveView eliminateInteractiveView) {
            super(0);
            this.this$0 = eliminateInteractiveView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUICardView invoke() {
            return (COUICardView) this.this$0.findViewById(R$id.eliminate_tips_card_view);
        }
    }

    /* compiled from: EliminateInteractiveView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<SuitableSizeTextView> {
        final /* synthetic */ EliminateInteractiveView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EliminateInteractiveView eliminateInteractiveView) {
            super(0);
            this.this$0 = eliminateInteractiveView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SuitableSizeTextView invoke() {
            return (SuitableSizeTextView) this.this$0.findViewById(R$id.eliminate_tips_tv);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EliminateInteractiveView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final COUICardView getEliminateTipsCardView() {
        return (COUICardView) this.c.getValue();
    }

    private final SuitableSizeTextView getEliminateTipsTextView() {
        return (SuitableSizeTextView) this.b.getValue();
    }

    public final void a() {
        boolean z;
        AnimatorSet animatorSet;
        COUICardView eliminateTipsCardView = getEliminateTipsCardView();
        Intrinsics.checkNotNullExpressionValue(eliminateTipsCardView, "<get-eliminateTipsCardView>(...)");
        boolean z2 = true;
        if (eliminateTipsCardView.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AnimatorSet animatorSet2 = this.e;
            if (animatorSet2 == null || !animatorSet2.isRunning()) {
                z2 = false;
            }
            if (z2 && (animatorSet = this.e) != null) {
                animatorSet.cancel();
            }
            nd6.a(getEliminateTipsCardView(), false, 300, vx0.c, 0).start();
        }
    }

    public final void b(@StringRes int i) {
        boolean z;
        String string = getContext().getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!this.d) {
            if (i == R$string.picture3d_editor_text_eliminate_interactive_suggestion_move) {
                z = true;
            } else {
                z = false;
            }
            this.d = z;
            COUICardView eliminateTipsCardView = getEliminateTipsCardView();
            getEliminateTipsTextView().setText(string);
            Intrinsics.checkNotNull(eliminateTipsCardView);
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(eliminateTipsCardView, View.SCALE_X, 1.2f, 1.0f);
            ofFloat.setDuration(500L);
            PathInterpolator pathInterpolator = vx0.b;
            ofFloat.setInterpolator(pathInterpolator);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(eliminateTipsCardView, View.SCALE_Y, 1.2f, 1.0f);
            ofFloat2.setDuration(500L);
            ofFloat2.setInterpolator(pathInterpolator);
            PathInterpolator pathInterpolator2 = vx0.c;
            animatorSet.playTogether(ofFloat, ofFloat2, nd6.a(eliminateTipsCardView, true, 500, pathInterpolator2, 0));
            ObjectAnimator a2 = nd6.a(eliminateTipsCardView, false, 300, pathInterpolator2, 3000);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playSequentially(animatorSet, a2);
            animatorSet2.addListener(new c17(eliminateTipsCardView));
            animatorSet2.addListener(new b17(eliminateTipsCardView));
            if (animatorSet2.isRunning()) {
                animatorSet2.cancel();
            }
            animatorSet2.start();
            this.e = animatorSet2;
        }
    }

    public final ImageButton getEliminateTipsButton() {
        Object value = this.f14810a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageButton) value;
    }

    public final void setOnTipsClickListener(View.OnClickListener onClickListener) {
        getEliminateTipsButton().setOnClickListener(onClickListener);
    }

    public final void setTipsButtonEnable(boolean z) {
        getEliminateTipsButton().setEnabled(z);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EliminateInteractiveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EliminateInteractiveView(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public EliminateInteractiveView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateInteractiveView$a r3 = new com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateInteractiveView$a
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.f14810a = r3
            com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateInteractiveView$c r3 = new com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateInteractiveView$c
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.b = r3
            com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateInteractiveView$b r3 = new com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateInteractiveView$b
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.c = r3
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            int r3 = com.oplus.gallery.photoeditor.R$layout.picture3d_editor_eliminate_interactive_view
            r4 = 1
            r2.inflate(r3, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateInteractiveView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
