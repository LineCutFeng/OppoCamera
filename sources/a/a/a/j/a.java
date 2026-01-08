package a.a.a.j;

import a.a.a.j.f;
import android.text.TextUtils;
import com.oplus.aiunit.vision.jgo;
import com.oplus.log.uploader.UploadManager;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: Logan.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public b f10a;

    public final void a(UploadManager.b bVar) {
        b bVar2 = this.f10a;
        if (bVar2 == null) {
            throw new RuntimeException("Please initialize Logan first");
        } else if (!TextUtils.isEmpty(bVar2.b)) {
            f fVar = new f();
            fVar.f14a = f.a.FLUSH;
            fVar.b = bVar;
            bVar2.f11a.add(fVar);
            c cVar = bVar2.d;
            if (cVar != null && !cVar.e) {
                synchronized (cVar.f12a) {
                    cVar.f12a.notify();
                }
            }
        }
    }

    public final void b(String str, String str2, byte b, int i) {
        b bVar = this.f10a;
        if (bVar == null) {
            throw new RuntimeException("Please initialize Logan first");
        } else if (!TextUtils.isEmpty(str2)) {
            f fVar = new f();
            fVar.f14a = f.a.WRITE;
            jgo jgo = new jgo();
            String name = Thread.currentThread().getName();
            long id = Thread.currentThread().getId();
            jgo.f5893a = str;
            jgo.c = str2;
            jgo.b = b;
            jgo.f = System.currentTimeMillis();
            jgo.g = i;
            jgo.d = id;
            jgo.e = name;
            fVar.c = jgo;
            ConcurrentLinkedQueue<f> concurrentLinkedQueue = bVar.f11a;
            if (((long) concurrentLinkedQueue.size()) < bVar.c) {
                concurrentLinkedQueue.add(fVar);
                c cVar = bVar.d;
                if (cVar != null && !cVar.e) {
                    synchronized (cVar.f12a) {
                        cVar.f12a.notify();
                    }
                }
            }
        }
    }
}
