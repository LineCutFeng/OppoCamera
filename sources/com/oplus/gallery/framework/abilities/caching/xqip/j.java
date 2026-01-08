package com.oplus.gallery.framework.abilities.caching.xqip;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class j extends Lambda implements Function0<String> {
    public static final j INSTANCE = new j();

    public j() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "buildXqipDiskCache loadTimeNode is empty!";
    }
}
