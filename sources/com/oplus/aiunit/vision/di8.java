package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ssl;
import com.oplus.gallery.foundation.gstartup.a;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class di8 implements ssl.c {
    @Override // com.oplus.aiunit.vision.ssl.c
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        a.f = true;
        a.e = null;
        kg8.i("GStartup", ji8.INSTANCE, 2);
        Object obj = a.d;
        synchronized (obj) {
            obj.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }
}
