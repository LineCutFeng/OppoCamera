package com.oplus.aiunit.open.aipets;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.open.aipets.plugin.AIPetsBestFaceInfo;
import com.oplus.aiunit.open.aipets.plugin.AIPetsClusterResult;
import com.oplus.aiunit.open.aipets.plugin.AIPetsConstant;
import com.oplus.aiunit.open.aipets.plugin.AIPetsGroupInfo;
import com.oplus.aiunit.open.aipets.plugin.AIPetsImageDetectResult;
import com.oplus.aiunit.open.aipets.plugin.AIPetsInfo;
import com.oplus.aiunit.open.aipets.plugin.AIPetsInputSlot;
import com.oplus.aiunit.open.aipets.plugin.AIPetsOcsBean;
import com.oplus.aiunit.open.aipets.plugin.AIPetsOutputSlot;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAIPetsDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPetsDetector.kt\ncom/oplus/aiunit/open/aipets/AIPetsDetector\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,139:1\n17#2,6:140\n*S KotlinDebug\n*F\n+ 1 AIPetsDetector.kt\ncom/oplus/aiunit/open/aipets/AIPetsDetector\n*L\n79#1:140,6\n*E\n"})
/* loaded from: classes7.dex */
public final class AIPetsDetector extends FrameDetector<AIPetsInputSlot, AIPetsOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AIPetsDetector";

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIPetsDetector(Context context) {
        super(context, AIPetsConstant.DETECT_NAME);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final List<AIPetsBestFaceInfo> bestTake(List<AIPetsGroupInfo> list) {
        Intrinsics.checkNotNullParameter(list, "groupInfoList");
        AIPetsInputSlot createInputSlot = createInputSlot();
        AIPetsOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.bestTake(list);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getBestTakeResult();
    }

    public final int bindPluginToCores(boolean z, boolean z2) {
        AIPetsInputSlot createInputSlot = createInputSlot();
        AIPetsOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.bindPluginToCores(z, z2);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getBindPluginCoresResult();
    }

    public final AIPetsClusterResult cluster(List<AIPetsInfo> list) {
        Intrinsics.checkNotNullParameter(list, "petsFeatureList");
        AIPetsInputSlot createInputSlot = createInputSlot();
        AIPetsOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.cluster(list);
        long currentTimeMillis = System.currentTimeMillis();
        process(createInputSlot, createOutputSlot);
        AILog.d(TAG, "cluster process in " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
        return createOutputSlot.getClusterResult();
    }

    public final List<AIPetsInfo> filtrateFace(List<AIPetsInfo> list) {
        Intrinsics.checkNotNullParameter(list, "faceInfoList");
        AIPetsInputSlot createInputSlot = createInputSlot();
        AIPetsOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.filtrateFace(list);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getFiltrateFaceResult();
    }

    public final String getAlgorithmVersion() {
        AIPetsInputSlot createInputSlot = createInputSlot();
        AIPetsOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.getAlgorithmVersion();
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getAlgorithmVersion();
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{1024};
    }

    public final String getVersionName() {
        AIPetsInputSlot createInputSlot = createInputSlot();
        AIPetsOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.getVersionName();
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getVersionName();
    }

    public final AIPetsImageDetectResult petsImageDetector(Bitmap bitmap, AIPetsOrientation aIPetsOrientation, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(aIPetsOrientation, "orientation");
        AIPetsInputSlot createInputSlot = createInputSlot();
        AIPetsOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.imagedetect(bitmap, aIPetsOrientation, z);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getDetectResult();
    }

    public final AIPetsImageDetectResult petsVideoDetector(String str, AIPetsOrientation aIPetsOrientation) {
        Intrinsics.checkNotNullParameter(str, "videoUriStr");
        Intrinsics.checkNotNullParameter(aIPetsOrientation, "orientation");
        AIPetsInputSlot createInputSlot = createInputSlot();
        AIPetsOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.videodetect(str, aIPetsOrientation);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getDetectResult();
    }

    public final AIPetsOcsBean uploadFaceImage(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        AIPetsInputSlot createInputSlot = createInputSlot();
        AIPetsOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.uploadFaceImage(bitmap);
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getUploadFaceImageResult();
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public AIPetsInputSlot createInputSlot() {
        return new AIPetsInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public AIPetsOutputSlot createOutputSlot() {
        return new AIPetsOutputSlot(this);
    }
}
