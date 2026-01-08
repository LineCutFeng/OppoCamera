package com.oplus.aiunit.vision;

import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import java.util.List;

/* compiled from: RealInterceptorChain.java */
/* loaded from: classes5.dex */
public final class yfi {

    /* renamed from: a  reason: collision with root package name */
    public final List<v7b> f12542a;
    public final int b;
    public final Request c;
    public final Call$Callback d;
    public final boolean e;

    public yfi(List<v7b> list, int i, Request request, Call$Callback call$Callback, boolean z) {
        this.f12542a = list;
        this.b = i;
        this.c = request;
        this.d = call$Callback;
        this.e = z;
    }

    public final void a() {
        int size = this.f12542a.size();
        int i = this.b;
        if (i < size) {
            List<v7b> list = this.f12542a;
            list.get(i).a(new yfi(list, i + 1, this.c, this.d, this.e));
            return;
        }
        StringBuilder sb = new StringBuilder();
        Request request = this.c;
        sb.append(request.getComponentName());
        sb.append("#");
        sb.append(request.getActionName());
        sb.append(" cannot be proceeded");
        this.d.onReceive(Response.errorResponse(sb.toString()));
    }
}
