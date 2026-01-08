package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: CloudNetStateUtil.java */
/* loaded from: classes6.dex */
public final class kn3 extends ConnectivityManager.NetworkCallback {
    public static volatile kn3 c;

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArrayList f6388a = new CopyOnWriteArrayList();
    public volatile int b = -1;

    /* compiled from: CloudNetStateUtil.java */
    /* loaded from: classes6.dex */
    public interface a {
        @WorkerThread
        void onNetChange(int i);

        @WorkerThread
        void onNetConnected();
    }

    public static kn3 a() {
        if (c == null) {
            synchronized (kn3.class) {
                if (c == null) {
                    c = new kn3();
                }
            }
        }
        return c;
    }

    public static int b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        boolean z = false;
        if (connectivityManager == null) {
            el3.a("CloudNetStateUtil", "getNetworkStateImpl NETWORK_NONE0");
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                el3.a("CloudNetStateUtil", "getNetworkStateImpl activeNetInfo isAvailable:" + activeNetworkInfo.isAvailable() + ", isConnected:" + activeNetworkInfo.isConnected());
            }
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                if (NetworkInfo.State.CONNECTED == activeNetworkInfo.getState()) {
                    z = true;
                }
                el3.a("CloudNetStateUtil", "getNetworkStateImpl isConnected:" + z + ", activeNetInfo.getType:" + activeNetworkInfo.getType());
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
                if (networkInfo == null) {
                    return 5;
                }
                NetworkInfo.State state = networkInfo.getState();
                if (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING) {
                    return 1;
                }
                return 5;
            }
            el3.a("CloudNetStateUtil", "getNetworkStateImpl NETWORK_NONE1 activeNetInfo:" + activeNetworkInfo);
            return 0;
        } catch (Exception unused) {
            el3.b("CloudNetStateUtil", "getNetworkStateImpl");
            return -1;
        }
    }

    public final synchronized void c(int i) {
        boolean z;
        boolean z2;
        int i2 = this.b;
        boolean z3 = true;
        if (this.b != 0 || i <= 0) {
            z = false;
        } else {
            z = true;
        }
        if (this.b <= 0 || i > 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.b == -1 || this.b == i) {
            z3 = false;
        }
        this.b = i;
        el3.d("CloudNetStateUtil", "threadId:" + Thread.currentThread().getId() + ", refreshNetStateInfoImpl preNetworkState:" + i2 + " currentNetworkState:" + this.b + ", isNetConnected:" + z + ", isNetDisConnected:" + z2 + ", isNetChange:" + z3);
        Iterator it = this.f6388a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                if (z3) {
                    aVar.onNetChange(this.b);
                }
                if (z) {
                    aVar.onNetConnected();
                }
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
        super.onCapabilitiesChanged(network, networkCapabilities);
        if (!networkCapabilities.hasCapability(16)) {
            el3.d("CloudNetStateUtil", "onCapabilitiesChanged: none ");
        } else if (networkCapabilities.hasTransport(1)) {
            el3.a("CloudNetStateUtil", "onCapabilitiesChanged: wifi");
            c(1);
        } else if (networkCapabilities.hasTransport(0)) {
            el3.a("CloudNetStateUtil", "onCapabilitiesChanged: mobile");
            c(5);
        } else {
            el3.d("CloudNetStateUtil", "onCapabilitiesChanged: other");
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(@NonNull Network network) {
        super.onLost(network);
        el3.a("CloudNetStateUtil", "onLost network");
        c(0);
    }
}
