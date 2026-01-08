package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaProviderNotifier.kt */
/* loaded from: classes8.dex */
public final class mmc extends Lambda implements Function0<String> {
    public static final mmc INSTANCE = new mmc();

    public mmc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "call MediaStore.AUTHORITY_URI CALL_METHOD_GALLERY_ALLOW_ACCESS_MEDIA failed";
    }
}
