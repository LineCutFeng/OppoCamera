package com.oplus.aiunit.eraser.slot;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.eraser.data.ImageInteractiveSegmentationResult;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImageInteractiveSegmentationOutputSlot extends FrameOutputSlot {
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageInteractiveSegmentationOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final ImageInteractiveSegmentationResult getResult(int i) {
        ImageInteractiveSegmentationResult.Companion companion = ImageInteractiveSegmentationResult.Companion;
        String jsonResult = getJsonResult();
        Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
        ImageInteractiveSegmentationResult fromJson = companion.fromJson(i, jsonResult);
        fromJson.setOutMask(getBitmap("result"));
        return fromJson;
    }
}
