package com.oplus.aiunit.vision.slot.picture;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.result.picture.ContourPointList;
import com.oplus.aiunit.vision.result.picture.ImageShape;
import com.oplus.aiunit.vision.result.picture.MattingBoxInfo;
import com.oplus.aiunit.vision.result.picture.MattingBoxInfoList;
import com.oplus.aiunit.vision.result.picture.MattingResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: MattingOutputSlot.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/MattingOutputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "getResult", "", "Lcom/oplus/aiunit/vision/result/picture/MattingResult;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MattingOutputSlot extends FrameOutputSlot {
    public static final Companion Companion = new Companion(null);

    /* compiled from: MattingOutputSlot.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/MattingOutputSlot$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MattingOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final List<MattingResult> getResult() {
        boolean z;
        MattingBoxInfoList fromJsonObject;
        ArrayList<MattingBoxInfo> arrayList;
        ArrayList<ContourPointList> contourPointList;
        String jsonResult = getJsonResult();
        AILog.d("MattingOutputSlot", "json str = " + getJsonResult());
        if (jsonResult == null || jsonResult.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        try {
            fromJsonObject = MattingBoxInfoList.Companion.fromJsonObject(new JSONObject(jsonResult));
            if (fromJsonObject != null) {
                arrayList = fromJsonObject.getCropCoorList();
            } else {
                arrayList = null;
            }
        } catch (Throwable th) {
            AILog.e("MattingOutputSlot", "getResult failed. " + th.getMessage());
        }
        if (!(fromJsonObject == null || (contourPointList = fromJsonObject.getContourPointList()) == null)) {
            ImageShape firstShape = fromJsonObject.getFirstShape();
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (contourPointList.size() > 0) {
                        Bitmap bitmap = getBitmap("matting_list[" + i + ']');
                        MattingBoxInfo mattingBoxInfo = arrayList.get(i);
                        Intrinsics.checkNotNullExpressionValue(mattingBoxInfo, "get(...)");
                        arrayList2.add(new MattingResult(bitmap, mattingBoxInfo, contourPointList.get(i), firstShape));
                    } else {
                        Bitmap bitmap2 = getBitmap("matting_list[" + i + ']');
                        MattingBoxInfo mattingBoxInfo2 = arrayList.get(i);
                        Intrinsics.checkNotNullExpressionValue(mattingBoxInfo2, "get(...)");
                        arrayList2.add(new MattingResult(bitmap2, mattingBoxInfo2, null, firstShape));
                    }
                }
                return arrayList2;
            }
        }
        return null;
    }
}
