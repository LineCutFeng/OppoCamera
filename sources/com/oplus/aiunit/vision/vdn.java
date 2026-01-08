package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RefreshRateUpdater.kt */
/* loaded from: classes11.dex */
public final class vdn extends Lambda implements Function0<String> {
    public static final vdn INSTANCE = new vdn();

    public vdn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setRefreshRate] screenAbility is null! set failed. check what happened.";
    }
}
