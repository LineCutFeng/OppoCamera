package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;

/* compiled from: EditorPreviewView.java */
/* loaded from: classes11.dex */
public final class xo6 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorPreviewView f12208a;

    public xo6(EditorPreviewView editorPreviewView) {
        this.f12208a = editorPreviewView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        StringBuilder sb = new StringBuilder("setPreviewViewAspectRatio mNeedStopPlayer:");
        EditorPreviewView editorPreviewView = this.f12208a;
        al2.b(sb, editorPreviewView.y, "EditorPreviewView", 3);
        ch6 ch6 = editorPreviewView.q;
        if (ch6 != null && ch6.J()) {
            editorPreviewView.q.n0();
        }
        editorPreviewView.post(new f53(this, 8));
        view.removeOnLayoutChangeListener(this);
    }
}
