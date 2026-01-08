package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.framework.abilities.videoedit.data.VideoRatio;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportOliveInvoker.kt */
/* loaded from: classes11.dex */
public final class li7 extends gq1 {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f6779a;
    public final ch6 b;
    public final Lazy c = LazyKt.lazy(new a(this));
    public final Lazy d = LazyKt.lazy(new b(this));
    public final Lazy e = LazyKt.lazy(new c(this));
    public final vh6 f = new vh6(this, 1);

    /* compiled from: ExportOliveInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<EditorControlView> {
        final /* synthetic */ li7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(li7 li7) {
            super(0);
            this.this$0 = li7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditorControlView invoke() {
            EditorControlView editorControlView = (EditorControlView) this.this$0.f6779a.findViewById(R$id.main_control_view);
            editorControlView.setEditorEngine(this.this$0.b);
            return editorControlView;
        }
    }

    /* compiled from: ExportOliveInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<EditorPreviewView> {
        final /* synthetic */ li7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(li7 li7) {
            super(0);
            this.this$0 = li7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditorPreviewView invoke() {
            return (EditorPreviewView) this.this$0.f6779a.findViewById(R$id.engine_preview_layout);
        }
    }

    /* compiled from: ExportOliveInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<uh6> {
        final /* synthetic */ li7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(li7 li7) {
            super(0);
            this.this$0 = li7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final uh6 invoke() {
            li7 li7 = this.this$0;
            BaseActivity baseActivity = li7.f6779a;
            EditorControlView editorControlView = (EditorControlView) li7.c.getValue();
            Intrinsics.checkNotNullExpressionValue(editorControlView, "access$getControlBar(...)");
            return new uh6(baseActivity, editorControlView);
        }
    }

    public li7(BaseActivity baseActivity, ch6 ch6) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        this.f6779a = baseActivity;
        this.b = ch6;
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final ee6<?> j() {
        return (uh6) this.e.getValue();
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final boolean t() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final void v() {
        Lazy lazy = this.d;
        EditorPreviewView editorPreviewView = (EditorPreviewView) lazy.getValue();
        if (editorPreviewView != null) {
            editorPreviewView.addOnLayoutChangeListener(this.f);
        }
        ch6 ch6 = this.b;
        this.f6779a.runOnUiThread(new ki7(new VideoRatio(ch6.i, ch6.j), ((EditorPreviewView) lazy.getValue()).getWidth(), ((EditorPreviewView) lazy.getValue()).getHeight(), this));
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final void z() {
        EditorPreviewView editorPreviewView = (EditorPreviewView) this.d.getValue();
        if (editorPreviewView != null) {
            editorPreviewView.removeOnLayoutChangeListener(this.f);
        }
    }
}
