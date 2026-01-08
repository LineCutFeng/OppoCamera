package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.detector.doc.ChartClassifyDetector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChartClassifyClient.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/client/ChartClassifyClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "process", "", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)Ljava/lang/Boolean;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ChartClassifyClient extends AIConnector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: ChartClassifyClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/ChartClassifyClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ChartClassifyClient(Context context) {
        super(context, new ChartClassifyDetector(context), "ChartClassifyClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Boolean process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        AILog.d(getTAG(), "process()");
        return (Boolean) runAction(new AIConnector.Action<Boolean>(this, bitmap) { // from class: com.oplus.aiunit.vision.client.ChartClassifyClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ChartClassifyClient f2841a;
            public final /* synthetic */ Bitmap b;

            {
                this.f2841a = r1;
                this.b = r2;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Boolean failure(ErrorCode errorCode, String str) {
                return (Boolean) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Boolean run() {
                ParamPackage paramPackage;
                FrameInputSlot createInputSlot = ChartClassifyClient.access$getDetector(this.f2841a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
                Boolean bool = null;
                if (bitmapInputSlot.setValue(this.b, true, true) == 0) {
                    FrameOutputSlot createOutputSlot = ChartClassifyClient.access$getDetector(this.f2841a).createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    ChartClassifyClient.access$getDetector(this.f2841a).process(bitmapInputSlot, createOutputSlot);
                    FramePackage framePackage = createOutputSlot.getFramePackage();
                    if (!(framePackage == null || (paramPackage = framePackage.getParamPackage()) == null)) {
                        bool = Boolean.valueOf(paramPackage.getParamBoolean("result_data"));
                    }
                    String access$getTAG = ChartClassifyClient.access$getTAG(this.f2841a);
                    AILog.d(access$getTAG, "process() result = " + bool);
                }
                return bool;
            }
        });
    }
}
