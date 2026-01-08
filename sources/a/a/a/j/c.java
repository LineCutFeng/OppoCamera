package a.a.a.j;

import com.oplus.aiunit.vision.ago;
import com.oplus.aiunit.vision.ico;
import com.oplus.aiunit.vision.jn7;
import com.oplus.aiunit.vision.lfo;
import com.oplus.log.Logger;
import java.io.File;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: LoganThread.java */
/* loaded from: classes.dex */
public final class c extends Thread {
    public boolean e;
    public File f;
    public boolean g;
    public long h;
    public lfo i;
    public final ConcurrentLinkedQueue<f> j;
    public final String k;
    public final String l;
    public final String m;
    public final long n;
    public final long o;
    public final long p;
    public final String q;
    public final String r;
    public ago s;

    /* renamed from: a  reason: collision with root package name */
    public final Object f12a = new Object();
    public final Object b = new Object();
    public volatile boolean d = true;
    public final ico c = new ico();
    public final jn7 t = new jn7();

    /* compiled from: LoganThread.java */
    /* loaded from: classes.dex */
    public class a implements ago {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.ago
        public final void a(String str, int i) {
            ago ago = c.this.s;
            if (ago != null) {
                ago.a(str, i);
            }
        }
    }

    public c(ConcurrentLinkedQueue<f> concurrentLinkedQueue, String str, String str2, long j, long j2, long j3, String str3, String str4, String str5) {
        new ConcurrentLinkedQueue();
        this.j = concurrentLinkedQueue;
        this.k = str;
        this.l = str2;
        this.m = str5;
        this.n = j;
        this.o = j2;
        this.p = j3;
        this.q = str3;
        this.r = str4;
    }

    /* JADX WARNING: Removed duplicated region for block: B:116:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01f2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(a.a.a.j.f r17) {
        /*
        // Method dump skipped, instructions count: 621
        */
        throw new UnsupportedOperationException("Method not decompiled: a.a.a.j.c.a(a.a.a.j.f):void");
    }

    public final void b() {
        lfo lfo = this.i;
        if (lfo != null) {
            lfo.logan_flush();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        super.run();
        while (this.d) {
            synchronized (this.f12a) {
                this.e = true;
                try {
                    f poll = this.j.poll();
                    if (poll == null) {
                        this.e = false;
                        this.f12a.wait();
                        this.e = true;
                    } else {
                        a(poll);
                    }
                } catch (InterruptedException e) {
                    if (Logger.isDebug()) {
                        e.printStackTrace();
                    }
                    this.e = false;
                }
            }
        }
    }
}
