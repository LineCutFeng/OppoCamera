package com.oplus.aiunit.vision;

import java.util.Stack;

/* compiled from: OperationStack.java */
/* loaded from: classes10.dex */
public final class kge<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Stack<T> f6302a = new Stack<>();
    public int b = -1;
    public a c;

    public final synchronized boolean a() {
        boolean z;
        z = true;
        if (this.b >= this.f6302a.size() - 1) {
            z = false;
        }
        return z;
    }

    public final synchronized boolean b() {
        boolean z;
        if (this.b > -1) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public final synchronized void c(Object obj) {
        int size = this.f6302a.size();
        while (true) {
            int i = size - 1;
            if (this.b >= i || i < 0) {
                break;
            }
            this.f6302a.pop();
            size = this.f6302a.size();
        }
        T push = this.f6302a.push(obj);
        this.b = this.f6302a.size() - 1;
        a aVar = this.c;
        if (aVar != null) {
            aVar.p();
        }
        a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.f(push, true);
        }
    }

    public final synchronized void d(Object obj) {
        if (this.f6302a.size() <= 0 || this.f6302a.search(obj) <= 0) {
            int size = this.f6302a.size();
            while (true) {
                int i = size - 1;
                if (this.b >= i || i < 0) {
                    break;
                }
                this.f6302a.pop();
                size = this.f6302a.size();
            }
            T push = this.f6302a.push(obj);
            this.b = this.f6302a.size() - 1;
            a aVar = this.c;
            if (aVar != null) {
                aVar.p();
            }
            a aVar2 = this.c;
            if (aVar2 != null) {
                aVar2.f(push, true);
            }
        }
    }

    public final synchronized void e() {
        if (!this.f6302a.isEmpty()) {
            int i = this.b + 1;
            this.b = i;
            if (i >= this.f6302a.size()) {
                this.b = this.f6302a.size() - 1;
                return;
            }
            T t = this.f6302a.get(this.b);
            a aVar = this.c;
            if (aVar != null) {
                aVar.f(t, true);
            }
        }
    }

    public final synchronized void f() {
        if (!this.f6302a.isEmpty()) {
            int i = this.b;
            if (i < 0) {
                this.b = -1;
                return;
            }
            T t = this.f6302a.get(i);
            this.b--;
            a aVar = this.c;
            if (aVar != null) {
                aVar.f(t, false);
            }
        }
    }

    /* compiled from: OperationStack.java */
    /* loaded from: classes10.dex */
    public interface a<T> {
        void f(T t, boolean z);

        default void p() {
        }
    }
}
