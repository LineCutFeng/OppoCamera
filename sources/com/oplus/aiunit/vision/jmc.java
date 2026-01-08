package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaProviderNotifier.kt */
/* loaded from: classes8.dex */
public final class jmc extends Lambda implements Function0<String> {
    public static final jmc INSTANCE = new jmc();

    public jmc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "call MediaStore.AUTHORITY_URI CALL_METHOD_GALLERY_CHANGE_BROWSE_ORDER failed";
    }
}
