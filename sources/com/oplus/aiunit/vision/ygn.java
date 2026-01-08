package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoParser.kt */
/* loaded from: classes11.dex */
public final class ygn extends Lambda implements Function0<String> {
    final /* synthetic */ i0d $oliveVideo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ygn(i0d i0d) {
        super(0);
        this.$oliveVideo = i0d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[parseAndCheckOliveType] video is invalid, offset: " + this.$oliveVideo.b + ", length: " + this.$oliveVideo.c;
    }
}
