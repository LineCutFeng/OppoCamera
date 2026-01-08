package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.util.Size;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class la8 extends Lambda implements Function0<String> {
    final /* synthetic */ ColorSpace $inputColorSpace;
    final /* synthetic */ ColorSpace $outputColorSpace;
    final /* synthetic */ BaseFrame.ColorFormat $outputFormat;
    final /* synthetic */ String $outputSemanticType;
    final /* synthetic */ Size $outputSize;
    final /* synthetic */ String $outputSourceType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public la8(String str, String str2, Size size, BaseFrame.ColorFormat colorFormat, ColorSpace colorSpace, ColorSpace colorSpace2) {
        super(0);
        this.$outputSemanticType = str;
        this.$outputSourceType = str2;
        this.$outputSize = size;
        this.$outputFormat = colorFormat;
        this.$inputColorSpace = colorSpace;
        this.$outputColorSpace = colorSpace2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[prepareOutputResource] outputSemanticType = " + this.$outputSemanticType + ", outputSourceType = " + this.$outputSourceType + ", outputSize = " + this.$outputSize + ", outputFormat = " + this.$outputFormat + ", inputColorSpace = " + this.$inputColorSpace + ", outputColorSpace = " + this.$outputColorSpace;
    }
}
