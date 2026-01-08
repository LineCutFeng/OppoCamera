package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.au;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.gl.widget.GLRootView;
import com.oplus.gallery.pictureeditorpage.BasePictureFragment;
import java.util.Iterator;
import java.util.Stack;

/* compiled from: StateManager.java */
/* loaded from: classes10.dex */
public final class r7l {
    public final q8h b;
    public final Stack<a> c;
    public au.b e;

    /* renamed from: a  reason: collision with root package name */
    public boolean f9315a = false;
    public final Stack<a>[] d = new Stack[1];

    /* compiled from: StateManager.java */
    /* loaded from: classes10.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Bundle f9316a;
        public final au b;

        public a(Bundle bundle, au auVar) {
            this.f9316a = bundle;
            this.b = auVar;
        }
    }

    public r7l(BasePictureFragment basePictureFragment) {
        this.b = basePictureFragment;
        int i = 0;
        while (true) {
            Stack<a>[] stackArr = this.d;
            if (i < stackArr.length) {
                stackArr[i] = new Stack<>();
                i++;
            } else {
                this.c = stackArr[0];
                return;
            }
        }
    }

    public final void a() {
        Stack<a>[] stackArr = this.d;
        for (Stack<a> stack : stackArr) {
            while (!stack.isEmpty()) {
                stack.pop().b.a();
            }
            stack.clear();
        }
    }

    public final void b(au auVar) {
        Stack<a> stack;
        Stack<a>[] stackArr = this.d;
        if (stackArr.length > 0) {
            stack = stackArr[0];
        } else {
            stack = this.c;
        }
        kg8.e("StateManager", "finishState, stack.size=" + stack.size(), null);
        int size = stack.size();
        q8h q8h = this.b;
        if (size == 1) {
            BaseActivity r0 = q8h.r0();
            au.b bVar = this.e;
            if (bVar != null) {
                r0.setResult(bVar.b, bVar.c);
            }
            if (auVar == stack.peek().b) {
                kg8.e("StateManager", "finishState, state=" + auVar + "; stack.peek().mActivityState = " + stack.peek().b, null);
                GLRootView gLRootView = (GLRootView) q8h.e1();
                BaseActivity r02 = q8h.r0();
                if (gLRootView == null) {
                    kg8.o("StateManager", "root == null", null);
                } else if (!(r02 instanceof BaseActivity)) {
                    kg8.o("StateManager", "activity != BaseActivity", null);
                } else if (r02.j() > 1) {
                    gLRootView.post(new cz2(r02, 9));
                } else {
                    r02.finish();
                }
            }
        } else {
            if (!stack.isEmpty()) {
                if (auVar == stack.peek().b) {
                    stack.pop();
                } else if (auVar.k) {
                    kg8.K("StateManager", "The state is already destroyed", null);
                    return;
                } else {
                    kg8.o("StateManager", "finishState The stateview to be finished is not at the top of the stack: " + auVar + ", " + stack.peek().b, null);
                    return;
                }
            }
            auVar.f2081a = true;
            if (this.f9315a) {
                auVar.n();
                if (auVar.n) {
                    auVar.n = false;
                    auVar.m();
                }
            }
            q8h.e1().setContentPane(null);
            auVar.a();
            if (!stack.isEmpty()) {
                au auVar2 = stack.peek().b;
                if (this.f9315a) {
                    if (!auVar2.n) {
                        auVar2.n = true;
                        auVar2.k();
                    }
                    auVar2.o();
                }
            }
        }
    }

    public final void c(boolean z) {
        Stack<a>[] stackArr = this.d;
        for (Stack<a> stack : stackArr) {
            if (!stack.isEmpty()) {
                stack.peek().b.d(z);
            }
        }
    }

    public final au d() {
        Stack<a> stack = this.c;
        if (stack.isEmpty()) {
            return null;
        }
        return stack.peek().b;
    }

    public final void e() {
        if (this.f9315a) {
            this.f9315a = false;
            Stack<a>[] stackArr = this.d;
            for (Stack<a> stack : stackArr) {
                if (!stack.isEmpty()) {
                    stack.peek().b.n();
                    au auVar = stack.peek().b;
                    if (auVar.n) {
                        auVar.n = false;
                        auVar.m();
                    }
                    Iterator<a> it = stack.iterator();
                    while (it.hasNext()) {
                        it.next().b.getClass();
                    }
                }
            }
        }
    }

    public final void f() {
        boolean z = this.f9315a;
        Stack<a> stack = this.c;
        if (!z) {
            this.f9315a = true;
            if (!stack.isEmpty()) {
                au auVar = stack.peek().b;
                if (!auVar.n) {
                    auVar.n = true;
                    auVar.k();
                }
                stack.peek().b.o();
            }
            Stack<a>[] stackArr = this.d;
            for (Stack<a> stack2 : stackArr) {
                if (!stack2.isEmpty()) {
                    Iterator<a> it = stack2.iterator();
                    while (it.hasNext()) {
                        it.next().b.getClass();
                    }
                }
            }
        } else if (!stack.isEmpty()) {
            d().getClass();
        }
    }

    public final void g() {
        if (!this.f9315a) {
            Stack<a>[] stackArr = this.d;
            for (Stack<a> stack : stackArr) {
                if (!stack.isEmpty()) {
                    au auVar = stack.peek().b;
                    if (!auVar.n) {
                        auVar.n = true;
                        auVar.k();
                    }
                }
            }
        }
    }

    public final void h(Bundle bundle) {
        try {
            au auVar = (au) r86.class.newInstance();
            q8h q8h = this.b;
            auVar.b = q8h;
            BaseActivity r0 = q8h.r0();
            auVar.c = r0;
            auVar.d = r0.getWindow();
            au.b bVar = new au.b();
            auVar.f = bVar;
            bVar.f2083a = 4;
            Stack<a> stack = this.c;
            if (!stack.isEmpty()) {
                au d = d();
                d.e = auVar.f;
                if (this.f9315a) {
                    d.n();
                    if (d.n) {
                        d.n = false;
                        d.m();
                    }
                }
            } else {
                this.e = auVar.f;
            }
            stack.push(new a(bundle, auVar));
            au.q++;
            auVar.g = bundle.getInt("action-flag", 0);
            bundle.getInt("search_type");
            auVar.h = bundle.getBoolean("from-search", false);
            bundle.getCharSequenceArrayList("search_keywords");
            kg8.F("ActivityState", "create\t stateC = " + au.q + ", mIsFromSearch = " + auVar.h);
            auVar.g(bundle);
            if (this.f9315a) {
                if (!auVar.n) {
                    auVar.n = true;
                    auVar.k();
                }
                auVar.o();
            }
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

    public final void i() {
        if (!this.f9315a) {
            Stack<a>[] stackArr = this.d;
            for (Stack<a> stack : stackArr) {
                if (!stack.isEmpty()) {
                    au auVar = stack.peek().b;
                    if (auVar.n) {
                        auVar.n = false;
                        auVar.m();
                    }
                }
            }
        }
    }
}
