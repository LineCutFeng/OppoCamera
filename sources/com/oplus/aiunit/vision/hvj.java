package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SendByAppsFragment.kt */
/* loaded from: classes10.dex */
public final class hvj extends Lambda implements Function0<String> {
    public static final hvj INSTANCE = new hvj();

    public hvj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateResolveInfo: context or packageManager is null";
    }
}
