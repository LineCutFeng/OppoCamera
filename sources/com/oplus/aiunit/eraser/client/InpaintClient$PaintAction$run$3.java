package com.oplus.aiunit.eraser.client;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.client.InpaintClient;
import com.oplus.aiunit.eraser.data.InpaintingResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class InpaintClient$PaintAction$run$3 extends IAIMessenger.Stub {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InpaintClient.PaintAction f1651a;
    public final /* synthetic */ InpaintClient b;

    public InpaintClient$PaintAction$run$3(InpaintClient.PaintAction paintAction, InpaintClient inpaintClient) {
        this.f1651a = paintAction;
        this.b = inpaintClient;
    }

    @Override // com.oplus.aiunit.core.callback.IAIMessenger
    public int send(FramePackage framePackage) {
        IBitmap iBitmap;
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        InpaintClient.InternalPaintCallback callback = this.f1651a.getCallback();
        if (callback != null) {
            InpaintClient.access$dispatch(this.b, callback, framePackage);
        }
        boolean z = true;
        if (this.f1651a.getType() == 1) {
            String paramStr = framePackage.getParamStr("package::json_result");
            if (!(paramStr == null || paramStr.length() == 0)) {
                z = false;
            }
            if (!z) {
                ParamPackage paramPackage = framePackage.getParamPackage();
                Bitmap bitmap = null;
                if (paramPackage != null) {
                    iBitmap = (IBitmap) paramPackage.getParamCallback("result");
                } else {
                    iBitmap = null;
                }
                InpaintingResult.Companion companion = InpaintingResult.Companion;
                int value = ErrorCode.kErrorProcessFail.value();
                Intrinsics.checkNotNull(paramStr);
                InpaintingResult fromJson = companion.fromJson(value, paramStr);
                InpaintClient inpaintClient = this.b;
                if (iBitmap != null) {
                    bitmap = iBitmap.getBitmap();
                }
                fromJson.setImg(bitmap);
                AILog.d(inpaintClient.getTAG(), "PaintAction inpaint 0 result = " + fromJson);
                InpaintClient.InternalPaintCallback callback2 = this.f1651a.getCallback();
                if (callback2 != null) {
                    callback2.onComplete(0, fromJson);
                }
            }
        }
        return ErrorCode.kErrorNone.value();
    }
}
