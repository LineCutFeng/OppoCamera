package com.oplus.aiunit.vision.slot.picture;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.utils.AILog;

/* loaded from: classes7.dex */
public class SkyReplaceInputSlot extends FrameInputSlot {

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f9982a;
    public Bitmap b;

    public SkyReplaceInputSlot(FrameDetector frameDetector) {
        super(frameDetector);
    }

    public Bitmap getBaseBitmap() {
        return this.f9982a;
    }

    public Bitmap getSkyBitmap() {
        return this.b;
    }

    public int setBaseBitmap(Bitmap bitmap) {
        AILog.d("SkyReplaceInputSlot", "setBaseBitmap");
        this.f9982a = bitmap;
        removeFrameUnit("input_0");
        return transErrorCode(setBitmap(this.f9982a, "input_0", Boolean.FALSE)).value();
    }

    public int setSkyBitmap(Bitmap bitmap) {
        AILog.d("SkyReplaceInputSlot", "setSkyBitmap");
        this.b = bitmap;
        removeFrameUnit("sky");
        return transErrorCode(setBitmap(this.b, "sky", Boolean.FALSE)).value();
    }
}
