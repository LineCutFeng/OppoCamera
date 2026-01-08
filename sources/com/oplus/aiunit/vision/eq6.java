package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneVM.kt */
/* loaded from: classes11.dex */
public final class eq6 extends Lambda implements Function0<String> {
    final /* synthetic */ y1a $fileInfo;
    final /* synthetic */ long $timeStamp;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eq6(y1a y1a, long j) {
        super(0);
        this.$fileInfo = y1a;
        this.$timeStamp = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clickDone, height =" + ((gpc) this.$fileInfo).b + ", timeStamp:" + this.$timeStamp;
    }
}
