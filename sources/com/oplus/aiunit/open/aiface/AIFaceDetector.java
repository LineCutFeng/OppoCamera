package com.oplus.aiunit.open.aiface;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.open.aiface.plugin.AIFaceBestFaceInfo;
import com.oplus.aiunit.open.aiface.plugin.AIFaceConstant;
import com.oplus.aiunit.open.aiface.plugin.AIFaceError;
import com.oplus.aiunit.open.aiface.plugin.AIFaceGroupInfo;
import com.oplus.aiunit.open.aiface.plugin.AIFaceInfo;
import com.oplus.aiunit.open.aiface.plugin.AIFaceInputSlot;
import com.oplus.aiunit.open.aiface.plugin.AIFaceOcsBean;
import com.oplus.aiunit.open.aiface.plugin.AIFaceOutputSlot;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class AIFaceDetector extends FrameDetector<AIFaceInputSlot, AIFaceOutputSlot> {
    private final String VERSION_FILTER_V2 = "1.0.3";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIFaceDetector(Context context) {
        super(context, AIFaceConstant.DETECT_NAME);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int compareVersions(String str, String str2) {
        int i;
        int i2;
        List list = StringsKt__StringsKt.split$default(str, new String[]{"."}, false, 0, 6, (Object) null);
        List list2 = StringsKt__StringsKt.split$default(str2, new String[]{"."}, false, 0, 6, (Object) null);
        int max = Math.max(list.size(), list2.size());
        for (int i3 = 0; i3 < max; i3++) {
            if (i3 < list.size()) {
                i = Integer.parseInt((String) list.get(i3));
            } else {
                i = 0;
            }
            if (i3 < list2.size()) {
                i2 = Integer.parseInt((String) list2.get(i3));
            } else {
                i2 = 0;
            }
            if (i != i2) {
                return Intrinsics.compare(i, i2);
            }
        }
        return 0;
    }

    public final List<AIFaceBestFaceInfo> bestTake(List<AIFaceGroupInfo> list) {
        Intrinsics.checkNotNullParameter(list, "groupInfoList");
        AIFaceInputSlot createInputSlot = createInputSlot();
        AIFaceOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.bestTake(list);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getBestTakeResult();
    }

    public final int[] cluster(List<AIFaceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "faceFeatureList");
        AIFaceInputSlot createInputSlot = createInputSlot();
        AIFaceOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.cluster(list);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getClusterResult();
    }

    public final List<AIFaceInfo> faceDetector(Bitmap bitmap, AIFaceOrientation aIFaceOrientation) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(aIFaceOrientation, "orientation");
        AIFaceInputSlot createInputSlot = createInputSlot();
        AIFaceOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.detect(bitmap, aIFaceOrientation);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getDetectResult();
    }

    public final List<AIFaceInfo> filtrateFace(List<AIFaceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "faceInfoList");
        AIFaceInputSlot createInputSlot = createInputSlot();
        AIFaceOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.filtrateFace(list);
        process(createInputSlot, createOutputSlot);
        createInputSlot.cleanExistFrameUnit();
        return createOutputSlot.getFiltrateFaceResult();
    }

    public final List<AIFaceInfo> filtrateFaceV2(List<AIFaceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "faceInfoList");
        AIFaceInputSlot createInputSlot = createInputSlot();
        AIFaceOutputSlot createOutputSlot = createOutputSlot();
        if (isVersionLowerThan(getVersionName(), this.VERSION_FILTER_V2)) {
            createInputSlot.filtrateFace(list);
            process(createInputSlot, createOutputSlot);
            createInputSlot.cleanExistFrameUnit();
            List<AIFaceInfo> filtrateFaceResult = createOutputSlot.getFiltrateFaceResult();
            if (!filtrateFaceResult.isEmpty() || !(!list.isEmpty())) {
                return filtrateFaceResult;
            }
            return CollectionsKt.listOf(AIFaceInfo.copy$default(list.get(0), null, null, null, null, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0, 0, 0, false, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, AIFaceError.FACE_UNKNOWN, "unknown error", 0, 0, -805306369, null));
        }
        createInputSlot.filtrateFaceV2(list);
        process(createInputSlot, createOutputSlot);
        createInputSlot.cleanExistFrameUnit();
        return createOutputSlot.getFiltrateFaceResult();
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{1024};
    }

    public final String getVERSION_FILTER_V2() {
        return this.VERSION_FILTER_V2;
    }

    public final String getVersionName() {
        AIFaceInputSlot createInputSlot = createInputSlot();
        AIFaceOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.getVersionName();
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getVersionName();
    }

    public final boolean isVersionLowerThan(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "versionStr");
        Intrinsics.checkNotNullParameter(str2, "baseVersion");
        Matcher matcher = Pattern.compile("^\\d+\\.\\d+\\.\\d+").matcher(str);
        if (!matcher.find()) {
            return true;
        }
        String group = matcher.group();
        Intrinsics.checkNotNullExpressionValue(group, "mainVersion");
        if (compareVersions(group, str2) < 0) {
            return true;
        }
        return false;
    }

    public final AIFaceOcsBean uploadFaceImage(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        AIFaceInputSlot createInputSlot = createInputSlot();
        AIFaceOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.uploadFaceImage(bitmap);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getUploadFaceImageResult();
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public AIFaceInputSlot createInputSlot() {
        return new AIFaceInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public AIFaceOutputSlot createOutputSlot() {
        return new AIFaceOutputSlot(this);
    }
}
