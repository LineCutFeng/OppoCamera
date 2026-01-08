package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiUpdateJob.kt */
/* loaded from: classes8.dex */
public final class zgh extends Lambda implements Function0<String> {
    public static final zgh INSTANCE = new zgh();

    public zgh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadPoiFile, poiCache is empty";
    }
}
