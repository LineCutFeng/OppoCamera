package com.oplus.tbluniformeditor.plugins.imagequalityenhance.client;

import com.oplus.aiunit.eraser.data.ImageQualityEnhancementResult;
import kotlin.Metadata;

/* compiled from: EnhanceClient.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002H\u0000¨\u0006\u0003"}, d2 = {"toLocalResult", "Lcom/oplus/tbluniformeditor/plugins/imagequalityenhance/client/ImageQualityEnhanceResult;", "Lcom/oplus/aiunit/eraser/data/ImageQualityEnhancementResult;", "libimagequalityenhanceplugin_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class EnhanceClientKt {
    public static final ImageQualityEnhanceResult toLocalResult(ImageQualityEnhancementResult imageQualityEnhancementResult) {
        if (imageQualityEnhancementResult == null) {
            return null;
        }
        return new ImageQualityEnhanceResult(imageQualityEnhancementResult.getBitmap(), imageQualityEnhancementResult.getCode(), imageQualityEnhancementResult.getSpecificCode(), imageQualityEnhancementResult.getMsg(), imageQualityEnhancementResult.getJsonStr());
    }
}
