package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncStateInfoCreator.kt */
/* loaded from: classes9.dex */
public final class j extends Lambda implements Function0<String> {
    public static final j INSTANCE = new j();

    public j() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "formatDate error : user may change mobile time";
    }
}
