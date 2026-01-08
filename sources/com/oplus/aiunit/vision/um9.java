package com.oplus.aiunit.vision;

import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import java.util.function.Function;
import org.apache.commons.io.function.Erase;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class um9 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10881a;
    public final /* synthetic */ Object b;

    public /* synthetic */ um9(Object obj, int i) {
        this.f10881a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f10881a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                WatermarkYuvInfo watermarkYuvInfo = (WatermarkYuvInfo) obj2;
                return "createWatermarkBitmapHold, yuvInfo.isFromVisual:" + watermarkYuvInfo.isFromVisual + ", yuv.isFromQuick: " + watermarkYuvInfo.isFromQuick + ", scale:" + ((Float) obj) + ", pictureSize:" + watermarkYuvInfo.mPictureSize;
            default:
                return Erase.apply((IOFunction) obj2, obj);
        }
    }
}
