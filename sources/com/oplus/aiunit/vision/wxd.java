package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDecoderExt.kt */
/* loaded from: classes8.dex */
public final class wxd extends Lambda implements Function0<String> {
    public static final wxd INSTANCE = new wxd();

    public wxd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isLivePhoto] Failed to decode live photo. Is XMP format error?";
    }
}
