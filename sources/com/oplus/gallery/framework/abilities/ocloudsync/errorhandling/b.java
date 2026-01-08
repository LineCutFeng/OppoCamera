package com.oplus.gallery.framework.abilities.ocloudsync.errorhandling;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ErrorHandler.kt */
/* loaded from: classes9.dex */
public final class b extends Lambda implements Function0<String> {
    public static final b INSTANCE = new b();

    public b() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "cancelRetry: canceled";
    }
}
