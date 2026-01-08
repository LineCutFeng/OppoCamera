package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class m7g extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isOlivePhoto;
    final /* synthetic */ boolean $shouldShowXdrNotSupportDialog;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m7g(boolean z, boolean z2) {
        super(0);
        this.$isOlivePhoto = z;
        this.$shouldShowXdrNotSupportDialog = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[dropPictureNeedShowOLiveXDRNotSupportDialog] isOlivePhoto: " + this.$isOlivePhoto + ",shouldShowXdrNotSupportDialog: " + this.$shouldShowXdrNotSupportDialog;
    }
}
