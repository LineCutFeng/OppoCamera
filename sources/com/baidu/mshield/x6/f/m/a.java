package com.baidu.mshield.x6.f.m;

import android.annotation.TargetApi;
import com.baidu.mshield.x6.f.f;

/* compiled from: FinRunnable.java */
@TargetApi(9)
/* loaded from: classes.dex */
public abstract class a implements d<a> {

    /* renamed from: a  reason: collision with root package name */
    public int f1030a;

    public a() {
        this(5);
    }

    /* renamed from: a */
    public int compareTo(a aVar) {
        try {
            return aVar.f1030a - this.f1030a;
        } catch (Throwable th) {
            f.b(th);
            return 0;
        }
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    public a(int i) {
        this.f1030a = i;
    }
}
