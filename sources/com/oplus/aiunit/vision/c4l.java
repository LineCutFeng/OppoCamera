package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import com.oplus.gallery.pictureeditorpage.BasePictureFragment;
import com.oplus.gallery.pictureeditorpage.gl.widget.GLSplitMenu;

/* compiled from: SplitMenuManager.java */
/* loaded from: classes10.dex */
public final class c4l implements oma {

    /* renamed from: a  reason: collision with root package name */
    public final GLSplitMenu f2643a;
    public final View b;

    public c4l(BasePictureFragment basePictureFragment, GLSplitMenu gLSplitMenu) {
        this.f2643a = gLSplitMenu;
        basePictureFragment.v0().getResources();
        View decorView = basePictureFragment.r0().getWindow().getDecorView();
        this.b = decorView;
        decorView.getWindowVisibleDisplayFrame(new Rect());
        synchronized (gLSplitMenu.m) {
        }
    }

    @Override // com.oplus.aiunit.vision.oma
    public final void a(int i) {
        int i2;
        GLSplitMenu gLSplitMenu = this.f2643a;
        if (gLSplitMenu.r() != i) {
            if (i == 0) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            gLSplitMenu.K(i2);
        }
    }

    @Override // com.oplus.aiunit.vision.oma
    public final GLSplitMenu b() {
        return this.f2643a;
    }

    @Override // com.oplus.aiunit.vision.oma
    public final boolean c() {
        return false;
    }
}
