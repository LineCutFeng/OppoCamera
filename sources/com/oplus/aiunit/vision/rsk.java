package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.kr4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: SingletonConnectivityReceiver.java */
/* loaded from: classes5.dex */
public final class rsk {
    public static volatile rsk d;

    /* renamed from: a  reason: collision with root package name */
    public final c f9605a;
    @GuardedBy("this")
    public final HashSet b = new HashSet();
    @GuardedBy("this")
    public boolean c;

    /* compiled from: SingletonConnectivityReceiver.java */
    /* loaded from: classes5.dex */
    public class a implements a79<ConnectivityManager> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f9606a;

        public a(Context context) {
            this.f9606a = context;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.a79
        public final ConnectivityManager get() {
            return (ConnectivityManager) this.f9606a.getSystemService("connectivity");
        }
    }

    /* compiled from: SingletonConnectivityReceiver.java */
    /* loaded from: classes5.dex */
    public class b implements kr4.a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.kr4.a
        public final void a(boolean z) {
            ArrayList arrayList;
            l9n.a();
            synchronized (rsk.this) {
                arrayList = new ArrayList(rsk.this.b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((kr4.a) it.next()).a(z);
            }
        }
    }

    /* compiled from: SingletonConnectivityReceiver.java */
    @RequiresApi(24)
    /* loaded from: classes5.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f9608a;
        public final kr4.a b;
        public final a79<ConnectivityManager> c;
        public final a d = new a();

        /* compiled from: SingletonConnectivityReceiver.java */
        /* loaded from: classes5.dex */
        public class a extends ConnectivityManager.NetworkCallback {
            public a() {
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(@NonNull Network network) {
                l9n.e().post(new ssk(this, true));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(@NonNull Network network) {
                l9n.e().post(new ssk(this, false));
            }
        }

        public c(z69 z69, b bVar) {
            this.c = z69;
            this.b = bVar;
        }
    }

    public rsk(@NonNull Context context) {
        this.f9605a = new c(new z69(new a(context)), new b());
    }

    public static rsk a(@NonNull Context context) {
        if (d == null) {
            synchronized (rsk.class) {
                if (d == null) {
                    d = new rsk(context.getApplicationContext());
                }
            }
        }
        return d;
    }

    @GuardedBy("this")
    public final void b() {
        boolean z;
        if (!this.c && !this.b.isEmpty()) {
            c cVar = this.f9605a;
            a79<ConnectivityManager> a79 = cVar.c;
            boolean z2 = true;
            if (a79.get().getActiveNetwork() != null) {
                z = true;
            } else {
                z = false;
            }
            cVar.f9608a = z;
            try {
                a79.get().registerDefaultNetworkCallback(cVar.d);
            } catch (RuntimeException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e);
                }
                z2 = false;
            }
            this.c = z2;
        }
    }
}
