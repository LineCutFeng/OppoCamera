package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.goc;

/* compiled from: BaseTask.java */
/* loaded from: classes9.dex */
public abstract class tw1 implements Comparable<tw1> {

    /* renamed from: a  reason: collision with root package name */
    public Context f10554a;
    public goc.b b;
    public dmb c;
    public volatile boolean d = false;

    public abstract int a();

    public abstract int b();

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(tw1 tw1) {
        tw1 tw12 = tw1;
        if (tw12 != null) {
            return a() - tw12.a();
        }
        return 0;
    }

    public void d() {
        goc.b bVar = this.b;
        b();
        bVar.getClass();
        goc.b bVar2 = this.b;
        System.currentTimeMillis();
        bVar2.getClass();
    }

    public abstract void e();

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public void f(@NonNull Context context, @NonNull dmb dmb) {
        this.f10554a = context;
        this.c = dmb;
        System.currentTimeMillis();
        this.b = new goc.b();
    }

    public final void g(@NonNull Context context, @NonNull dmb dmb) {
        if (!this.d) {
            f(context, dmb);
            e();
            d();
        }
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return super.hashCode();
    }
}
