package com.oplus.aiunit.vision;

import android.animation.ArgbEvaluator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.ljk;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import java.util.HashMap;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorStateManager.java */
/* loaded from: classes10.dex */
public final class hs6 implements EditorBottomActionBar.c, EditorBottomActionBar.d, PhotoEditorView.c, EditorCompareButton.a {
    public final q8h c;
    public final RelativeLayout d;
    public final PhotoEditorView e;
    public final r86 g;
    public final vrf i;
    public final lw6 j;
    public b n;
    public a o;
    public zd6 p;
    public pd6 s;

    /* renamed from: a  reason: collision with root package name */
    public final Handler f5195a = new Handler(Looper.getMainLooper());
    public final PointF b = new PointF();
    public final Stack<zd6> f = new Stack<>();
    public final es6 h = new es6(this);
    public long k = 0;
    public boolean l = false;
    public ym6 m = null;
    public boolean q = false;
    public boolean r = false;

    /* compiled from: EditorStateManager.java */
    /* loaded from: classes10.dex */
    public interface a {
    }

    /* compiled from: EditorStateManager.java */
    /* loaded from: classes10.dex */
    public interface b {
        void c();
    }

    public hs6(q8h q8h, Bundle bundle, PhotoEditorView photoEditorView, r86 r86) {
        vrf vrf = new vrf();
        this.i = vrf;
        lw6 lw6 = new lw6();
        this.j = lw6;
        this.c = q8h;
        this.e = photoEditorView;
        photoEditorView.v = this;
        int C = vrf.C(q8h.r0().k());
        BaseActivity r0 = q8h.r0();
        ViewStub viewStub = (ViewStub) r0.findViewById(R$id.picture3d_editor_container_view_stub);
        if (viewStub != null) {
            viewStub.setLayoutResource(C);
            viewStub.inflate();
        }
        RelativeLayout relativeLayout = (RelativeLayout) r0.findViewById(R$id.photo_editor_ui_framework);
        this.d = relativeLayout;
        this.g = r86;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        BaseActivity r02 = q8h.r0();
        Intrinsics.checkNotNullParameter(r02, "context");
        Intrinsics.checkNotNullParameter(relativeLayout, "rootView");
        vrf.b = relativeLayout;
        vrf.f11386a = r02;
        View findViewById = relativeLayout.findViewById(R$id.left_safe_area);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        vrf.c = findViewById;
        View findViewById2 = relativeLayout.findViewById(R$id.right_safe_area);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        vrf.d = findViewById2;
        View findViewById3 = relativeLayout.findViewById(R$id.right_masking);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        vrf.e = findViewById3;
        View findViewById4 = relativeLayout.findViewById(R$id.title_bar_container);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        vrf.f = findViewById4;
        View findViewById5 = relativeLayout.findViewById(R$id.toolbar_container);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        vrf.g = findViewById5;
        View findViewById6 = relativeLayout.findViewById(R$id.default_preview_area);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        vrf.h = findViewById6;
        vrf.j.c(r02);
        lw6.c(q8h.r0());
        lw6.d(vrf, null);
    }

