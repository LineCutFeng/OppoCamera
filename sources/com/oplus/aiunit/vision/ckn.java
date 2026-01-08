package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTypeUtils.kt */
/* loaded from: classes11.dex */
public final class ckn extends Lambda implements Function0<String> {
    final /* synthetic */ String $mime;
    final /* synthetic */ int $profile;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ckn(String str, int i) {
        super(0);
        this.$mime = str;
        this.$profile = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getVideoProfile] mime = " + this.$mime + " profile = " + this.$profile;
    }
}
