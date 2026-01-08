package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OriginalDownloadProxy.kt */
/* loaded from: classes7.dex */
public final class oke extends Lambda implements Function0<String> {
    public static final oke INSTANCE = new oke();

    public oke() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getMediaItemByIndex] cannot get media item cause mediaItemGetter is null";
    }
}
