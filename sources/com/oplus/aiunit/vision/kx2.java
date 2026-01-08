package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.Address;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.oplus.aiunit.vision.r0m;
import java.util.Locale;
import kotlinx.coroutines.Deferred;

/* compiled from: CameraAddressResolver.java */
/* loaded from: classes8.dex */
public final class kx2 {
    public static final boolean i = fo7.h("detail.address.single.thread", true);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f6503a;
    public final Context b;
    public a d;
    public Deferred<Address> e;
    public c f;
    public Handler g;
    public final Object c = new Object();
    public Locale h = Locale.getDefault();

    /* compiled from: CameraAddressResolver.java */
    /* loaded from: classes8.dex */
    public interface a {
        void a(ix2 ix2, String str);
    }

    /* compiled from: CameraAddressResolver.java */
    /* loaded from: classes8.dex */
    public class b implements r0m.b<Address> {

        /* renamed from: a  reason: collision with root package name */
        public final double[] f6504a;

        public b(double[] dArr) {
            this.f6504a = dArr;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final Address a(r0m.c cVar) {
            Address c;
            try {
                cVar.c(2);
                synchronized (kx2.this.c) {
                    double[] dArr = this.f6504a;
                    double d = ((double) ((int) (dArr[0] * 1000000.0d))) / 1000000.0d;
                    dArr[0] = d;
                    double d2 = ((double) ((int) (dArr[1] * 1000000.0d))) / 1000000.0d;
                    dArr[1] = d2;
                    c = tyb.f10576a.a().c(d, d2, 3);
                }
                return c;
            } finally {
                cVar.c(0);
            }
        }
    }

    /* compiled from: CameraAddressResolver.java */
    /* loaded from: classes8.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final double[] f6505a;
        public volatile boolean b = false;

        public c(double[] dArr) {
            this.f6505a = dArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (kx2.this.c) {
                double[] dArr = this.f6505a;
                double d = ((double) ((int) (dArr[0] * 1000000.0d))) / 1000000.0d;
                dArr[0] = d;
                double d2 = ((double) ((int) (dArr[1] * 1000000.0d))) / 1000000.0d;
                dArr[1] = d2;
                Address c = tyb.f10576a.a().c(d, d2, 3);
                kx2.this.f = null;
                if (!this.b) {
                    kx2.this.a(c);
                }
            }
        }
    }

    public kx2(Context context, boolean z) {
        this.f6503a = z;
        this.b = context.getApplicationContext();
        if (i) {
            HandlerThread handlerThread = new HandlerThread("OriginDetailsGeocoder");
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            if (looper != null) {
                this.g = new Handler(looper);
                return;
            }
            throw new NullPointerException("looper is null");
        }
    }

    public final void a(Address address) {
        boolean z;
        String str = "";
        ix2 ix2 = null;
        if (address != null) {
            ix2 ix22 = new ix2(address);
            if (!gzb.f4865a.get()) {
                kg8.d("CameraAddressResolver", "getAddressInfoByAddress sInitSensorArea is false");
            } else {
                con g = gq1.g(ix22);
                if (g == null) {
                    kg8.b("CameraAddressResolver", 3, "getAddressInfoByAddress addressBean is null");
                } else {
                    if (TextUtils.isEmpty(g.d) && !TextUtils.isEmpty(g.c)) {
                        g.d = g.c;
                    }
                    if (!TextUtils.isEmpty(g.h)) {
                        z = "cn".equals(g.h.toLowerCase(Locale.ROOT));
                    } else {
                        z = false;
                    }
                    if (this.f6503a && (!z || gzb.e)) {
                        g.f2932a = str;
                        g.b = str;
                        g.c = str;
                        g.e = str;
                        g.f = str;
                        g.g = str;
                        g.h = str;
                        g.i = null;
                    }
                    str = gq1.w(this.b, g);
                }
            }
            ix2 = ix22;
        }
        a aVar = this.d;
        if (aVar != null) {
            aVar.a(ix2, str);
        }
    }
}
