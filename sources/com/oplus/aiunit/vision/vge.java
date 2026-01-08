package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.customize.OplusCustomizeRestrictionManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusCustomizeRestrictionManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class vge {
    @JvmStatic
    public static final boolean a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return OplusCustomizeRestrictionManager.getInstance(context).isPrivateSafeDisabled();
    }
}