    @Override // com.oplus.gallery.photoeditor.widget.EditorCompareButton.a
    public final void a() {
        zd6 i = i();
        com.oplus.gallery.photoeditor.gl.widget.a e1 = this.c.e1();
        if (i != null && e1 != null) {
            e1.g();
            try {
                i.C();
            } finally {
                e1.e();
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.EditorBottomActionBar.c
    public final void b(View view) {
        x9l x9l;
        if (e8k.g()) {
            kg8.e("EditorStateManager", "onActionItemClick, is fast doubleClick.", null);
            return;
        }
        zd6 i = i();
        int id = view.getId();
        if (id == R$id.editor_id_text_action_cancel) {
            if (i != null) {
                i.n(view);
            }
        } else if (id == R$id.editor_id_text_action_done) {
            if (i != null) {
                i.o();
            }
        } else if (id == R$id.editor_id_text_action_save) {
            if (i != null) {
                this.r = true;
                i.o();
            }
        } else if (id == R$id.editor_id_action_redo) {
            if (i != null) {
                pe6 pe6 = i.h;
                if (pe6 != null) {
                    pe6.h0();
                }
                if (i.g instanceof avh) {
                    x9l x9l2 = (x9l) ((ConcurrentHashMap) cbl.f2714a.getValue()).get(Integer.valueOf(i.b.G.g.b.f()));
                    if (x9l2 != null) {
                        x9l2.f12022a = true;
                    }
                }
            }
        } else if (id == R$id.editor_id_action_undo) {
            if (i != null) {
                pe6 pe62 = i.h;
                if (pe62 != null) {
                    pe62.w0();
                }
                if ((i.g instanceof avh) && (x9l = (x9l) ((ConcurrentHashMap) cbl.f2714a.getValue()).get(Integer.valueOf(i.b.G.g.b.f() + 1))) != null) {
                    x9l.f12022a = false;
                }
            }
        } else if (id == R$id.editor_id_action_restore && i != null) {
            i.M();
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.EditorCompareButton.a
    public final void c() {
        zd6 i = i();
        com.oplus.gallery.photoeditor.gl.widget.a e1 = this.c.e1();
        if (i != null && e1 != null) {
            e1.g();
            try {
                ljk ljk = i.g;
                if (ljk != null) {
                    ljk.E(false);
                }
            } finally {
                e1.e();
            }
        }
    }

    public final void d(zd6 zd6) {
        if (zd6 != null) {
            zd6 i = i();
            if (i == null || !i.equals(zd6)) {
                zd6.w(this.c, this.e, this.g);
                pe6 pe6 = zd6.h;
                if (pe6 == null) {
                    kg8.e("EditorStateManager", "changeState, uiController is null, will do not change menu view!", null);
                }
                if (i != null) {
                    i.K(false);
                }
                zd6.p();
                if (this.k != 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = this.k;
                    PointF pointF = this.b;
                    zd6.I(MotionEvent.obtain(currentTimeMillis, j, 3, pointF.x, pointF.y, 0));
                }
                this.f.push(zd6);
                if (this.l) {
                    k(zd6, false);
                }
                if (pe6 != null) {
                    EditorBottomActionBar editorBottomActionBar = pe6.k;
                    if (editorBottomActionBar != null) {
                        editorBottomActionBar.setOnActionItemClickListener(this);
                    }
                    EditorBottomActionBar editorBottomActionBar2 = pe6.k;
                    if (editorBottomActionBar2 != null) {
                        editorBottomActionBar2.setOnItemTouchListener(this);
                    }
                    EditorCompareButton editorCompareButton = pe6.l;
                    if (editorCompareButton != null) {
                        editorCompareButton.setCompareButtonTouchEventListener(this);
                    }
                }
                a aVar = this.o;
                if (aVar != null) {
                    Object obj = r86.r0;
                    ((r86) ((yle) aVar).f12603a).getClass();
                }
                this.p = zd6;
            }
        }
    }

    public final void e(zd6 zd6) {
        r86 r86;
        if (zd6 != null) {
            zd6.t();
            if (zd6.g != null) {
                synchronized (ljk.c.c) {
                    ljk.c.d.clear();
                }
            }
        }
        Stack<zd6> stack = this.f;
        if (stack != null && stack.size() == 1) {
            stack.pop();
        }
        q8h q8h = this.c;
        if (q8h != null && (r86 = this.g) != null) {
            q8h.r0().y(0);
            q8h.F0().b().getClass();
            q8h.a1().b(r86);
            if (zd6 != null && (zd6 instanceof no6)) {
                ((no6) zd6).w = false;
            }
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0136  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(java.lang.String r9) {
        /*
        // Method dump skipped, instructions count: 498
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hs6.f(java.lang.String):void");
    }

    public final void g(zd6 zd6) {
        zd6.K(false);
        zd6.R();
        zd6.t();
        if (zd6.g != null) {
            synchronized (ljk.c.c) {
                ljk.c.d.clear();
            }
        }
        this.f.pop();
        this.c.a1().b(this.g);
    }

    public final synchronized void h(zd6 zd6) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        kg8.e("EditorStateManager", "finish, state = " + zd6, null);
        if (!(zd6 == null || this.c == null)) {
            if (this.f.size() == 1) {
                if (zd6 == this.f.peek()) {
                    if (this.e == null || !zd6.x()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        zd6.L(false, true, this.r, new bs6(this, zd6));
                        r86 r86 = this.g;
                        jk6 jk6 = r86.g0;
                        if (jk6 != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean t = r86.t();
                        if (!z2 || !this.r) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!z2 || t) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4 || z3) {
                            n(jk6, t);
                            jk6.e.a(jk6.g, new mk6(jk6, new ds6(this, 0)), new nk6(jk6, new u1b(1, this, zd6)));
                        }
                        if (!z2) {
                            g(zd6);
                        }
                    } else {
                        g(zd6);
                    }
                } else {
                    kg8.K("EditorStateManager", "finish, state finish error!, editorState = " + zd6 + ", peeked = " + this.f.peek(), null);
                }
                pe6 pe6 = zd6.h;
                if (pe6 != null) {
                    EditorBottomActionBar editorBottomActionBar = pe6.k;
                    if (editorBottomActionBar != null) {
                        editorBottomActionBar.setOnActionItemClickListener(null);
                    }
                    EditorBottomActionBar editorBottomActionBar2 = pe6.k;
                    if (editorBottomActionBar2 != null) {
                        editorBottomActionBar2.setOnItemTouchListener(null);
                    }
                    EditorCompareButton editorCompareButton = pe6.l;
                    if (editorCompareButton != null) {
                        editorCompareButton.setCompareButtonTouchEventListener(null);
                    }
                }
            } else {
                zd6 i = i();
                if (i == null) {
                    zd6.t();
                } else if (!zd6.k) {
                    if (zd6 != i) {
                        kg8.K("EditorStateManager", "The editor state to be finished is not at the top of the stack: " + zd6 + ", topState: " + i, null);
                    }
                    if (!this.f.isEmpty()) {
                        this.f.pop();
                    }
                    if (this.l) {
                        zd6.K(false);
                        zd6.R();
                    }
                    zd6.t();
                    if (!this.f.isEmpty()) {
                        k(this.f.peek(), false);
                    }
                } else {
                    return;
                }
            }
            return;
        }
        kg8.o("EditorStateManager", "finish, null editor state!", null);
    }

    public final zd6 i() {
        Stack<zd6> stack = this.f;
        if (stack.isEmpty()) {
            return null;
        }
        return stack.peek();
    }

    public final boolean j(MotionEvent motionEvent) {
        zd6 zd6;
        int action = motionEvent.getAction();
        this.b.set(motionEvent.getX(), motionEvent.getY());
        if (action == 0) {
            this.k = motionEvent.getDownTime();
        } else if (action == 1 || action == 3) {
            this.k = 0;
        }
        Stack<zd6> stack = this.f;
        if (!stack.isEmpty()) {
            zd6 = stack.peek();
        } else {
            zd6 = null;
        }
        if (zd6 == null || !zd6.I(motionEvent)) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.lw6 */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(zd6 zd6, boolean z) {
        String str;
        String str2;
        HashMap hashMap;
        Pair<String, ? extends HashMap<Integer, View>> pair;
        zd6.N(z);
        pe6 pe6 = zd6.h;
        vrf vrf = this.i;
        if (!Intrinsics.areEqual(pe6, vrf.k)) {
            f9a f9a = null;
            if (pe6 != null) {
                str = pe6.getClass().getName();
            } else {
                str = null;
            }
            Pair<String, ? extends HashMap<Integer, View>> pair2 = vrf.i;
            if (pair2 != null) {
                str2 = pair2.getFirst();
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, str) || (pair = vrf.i) == null) {
                hashMap = null;
            } else {
                hashMap = (HashMap) pair.getSecond();
            }
            h9a h9a = vrf.k;
            lw6 lw6 = vrf.j;
            if (h9a != null) {
                String name = h9a.getClass().getName();
                Object clone = lw6.c.clone();
                Intrinsics.checkNotNull(clone, "null cannot be cast to non-null type java.util.HashMap<kotlin.Int, android.view.View>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.Int, android.view.View> }");
                vrf.i = TuplesKt.to(name, (HashMap) clone);
            }
            vrf.k = pe6;
            lw6.d(pe6, hashMap);
            h9a h9a2 = vrf.k;
            if (h9a2 instanceof f9a) {
                f9a = (f9a) h9a2;
            }
            if (f9a != null) {
                f9a.K();
            }
        }
    }

    public final void l() {
        ym6 ym6 = this.m;
        if (ym6 != null) {
            ym6.r = true;
            if (ym6.s != 0) {
                d3c.a(new StringBuilder("mIsEditPhotoPageLoaded true, mNewStateId: "), ym6.s, "EditorNavigateState", null);
                ym6.t.postDelayed(new xm6(ym6), 33);
            }
        }
    }

    public final void m(boolean z) {
        zm6 zm6;
        EditorLinearListView z0;
        zd6 i = i();
        if (i != null && (i instanceof ym6) && (zm6 = ((ym6) i).p) != null && (z0 = zm6.z0()) != null) {
            z0.setTouchable(true);
        }
    }

    public final void n(jk6 jk6, boolean z) {
        int i;
        if (jk6 != null) {
            boolean z2 = this.r;
            r86 r86 = this.g;
            if (!z2) {
                RectF q = r86.O.q();
                jk6.a(new Rect((int) q.left, (int) q.top, (int) q.right, (int) q.bottom), r86.z());
            }
            ArgbEvaluator argbEvaluator = new ArgbEvaluator();
            if (r86.y()) {
                i = wp4.d.f11805a;
            } else {
                i = wp4.d.b;
            }
            fs6 fs6 = new Function1(z, argbEvaluator, i, wp4.d.f11805a) { // from class: com.oplus.aiunit.vision.fs6
                public final /* synthetic */ boolean b;
                public final /* synthetic */ ArgbEvaluator c;
                public final /* synthetic */ int d;
                public final /* synthetic */ int e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Float f = (Float) obj;
                    hs6 hs6 = hs6.this;
                    if (!hs6.r || !this.b) {
                        hs6.g.f0.setBackgroundColor(((Integer) this.c.evaluate(f.floatValue(), Integer.valueOf(this.d), Integer.valueOf(this.e))).intValue());
                        return null;
                    }
                    zd6 i2 = hs6.i();
                    if (i2 == null) {
                        return null;
                    }
                    pe6 pe6 = i2.h;
                    if (!(pe6 instanceof uc6)) {
                        return null;
                    }
                    uc6 uc6 = (uc6) pe6;
                    float floatValue = ((float) 1) - f.floatValue();
                    View view = uc6.j;
                    if (view != null) {
                        view.setAlpha(floatValue);
                    }
                    EditorBottomActionBar editorBottomActionBar = uc6.k;
                    if (editorBottomActionBar != null) {
                        editorBottomActionBar.setAlpha(floatValue);
                    }
                    ImageView imageView = uc6.U;
                    if (imageView == null) {
                        return null;
                    }
                    imageView.setAlpha(floatValue);
                    return null;
                }
            };
            if (!Intrinsics.areEqual(jk6.b, fs6)) {
                jk6.b = fs6;
                hk6 hk6 = jk6.e;
                if (!Intrinsics.areEqual(hk6.c, fs6)) {
                    hk6.c = fs6;
                }
            }
        }
    }
}
