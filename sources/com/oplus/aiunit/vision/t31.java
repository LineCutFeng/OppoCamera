package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.lyb;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class t31 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Object obj = hw8.c;
        if (!lyb.c) {
            kg8.c("LocationInfoUpdateManager", 5, oyb.INSTANCE);
            lyb.a aVar = lyb.d;
            sw8 sw8 = hw8.e;
            sw8.getClass();
            Intrinsics.checkNotNullParameter(aVar, "receiver");
            ((HashSet) sw8.d.getValue()).add(aVar);
            lyb.c = true;
        }
    }
}
