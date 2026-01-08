package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import androidx.core.os.BundleKt;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.videoedit.EditVideoData;
import com.oplus.gallery.framework.abilities.videoedit.data.VideoRatio;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RingtoneInvoker.kt */
/* loaded from: classes11.dex */
public final class e5j extends gq1 {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f3551a;
    public final ch6 b;
    public final Lazy c = LazyKt.lazy(new a(this));
    public final Lazy d = LazyKt.lazy(new b(this));
    public final Lazy e = LazyKt.lazy(new c(this));
    public final c5j f = new c5j(this, 0);

    /* compiled from: RingtoneInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<EditorControlView> {
        final /* synthetic */ e5j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e5j e5j) {
            super(0);
            this.this$0 = e5j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditorControlView invoke() {
            EditorControlView editorControlView = (EditorControlView) this.this$0.f3551a.findViewById(R$id.main_control_view);
            editorControlView.setEditorEngine(this.this$0.b);
            return editorControlView;
        }
    }

    /* compiled from: RingtoneInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<EditorPreviewView> {
        final /* synthetic */ e5j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(e5j e5j) {
            super(0);
            this.this$0 = e5j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditorPreviewView invoke() {
            return (EditorPreviewView) this.this$0.f3551a.findViewById(R$id.engine_preview_layout);
        }
    }

    /* compiled from: RingtoneInvoker.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<np6> {
        final /* synthetic */ e5j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(e5j e5j) {
            super(0);
            this.this$0 = e5j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final np6 invoke() {
            f5j f5j = f5j.c;
            e5j e5j = this.this$0;
            BaseActivity baseActivity = e5j.f3551a;
            EditorControlView editorControlView = (EditorControlView) e5j.c.getValue();
            Intrinsics.checkNotNullExpressionValue(editorControlView, "access$getControlBar(...)");
            Long l = null;
            Long valueOf = f5j != null ? Long.valueOf(f5j.f3999a) : null;
            if (f5j != null) {
                l = Long.valueOf(f5j.b);
            }
            return new np6(baseActivity, editorControlView, valueOf, l);
        }
    }

    public e5j(BaseActivity baseActivity, ch6 ch6) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        this.f3551a = baseActivity;
        this.b = ch6;
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final ee6<?> j() {
        return (np6) this.e.getValue();
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final void o(EditorActivity editorActivity, Intent intent) {
        Intrinsics.checkNotNullParameter(editorActivity, "activity");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        editorActivity.setResult(-1, intent);
        editorActivity.finish();
        editorActivity.overridePendingTransition(0, 0);
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final boolean s() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final void v() {
        EditorPreviewView editorPreviewView = (EditorPreviewView) this.d.getValue();
        if (editorPreviewView != null) {
            editorPreviewView.addOnLayoutChangeListener(this.f);
            ch6 ch6 = this.b;
            this.f3551a.runOnUiThread(new d5j(new VideoRatio(ch6.i, ch6.j), editorPreviewView.getWidth(), editorPreviewView.getHeight(), this));
        }
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final Intent x(Intent intent) {
        int i;
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Uri data = intent.getData();
        if (data == null) {
            return intent;
        }
        qlc g = fwb.g(data);
        String str = null;
        if (g == null) {
            kg8.e("RingtoneInvoker", "getMediaItem query local fail, start sync:" + data, null);
            e01.f().c(new Uri[]{data});
            g = fwb.g(data);
        }
        if (g == null) {
            return intent;
        }
        if (g.G() == 3) {
            i = 0;
        } else {
            i = 1;
        }
        kg8.e("RingtoneInvoker", "parseIntent uri:" + data + ", item:" + g, null);
        Object clone = intent.clone();
        Intrinsics.checkNotNull(clone, "null cannot be cast to non-null type android.content.Intent");
        Intent intent2 = (Intent) clone;
        Pair[] pairArr = new Pair[1];
        String uri = data.toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        int s = g.s();
        int R = g.R();
        int y = g.y();
        long x = g.x();
        lxb A = vlc.A(g);
        if (A != null) {
            str = A.F;
        }
        pairArr[0] = TuplesKt.to("edit_video_data", new EditVideoData(uri, s, R, y, i, 0, x, str, g.K(), g.H()));
        intent2.putExtras(BundleKt.bundleOf(pairArr));
        return intent2;
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final void z() {
        EditorPreviewView editorPreviewView = (EditorPreviewView) this.d.getValue();
        if (editorPreviewView != null) {
            editorPreviewView.removeOnLayoutChangeListener(this.f);
        }
    }
}
