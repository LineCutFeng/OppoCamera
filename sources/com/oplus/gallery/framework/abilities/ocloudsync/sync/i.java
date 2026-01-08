package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GallerySyncManager.kt */
/* loaded from: classes9.dex */
public final class i extends Lambda implements Function0<String> {
    public static final i INSTANCE = new i();

    public i() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "skipSync";
    }
}
