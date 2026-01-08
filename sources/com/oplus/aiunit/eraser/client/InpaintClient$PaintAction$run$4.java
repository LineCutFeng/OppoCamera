package com.oplus.aiunit.eraser.client;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.IProcessCallback;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.client.InpaintClient;
import com.oplus.aiunit.eraser.data.InpaintingResult;
import com.oplus.aiunit.vision.bl2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class InpaintClient$PaintAction$run$4 extends IProcessCallback.Stub {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InpaintClient f1652a;
    public final /* synthetic */ FrameOutputSlot b;
    public final /* synthetic */ InpaintClient.PaintAction c;

    public InpaintClient$PaintAction$run$4(InpaintClient inpaintClient, FrameOutputSlot frameOutputSlot, InpaintClient.PaintAction paintAction) {
        this.f1652a = inpaintClient;
        this.b = frameOutputSlot;
        this.c = paintAction;
    }

    @Override // com.oplus.aiunit.core.callback.IProcessCallback
    public String name() {
        return "inpainting_callback";
    }

    @Override // com.oplus.aiunit.core.callback.IProcessCallback
    public int onCallback(ParamPackage paramPackage) {
        Intrinsics.checkNotNullParameter(paramPackage, "paramPackage");
        AILog.d(this.f1652a.getTAG(), "PaintAction device inpaint 0 callback.");
        int paramInt = paramPackage.getParamInt("format");
        int paramInt2 = paramPackage.getParamInt("width");
        int paramInt3 = paramPackage.getParamInt("height");
        int paramInt4 = paramPackage.getParamInt("channel");
        String tag = this.f1652a.getTAG();
        StringBuilder a2 = bl2.a("PaintAction device inpaint 0 format = ", paramInt, " , width = ", paramInt2, " , height = ");
        a2.append(paramInt3);
        a2.append(" ,channel = ");
        a2.append(paramInt4);
        AILog.d(tag, a2.toString());
        String paramStr = paramPackage.getParamStr("package::json_result");
        Bitmap bitmap = null;
        if (!(paramInt2 == 0 || paramInt3 == 0)) {
            FrameUnit frameUnit = this.b.getFrameUnit(0);
            if (frameUnit != null) {
                frameUnit.setWidth(paramInt2);
                frameUnit.setHeight(paramInt3);
                frameUnit.setImageFormat(paramInt);
                frameUnit.setChannel(paramInt4);
            } else {
                frameUnit = null;
            }
            if (frameUnit != null) {
                bitmap = frameUnit.createBitmap();
            }
        }
        InpaintingResult.Companion companion = InpaintingResult.Companion;
        int value = ErrorCode.kErrorProcessFail.value();
        Intrinsics.checkNotNull(paramStr);
        InpaintingResult fromJson = companion.fromJson(value, paramStr);
        InpaintClient inpaintClient = this.f1652a;
        fromJson.setImg(bitmap);
        AILog.d(inpaintClient.getTAG(), "PaintAction device inpaint 0 result = " + fromJson);
        InpaintClient.InternalPaintCallback callback = this.c.getCallback();
        if (callback != null) {
            callback.onComplete(0, fromJson);
        }
        return ErrorCode.kErrorNone.value();
    }
}
