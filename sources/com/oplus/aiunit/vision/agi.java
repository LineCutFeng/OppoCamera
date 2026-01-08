package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;
import java.util.ArrayList;

/* compiled from: RealInterceptorChain.java */
/* loaded from: classes6.dex */
public final class agi {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f1924a;
    public final int b;
    public final Request c;
    public final wv2 d;
    public final boolean e;

    public agi(ArrayList arrayList, int i, Request request, wv2 wv2, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        this.f1924a = arrayList2;
        arrayList2.addAll(arrayList);
        this.b = i;
        this.c = request;
        this.d = wv2;
        this.e = z;
    }

    public final void a() {
        ArrayList arrayList = this.f1924a;
        int size = arrayList.size();
        int i = this.b;
        if (i < size) {
            ((x7b) arrayList.get(i)).a(new agi(arrayList, i + 1, this.c, this.d, this.e));
            return;
        }
        this.d.onReceive(Response.defaultErrorResponse());
    }
}
