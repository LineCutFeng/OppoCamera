package com.oplus.gallery.pictureeditorpage.gl.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.oplus.aiunit.vision.c2n;
import com.oplus.aiunit.vision.cyi;
import com.oplus.aiunit.vision.hg8;
import com.oplus.aiunit.vision.ig8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kk;
import com.oplus.aiunit.vision.kl4;
import com.oplus.aiunit.vision.m8h;
import com.oplus.aiunit.vision.mf8;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.rjd;
import com.oplus.aiunit.vision.vx0;
import com.oplus.aiunit.vision.wf8;
import com.oplus.aiunit.vision.y28;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.pictureeditorpage.BasePictureFragment;
import com.oplus.gallery.pictureeditorpage.gl.widget.GLSplitMenu;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: GLActionBar.java */
/* loaded from: classes10.dex */
public final class a extends hg8 {
    public wf8 A;
    public kl4 B;
    public cyi C;
    public final ig8 D;
    public hg8.a E;
    public int G;
    public int H;
    public final Handler O;
    public final b P;
    public boolean Q;
    public final int m;
    public final boolean s;
    public Rect u;
    public final q8h v;
    public final BaseActivity w;
    public hg8 x;
    public wf8 y;
    public wf8 z;
    public int n = -1;
    public int o = -1;
    public int p = 0;
    public int q = 12;
    public float r = 1.0f;
    public boolean t = false;
    public final ArrayList<mf8> F = new ArrayList<>();
    public boolean R = false;
    public y28 S = null;
    public y28 T = null;

    /* compiled from: GLActionBar.java */
    /* renamed from: com.oplus.gallery.pictureeditorpage.gl.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static /* synthetic */ class C0991a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15324a;

