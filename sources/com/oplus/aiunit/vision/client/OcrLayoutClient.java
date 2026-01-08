package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.vision.detector.ocr.OcrLayoutDetector;
import com.oplus.aiunit.vision.result.ocr.LayoutItem;
import com.oplus.aiunit.vision.slot.ocr.OcrLayoutOutputSlot;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrLayoutClient.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/client/OcrLayoutClient;", "Lcom/oplus/aiunit/vision/client/VisionClient;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/vision/slot/ocr/OcrLayoutOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "process", "", "Lcom/oplus/aiunit/vision/result/ocr/LayoutItem;", "bitmap", "Landroid/graphics/Bitmap;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class OcrLayoutClient extends VisionClient<BitmapInputSlot, OcrLayoutOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: OcrLayoutClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/OcrLayoutClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OcrLayoutClient(Context context) {
        super(context, new OcrLayoutDetector(context), "OcrLayoutClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final List<LayoutItem> process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        OcrLayoutOutputSlot processInner = processInner(bitmap, true);
        if (processInner != null) {
            return processInner.getResult();
        }
        return null;
    }
}
