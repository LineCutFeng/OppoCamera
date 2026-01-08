package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import com.oplus.gallery.photoeditor.gl.widget.GLRootView;

/* compiled from: GLRootView.java */
/* loaded from: classes10.dex */
public final class tf8 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GLRootView f10323a;

    public tf8(GLRootView gLRootView) {
        this.f10323a = gLRootView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        GLRootView gLRootView = this.f10323a;
        if (gLRootView.D != null) {
            gLRootView.getViewTreeObserver().removeOnGlobalLayoutListener(gLRootView.D);
        }
        if ((gLRootView.j & 2) != 0) {
            gLRootView.requestRender();
        }
    }
}
