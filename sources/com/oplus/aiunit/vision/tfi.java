package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RealCall.java */
/* loaded from: classes5.dex */
public final class tfi {

    /* renamed from: a  reason: collision with root package name */
    public final q6j f10333a;
    public final Request b;
    public final AtomicBoolean c = new AtomicBoolean(false);

    /* compiled from: RealCall.java */
    /* loaded from: classes5.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final Call$Callback f10334a;

        public a(et7 et7) {
            this.f10334a = et7;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: int */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Call$Callback call$Callback;
            tfi tfi;
            int i;
            boolean z;
            try {
                call$Callback = this.f10334a;
                tfi = tfi.this;
                i = 1;
                z = false;
                tfi.b(call$Callback, i);
            } catch (Exception e) {
                Object[] objArr = new Object[i];
                objArr[z ? 1 : 0] = e.toString();
                o0c.b("Epona->RealCall", "AsyncCall run failed and exception is %s", objArr);
                call$Callback.onReceive(Response.defaultErrorResponse());
            } finally {
                tfi.f10333a.a(this, z);
            }
        }
    }

    /* compiled from: RealCall.java */
    /* loaded from: classes5.dex */
    public static class b implements Call$Callback {

        /* renamed from: a  reason: collision with root package name */
        public Response f10335a = null;

        @Override // com.oplus.epona.Call$Callback
        public final void onReceive(Response response) {
            this.f10335a = response;
        }
    }

    public tfi(q6j q6j, Request request) {
        this.f10333a = q6j;
        this.b = request;
    }

    public final Response a() {
        q6j q6j = this.f10333a;
        if (this.c.getAndSet(true)) {
            if (o0c.f7858a) {
                Log.w("Epona->RealCall", "execute has been executed");
            }
            return Response.defaultErrorResponse();
        }
        try {
            try {
                q6j.getClass();
                b bVar = new b();
                b(bVar, false);
                return bVar.f10335a;
            } catch (Exception e) {
                o0c.b("Epona->RealCall", "call has exception:" + e.toString() + ", message:" + e.getMessage(), new Object[0]);
                Response errorResponse = Response.errorResponse(e.getMessage());
                q6j.getClass();
                return errorResponse;
            }
        } catch (Throwable th) {
            q6j.getClass();
            throw th;
        }
    }

    public final void b(Call$Callback call$Callback, boolean z) {
        ArrayList arrayList = new ArrayList(xb7.b().b);
        arrayList.add(new lw2());
        arrayList.add(new sw2());
        arrayList.add(new lkb());
        arrayList.add(xb7.b().e);
        Request request = this.b;
        if (arrayList.size() > 0) {
            ((v7b) arrayList.get(0)).a(new yfi(arrayList, 1, request, call$Callback, z));
            return;
        }
        call$Callback.onReceive(Response.errorResponse(request.getComponentName() + "#" + request.getActionName() + " cannot be proceeded"));
    }
}
