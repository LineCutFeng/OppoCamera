package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class mlf extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ int $focusSlot;
    final /* synthetic */ fue $path;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mlf(int i, String str, fue fue) {
        super(0);
        this.$focusSlot = i;
        this.$filePath = str;
        this.$path = fue;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[dispatchFocusHintIfNeed] skip dispatch focusHint , cause focusSlot is invalid , focusSlot : " + this.$focusSlot + " , filePath : " + this.$filePath + " , path : " + this.$path;
    }
}
