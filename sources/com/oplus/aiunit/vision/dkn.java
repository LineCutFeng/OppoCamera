package com.oplus.aiunit.vision;

import java.io.IOException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTypeUtils.kt */
/* loaded from: classes11.dex */
public final class dkn extends Lambda implements Function0<String> {
    final /* synthetic */ IOException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dkn(IOException iOException) {
        super(0);
        this.$e = iOException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getVideoProfile] is error ,error msg = " + this.$e.getMessage();
    }
}
