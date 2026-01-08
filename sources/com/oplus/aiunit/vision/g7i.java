package com.oplus.aiunit.vision;

import android.os.Message;
import java.util.HashMap;

/* compiled from: ProjectionPlayerHelper.java */
/* loaded from: classes9.dex */
public final class g7i {
    static {
        new HashMap();
    }

    public static void a(g7i g7i, boolean z) {
        g7i.getClass();
        kg8.e("ProjectionPlayerHelper", "onPermissionResult:" + z, null);
        Boolean valueOf = Boolean.valueOf(z);
        g7i.getClass();
        Message.obtain(null, 2, valueOf).sendToTarget();
    }
}
