package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ResolveInfoModel.kt */
/* loaded from: classes10.dex */
public final class rwi extends Lambda implements Function0<String> {
    public static final rwi INSTANCE = new rwi();

    public rwi() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getSortedResolveInfo: context or packageManager is null";
    }
}
