package com.oplus.gallery.photoeditor.editingvvm.eliminate.view;

import android.content.Context;
import android.util.AttributeSet;
import com.oplus.aiunit.vision.vzl;
import com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EliminateStateView.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u001b\u0010\r\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0010\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateStateView;", "Lcom/oplus/gallery/foundation/ui/widget/ProgressCapsuleStateView;", "", "getCancelTextColor", "", "show", "", "setCancelBntShowOrHide", "", "s", "Lkotlin/Lazy;", "getCompletingTitle", "()Ljava/lang/String;", "completingTitle", "t", "getOneKeyEliminatePasserbyTitle", "oneKeyEliminatePasserbyTitle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEliminateStateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateStateView.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateStateView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,156:1\n262#2,2:157\n262#2,2:159\n262#2,2:161\n262#2,2:163\n*S KotlinDebug\n*F\n+ 1 EliminateStateView.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateStateView\n*L\n61#1:157,2\n110#1:159,2\n130#1:161,2\n146#1:163,2\n*E\n"})
/* loaded from: classes10.dex */
public final class EliminateStateView extends ProgressCapsuleStateView {
    public final Lazy s;
    public final Lazy t;

    /* compiled from: EliminateStateView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ EliminateStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EliminateStateView eliminateStateView) {
            super(0);
            this.this$0 = eliminateStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_eliminate_interactive_eliminating);
        }
    }

    /* compiled from: EliminateStateView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ EliminateStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EliminateStateView eliminateStateView) {
            super(0);
            this.this$0 = eliminateStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_eliminate_eliminate_all_passerby);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EliminateStateView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String getCompletingTitle() {
        return (String) this.s.getValue();
    }

    private final String getOneKeyEliminatePasserbyTitle() {
        return (String) this.t.getValue();
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public final String f() {
        String completingTitle = getCompletingTitle();
        Intrinsics.checkNotNullExpressionValue(completingTitle, "<get-completingTitle>(...)");
        return completingTitle;
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public int getCancelTextColor() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return vzl.b(context);
    }

    public final void o() {
        getLoadingView().setVisibility(0);
        getAnimationEndView().setVisibility(8);
        if (!getLoadingView().isAnimating()) {
            getLoadingView().playAnimation();
        }
        getTvActionNext().setVisibility(0);
        getTvActionNext().setText(com.oplus.gallery.basebiz.R$string.common_cancel);
        getTvTitle().getLayoutParams().width = 0;
        n(true);
        getTvTitle().resetButtonState();
        i(0, 2000);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setCancelBntShowOrHide(true);
    }

    public final void p() {
        getTvActionNext().setVisibility(0);
        getTvTitle().getLayoutParams().width = 0;
        getTvTitle().resetButtonState();
        String string = getContext().getString(R$string.picture3d_editor_text_eliminate_recognize_has_passerby);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setText(string);
        getTvActionNext().setText(getOneKeyEliminatePasserbyTitle());
        j();
        getLoadingView().cancelAnimation();
        getLoadingView().setVisibility(8);
        getAnimationEndView().setVisibility(0);
    }

    public final void q() {
        String string = getResources().getString(R$string.picture3d_editor_text_eliminate_interactive_recognizing_image_content);
        Intrinsics.checkNotNull(string);
        setLoadingText(string);
        getTvActionNext().setText(com.oplus.gallery.basebiz.R$string.common_cancel);
        getTvActionNext().setVisibility(0);
    }

    public final void r() {
        getTvActionNext().setVisibility(8);
        getTvActionNext().setText("");
        getTvTitle().getLayoutParams().width = 0;
        getTvTitle().resetButtonState();
        String string = getContext().getString(R$string.picture3d_editor_text_eliminate_recognize_no_passerby);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setText(string);
        j();
        getLoadingView().cancelAnimation();
        getLoadingView().setVisibility(8);
        getAnimationEndView().setVisibility(0);
    }

    public final boolean s() {
        return Intrinsics.areEqual(getTvActionNext().getText(), getOneKeyEliminatePasserbyTitle());
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public void setCancelBntShowOrHide(boolean z) {
        super.setCancelBntShowOrHide(z);
        n(true);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EliminateStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.s = LazyKt.lazy(new a(this));
        this.t = LazyKt.lazy(new b(this));
    }
}
