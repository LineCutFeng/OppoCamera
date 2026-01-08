package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.heytap.addon.screenshot.OplusLongshotCustomController;
import com.oplus.aiunit.vision.ohe;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GLView.java */
/* loaded from: classes10.dex */
public class hg8 implements ohe.a {
    public hg8 b;
    public com.oplus.gallery.photoeditor.gl.widget.a g;
    public ArrayList<hg8> h;
    public hg8 i;

    /* renamed from: a  reason: collision with root package name */
    public final Rect f5052a = new Rect();
    public int c = 0;
    public int d = 0;
    public final Context e = zt4.f13129a;
    public final ohe f = new ohe(this);
    public int j = 0;
    public int k = -1;
    public int l = -1;

    /* compiled from: GLView.java */
    /* loaded from: classes10.dex */
    public interface a {
        void E0(hg8 hg8);

        void R0(hg8 hg8);
    }

    public hg8() {
        new Rect();
    }

    public static boolean e(MotionEvent motionEvent, int i, int i2, hg8 hg8, boolean z) {
        Rect rect = hg8.f5052a;
        int i3 = rect.left;
        int i4 = rect.top;
        if (z && !rect.contains(i, i2)) {
            return false;
        }
        motionEvent.offsetLocation((float) (-i3), (float) (-i4));
        if (hg8.b(motionEvent)) {
            motionEvent.offsetLocation((float) i3, (float) i4);
            return true;
        }
        motionEvent.offsetLocation((float) i3, (float) i4);
        return false;
    }

    public boolean C(MotionEvent motionEvent) {
        return false;
    }

    public final void D(int i) {
        int l = l();
        for (int i2 = 0; i2 < l; i2++) {
            hg8 k = k(i2);
            if (k != null && k.r() == 0) {
                k.D(i);
            }
        }
    }

