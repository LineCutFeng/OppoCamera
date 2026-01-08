package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class hym extends Lambda implements Function0<String> {
    public static final hym INSTANCE = new hym();

    public hym() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadLocalMediaItems, cursor is null or empty";
    }
}
