package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.widget.EditorPipEditRectView;

/* compiled from: EditorPipEditRectView.java */
/* loaded from: classes11.dex */
public final class co6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorPipEditRectView f2923a;

    public co6(EditorPipEditRectView editorPipEditRectView) {
        this.f2923a = editorPipEditRectView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorPipEditRectView editorPipEditRectView = this.f2923a;
        editorPipEditRectView.j.set(editorPipEditRectView.c, editorPipEditRectView.d);
        editorPipEditRectView.a(editorPipEditRectView.i, editorPipEditRectView.j);
        editorPipEditRectView.i.set(editorPipEditRectView.c, editorPipEditRectView.d);
    }
}
