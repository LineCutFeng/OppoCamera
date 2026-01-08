package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.Log;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.eraser.data.ImplicitWaterMaskItem;
import com.oplus.aiunit.eraser.detector.ImplicitWaterMaskDetector;
import com.oplus.aiunit.eraser.slot.ImplicitWaterMaskInputSlot;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImplicitWaterMaskClient extends AIConnector<ImplicitWaterMaskInputSlot, FrameOutputSlot> {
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
    public ImplicitWaterMaskClient(Context context) {
        super(context, new ImplicitWaterMaskDetector(context), "MattingClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Bitmap process(Bitmap bitmap, ImplicitWaterMaskItem implicitWaterMaskItem) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(implicitWaterMaskItem, MapController.ITEM_LAYER_TAG);
        return (Bitmap) runAction(new AIConnector.Action<Bitmap>(this, bitmap, implicitWaterMaskItem) { // from class: com.oplus.aiunit.eraser.client.ImplicitWaterMaskClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ImplicitWaterMaskClient f1647a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ ImplicitWaterMaskItem c;

            {
                this.f1647a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap failure(ErrorCode errorCode, String str) {
                return (Bitmap) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap run() {
                if (!this.f1647a.checkSupported()) {
                    Log.d(ImplicitWaterMaskClient.access$getTAG(this.f1647a), "water mask not support");
                    return this.b;
                }
                ImplicitWaterMaskInputSlot implicitWaterMaskInputSlot = (ImplicitWaterMaskInputSlot) ImplicitWaterMaskClient.access$getDetector(this.f1647a).createInputSlot();
                FrameOutputSlot createOutputSlot = ImplicitWaterMaskClient.access$getDetector(this.f1647a).createOutputSlot();
                implicitWaterMaskInputSlot.setTargetBitmap(this.b);
                implicitWaterMaskInputSlot.setJsonSource(this.c.toString());
                ImplicitWaterMaskClient.access$getDetector(this.f1647a).process(implicitWaterMaskInputSlot, createOutputSlot);
                String access$getTAG = ImplicitWaterMaskClient.access$getTAG(this.f1647a);
                ColorSpace colorSpace = createOutputSlot.getOutputBitmap().getColorSpace();
                Log.d(access$getTAG, "colorSpace to outside is " + colorSpace);
                return createOutputSlot.getOutputBitmap();
            }
        });
    }
}
