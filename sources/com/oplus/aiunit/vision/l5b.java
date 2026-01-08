package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntelliFuncSwitchHelper.kt */
/* loaded from: classes10.dex */
public final class l5b extends Lambda implements Function0<Boolean> {
    public static final l5b INSTANCE = new l5b();

    public l5b() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(!NetworkMonitor.d());
    }
}