    public final void E() {
        ArrayList<hg8> arrayList = this.h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                F(this.h.get(i));
            }
            this.h.clear();
        }
    }

    public final void F(hg8 hg8) {
        if (this.i == hg8) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            b(obtain);
            obtain.recycle();
        }
        hg8.y();
        hg8.b = null;
    }

    public void G(uf8 uf8) {
        H(uf8);
        int l = l();
        for (int i = 0; i < l; i++) {
            hg8 k = k(i);
            if (k != null && k.r() == 0) {
                Rect rect = k.f5052a;
                int i2 = rect.left + 0;
                int i3 = rect.top + 0;
                uf8.e((float) i2, (float) i3);
                k.G(uf8);
                uf8.e((float) (-i2), (float) (-i3));
            }
        }
    }

    public final void I() {
        this.j |= 4;
        this.l = -1;
        this.k = -1;
        hg8 hg8 = this.b;
        if (hg8 != null) {
            hg8.I();
            return;
        }
        com.oplus.gallery.photoeditor.gl.widget.a aVar = this.g;
        if (aVar != null) {
            aVar.j();
        }
    }

    public final void K(int i) {
        if (i != r()) {
            if (i == 0) {
                this.j &= -2;
            } else {
                this.j |= 1;
            }
            D(i);
            t();
        }
    }

    public final void L() {
        com.oplus.gallery.photoeditor.gl.widget.a aVar = this.g;
        if (aVar != null) {
            aVar.e();
        }
    }

    public final void a(hg8 hg8) {
        if (hg8.b == null) {
            if (this.h == null) {
                this.h = new ArrayList<>();
            }
            this.h.add(hg8);
            hg8.b = this;
            com.oplus.gallery.photoeditor.gl.widget.a aVar = this.g;
            if (aVar != null) {
                hg8.x(aVar);
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    public boolean b(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        hg8 hg8 = this.i;
        if (hg8 != null) {
            if (action == 0) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                e(obtain, x, y, this.i, false);
                this.i = null;
            } else {
                e(motionEvent, x, y, hg8, false);
                if (action == 3 || action == 1) {
                    this.i = null;
                }
                return true;
            }
        }
        if (action == 0) {
            for (int l = l() - 1; l >= 0; l--) {
                hg8 k = k(l);
                if (k != null && k.r() == 0 && e(motionEvent, x, y, k, true)) {
                    this.i = k;
                    return true;
                }
            }
        }
        return C(motionEvent);
    }

    public final boolean f(ohe.b bVar) {
        ohe ohe = this.f;
        ohe.getClass();
        Intrinsics.checkNotNullParameter(bVar, "info");
        if (!((OplusLongshotCustomController) ohe.b.getValue()).findInfo(bVar.f8058a)) {
            return false;
        }
        ArrayList<hg8> arrayList = this.h;
        if (arrayList == null) {
            return true;
        }
        Iterator<hg8> it = arrayList.iterator();
        while (it.hasNext()) {
            hg8 next = it.next();
            if (!(next == null || next.b == null)) {
                next.f(bVar);
            }
        }
        return true;
    }

    public final void h() {
        this.j |= 8;
        this.l = -1;
        this.k = -1;
        hg8 hg8 = this.b;
        if (hg8 != null) {
            hg8.h();
            return;
        }
        com.oplus.gallery.photoeditor.gl.widget.a aVar = this.g;
        if (aVar != null) {
            aVar.j();
        }
    }

    public final hg8 k(int i) {
        ArrayList<hg8> arrayList = this.h;
        if (arrayList == null) {
            throw new ArrayIndexOutOfBoundsException(i);
        } else if (arrayList.isEmpty()) {
            return null;
        } else {
            return this.h.get(i);
        }
    }

    public final int l() {
        ArrayList<hg8> arrayList = this.h;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final int p() {
        Rect rect = this.f5052a;
        return rect.bottom - rect.top;
    }

    public int q() {
        return -1;
    }

    public final int r() {
        if ((this.j & 1) == 0) {
            return 0;
        }
        return 1;
    }

    public final int s() {
        Rect rect = this.f5052a;
        return rect.right - rect.left;
    }

    public final void t() {
        com.oplus.gallery.photoeditor.gl.widget.a aVar = this.g;
        if (aVar != null) {
            aVar.requestRender();
        }
    }

    public final void u(int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        int i5 = i3 - i;
        Rect rect = this.f5052a;
        if (i5 == rect.right - rect.left && i4 - i2 == rect.bottom - rect.top) {
            z = false;
        } else {
            z = true;
        }
        rect.set(i, i2, i3, i4);
        int i6 = this.j & -5;
        this.j = i6;
        if ((i6 & 8) == 8) {
            this.j = i6 & -9;
            z2 = true;
        } else {
            z2 = z;
        }
        z(z2, i, i2, i3, i4);
    }

    public final void v() {
        com.oplus.gallery.photoeditor.gl.widget.a aVar = this.g;
        if (aVar != null) {
            aVar.g();
        }
    }

    public final void w(int i, int i2) {
        if (i != this.k || i2 != this.l || (this.j & 4) != 0) {
            this.k = i;
            this.l = i2;
            this.j &= -3;
            A(i, i2);
            if ((this.j & 2) == 0) {
                throw new IllegalStateException(getClass().getName().concat(" should call setMeasuredSize() in onMeasure()"));
            }
        }
    }

    public final void x(com.oplus.gallery.photoeditor.gl.widget.a aVar) {
        this.g = aVar;
        int l = l();
        for (int i = 0; i < l; i++) {
            hg8 k = k(i);
            if (k != null) {
                k.x(aVar);
            }
        }
    }

    public final void y() {
        int l = l();
        for (int i = 0; i < l; i++) {
            hg8 k = k(i);
            if (k != null) {
                k.y();
            }
        }
        this.g = null;
    }

    public void B() {
    }

    public void H(uf8 uf8) {
    }

    public void J(boolean z) {
    }

    public void A(int i, int i2) {
    }

    public void z(boolean z, int i, int i2, int i3, int i4) {
    }
}
