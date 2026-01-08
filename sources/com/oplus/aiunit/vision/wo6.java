package com.oplus.aiunit.vision;

import android.graphics.Point;
import android.util.Size;
import android.view.ViewGroup;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.widget.EditorPipEditRectView;

/* compiled from: EditorPreviewView.java */
/* loaded from: classes11.dex */
public final class wo6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorPreviewView f11797a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public wo6(EditorPreviewView editorPreviewView, Size size) {
        this.f11797a = editorPreviewView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorPreviewView editorPreviewView = this.f11797a;
        int i = editorPreviewView.j;
        int width = editorPreviewView.getWidth();
        int height = editorPreviewView.getHeight();
        ViewGroup.LayoutParams layoutParams = editorPreviewView.i.getLayoutParams();
        Point point = new Point(width, height);
        StringBuilder sb = new StringBuilder("setPreviewViewAspectRatioAnimating, size:");
        sb.append(point.x);
        sb.append("x");
        d3c.a(sb, point.y, "EditorPreviewView", null);
        int i2 = point.x;
        int i3 = point.y;
        layoutParams.width = i2;
        layoutParams.height = i3;
        editorPreviewView.i.setLayoutParams(layoutParams);
        editorPreviewView.q.v();
        EditorPipEditRectView editorPipEditRectView = editorPreviewView.f;
        editorPipEditRectView.o = i2;
        editorPipEditRectView.p = i3;
        editorPipEditRectView.l = null;
        editorPipEditRectView.invalidate();
    }
}
