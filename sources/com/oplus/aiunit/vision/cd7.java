package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tc7;
import com.oplus.aiunit.vision.wc7;
import java.util.Iterator;

/* compiled from: ExceptionHandler.java */
/* loaded from: classes6.dex */
public final class cd7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ad7 f2734a;

    /* compiled from: ExceptionHandler.java */
    /* loaded from: classes6.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj = wc7.f11642a;
            wc7 wc7 = wc7.b.f11644a;
            wc7.getClass();
            wc7.a aVar = new wc7.a();
            while (aVar.b) {
                Iterator it = aVar.next().iterator();
                while (it.hasNext()) {
                    cd7.this.f2734a.f1872a.getClass();
                    tc7.a.f10286a.f((ExceptionEntity) it.next());
                }
                aVar.remove();
            }
        }
    }

    public cd7(ad7 ad7) {
        this.f2734a = ad7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2734a.d.execute(new a());
    }
}
