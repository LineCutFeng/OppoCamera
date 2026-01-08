package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSCacheManager.kt */
/* loaded from: classes8.dex */
public final class ipb extends Lambda implements Function0<String> {
    public static final ipb INSTANCE = new ipb();

    public ipb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getLnSDrawableDataFromDiskCache] failed since getData error.";
    }
}
