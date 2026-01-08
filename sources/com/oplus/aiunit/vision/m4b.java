package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntegratePermissionManager.kt */
/* loaded from: classes8.dex */
public final class m4b extends Lambda implements Function0<Boolean> {
    public static final m4b INSTANCE = new m4b();

    public m4b() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_authorizing_on_secondary_display", false, 6));
    }
}
