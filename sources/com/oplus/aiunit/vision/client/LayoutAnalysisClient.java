package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.detector.layout.LayoutAnalysisDetector;
import com.oplus.aiunit.vision.result.layout.BoxItem;
import com.oplus.aiunit.vision.result.layout.LayoutAnalysisResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LayoutAnalysisClient.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/client/LayoutAnalysisClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getLayoutInfo", "", "Lcom/oplus/aiunit/vision/result/layout/BoxItem;", "bitmap", "Landroid/graphics/Bitmap;", "adaptiveFixConfThresholds", "", "exportIf", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class LayoutAnalysisClient extends AIConnector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: LayoutAnalysisClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/LayoutAnalysisClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutAnalysisClient(Context context) {
        super(context, new LayoutAnalysisDetector(context), "LayoutAnalysisClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ List getLayoutInfo$default(LayoutAnalysisClient layoutAnalysisClient, Bitmap bitmap, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return layoutAnalysisClient.getLayoutInfo(bitmap, z, z2);
    }

    public final List<BoxItem> getLayoutInfo(Bitmap bitmap, boolean z, boolean z2) {
        String str;
        LayoutAnalysisResult fromJson;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        AILog.d(getTAG(), "getLayoutInfo()");
        FrameOutputSlot frameOutputSlot = (FrameOutputSlot) runAction(new AIConnector.Action<FrameOutputSlot>(this, z, z2, bitmap) { // from class: com.oplus.aiunit.vision.client.LayoutAnalysisClient$getLayoutInfo$json$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ LayoutAnalysisClient f2859a;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;
            public final /* synthetic */ Bitmap d;

            {
                this.f2859a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public FrameOutputSlot failure(ErrorCode errorCode, String str2) {
                return (FrameOutputSlot) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public FrameOutputSlot run() {
                FrameInputSlot createInputSlot = LayoutAnalysisClient.access$getDetector(this.f2859a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
                bitmapInputSlot.setCustomParam("adaptiveFixConfThresholds", String.valueOf(this.b));
                bitmapInputSlot.setCustomParam("exportIf", String.valueOf(this.c));
                if (bitmapInputSlot.setValue(this.d, true) != 0) {
                    return null;
                }
                FrameOutputSlot createOutputSlot = LayoutAnalysisClient.access$getDetector(this.f2859a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                LayoutAnalysisClient.access$getDetector(this.f2859a).process(bitmapInputSlot, createOutputSlot);
                return createOutputSlot;
            }
        });
        if (frameOutputSlot != null) {
            str = frameOutputSlot.getJsonResult();
        } else {
            str = null;
        }
        AILog.d(getTAG(), "getLayoutInfo = " + str);
        if (str == null || (fromJson = LayoutAnalysisResult.Companion.fromJson(str)) == null) {
            return null;
        }
        return fromJson.getGroupRects();
    }
}
