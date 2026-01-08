package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BaseCache.java */
/* loaded from: classes3.dex */
public final class sgo implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f9924a;
    public final /* synthetic */ List b;
    public final /* synthetic */ xgo c;

    public sgo(xgo xgo, Context context, ArrayList arrayList) {
        this.c = xgo;
        this.f9924a = context;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.c(this.f9924a, this.b, true);
    }
}
