package com.oplus.aiunit.vision;

import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GPExpressionOptEngine.kt */
/* loaded from: classes9.dex */
public final class vg8 extends Lambda implements Function0<String> {
    final /* synthetic */ GroupPhotoFeature $closeFaceFeature;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vg8(GroupPhotoFeature groupPhotoFeature) {
        super(0);
        this.$closeFaceFeature = groupPhotoFeature;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<collectBestTakeList> current bitmap[" + this.$closeFaceFeature.getImageTag() + "] is recycled! return null";
    }
}
