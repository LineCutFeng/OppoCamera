package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.ImplicitWaterMaskDetector;
import com.oplus.aiunit.vision.result.picture.ImplicitWaterMaskItem;
import com.oplus.aiunit.vision.slot.picture.ImplicitWaterMaskInputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImplicitWaterMaskClient.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/client/ImplicitWaterMaskClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/vision/slot/picture/ImplicitWaterMaskInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "process", "Landroid/graphics/Bitmap;", "bitmap", MapController.ITEM_LAYER_TAG, "Lcom/oplus/aiunit/vision/result/picture/ImplicitWaterMaskItem;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ImplicitWaterMaskClient extends AIConnector<ImplicitWaterMaskInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: ImplicitWaterMaskClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/ImplicitWaterMaskClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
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
        return (Bitmap) runAction(new AIConnector.Action<Bitmap>(this, bitmap, implicitWaterMaskItem) { // from class: com.oplus.aiunit.vision.client.ImplicitWaterMaskClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ImplicitWaterMaskClient f2855a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ ImplicitWaterMaskItem c;

            {
                this.f2855a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap failure(ErrorCode errorCode, String str) {
                return (Bitmap) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap run() {
                if (!this.f2855a.checkSupported()) {
                    Log.d(ImplicitWaterMaskClient.access$getTAG(this.f2855a), "water mask not support");
                    return this.b;
                }
                ImplicitWaterMaskInputSlot implicitWaterMaskInputSlot = (ImplicitWaterMaskInputSlot) ImplicitWaterMaskClient.access$getDetector(this.f2855a).createInputSlot();
                FrameOutputSlot createOutputSlot = ImplicitWaterMaskClient.access$getDetector(this.f2855a).createOutputSlot();
                implicitWaterMaskInputSlot.setTargetBitmap(this.b);
                implicitWaterMaskInputSlot.setJsonSource(this.c.toString());
                ImplicitWaterMaskClient.access$getDetector(this.f2855a).process(implicitWaterMaskInputSlot, createOutputSlot);
                String access$getTAG = ImplicitWaterMaskClient.access$getTAG(this.f2855a);
                Log.d(access$getTAG, "colorSpace to outside is " + createOutputSlot.getOutputBitmap().getColorSpace());
                return createOutputSlot.getOutputBitmap();
            }
        });
    }
}
