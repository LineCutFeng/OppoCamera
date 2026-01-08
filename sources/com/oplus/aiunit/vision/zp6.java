package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class zp6 extends Lambda implements Function0<String> {
    final /* synthetic */ int $bottom;
    final /* synthetic */ int $left;
    final /* synthetic */ int $right;
    final /* synthetic */ int $top;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zp6(int i, int i2, int i3, int i4) {
        super(0);
        this.$left = i;
        this.$right = i2;
        this.$top = i3;
        this.$bottom = i4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "OnLayoutChangeListener, left =" + this.$left + ", right =" + this.$right + ", top =" + this.$top + ", bottom =" + this.$bottom;
    }
}
