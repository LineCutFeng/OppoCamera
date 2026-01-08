package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSCacheManager.kt */
/* loaded from: classes8.dex */
public final class epb extends Lambda implements Function0<String> {
    public static final epb INSTANCE = new epb();

    public epb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[cacheLnsDrawableToDisk] lnsDrawableToByteArray failed since data is null";
    }
}