        static {
            int[] iArr = new int[GLSplitMenu.TextureType.values().length];
            f15324a = iArr;
            try {
                iArr[GLSplitMenu.TextureType.TYPE_COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15324a[GLSplitMenu.TextureType.TYPE_DRAWABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15324a[GLSplitMenu.TextureType.TYPE_NINE_PATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: GLActionBar.java */
    /* loaded from: classes10.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public hg8 f15325a;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            hg8.a aVar2 = aVar.E;
            if (aVar2 != null) {
                aVar2.E0(this.f15325a);
                aVar.Q = false;
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public a(BasePictureFragment basePictureFragment) {
        int i;
        this.s = false;
        new ArrayList();
        this.v = basePictureFragment;
        BaseActivity r0 = basePictureFragment.r0();
        this.w = r0;
        ig8 ig8 = new ig8(r0);
        this.D = ig8;
        this.m = ig8.f5480a;
        this.s = ResourceUtils.e(r0);
        a0(r0.getColor(R$color.picture3d_gl_actionbar_background_color), GLSplitMenu.TextureType.TYPE_COLOR);
        int i2 = m8h.f7080a;
        if (ps7.f()) {
            i = R$color.picture3d_actionbar_bg_gray_color;
        } else {
            i = R$color.picture3d_actionbar_bg_black_color;
        }
        r0.getColor(i);
        r0.getResources().getDimensionPixelSize(R$dimen.picture3d_gl_tab_scroll_animation_limit_length);
        try {
            v();
            wf8 V = V(r0);
            this.z = V;
            a(V);
            L();
            try {
                v();
                wf8 X = X(r0);
                this.y = X;
                a(X);
                L();
                try {
                    v();
                    wf8 W = W(r0);
                    this.A = W;
                    a(W);
                    L();
                    try {
                        v();
                        r0.getColor(R$color.picture3d_search_under_diver_line_color);
                        r0.getResources().getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_bottom_divider_height);
                        L();
                        this.O = new Handler(Looper.getMainLooper());
                        this.P = new b();
                        kg8.e("GLActionBar", "new GLActionBar", null);
                    } catch (Throwable th) {
                        L();
                        throw th;
                    }
                } catch (Throwable th2) {
                    L();
                    throw th2;
                }
            } catch (Throwable th3) {
                L();
                throw th3;
            }
        } catch (Throwable th4) {
            L();
            throw th4;
        }
    }

    public static int M(int i, ArrayList arrayList) {
        boolean z;
        int i2;
        int size = arrayList.size();
        boolean z2 = false;
        if (i >= size) {
            return 0;
        }
        wf8 wf8 = (wf8) arrayList.get(i);
        int N = wf8.N();
        int i3 = wf8.r;
        if (i3 != -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = (N - i3) / 2;
        } else {
            i2 = 0;
        }
        int i4 = i + 1;
        if (i4 >= size) {
            return i2;
        }
        wf8 wf82 = (wf8) arrayList.get(i4);
        if (wf82.r != -1) {
            z2 = true;
        }
        if (z2) {
            return kk.b(wf82.N(), wf82.r, 2, i2);
        }
        return i2;
    }

    public static ArrayList R(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mf8 mf8 = (mf8) it.next();
            if (mf8.Y()) {
                arrayList2.add(mf8);
            }
        }
        return arrayList2;
    }

    public static boolean S(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        boolean z = true;
        while (it.hasNext()) {
            mf8 mf8 = (mf8) it.next();
            if (mf8.X() != null || TextUtils.isEmpty(mf8.M())) {
                z &= false;
            } else {
                synchronized (mf8) {
                }
                z &= true;
            }
        }
        if (arrayList.size() == 2) {
            synchronized (((mf8) arrayList.get(0))) {
            }
        }
        return z;
    }

    public static int U(int i) {
        return View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE);
    }

    public static wf8 V(BaseActivity baseActivity) {
        TextPaint paint;
        wf8 wf8 = new wf8(baseActivity);
        wf8.P(baseActivity.getDrawable(R$drawable.picture3d_back_arrow_white_selector));
        wf8.Q(16);
        synchronized (wf8) {
            wf8.n.setId(16908332);
        }
        wf8.S();
        Typeface b2 = c2n.b();
        synchronized (wf8) {
            paint = wf8.n.getPaint();
        }
        if (paint != null) {
            paint.setTypeface(b2);
        }
        wf8.U(baseActivity.getColorStateList(R$color.picture3d_actionbar_text_color_selector));
        return wf8;
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void A(int i, int i2) {
        long uptimeMillis = SystemClock.uptimeMillis();
        int F = i - this.v.r0().F(true);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(F, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        int U = U(View.MeasureSpec.getSize(makeMeasureSpec));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(this.D.j, 1073741824);
        Iterator<mf8> it = this.F.iterator();
        while (it.hasNext()) {
            it.next().w(U, makeMeasureSpec3);
        }
        int U2 = U(View.MeasureSpec.getSize(makeMeasureSpec));
        int U3 = U(View.MeasureSpec.getSize(makeMeasureSpec2));
        if (b0()) {
            this.z.w(U2, U3);
        }
        if (d0()) {
            this.y.w(U2, U3);
            wf8 wf8 = this.A;
            if (wf8 != null && !TextUtils.isEmpty(wf8.M())) {
                this.A.w(U2, U3);
            }
        }
        this.j |= 2;
        this.c = F;
        this.d = i2;
        kg8.e("GLActionBar", "onMeasure cost time = " + (SystemClock.uptimeMillis() - uptimeMillis), null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:57:0x012a, code lost:
        if (r1.o1() == false) goto L_0x012e;
     */
    @Override // com.oplus.aiunit.vision.hg8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void G(com.oplus.aiunit.vision.uf8 r22) {
        /*
        // Method dump skipped, instructions count: 408
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.gl.widget.a.G(com.oplus.aiunit.vision.uf8):void");
    }

    public final int N(ArrayList<mf8> arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        if (size == 0 || size == 1) {
            return 0;
        }
        ig8 ig8 = this.D;
        if (size == 2 || size == 3) {
            synchronized (arrayList.get(0)) {
            }
            int i3 = arrayList.get(0).c;
            if (i3 <= 0) {
                return i3;
            }
            i = ig8.f;
            i2 = i3;
        } else if (size != 4 && size != 5) {
            return (this.c - ig8.c) / 2;
        } else {
            i2 = arrayList.get(0).c + arrayList.get(1).c + ig8.f;
            i = this.m;
        }
        return i2 + i;
    }

    public final int O(ArrayList<mf8> arrayList) {
        int i;
        int i2;
        ig8 ig8 = this.D;
        int i3 = ig8.g;
        int size = arrayList.size();
        if (size == 0) {
            return i3;
        }
        if (size == 1) {
            i = arrayList.get(0).c;
        } else if (size == 2) {
            i = arrayList.get(1).c;
        } else {
            int i4 = this.m;
            if (size == 3) {
                i2 = arrayList.get(1).c + arrayList.get(2).c;
            } else if (size == 4) {
                i2 = arrayList.get(2).c + arrayList.get(3).c + i3;
            } else if (size != 5) {
                return (this.c - ig8.c) / 2;
            } else {
                return i4 + i4 + arrayList.get(2).c + arrayList.get(3).c + arrayList.get(4).c + i3;
            }
            return i2 + i4;
        }
        return i3 + i;
    }

    public final int P(int i, int i2, int i3) {
        int i4;
        int i5 = ((i2 - i) - 1) * 2;
        if (i5 == i2 || i5 == i2 + 1) {
            i4 = i3;
        } else {
            i4 = 0;
        }
        int i6 = this.m;
        if (i2 == 3) {
            if (i == 0) {
                i4 -= i6;
            }
            if (i == 1) {
                i4 += i6;
            }
        }
        if (i2 == 4) {
            if (i == 1 || i == 2) {
                i4 = i6;
            }
            if (i == 0) {
                i4 = i3 - (i6 * 2);
            }
        }
        if (i2 != 5) {
            return i4;
        }
        if (i == 0) {
            i4 += i6;
        }
        if (i == 1) {
            i4 -= i6 * 3;
        }
        if (i == 2) {
            i4 += i6;
        }
        if (i == 3) {
            return i4 + i6;
        }
        return i4;
    }

    public final Rect Q() {
        if (this.u == null) {
            this.u = new Rect(this.f5052a);
        }
        ig8 ig8 = this.D;
        int i = ig8.j + ig8.k + ig8.l;
        if (this.u.height() != i) {
            Rect rect = this.u;
            rect.bottom = rect.top + i;
        }
        return this.u;
    }

    public final boolean T() {
        if (r() == 0) {
            return true;
        }
        return false;
    }

    public final wf8 W(BaseActivity baseActivity) {
        wf8 wf8 = new wf8(baseActivity);
        wf8.S();
        wf8.Q(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        synchronized (wf8) {
            wf8.n.setEllipsize(truncateAt);
        }
        Resources resources = baseActivity.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.picture3d_gl_hint_text_left_margin);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.picture3d_gl_hint_text_right_margin);
        resources.getDimensionPixelSize(R$dimen.picture3d_gl_hint_text_margin_top);
        ig8 ig8 = this.D;
        int i = (ig8.i - dimensionPixelSize) - dimensionPixelSize2;
        synchronized (wf8) {
            wf8.n.setMaxWidth(i);
        }
        int i2 = R$color.picture3d_actionbar_sub_title_color;
        BaseActivity baseActivity2 = this.w;
        int color = baseActivity2.getColor(i2);
        synchronized (wf8) {
            ColorStateList valueOf = ColorStateList.valueOf(color);
            wf8.s = valueOf;
            wf8.n.setTextColor(valueOf);
        }
        wf8.V(baseActivity2.getResources().getDimensionPixelOffset(R$dimen.picture3d_gl_action_bar_sub_title_default_text_size));
        int i3 = ig8.d;
        wf8.R(i3, 0, i3, 0);
        return wf8;
    }

    public final wf8 X(BaseActivity baseActivity) {
        TextPaint paint;
        wf8 wf8 = new wf8(baseActivity);
        wf8.S();
        wf8.Q(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        synchronized (wf8) {
            wf8.n.setEllipsize(truncateAt);
        }
        ig8 ig8 = this.D;
        int i = ig8.c;
        synchronized (wf8) {
            wf8.n.setMaxWidth(i);
        }
        int i2 = R$color.picture3d_actionbar_title_color;
        BaseActivity baseActivity2 = this.w;
        int color = baseActivity2.getColor(i2);
        synchronized (wf8) {
            ColorStateList valueOf = ColorStateList.valueOf(color);
            wf8.s = valueOf;
            wf8.n.setTextColor(valueOf);
        }
        wf8.V(baseActivity2.getResources().getDimensionPixelOffset(R$dimen.picture3d_gl_action_bar_title_default_text_size));
        Typeface b2 = c2n.b();
        synchronized (wf8) {
            paint = wf8.n.getPaint();
        }
        if (paint != null) {
            paint.setTypeface(b2);
        }
        int i3 = ig8.d;
        this.G = i3;
        this.H = ig8.e;
        wf8.R(i3, 0, i3, 0);
        return wf8;
    }

    public final void Y() {
        hg8 hg8 = this.x;
        if (hg8 != null) {
            hg8.J(false);
            this.x.t();
        }
        this.x = null;
        this.O.removeCallbacks(this.P);
        if (this.Q) {
            this.Q = false;
        }
    }

    public final void Z() {
        this.n = -1;
        this.o = -1;
    }

    public final void a0(int i, GLSplitMenu.TextureType textureType) {
        if (this.p != i) {
            v();
            try {
                GLSplitMenu.TextureType textureType2 = GLSplitMenu.TextureType.TYPE_DRAWABLE;
                BaseActivity baseActivity = this.w;
                if (textureType == textureType2 || textureType == GLSplitMenu.TextureType.TYPE_NINE_PATCH) {
                    if (baseActivity.getDrawable(i) instanceof NinePatchDrawable) {
                        textureType = GLSplitMenu.TextureType.TYPE_NINE_PATCH;
                    } else {
                        textureType = textureType2;
                    }
                }
                kg8.e("GLActionBar", "setBackground, type = " + textureType + ", bound = " + this.f5052a, null);
                int i2 = C0991a.f15324a[textureType.ordinal()];
                if (i2 == 1) {
                    cyi cyi = this.C;
                    if (cyi != null) {
                        cyi.o();
                    }
                    this.C = null;
                    this.p = i;
                    this.B = new kl4(i);
                } else if (i2 == 2) {
                    cyi cyi2 = this.C;
                    if (cyi2 != null) {
                        cyi2.o();
                    }
                    this.C = null;
                    this.B = null;
                    this.p = i;
                    this.C = new cyi(baseActivity, i);
                } else if (i2 != 3) {
                    kg8.K("GLActionBar", "GLActionBarBackground, can not support this type of background!", null);
                } else {
                    cyi cyi3 = this.C;
                    if (cyi3 != null) {
                        cyi3.o();
                    }
                    this.C = null;
                    this.B = null;
                    this.p = i;
                    this.C = new rjd(baseActivity, i);
                }
            } finally {
                L();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final boolean b(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        wf8 wf8;
        boolean z3;
        boolean z4;
        y28 y28;
        if (r() == 1) {
            Y();
            Z();
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            this.n = x;
            this.o = y;
        }
        if (!Q().contains(x, y)) {
            hg8 hg8 = this.x;
            if (hg8 != null) {
                hg8.J(false);
                this.x.t();
                this.x = null;
            }
            return false;
        } else if (!Q().contains(this.n, this.o)) {
            return false;
        } else {
            y28 y282 = this.S;
            if ((y282 == null || !y282.b()) && ((y28 = this.T) == null || !y28.b())) {
                z = false;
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
                Y();
                Z();
                return true;
            }
            if (!b0() || !this.z.f5052a.contains(x, y)) {
                Iterator it = R(this.F).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        wf8 = null;
                        break;
                    }
                    wf8 wf82 = (wf8) it.next();
                    synchronized (wf82) {
                    }
                    if (wf82.f5052a.contains(x, y)) {
                        wf8 = wf82;
                        break;
                    }
                }
            } else {
                wf8 = this.z;
            }
            if (wf8 == null) {
                hg8 hg82 = this.x;
                if (hg82 != null) {
                    hg82.J(false);
                    this.x.t();
                    this.x = null;
                }
                Z();
                return false;
            }
            hg8 hg83 = this.x;
            if (!(hg83 == null || wf8 == hg83)) {
                Y();
            }
            int action = motionEvent.getAction();
            Handler handler = this.O;
            b bVar = this.P;
            if (action == 0) {
                synchronized (wf8) {
                    z3 = wf8.p;
                }
                if (z3 && wf8.r() != 1) {
                    this.x = wf8;
                    wf8.J(true);
                    wf8.t();
                }
                this.Q = false;
                bVar.f15325a = wf8;
                handler.postDelayed(bVar, (long) ViewConfiguration.getLongPressTimeout());
            } else if (action == 1) {
                handler.removeCallbacks(bVar);
                hg8 hg84 = this.x;
                if (wf8 == hg84 || hg84 == null) {
                    synchronized (wf8) {
                        z4 = wf8.o;
                    }
                    if (z4) {
                        if (this.Q) {
                            this.Q = false;
                        } else {
                            hg8.a aVar = this.E;
                            if (aVar != null) {
                                aVar.R0(wf8);
                            }
                        }
                        wf8.J(false);
                        wf8.t();
                    }
                    this.x = null;
                } else {
                    hg84.J(false);
                    this.x.t();
                    this.x = null;
                }
                Z();
            } else if (action != 2) {
                if (action == 3) {
                    Y();
                    Z();
                }
            } else if (Math.abs(this.n - x) > 20 || Math.abs(this.o - y) > 20) {
                handler.removeCallbacks(bVar);
            }
            return true;
        }
    }

    public final boolean b0() {
        if (!T() || (this.q & 4) != 4) {
            return false;
        }
        return true;
    }

    public final boolean c0() {
        wf8 wf8;
        if (!T() || (wf8 = this.A) == null || wf8.r() != 0 || TextUtils.isEmpty(this.A.M())) {
            return false;
        }
        return true;
    }

    public final boolean d0() {
        if (!T() || (this.q & 8) != 8 || TextUtils.isEmpty(this.y.M())) {
            return false;
        }
        return true;
    }

    public final void e0() {
        this.r = 1.0f;
        this.R = true;
        y28 y28 = this.T;
        if (y28 != null) {
            y28.f6952a = -2;
        }
        this.T = null;
        a0(this.w.getColor(R$color.picture3d_bottom_action_bar_background_color), GLSplitMenu.TextureType.TYPE_COLOR);
        this.S = vx0.b(1.0f, 0.0f, EventType.SCENE_MODE_LEARNING, 0, vx0.c);
    }

    public final void f0(int i, int i2) {
        int i3;
        this.r = 0.0f;
        this.R = true;
        y28 y28 = this.S;
        if (y28 != null) {
            y28.f6952a = -2;
        }
        this.S = null;
        int i4 = m8h.f7080a;
        if (ps7.f()) {
            i3 = R$color.picture3d_actionbar_bg_gray_color;
        } else {
            i3 = R$color.picture3d_actionbar_bg_black_color;
        }
        a0(this.w.getColor(i3), GLSplitMenu.TextureType.TYPE_COLOR);
        this.T = vx0.b(0.0f, 1.0f, i, i2, vx0.c);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:169:0x03eb, code lost:
        if (r5 < r11) goto L_0x03ed;
     */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x034f  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0380  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x03f7  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x040f  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x043f  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x049f  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0242  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x02ad  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x02b9  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02d8  */
    @Override // com.oplus.aiunit.vision.hg8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(boolean r25, int r26, int r27, int r28, int r29) {
        /*
        // Method dump skipped, instructions count: 1235
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.gl.widget.a.z(boolean, int, int, int, int):void");
    }
}
