package com.oplus.gallery.photoeditor.gl.widget;

import com.oplus.aiunit.vision.es6;
import com.oplus.aiunit.vision.hg8;
import com.oplus.aiunit.vision.uf8;

/* compiled from: GLRoot.java */
/* loaded from: classes10.dex */
public interface a {

    /* compiled from: GLRoot.java */
    /* renamed from: com.oplus.gallery.photoeditor.gl.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static abstract class AbstractC0968a {

        /* renamed from: a  reason: collision with root package name */
        public final int f15140a;
        public long b;

        public AbstractC0968a() {
            this.f15140a = 0;
            this.b = 0;
            this.f15140a = 2;
            this.b = System.nanoTime();
        }

        public abstract boolean b(uf8 uf8);
    }

    /* compiled from: GLRoot.java */
    /* loaded from: classes10.dex */
    public interface b {
        void a();
    }

    /* compiled from: GLRoot.java */
    /* loaded from: classes10.dex */
    public interface c {
        void a();
    }

    boolean a();

    void b(AbstractC0968a aVar);

    void c();

    void d();

    void e();

    void f();

    void g();

    void h(es6 es6);

    void i(es6 es6);

    void j();

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    void requestRender();

    void setContentPane(hg8 hg8);
}
