package com.baidu.mshield.x0.h;

import android.content.Context;
import com.baidu.mshield.x0.d.d;
import com.baidu.mshield.x0.d.h.b;
import com.baidu.mshield.x6.EngineImpl;

/* compiled from: ReflectHelper.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static volatile long f1006a;

    /* compiled from: ReflectHelper.java */
    /* renamed from: com.baidu.mshield.x0.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0042a extends b {
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;
        public final /* synthetic */ Context d;
        public final /* synthetic */ int e;

        public C0042a(a aVar, int i, long j, Context context, int i2) {
            this.b = i;
            this.c = j;
            this.d = context;
            this.e = i2;
        }

        @Override // com.baidu.mshield.x0.d.h.b
        public void a() {
            try {
                if (this.b == 1) {
                    synchronized (a.class) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (a.f1006a == 0 || currentTimeMillis - a.f1006a >= this.c) {
                            long unused = a.f1006a = currentTimeMillis;
                            EngineImpl.getInstance(this.d).uccs(this.e, this.b);
                            return;
                        }
                        return;
                    }
                }
                EngineImpl.getInstance(this.d).uccs(this.e, this.b);
            } catch (Throwable th) {
                d.a(th);
            }
        }
    }

    public void a(Context context, int i, int i2, long j) {
        com.baidu.mshield.x0.d.h.d.b().a(new C0042a(this, i2, j, context, i));
    }
}
