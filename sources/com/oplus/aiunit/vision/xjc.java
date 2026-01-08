package com.oplus.aiunit.vision;

import android.media.MediaFormat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaDetailsExtractor.kt */
/* loaded from: classes10.dex */
public final class xjc extends Lambda implements Function0<String> {
    final /* synthetic */ MediaFormat $format;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xjc(MediaFormat mediaFormat) {
        super(0);
        this.$format = mediaFormat;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<getVideoInfo> format = " + this.$format;
    }
}
