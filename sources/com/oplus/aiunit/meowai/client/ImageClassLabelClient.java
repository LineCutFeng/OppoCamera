package com.oplus.aiunit.meowai.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.meowai.detector.ImageClassLabelDetector;
import com.oplus.aiunit.meowai.result.ClassLabelList;
import com.oplus.aiunit.meowai.slot.ClassLabelOutputSlot;
import com.oplus.aiunit.vision.client.VisionClient;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/meowai/client/ImageClassLabelClient;", "Lcom/oplus/aiunit/vision/client/VisionClient;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/meowai/slot/ClassLabelOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "process", "Lcom/oplus/aiunit/meowai/result/ClassLabelList;", "bitmap", "Landroid/graphics/Bitmap;", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ImageClassLabelClient extends VisionClient<BitmapInputSlot, ClassLabelOutputSlot> {
    public static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/meowai/client/ImageClassLabelClient$Companion;", "", "", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageClassLabelClient(Context context) {
        super(context, new ImageClassLabelDetector(context), "ImageClassLabelClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ClassLabelList process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ClassLabelOutputSlot processEngine = processEngine(bitmap);
        if (processEngine != null) {
            return processEngine.getResult();
        }
        return null;
    }
}
