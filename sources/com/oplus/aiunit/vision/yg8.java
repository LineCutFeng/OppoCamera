package com.oplus.aiunit.vision;

import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GPExpressionOptEngine.kt */
/* loaded from: classes9.dex */
public final class yg8 extends Lambda implements Function0<String> {
    final /* synthetic */ GroupPhotoFeature $closeFaceFeature;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yg8(GroupPhotoFeature groupPhotoFeature) {
        super(0);
        this.$closeFaceFeature = groupPhotoFeature;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<collectBestTakeList> extender bitmap[" + this.$closeFaceFeature.getImageTag() + "] is not exit! return null";
    }
}
