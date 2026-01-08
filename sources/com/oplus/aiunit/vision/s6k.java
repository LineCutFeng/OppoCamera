package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareConvertHelper.kt */
/* loaded from: classes8.dex */
public final class s6k extends Lambda implements Function0<String> {
    public static final s6k INSTANCE = new s6k();

    public s6k() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[convertToFileProviderUriMap] packageName is null, getUriFromFile failed!";
    }
}
