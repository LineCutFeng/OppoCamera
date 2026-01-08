package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.detector.MaskContourDetector;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MaskContOurClient extends AIConnector<FrameInputSlot, FrameOutputSlot> {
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
    public MaskContOurClient(Context context) {
        super(context, new MaskContourDetector(context), "MaskContOurClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String process(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "mask");
        return (String) runAction(new AIConnector.Action<String>(this, bitmap, i, i2, i3) { // from class: com.oplus.aiunit.eraser.client.MaskContOurClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ MaskContOurClient f1660a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;

            {
                this.f1660a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str) {
                return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String run() {
                FrameInputSlot createInputSlot = MaskContOurClient.access$getDetector(this.f1660a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                FrameOutputSlot createOutputSlot = MaskContOurClient.access$getDetector(this.f1660a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                createInputSlot.setTargetBitmap(this.b, "mask", Boolean.TRUE);
                createInputSlot.setCustomParam("width", String.valueOf(this.c));
                createInputSlot.setCustomParam("height", String.valueOf(this.d));
                createInputSlot.setCustomParam("dilatePixel", String.valueOf(this.e));
                MaskContOurClient.access$getDetector(this.f1660a).process(createInputSlot, createOutputSlot);
                String jsonResult = createOutputSlot.getJsonResult();
                String access$getTAG = MaskContOurClient.access$getTAG(this.f1660a);
                AILog.d(access$getTAG, "jsonStr = " + jsonResult);
                return jsonResult;
            }
        });
    }
}
