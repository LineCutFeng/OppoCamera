package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.data.DefectData;
import com.oplus.aiunit.eraser.data.DefectResult;
import com.oplus.aiunit.eraser.detector.DefectDetector;
import com.oplus.aiunit.eraser.slot.DefectOutputSlot;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImageDefectClient extends AIConnector<BitmapInputSlot, DefectOutputSlot> {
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
    public ImageDefectClient(Context context) {
        super(context, new DefectDetector(context), "ImageDefectClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void cancel() {
        AILog.d(getTAG(), "image defect cancel not support.");
    }

    public final DefectResult processStage(Bitmap bitmap, List<String> list) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(list, RequestParamConstant.PARAM_KEY_FLAG);
        return (DefectResult) runAction(new AIConnector.Action<DefectResult>(this, bitmap, list) { // from class: com.oplus.aiunit.eraser.client.ImageDefectClient$processStage$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ImageDefectClient f1639a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ List<String> c;

            {
                this.f1639a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public DefectResult failure(ErrorCode errorCode, String str) {
                return (DefectResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public DefectResult run() {
                String str;
                String str2;
                FrameInputSlot createInputSlot = ImageDefectClient.access$getDetector(this.f1639a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
                FrameOutputSlot createOutputSlot = ImageDefectClient.access$getDetector(this.f1639a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                DefectOutputSlot defectOutputSlot = (DefectOutputSlot) createOutputSlot;
                bitmapInputSlot.setTargetBitmap(this.b);
                if (this.c.indexOf(DefectData.JUDGE_RELIGHT) != -1) {
                    bitmapInputSlot.setCustomParam(DefectData.JUDGE_RELIGHT, GalleryOpenProvider.STRING_TRUE);
                    if (this.c.indexOf(DefectData.JUDGE_RELIGHT_BY_STRENGTH) != -1) {
                        bitmapInputSlot.setCustomParam(DefectData.JUDGE_RELIGHT_BY_STRENGTH, GalleryOpenProvider.STRING_TRUE);
                        str2 = ImageDefectClient.access$getTAG(this.f1639a);
                        str = "JUDGE_RELIGHT_BY_STRENGTH is true";
                    } else {
                        bitmapInputSlot.setCustomParam(DefectData.JUDGE_RELIGHT_BY_STRENGTH, GalleryOpenProvider.STRING_FALSE);
                        str2 = ImageDefectClient.access$getTAG(this.f1639a);
                        str = "JUDGE_RELIGHT_BY_STRENGTH is false";
                    }
                    AILog.i(str2, str);
                }
                if (this.c.indexOf(DefectData.JUDGE_PASSERBY) != -1) {
                    bitmapInputSlot.setCustomParam(DefectData.JUDGE_PASSERBY, GalleryOpenProvider.STRING_TRUE);
                }
                if (this.c.indexOf(DefectData.JUDGE_DEGRADATION) != -1) {
                    bitmapInputSlot.setCustomParam(DefectData.JUDGE_DEGRADATION, GalleryOpenProvider.STRING_TRUE);
                }
                ErrorCode process = ImageDefectClient.access$getDetector(this.f1639a).process(bitmapInputSlot, defectOutputSlot);
                String access$getTAG = ImageDefectClient.access$getTAG(this.f1639a);
                String jsonResult = defectOutputSlot.getJsonResult();
                AILog.i(access$getTAG, "jsonResult = " + jsonResult + ", errorCode = " + process);
                DefectResult result = defectOutputSlot.getResult(process.value());
                String access$getTAG2 = ImageDefectClient.access$getTAG(this.f1639a);
                int isReLightFlag = result.isReLightFlag();
                AILog.i(access$getTAG2, "defectResult = " + result + ", defectResult.isReLightFlag = " + isReLightFlag);
                return result;
            }
        });
    }
}
