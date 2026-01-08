package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.h6n;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class luc implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        xtc xtc = muc.o;
        long j = (long) xtc.f12261a;
        String str = xtc.j;
        try {
            kg8.d("MemoriesProviderHelper", "setTheme setId:" + j + ", theme:" + str);
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 3;
            aVar.g = "_id = " + j;
            aVar.f = new zuc(str);
            aVar.a().a();
        } catch (Exception e) {
            kg8.K("MemoriesProviderHelper", "setTheme error:", e);
        }
    }
}
