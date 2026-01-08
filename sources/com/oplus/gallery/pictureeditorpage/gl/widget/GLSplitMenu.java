package com.oplus.gallery.pictureeditorpage.gl.widget;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.oplus.aiunit.vision.aea;
import com.oplus.aiunit.vision.cyi;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.hg8;
import com.oplus.aiunit.vision.jg8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kl4;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.m8h;
import com.oplus.aiunit.vision.mf8;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.pnb;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.rjd;
import com.oplus.aiunit.vision.uf8;
import com.oplus.aiunit.vision.vf8;
import com.oplus.aiunit.vision.vgd;
import com.oplus.aiunit.vision.vx0;
import com.oplus.aiunit.vision.y28;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.pictureeditorpage.BasePictureFragment;
import com.support.appcompat.R$drawable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class GLSplitMenu extends hg8 {
    public static final int O;
    public cyi A;
    public hg8.a B;
    public final jg8 C;
    public final int H;
    public final BaseActivity n;
    public final q8h o;
    public Rect t;
    public vf8 w;
    public kl4 x;
    public y28 y;
    public y28 z;
    public final Object m = new Object();
    public int p = -1;
    public int q = -1;
    public int r = 0;
    public float s = 1.0f;
    public boolean u = false;
    public boolean v = false;
    public final ArrayList<vf8> D = new ArrayList<>();
    public final ArrayList<vf8> E = new ArrayList<>();
    public final ArrayList<vf8> F = new ArrayList<>();
    public boolean G = false;

    /* loaded from: classes10.dex */
    public enum TextureType {
        TYPE_COLOR,
        TYPE_DRAWABLE,
        TYPE_NINE_PATCH
    }

    /* loaded from: classes10.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15323a;

        static {
            int[] iArr = new int[TextureType.values().length];
            f15323a = iArr;
            try {
                iArr[TextureType.TYPE_COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15323a[TextureType.TYPE_DRAWABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15323a[TextureType.TYPE_NINE_PATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        float f;
        if (ValueAnimator.areAnimatorsEnabled()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        O = (int) (f * 60.0f);
    }

    public GLSplitMenu(BasePictureFragment basePictureFragment) {
        int i;
        this.H = 0;
        this.o = basePictureFragment;
        BaseActivity r0 = basePictureFragment.r0();
        this.n = r0;
        this.C = new jg8(r0);
        S(R$drawable.coui_activity_title_bar, TextureType.TYPE_NINE_PATCH);
        this.H = r0.getColor(R$color.picture3d_split_menu_bg_color);
        int i2 = m8h.f7080a;
        if (ps7.f()) {
            i = R$color.picture3d_photo_split_background_gray_color;
        } else {
            i = R$color.picture3d_photo_split_background_black_color;
        }
        r0.getColor(i);
        kg8.e("GLSplitMenu", "new GLSplitMenu", null);
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void A(int i, int i2) {
        ArrayList<vf8> arrayList;
        ArrayList<vf8> arrayList2;
        this.j |= 2;
        this.c = i;
        this.d = i2;
        int F = this.c - this.o.r0().F(true);
        int i3 = this.C.f;
        synchronized (this.m) {
            arrayList = this.D;
        }
        int i4 = F - (i3 * 2);
        P(i4, arrayList);
        synchronized (this.m) {
            arrayList2 = this.E;
        }
        P(i4, arrayList2);
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void G(uf8 uf8) {
        boolean z;
        boolean z2;
        cyi cyi;
        int i = 0;
        if (r() == 1) {
            SystemBarController.Impl impl = this.o.r0().f13991a.f14016a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "getNaviBarColor");
            Window window = systemBarController.f14020a;
            if (window != null) {
                i = window.getNavigationBarColor();
            }
            if (i != 0) {
                int h1 = this.o.h1();
                Rect rect = this.f5052a;
                uf8.L((float) rect.left, (float) (rect.bottom - h1), (float) rect.width(), (float) h1, lm5.a(this.H, this.n));
                return;
            }
            return;
        }
        if (this.v) {
            long uptimeMillis = SystemClock.uptimeMillis();
            boolean a2 = vx0.a(this.y, uptimeMillis);
            y28 y28 = this.y;
            if (y28 != null && y28.b()) {
                this.s = this.y.h;
            }
            y28 y282 = this.y;
            if (y282 != null && !y282.b()) {
                this.y = null;
                this.s = 0.0f;
            }
            boolean a3 = vx0.a(this.z, uptimeMillis);
            y28 y283 = this.z;
            if (y283 != null && y283.b()) {
                this.s = this.z.h;
            }
            y28 y284 = this.z;
            if (y284 != null && !y284.b()) {
                this.z = null;
                this.s = 1.0f;
            }
            z2 = a2;
            z = a3;
        } else {
            this.s = 1.0f;
            z2 = false;
            z = false;
        }
        uf8.l(-1);
        int i2 = this.C.e;
        int i1 = this.o.r0().i1(false);
        Rect rect2 = this.f5052a;
        int i3 = (rect2.bottom - i1) - i2;
        int i4 = i1 + i2;
        cyi cyi2 = this.A;
        if (cyi2 != null) {
            cyi2.l(uf8, rect2.left, i3, rect2.width(), i4);
        } else {
            kl4 kl4 = this.x;
            if (kl4 != null) {
                uf8.L((float) rect2.left, (float) i3, (float) rect2.width(), (float) i4, kl4.f6367a);
            }
        }
        if (this.x == null && ((cyi = this.A) == null || !cyi.h())) {
            kg8.K("GLSplitMenu", "mDrawableBackground is null or not loaded, set default background. mDrawableBackground = " + this.A, null);
            this.r = -1;
            if (this.n.getResources().getConfiguration().orientation == 1) {
                i = 1;
            }
            if (i != 0 || this.o.z1()) {
                S(com.oplus.gallery.photoeditor.R$drawable.picture3d_split_menu_view_bg, TextureType.TYPE_NINE_PATCH);
            } else {
                S(com.oplus.gallery.photoeditor.R$drawable.picture3d_photo_page_split_menu_bg_landscape, TextureType.TYPE_NINE_PATCH);
            }
        }
        uf8.U(this.s);
        if (!this.u) {
            uf8.l(4);
            Rect rect3 = this.f5052a;
            int i5 = rect3.left;
            int i6 = rect3.top;
            uf8.u(i5, i6, rect3.right, this.C.e + i6);
            synchronized (this.m) {
                try {
                    Iterator<vf8> it = this.D.iterator();
                    while (it.hasNext()) {
                        it.next().G(uf8);
                    }
                    Iterator<vf8> it2 = this.E.iterator();
                    while (it2.hasNext()) {
                        it2.next().G(uf8);
                    }
                } finally {
                }
            }
            uf8.j();
        }
        uf8.j();
        if (z2 || z) {
            t();
        }
        if (!N()) {
            synchronized (this.m) {
                if (this.E.size() > 0) {
                    ArrayList<vf8> arrayList = this.D;
                    Iterator<vf8> it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        vf8 next = it3.next();
                        next.O();
                        ArrayList<hg8> arrayList2 = this.h;
                        if (arrayList2 != null && arrayList2.remove(next)) {
                            F(next);
                        }
                    }
                    arrayList.clear();
                    this.D.addAll(this.E);
                    this.E.clear();
                    t();
                }
            }
        }
    }

    public final Rect M() {
        if (this.t == null) {
            this.t = new Rect(this.f5052a);
        }
        int i = this.C.e;
        if (this.t.height() != i) {
            Rect rect = this.t;
            int i2 = rect.bottom - i;
            rect.top = i2;
            rect.top = i2 - this.o.r0().i1(false);
        }
        return this.t;
    }

    public final boolean N() {
        boolean z;
        boolean z2;
        synchronized (this.F) {
            Iterator<vf8> it = this.F.iterator();
            z = false;
            while (it.hasNext()) {
                vf8 next = it.next();
                if (next != null) {
                    pnb pnb = next.z;
                    if (pnb == null || !pnb.b()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    z |= z2;
                }
            }
        }
        return z;
    }

    public final void O(ArrayList arrayList, int i, int i2) {
        V();
        int size = arrayList.size();
        int O0 = this.o.r0().O0(false);
        if (size > 0) {
            if (size <= 3) {
                if (O0 > 0) {
                    i = (((this.c - O0) - (((vf8) arrayList.get(0)).c * size)) / 2) + O0;
                } else {
                    i = (this.c - (((vf8) arrayList.get(0)).c * size)) / 2;
                }
            }
            for (int i3 = 0; i3 < size; i3++) {
                vf8 vf8 = (vf8) arrayList.get(i3);
                vf8.u(i, i2, vf8.c + i, vf8.d + i2);
                i += vf8.c;
            }
        }
    }

    public final void P(int i, ArrayList arrayList) {
        int size = arrayList.size();
        if (size > 0) {
            int i2 = 5;
            if (size <= 5) {
                i2 = size;
            }
            int i3 = i / i2;
            for (int i4 = 0; i4 < size; i4++) {
                ((vf8) arrayList.get(i4)).w(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.C.e, 1073741824));
            }
        }
    }

    public final void Q() {
        vf8 vf8 = this.w;
        if (vf8 != null) {
            vf8.J(false);
            this.w.t();
        }
        this.w = null;
    }

    public final void R(vf8 vf8) {
        boolean z;
        vf8 vf82 = this.w;
        if (!(vf82 == null || vf82 == vf8)) {
            vf82.J(false);
            this.w.t();
        }
        this.w = null;
        synchronized (vf8) {
            z = vf8.o;
        }
        if (z) {
            synchronized (vf8) {
            }
            vf8.J(false);
            hg8.a aVar = this.B;
            if (aVar != null) {
                aVar.R0(vf8);
            }
            vf8.t();
        }
    }

    public final void S(int i, TextureType textureType) {
        if (this.r != i) {
            v();
            try {
                TextureType textureType2 = TextureType.TYPE_DRAWABLE;
                BaseActivity baseActivity = this.n;
                if (textureType == textureType2 || textureType == TextureType.TYPE_NINE_PATCH) {
                    if (baseActivity.getDrawable(i) instanceof NinePatchDrawable) {
                        textureType = TextureType.TYPE_NINE_PATCH;
                    } else {
                        textureType = textureType2;
                    }
                }
                int i2 = a.f15323a[textureType.ordinal()];
                if (i2 == 1) {
                    cyi cyi = this.A;
                    if (cyi != null) {
                        cyi.o();
                    }
                    this.A = null;
                    this.x = null;
                    this.r = i;
                    this.x = new kl4(baseActivity.getColor(i));
                } else if (i2 == 2) {
                    cyi cyi2 = this.A;
                    if (cyi2 != null) {
                        cyi2.o();
                    }
                    this.A = null;
                    this.x = null;
                    this.r = i;
                    this.A = new cyi(baseActivity, i);
                } else if (i2 != 3) {
                    kg8.K("GLSplitMenu", "SplitBackground, can not support this type of background!", null);
                } else {
                    cyi cyi3 = this.A;
                    if (cyi3 != null) {
                        cyi3.o();
                    }
                    this.A = null;
                    this.x = null;
                    this.r = i;
                    this.A = new rjd(baseActivity, i);
                }
            } finally {
                L();
            }
        }
    }

    public final void T() {
        this.s = 1.0f;
        this.v = true;
        y28 y28 = this.z;
        if (y28 != null) {
            y28.f6952a = -2;
        }
        this.z = null;
        S(R$color.picture3d_bottom_action_bar_background_color, TextureType.TYPE_COLOR);
        this.y = vx0.b(1.0f, 0.0f, EventType.SCENE_MODE_LEARNING, 0, vx0.c);
    }

    public final void U(int i, int i2) {
        int i3;
        this.s = 0.0f;
        this.v = true;
        y28 y28 = this.y;
        if (y28 != null) {
            y28.f6952a = -2;
        }
        this.y = null;
        int i4 = m8h.f7080a;
        if (ps7.f()) {
            i3 = R$color.picture3d_photo_split_background_gray_color;
        } else {
            i3 = R$color.picture3d_photo_split_background_black_color;
        }
        S(i3, TextureType.TYPE_COLOR);
        this.z = vx0.b(0.0f, 1.0f, i, i2, vx0.c);
    }

    public final void V() {
        boolean z;
        jg8 jg8 = this.C;
        int i = jg8.d;
        Lazy lazy = vgd.f11253a;
        BaseActivity r0 = this.o.r0();
        Intrinsics.checkNotNullParameter(r0, "ctx");
        if (!vgd.b()) {
            z = false;
        } else {
            z = ((aea) vgd.b.getValue()).b(r0);
        }
        if (!z || this.n.k().h.f14056a.booleanValue()) {
            i = jg8.c;
        }
        jg8.e = i;
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final boolean b(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        vf8 vf8;
        boolean z3;
        y28 y28;
        if (r() == 1) {
            Q();
            this.p = -1;
            this.q = -1;
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            this.p = x;
            this.q = y;
        }
        if (!M().contains(x, y)) {
            vf8 vf82 = this.w;
            if (vf82 != null) {
                vf82.J(false);
                this.w.t();
                this.w = null;
            }
            return false;
        } else if (!M().contains(this.p, this.q)) {
            return false;
        } else {
            y28 y282 = this.y;
            if ((y282 == null || !y282.b()) && ((y28 = this.z) == null || !y28.b())) {
                z = N();
            } else {
                z = true;
            }
            if (z) {
                return true;
            }
            if (motionEvent.getPointerId(motionEvent.getActionIndex()) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                Q();
                this.p = -1;
                this.q = -1;
                return true;
            }
            synchronized (this.m) {
                try {
                    Iterator<vf8> it = this.D.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            vf8 = null;
                            break;
                        }
                        vf8 = it.next();
                        if (vf8.f5052a.contains(x, y)) {
                            break;
                        }
                    }
                    if (vf8 == null) {
                        vf8 vf83 = this.w;
                        if (vf83 != null) {
                            vf83.J(false);
                            this.w.t();
                            this.w = null;
                        }
                        this.p = -1;
                        this.q = -1;
                        return true;
                    }
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        synchronized (vf8) {
                            z3 = vf8.p;
                        }
                        if (z3 && vf8.Y()) {
                            this.w = vf8;
                            vf8.J(true);
                            vf8.t();
                        }
                    } else if (action == 1) {
                        R(vf8);
                        this.p = -1;
                        this.q = -1;
                    } else if (action == 2) {
                        vf8 vf84 = this.w;
                        if (!(vf84 == null || vf8 == vf84)) {
                            vf84.J(false);
                            this.w.t();
                            this.w = null;
                        }
                    } else if (action == 3) {
                        Q();
                        this.p = -1;
                        this.q = -1;
                    }
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void z(boolean z, int i, int i2, int i3, int i4) {
        ArrayList<vf8> arrayList;
        ArrayList<vf8> arrayList2;
        ArrayList<vf8> arrayList3;
        ArrayList<vf8> arrayList4;
        boolean z2;
        pnb pnb;
        V();
        boolean Q = this.o.Q();
        StringBuilder b = nx9.b("onLayout, changeSize = ", z, ", navBarShowing = ", Q, ", lastNavBarShowing = ");
        b.append(this.G);
        b.append(", top = ");
        b.append(i2);
        b.append(", bottom = ");
        d3c.a(b, i4, "GLSplitMenu", null);
        int O0 = this.o.r0().O0(false);
        int k1 = this.o.r0().k1(false);
        if (z || Q != this.G) {
            int i5 = this.C.f;
            int i6 = O0 + i5 + i;
            int i7 = i3 - (i5 + k1);
            this.G = Q;
            Rect rect = this.t;
            if (rect != null) {
                rect.set(i6, i2, i7, i4);
            }
            synchronized (this.m) {
                arrayList = this.D;
            }
            O(arrayList, i6, i2);
            synchronized (this.m) {
                arrayList2 = this.E;
            }
            O(arrayList2, i6, i2);
            synchronized (this.m) {
                arrayList3 = this.D;
            }
            synchronized (this.m) {
                arrayList4 = this.E;
            }
            synchronized (this.F) {
                if (arrayList4 != null) {
                    if (arrayList4.size() != 0) {
                        this.F.clear();
                        if (arrayList3 != null) {
                            for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                                vf8 vf8 = arrayList3.get(i8);
                                if (vf8.f5052a.width() > 0 && vf8.f5052a.height() > 0) {
                                    ArrayList<vf8> arrayList5 = this.F;
                                    vf8.Z(0, false);
                                    arrayList5.add(vf8);
                                }
                            }
                        }
                        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                            vf8 vf82 = arrayList4.get(i9);
                            if (vf82.f5052a.width() > 0 && vf82.f5052a.height() > 0) {
                                ArrayList<vf8> arrayList6 = this.F;
                                vf82.Z(((i9 + 1) * O) + mf8.y, true);
                                arrayList6.add(vf82);
                            }
                        }
                        synchronized (this.F) {
                            Iterator<vf8> it = this.F.iterator();
                            while (it.hasNext()) {
                                vf8 next = it.next();
                                if (next != null) {
                                    pnb pnb2 = next.z;
                                    if (pnb2 == null || !pnb2.b()) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    if (!z2 && (pnb = next.z) != null) {
                                        pnb.f6952a = -1;
                                    }
                                }
                            }
                        }
                        return;
                    }
                }
                this.F.clear();
            }
        }
    }
}
