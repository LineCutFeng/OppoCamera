package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionTrackHelper.kt */
/* loaded from: classes9.dex */
public final class a53 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isClickCancel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a53(boolean z) {
        super(0);
        this.$isClickCancel = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "trackCaptionDownloadDialogUserClickAction. isClickCancel: " + this.$isClickCancel;
    }
}
