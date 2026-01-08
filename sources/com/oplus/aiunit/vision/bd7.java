package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.xc7;
import java.util.Iterator;

/* compiled from: ExceptionHandler.java */
/* loaded from: classes11.dex */
public final class bd7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zc7 f2316a;

    /* compiled from: ExceptionHandler.java */
    /* loaded from: classes11.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj = xc7.f12050a;
            xc7 xc7 = xc7.b.f12052a;
            xc7.getClass();
            xc7.a aVar = new xc7.a();
            while (aVar.b) {
                Iterator it = aVar.next().iterator();
                while (it.hasNext()) {
                    bd7.this.f2316a.f12930a.h((yc7) it.next());
                }
                aVar.remove();
            }
        }
    }

    public bd7(zc7 zc7) {
        this.f2316a = zc7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2316a.d.execute(new a());
    }
}
