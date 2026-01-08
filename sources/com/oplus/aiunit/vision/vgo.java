package com.oplus.aiunit.vision;

import android.content.Context;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.util.ArrayList;

/* compiled from: IDCache.java */
/* loaded from: classes3.dex */
public final class vgo implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f11257a;
    public final /* synthetic */ ygo b;

    public vgo(ygo ygo, Context context) {
        this.b = ygo;
        this.f11257a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(OpenIDHelper.OUID);
        ygo ygo = this.b;
        ygo.c(this.f11257a, arrayList, true);
        ygo.f12115a.remove(OpenIDHelper.OUID);
    }
}
