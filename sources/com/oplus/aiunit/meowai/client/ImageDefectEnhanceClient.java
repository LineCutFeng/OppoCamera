package com.oplus.aiunit.meowai.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.meowai.detector.ImageDefectEnhanceDetector;
import com.oplus.aiunit.meowai.result.DefectEnhanceResult;
import com.oplus.aiunit.meowai.slot.DefectEnhanceOutputSlot;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u0000 \u000e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\"\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/meowai/client/ImageDefectEnhanceClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "Lcom/oplus/aiunit/meowai/slot/DefectEnhanceOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "process", "Lcom/oplus/aiunit/meowai/result/DefectEnhanceResult;", "bitmap", "Landroid/graphics/Bitmap;", EventType.EventAssociationExtra.THRESHOLD, "", "", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ImageDefectEnhanceClient extends AIConnector<FrameInputSlot, DefectEnhanceOutputSlot> {
    public static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/meowai/client/ImageDefectEnhanceClient$Companion;", "", "", "MODELSIZE", "I", "", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDefectEnhanceClient(Context context) {
        super(context, new ImageDefectEnhanceDetector(context), "ImageDefectEnhanceClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.meowai.client.ImageDefectEnhanceClient */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DefectEnhanceResult process$default(ImageDefectEnhanceClient imageDefectEnhanceClient, Bitmap bitmap, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        return imageDefectEnhanceClient.process(bitmap, list);
    }

    public final DefectEnhanceResult process(Bitmap bitmap, List<Float> list) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (DefectEnhanceResult) runAction(new AIConnector.Action<DefectEnhanceResult>(this, list, bitmap) { // from class: com.oplus.aiunit.meowai.client.ImageDefectEnhanceClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ImageDefectEnhanceClient f1700a;
            public final /* synthetic */ List b;
            public final /* synthetic */ Bitmap c;

            {
                this.f1700a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public DefectEnhanceResult failure(ErrorCode errorCode, String str) {
                return (DefectEnhanceResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public DefectEnhanceResult run() {
                FrameInputSlot createInputSlot = ImageDefectEnhanceClient.access$getDetector(this.f1700a).createInputSlot();
                FrameOutputSlot createOutputSlot = ImageDefectEnhanceClient.access$getDetector(this.f1700a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "detector.createOutputSlot()");
                DefectEnhanceOutputSlot defectEnhanceOutputSlot = (DefectEnhanceOutputSlot) createOutputSlot;
                List<Number> list2 = this.b;
                if (list2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    for (Number number : list2) {
                        jSONArray.put(Float.valueOf(number.floatValue()));
                    }
                    jSONObject.put(EventType.EventAssociationExtra.THRESHOLD, jSONArray);
                    createInputSlot.setCustomParam("Defect2_thr", jSONObject.toString());
                }
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.c, ModuleType.TYPE_SYSTEM_SETTING, ModuleType.TYPE_SYSTEM_SETTING, true);
                Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(bitma…DELSIZE, MODELSIZE, true)");
                createInputSlot.setTargetBitmap(createScaledBitmap);
                ImageDefectEnhanceClient.access$getDetector(this.f1700a).process(createInputSlot, defectEnhanceOutputSlot);
                String access$getTAG = ImageDefectEnhanceClient.access$getTAG(this.f1700a);
                AILog.d(access$getTAG, "jsonResult = " + defectEnhanceOutputSlot.getJsonResult());
                return defectEnhanceOutputSlot.getResult();
            }
        });
    }
}
