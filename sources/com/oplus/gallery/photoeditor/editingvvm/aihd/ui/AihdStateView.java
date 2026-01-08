package com.oplus.gallery.photoeditor.editingvvm.aihd.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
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

/* compiled from: AihdStateView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0014R\u001b\u0010\t\u001a\u00020\u00048FX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\f\u001a\u00020\u00048FX\u0002¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001b\u0010\u000f\u001a\u00020\u00048FX\u0002¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001b\u0010\u0012\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aihd/ui/AihdStateView;", "Lcom/oplus/gallery/foundation/ui/widget/ProgressCapsuleStateView;", "", "getCancelTextColor", "", "s", "Lkotlin/Lazy;", "getCommonError", "()Ljava/lang/String;", "commonError", "t", "getNoNetWork", "noNetWork", "u", "getTimeout", RequestParamConstant.PARAM_KEY_TIME_OUT, "v", "getCompletingTitle", "completingTitle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAihdStateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AihdStateView.kt\ncom/oplus/gallery/photoeditor/editingvvm/aihd/ui/AihdStateView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,115:1\n262#2,2:116\n262#2,2:118\n*S KotlinDebug\n*F\n+ 1 AihdStateView.kt\ncom/oplus/gallery/photoeditor/editingvvm/aihd/ui/AihdStateView\n*L\n68#1:116,2\n95#1:118,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AihdStateView extends ProgressCapsuleStateView {
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;

    /* compiled from: AihdStateView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AihdStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AihdStateView aihdStateView) {
            super(0);
            this.this$0 = aihdStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string = this.this$0.getResources().getString(R$string.picture3d_photo_editor_aihd_optimize_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: AihdStateView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ AihdStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AihdStateView aihdStateView) {
            super(0);
            this.this$0 = aihdStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.picture_editor_aihd_progress_clarity_text_percent);
        }
    }

    /* compiled from: AihdStateView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ AihdStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AihdStateView aihdStateView) {
            super(0);
            this.this$0 = aihdStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string = this.this$0.getResources().getString(com.oplus.gallery.basebiz.R$string.common_network_disconnected);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: AihdStateView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ AihdStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AihdStateView aihdStateView) {
            super(0);
            this.this$0 = aihdStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string = this.this$0.getResources().getString(R$string.picture_editor_aihd_optimization_timeout);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AihdStateView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String getCompletingTitle() {
        return (String) this.v.getValue();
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

    public final String getCommonError() {
        return (String) this.s.getValue();
    }

    public final String getNoNetWork() {
        return (String) this.t.getValue();
    }

    public final String getTimeout() {
        return (String) this.u.getValue();
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setCancelBntShowOrHide(true);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AihdStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.s = LazyKt.lazy(new a(this));
        this.t = LazyKt.lazy(new c(this));
        this.u = LazyKt.lazy(new d(this));
        this.v = LazyKt.lazy(new b(this));
    }
}
