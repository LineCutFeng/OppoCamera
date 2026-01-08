package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineModule.kt */
/* loaded from: classes10.dex */
public final class gcm extends Lambda implements Function0<String> {
    final /* synthetic */ yol $newFontInfo;
    final /* synthetic */ yol $oldFontInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gcm(yol yol, yol yol2) {
        super(0);
        this.$newFontInfo = yol;
        this.$oldFontInfo = yol2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "TextSizeCache cleared, fontInfo new: " + this.$newFontInfo + " old: " + this.$oldFontInfo;
    }
}
