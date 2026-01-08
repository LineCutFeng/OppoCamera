package a.a.a.j;

import android.text.TextUtils;
import com.oplus.aiunit.vision.fdo;
import java.text.SimpleDateFormat;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: LoganControlCenter.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentLinkedQueue<f> f11a;
    public final String b;
    public final long c;
    public c d;

    public b(fdo fdo) {
        boolean z;
        ConcurrentLinkedQueue<f> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.f11a = concurrentLinkedQueue;
        new SimpleDateFormat("yyyy-MM-dd");
        if (TextUtils.isEmpty(fdo.f4091a) || TextUtils.isEmpty(fdo.b) || fdo.g == null || fdo.h == null) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String str = fdo.b;
            this.b = str;
            String str2 = fdo.f4091a;
            String str3 = fdo.c;
            long j = fdo.e;
            long j2 = fdo.f;
            long j3 = fdo.d;
            this.c = 500;
            String str4 = new String(fdo.g);
            String str5 = new String(fdo.h);
            if (this.d == null) {
                c cVar = new c(concurrentLinkedQueue, str2, str, j, j3, j2, str4, str5, str3);
                this.d = cVar;
                cVar.setName("logan-thread");
                this.d.start();
                return;
            }
            return;
        }
        throw new NullPointerException("config's param is invalid");
    }
}
