package com.oplus.aiunit.vision;

import java.io.InputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportVideoOperation.kt */
/* loaded from: classes8.dex */
public final class dk7 extends Lambda implements Function0<String> {
    final /* synthetic */ String $fType;
    final /* synthetic */ wod $this_run;
    final /* synthetic */ tj7 $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dk7(String str, tj7 tj7, wod wod) {
        super(0);
        this.$fType = str;
        this.$this_runCatching = tj7;
        this.$this_run = wod;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("exportVideoFile: video's type=");
        sb.append(this.$fType);
        sb.append(", length=");
        tj7 tj7 = this.$this_runCatching;
        wod wod = this.$this_run;
        tj7.getClass();
        InputStream c = wod.c();
        int available = c != null ? c.available() : -1;
        if (c != null) {
            c.close();
        }
        sb.append(available);
        return sb.toString();
    }
}
