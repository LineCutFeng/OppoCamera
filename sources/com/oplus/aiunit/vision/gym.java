package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class gym extends Lambda implements Function0<String> {
    public static final gym INSTANCE = new gym();

    public gym() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadLocalMediaItems, travelItemMap is empty";
    }
}
