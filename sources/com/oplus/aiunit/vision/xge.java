package com.oplus.aiunit.vision;

import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusDevicepolicyManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class xge {
    @JvmStatic
    public static final boolean a() {
        Intrinsics.checkNotNullParameter("persist.sys.disable_file_shared", "name");
        return OplusDevicepolicyManager.getInstance().getBoolean("persist.sys.disable_file_shared", 1, false);
    }
}
