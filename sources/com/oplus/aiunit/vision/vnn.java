package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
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

/* compiled from: WallpaperInvoker.kt */
/* loaded from: classes11.dex */
public final class vnn extends gq1 {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f11352a;
    public final ch6 b;
    public final Lazy c = LazyKt.lazy(new b(this));
    public final Lazy d = LazyKt.lazy(new a(this));
    public final Lazy e = LazyKt.lazy(new c(this));
    public final Lazy f = LazyKt.lazy(new d(this));
    public final tnn g = new tnn(this);

    /* compiled from: WallpaperInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<View> {
        final /* synthetic */ vnn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vnn vnn) {
            super(0);
            this.this$0 = vnn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.f11352a.findViewById(R$id.action_bar_done);
        }
    }

    /* compiled from: WallpaperInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<EditorControlView> {
        final /* synthetic */ vnn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(vnn vnn) {
            super(0);
            this.this$0 = vnn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditorControlView invoke() {
            EditorControlView editorControlView = (EditorControlView) this.this$0.f11352a.findViewById(R$id.main_control_view);
            editorControlView.setEditorEngine(this.this$0.b);
            return editorControlView;
        }
    }

    /* compiled from: WallpaperInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<EditorPreviewView> {
        final /* synthetic */ vnn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(vnn vnn) {
            super(0);
            this.this$0 = vnn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditorPreviewView invoke() {
            return (EditorPreviewView) this.this$0.f11352a.findViewById(R$id.engine_preview_layout);
        }
    }

    /* compiled from: WallpaperInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<sw6> {
        final /* synthetic */ vnn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(vnn vnn) {
            super(0);
            this.this$0 = vnn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final sw6 invoke() {
            rnn rnn = rnn.m;
            vnn vnn = this.this$0;
            BaseActivity baseActivity = vnn.f11352a;
            EditorControlView editorControlView = (EditorControlView) vnn.c.getValue();
            Intrinsics.checkNotNullExpressionValue(editorControlView, "access$getControlBar(...)");
            return new sw6(baseActivity, editorControlView, rnn != null ? rnn.b : 0, rnn != null ? rnn.c : 0);
        }
    }

    public vnn(BaseActivity baseActivity, ch6 ch6) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        this.f11352a = baseActivity;
        this.b = ch6;
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final ee6<?> j() {
        return (sw6) this.f.getValue();
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final boolean n(int i, int i2, Intent intent) {
        if (i == 255) {
            String str = snn.f10011a;
            BaseActivity baseActivity = this.f11352a;
            Intrinsics.checkNotNullParameter(baseActivity, "activity");
            Uri uri = snn.d;
            if (uri != null) {
                baseActivity.revokeUriPermission(uri, 1);
            }
            if (i2 == -1) {
                if (Intrinsics.areEqual((Object) null, "wallpaper")) {
                    baseActivity.setResult(-1);
                } else {
                    baseActivity.setResult(0);
                }
                baseActivity.finish();
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final boolean t() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final void v() {
        Lazy lazy = this.e;
        ((EditorPreviewView) lazy.getValue()).addOnLayoutChangeListener(this.g);
        ch6 ch6 = this.b;
        this.f11352a.runOnUiThread(new unn(new VideoRatio(ch6.i, ch6.j), ((EditorPreviewView) lazy.getValue()).getWidth(), ((EditorPreviewView) lazy.getValue()).getHeight(), this));
        ((View) this.d.getValue()).setAlpha(1.0f);
    }
}
