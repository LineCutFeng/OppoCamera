package com.oplus.gallery.photoeditor.editingvvm.aigraffiti;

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

/* compiled from: AIGraffitiStateView.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u001b\u0010\r\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiStateView;", "Lcom/oplus/gallery/foundation/ui/widget/ProgressCapsuleStateView;", "", "getCancelTextColor", "", "show", "", "setCancelBntShowOrHide", "", "s", "Lkotlin/Lazy;", "getCompletingTitle", "()Ljava/lang/String;", "completingTitle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIGraffitiStateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIGraffitiStateView.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiStateView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,87:1\n262#2,2:88\n262#2,2:90\n*S KotlinDebug\n*F\n+ 1 AIGraffitiStateView.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiStateView\n*L\n60#1:88,2\n77#1:90,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AIGraffitiStateView extends ProgressCapsuleStateView {
    public final Lazy s;

    /* compiled from: AIGraffitiStateView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AIGraffitiStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AIGraffitiStateView aIGraffitiStateView) {
            super(0);
            this.this$0 = aIGraffitiStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_ai_graffiti_generate);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIGraffitiStateView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String getCompletingTitle() {
        return (String) this.s.getValue();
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

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setCancelBntShowOrHide(true);
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public void setCancelBntShowOrHide(boolean z) {
        super.setCancelBntShowOrHide(z);
        n(true);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIGraffitiStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.s = LazyKt.lazy(new a(this));
    }
}
