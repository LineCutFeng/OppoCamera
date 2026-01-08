package com.baidu.mshield.x0.d.h;

import android.annotation.TargetApi;
import com.baidu.mshield.x0.d.d;

/* compiled from: SecRunnable.java */
@TargetApi(9)
/* loaded from: classes.dex */
public abstract class b implements a<b> {

    /* renamed from: a  reason: collision with root package name */
    public int f999a;

    public b() {
        this(5);
    }

    /* renamed from: a */
    public int compareTo(b bVar) {
        try {
            return bVar.f999a - this.f999a;
        } catch (Throwable th) {
            d.a(th);
            return 0;
        }
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    public b(int i) {
        this.f999a = i;
    }
}
