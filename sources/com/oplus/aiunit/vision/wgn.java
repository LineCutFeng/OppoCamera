package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ch6;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoParser.kt */
/* loaded from: classes11.dex */
public final class wgn extends Lambda implements Function0<String> {
    final /* synthetic */ ch6.b $fileInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wgn(ch6.b bVar) {
        super(0);
        this.$fileInfo = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[parseAndCheckFileInfo] unsupported:" + this.$fileInfo;
    }
}
