package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RealCall.java */
/* loaded from: classes6.dex */
public final class sfi {

    /* renamed from: a  reason: collision with root package name */
    public final r6j f9906a;
    public final Request b;
    public final AtomicBoolean c = new AtomicBoolean(false);

    /* compiled from: RealCall.java */
    /* loaded from: classes6.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final wv2 f9907a;

        public a(rg0 rg0) {
            this.f9907a = rg0;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: int */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            wv2 wv2;
            sfi sfi;
            int i;
            boolean z;
            try {
                wv2 = this.f9907a;
                sfi = sfi.this;
                i = 1;
                z = false;
                sfi.a(wv2, i);
            } catch (Exception e) {
                Object[] objArr = new Object[i];
                objArr[z ? 1 : 0] = e.toString();
                k0c.c("RealCall", "AsyncCall run failed and exception is %s", objArr);
                wv2.onReceive(Response.defaultErrorResponse());
            } finally {
                sfi.f9906a.a(this, z);
            }
        }
    }

    /* compiled from: RealCall.java */
    /* loaded from: classes6.dex */
    public static class b implements wv2 {

        /* renamed from: a  reason: collision with root package name */
        public Response f9908a = null;

        @Override // com.oplus.aiunit.vision.wv2
        public final void onReceive(Response response) {
            this.f9908a = response;
        }
    }

    public sfi(r6j r6j, Request request) {
        this.f9906a = r6j;
        this.b = request;
    }

    public final void a(wv2 wv2, boolean z) {
        ArrayList arrayList = new ArrayList(yb7.b().f12481a);
        arrayList.add(new mw2());
        arrayList.add(new tw2());
        arrayList.add(new mkb());
        arrayList.add(new com.heytap.epona.interceptor.a());
        Request request = this.b;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        if (arrayList2.size() > 0) {
            ((x7b) arrayList2.get(0)).a(new agi(arrayList2, 1, request, wv2, z));
            return;
        }
        wv2.onReceive(Response.defaultErrorResponse());
    }
}
