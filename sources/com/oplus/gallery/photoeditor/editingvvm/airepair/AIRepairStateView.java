package com.oplus.gallery.photoeditor.editingvvm.airepair;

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

/* compiled from: AIRepairStateView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0014R\u001b\u0010\t\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\f\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001b\u0010\u000f\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001b\u0010\u0012\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001b\u0010\u0015\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairStateView;", "Lcom/oplus/gallery/foundation/ui/widget/ProgressCapsuleStateView;", "", "getCancelTextColor", "", "s", "Lkotlin/Lazy;", "getDebluringText", "()Ljava/lang/String;", "debluringText", "t", "getDeRefreshText", "deRefreshText", "u", "getRecognizeText", "recognizeText", "v", "getDeglareingText", "deglareingText", "w", "getDeFogMongoText", "deFogMongoText", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AIRepairStateView extends ProgressCapsuleStateView {
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;

    /* compiled from: AIRepairStateView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AIRepairStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AIRepairStateView aIRepairStateView) {
            super(0);
            this.this$0 = aIRepairStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_doing_deFogMongo_v2);
        }
    }

    /* compiled from: AIRepairStateView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ AIRepairStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AIRepairStateView aIRepairStateView) {
            super(0);
            this.this$0 = aIRepairStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_doing_deReflection);
        }
    }

    /* compiled from: AIRepairStateView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ AIRepairStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AIRepairStateView aIRepairStateView) {
            super(0);
            this.this$0 = aIRepairStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_debluring);
        }
    }

    /* compiled from: AIRepairStateView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ AIRepairStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AIRepairStateView aIRepairStateView) {
            super(0);
            this.this$0 = aIRepairStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_deglare_v2);
        }
    }

    /* compiled from: AIRepairStateView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ AIRepairStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(AIRepairStateView aIRepairStateView) {
            super(0);
            this.this$0 = aIRepairStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture3d_editor_text_deReflection_recognizing);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIRepairStateView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String getDeFogMongoText() {
        return (String) this.w.getValue();
    }

    private final String getDeRefreshText() {
        return (String) this.t.getValue();
    }

    private final String getDebluringText() {
        return (String) this.s.getValue();
    }

    private final String getDeglareingText() {
        return (String) this.v.getValue();
    }

    private final String getRecognizeText() {
        return (String) this.u.getValue();
    }

    @Override // com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView
    public int getCancelTextColor() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return vzl.b(context);
    }

    public final void o() {
        String deFogMongoText = getDeFogMongoText();
        Intrinsics.checkNotNullExpressionValue(deFogMongoText, "<get-deFogMongoText>(...)");
        setLoadingText(deFogMongoText);
    }

    public final void p() {
        String deRefreshText = getDeRefreshText();
        Intrinsics.checkNotNullExpressionValue(deRefreshText, "<get-deRefreshText>(...)");
        setLoadingText(deRefreshText);
    }

    public final void q() {
        String debluringText = getDebluringText();
        Intrinsics.checkNotNullExpressionValue(debluringText, "<get-debluringText>(...)");
        setLoadingText(debluringText);
    }

    public final void r() {
        String deglareingText = getDeglareingText();
        Intrinsics.checkNotNullExpressionValue(deglareingText, "<get-deglareingText>(...)");
        setLoadingText(deglareingText);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIRepairStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        getTvActionNext().setVisibility(0);
        this.s = LazyKt.lazy(new c(this));
        this.t = LazyKt.lazy(new b(this));
        this.u = LazyKt.lazy(new e(this));
        this.v = LazyKt.lazy(new d(this));
        this.w = LazyKt.lazy(new a(this));
    }
}
