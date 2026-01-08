package com.oplus.aiunit.vision;

import com.oplus.miragewindow.OplusCastScreenState;
import com.oplus.miragewindow.OplusMirageWindowManager;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusMirageWindowManagerWrapper.kt */
/* loaded from: classes9.dex */
public final class qhe {
    @JvmStatic
    public static final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (OplusCastScreenState oplusCastScreenState : OplusMirageWindowManager.getInstance().getCastScreenStateList()) {
            Intrinsics.checkNotNull(oplusCastScreenState);
            arrayList.add(new sge(oplusCastScreenState));
        }
        return arrayList;
    }
}
