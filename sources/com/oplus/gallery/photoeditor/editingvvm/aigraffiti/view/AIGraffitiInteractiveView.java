package com.oplus.gallery.photoeditor.editingvvm.aigraffiti.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.annotation.AttrRes;
import com.coui.appcompat.button.COUIButton;
import com.oplus.gallery.photoeditor.R$id;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiInteractiveView.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u001b\u0010\r\u001a\u00020\b8FX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8FX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138FX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001a\u001a\u00020\u000e8FX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0019\u0010\u0011R$\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8F@FX\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aigraffiti/view/AIGraffitiInteractiveView;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "listener", "", "setOnTipsClickListener", "setOnGenerateButtonClickListener", "setOnAdjustmentBarClickListener", "Landroid/widget/ImageButton;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getAiGraffitiTipsButton", "()Landroid/widget/ImageButton;", "aiGraffitiTipsButton", "Landroid/view/View;", "b", "getAiGraffitiGenerateButtonView", "()Landroid/view/View;", "aiGraffitiGenerateButtonView", "Lcom/coui/appcompat/button/COUIButton;", "c", "getAiGraffitiGenerateButton", "()Lcom/coui/appcompat/button/COUIButton;", "aiGraffitiGenerateButton", "d", "getAiGraffitiAdjustmentBar", "aiGraffitiAdjustmentBar", "", "value", "isTipsButtonEnable", "()Z", "setTipsButtonEnable", "(Z)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AIGraffitiInteractiveView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14739a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    /* compiled from: AIGraffitiInteractiveView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<View> {
        final /* synthetic */ AIGraffitiInteractiveView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AIGraffitiInteractiveView aIGraffitiInteractiveView) {
            super(0);
            this.this$0 = aIGraffitiInteractiveView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.findViewById(R$id.editor_id_adjustment);
        }
    }

    /* compiled from: AIGraffitiInteractiveView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<COUIButton> {
        final /* synthetic */ AIGraffitiInteractiveView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AIGraffitiInteractiveView aIGraffitiInteractiveView) {
            super(0);
            this.this$0 = aIGraffitiInteractiveView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIButton invoke() {
            return (COUIButton) this.this$0.findViewById(R$id.btn_ai_graffiti);
        }
    }

    /* compiled from: AIGraffitiInteractiveView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<View> {
        final /* synthetic */ AIGraffitiInteractiveView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AIGraffitiInteractiveView aIGraffitiInteractiveView) {
            super(0);
            this.this$0 = aIGraffitiInteractiveView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.findViewById(R$id.btn_ai_graffiti_layout);
        }
    }

    /* compiled from: AIGraffitiInteractiveView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<ImageButton> {
        final /* synthetic */ AIGraffitiInteractiveView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AIGraffitiInteractiveView aIGraffitiInteractiveView) {
            super(0);
            this.this$0 = aIGraffitiInteractiveView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageButton invoke() {
            return (ImageButton) this.this$0.findViewById(R$id.ai_graffiti_tips_button);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIGraffitiInteractiveView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final View getAiGraffitiAdjustmentBar() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final COUIButton getAiGraffitiGenerateButton() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIButton) value;
    }

    public final View getAiGraffitiGenerateButtonView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final ImageButton getAiGraffitiTipsButton() {
        Object value = this.f14739a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageButton) value;
    }

    public final void setOnAdjustmentBarClickListener(View.OnClickListener onClickListener) {
        getAiGraffitiAdjustmentBar().setOnClickListener(onClickListener);
    }

    public final void setOnGenerateButtonClickListener(View.OnClickListener onClickListener) {
        getAiGraffitiGenerateButton().setOnClickListener(onClickListener);
    }

    public final void setOnTipsClickListener(View.OnClickListener onClickListener) {
        getAiGraffitiTipsButton().setOnClickListener(onClickListener);
    }

    public final void setTipsButtonEnable(boolean z) {
        getAiGraffitiTipsButton().setEnabled(z);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIGraffitiInteractiveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIGraffitiInteractiveView(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AIGraffitiInteractiveView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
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
            com.oplus.gallery.photoeditor.editingvvm.aigraffiti.view.AIGraffitiInteractiveView$d r3 = new com.oplus.gallery.photoeditor.editingvvm.aigraffiti.view.AIGraffitiInteractiveView$d
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.f14739a = r3
            com.oplus.gallery.photoeditor.editingvvm.aigraffiti.view.AIGraffitiInteractiveView$c r3 = new com.oplus.gallery.photoeditor.editingvvm.aigraffiti.view.AIGraffitiInteractiveView$c
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.b = r3
            com.oplus.gallery.photoeditor.editingvvm.aigraffiti.view.AIGraffitiInteractiveView$b r3 = new com.oplus.gallery.photoeditor.editingvvm.aigraffiti.view.AIGraffitiInteractiveView$b
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.c = r3
            com.oplus.gallery.photoeditor.editingvvm.aigraffiti.view.AIGraffitiInteractiveView$a r3 = new com.oplus.gallery.photoeditor.editingvvm.aigraffiti.view.AIGraffitiInteractiveView$a
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.d = r3
            boolean r3 = com.oplus.aiunit.vision.ogj.h(r2)
            if (r3 == 0) goto L_0x0048
            int r3 = com.oplus.gallery.photoeditor.R$layout.picture3d_editor_ai_graffiti_interactive_view_landscape
            goto L_0x004a
        L_0x0048:
            int r3 = com.oplus.gallery.photoeditor.R$layout.picture3d_editor_ai_graffiti_interactive_view
        L_0x004a:
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r2)
            r5 = 1
            r4.inflate(r3, r1, r5)
            com.coui.appcompat.button.COUIButton r1 = r1.getAiGraffitiGenerateButton()
            int r2 = com.oplus.aiunit.vision.vzl.b(r2)
            r1.setDrawableColor(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aigraffiti.view.AIGraffitiInteractiveView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
