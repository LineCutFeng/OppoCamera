package com.oplus.gallery.framework.abilities.ocloudsync.account;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AccountManager.kt */
/* loaded from: classes9.dex */
public final class a extends Lambda implements Function0<String> {
    public static final a INSTANCE = new a();

    public a() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[authorize] network permission don't agree";
    }
}
