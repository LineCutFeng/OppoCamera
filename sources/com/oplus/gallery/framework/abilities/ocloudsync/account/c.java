package com.oplus.gallery.framework.abilities.ocloudsync.account;

import com.oplus.aiunit.vision.kim;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AccountManager.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<Unit> {
    public static final c INSTANCE = new c();

    public c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kim.c(R$string.cloudsync_open_frequent_calls);
    }
}
