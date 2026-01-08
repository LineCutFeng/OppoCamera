package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class ip1 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5581a;
    public s9a b;
    public zma c;
    public volatile int d;
    public final HashMap<Object, Object> e = new HashMap<>();

    public ip1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5581a = context;
    }

    public final void a(int i, int i2) {
        mzb.b("Engine", "change state from " + i + " to " + i2);
        zma zma = this.c;
        if (zma != null) {
            zma.a(i2);
        }
    }

    public final <V> V b(ate ate) {
        Intrinsics.checkNotNullParameter(ate, "params");
        V v = (V) this.e.get(ate);
        if (v != null) {
            return v;
        }
        return null;
    }

    public final boolean d() {
        if (this.d == 1) {
            return true;
        }
        return false;
    }

    public abstract void e();

    public abstract boolean f();

    public abstract void g();

    @WorkerThread
    public final void h() {
        int i;
        int i2;
        mzb.b("Engine", "engine release:" + this);
        if (this.d == 1) {
            l();
        }
        synchronized (this) {
            i = this.d;
            if (this.d == 0) {
                e();
                this.d = 2;
            }
            i2 = this.d;
            Unit unit = Unit.INSTANCE;
        }
        if (i != i2) {
            a(i, i2);
        }
    }

    @WorkerThread
    public final void i() {
        mzb.c("Engine", "engine restart:" + this);
        l();
        j();
    }

    @WorkerThread
    public final boolean j() {
        int i;
        int i2;
        String str;
        int i3;
        s9a s9a;
        synchronized (this) {
            i = this.d;
            i2 = 0;
            if (this.d == 0) {
                this.d = 3;
                try {
                    if (f()) {
                        this.d = 1;
                    } else {
                        this.d = 0;
                    }
                } catch (Exception e) {
                    this.d = 0;
                    throw e;
                }
            } else if (this.d == 2) {
                str = "engine is released, cant start again, please use new";
                i2 = -3;
                i3 = this.d;
                Unit unit = Unit.INSTANCE;
            }
            str = null;
            i3 = this.d;
            Unit unit = Unit.INSTANCE;
        }
        if (i != i3) {
            a(i, i3);
        }
        if (!(i2 == 0 || (s9a = this.b) == null)) {
            s9a.onError(i2, str);
        }
        mzb.b("Engine", "engine start:" + this + ", " + d() + ", version:4.3.2");
        return d();
    }

    @WorkerThread
    public final void l() {
        int i;
        int i2;
        mzb.b("Engine", "engine stop:" + this);
        synchronized (this) {
            i = this.d;
            if (this.d == 1) {
                g();
                this.d = 0;
            }
            i2 = this.d;
            Unit unit = Unit.INSTANCE;
        }
        if (i != i2) {
            a(i, i2);
        }
    }
}
