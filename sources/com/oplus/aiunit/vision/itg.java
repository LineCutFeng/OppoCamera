package com.oplus.aiunit.vision;

import android.view.Display;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoReactiveFoldViewModel.kt */
/* loaded from: classes8.dex */
public final class itg extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $isResetDisplayStatusSuccess;
    final /* synthetic */ Display $newDisplay;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public itg(Boolean bool, Display display) {
        super(0);
        this.$isResetDisplayStatusSuccess = bool;
        this.$newDisplay = display;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifySwitchingDisplay] isResetDisplayStatusSuccess=" + this.$isResetDisplayStatusSuccess + ", newDisplay(" + this.$newDisplay.getDisplayId() + ')';
    }
}
