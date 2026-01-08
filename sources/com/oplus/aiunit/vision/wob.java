package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSActionMenu.kt */
/* loaded from: classes9.dex */
public final class wob extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $curSelectedSubsContentRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wob(Rect rect) {
        super(0);
        this.$curSelectedSubsContentRect = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateShowLocation] curSelectedSubsContentRect=" + this.$curSelectedSubsContentRect + ", cancel update menu";
    }
}
