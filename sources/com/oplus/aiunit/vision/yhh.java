package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutFetcher.kt */
/* loaded from: classes8.dex */
public final class yhh extends Lambda implements Function0<String> {
    public static final yhh INSTANCE = new yhh();

    public yhh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[fetch] fetch popout result failed because of URI_PERMISSION denied or create output file failed.";
    }
}
