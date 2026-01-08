package com.oplus.aiunit.open.aipets.plugin;

import android.graphics.Bitmap;
import android.graphics.PointF;
import com.google.gson.Gson;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.open.aipets.AIPetsOrientation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAIPetsInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPetsInputSlot.kt\ncom/oplus/aiunit/open/aipets/plugin/AIPetsInputSlot\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,192:1\n1549#2:193\n1620#2,3:194\n1864#2,3:203\n17#3,6:197\n*S KotlinDebug\n*F\n+ 1 AIPetsInputSlot.kt\ncom/oplus/aiunit/open/aipets/plugin/AIPetsInputSlot\n*L\n65#1:193\n65#1:194,3\n105#1:203,3\n78#1:197,6\n*E\n"})
/* loaded from: classes7.dex */
public final class AIPetsInputSlot extends BitmapInputSlot {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AIPetsInputSlot";

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIPetsInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    private final void putActionEvent(String str) {
        putParam(AIPetsConstant.PARAM_ACTION_NAME, str);
    }

    private final void putParam(String str, String str2) {
        AILog.d(TAG, "[putParam] AI SDK, paramName: " + str + " param: " + str2);
        setCustomParam(str, str2);
    }

    private final void setTargetBitmap(String str, Bitmap bitmap) {
        getCustomParam().setParam(str, new IBitmap.Stub(bitmap) { // from class: com.oplus.aiunit.open.aipets.plugin.AIPetsInputSlot$setTargetBitmap$1
            public final /* synthetic */ Bitmap $bitmap;

            {
                this.$bitmap = r1;
            }

            @Override // com.oplus.aiunit.core.data.IBitmap
            public Bitmap getBitmap() {
                return this.$bitmap;
            }
        });
    }

    public final void bestTake(List<AIPetsGroupInfo> list) {
        Intrinsics.checkNotNullParameter(list, "groupInfoList");
        putActionEvent(AIPetsConstant.ACTION_BEST_TAKE);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AIPetsGroupInfo aIPetsGroupInfo = (AIPetsGroupInfo) obj;
            Bitmap dstImage = aIPetsGroupInfo.getDstImage();
            if (dstImage != null) {
                aIPetsGroupInfo.setDstBitmapTag("dst_pets_list[" + i + "]");
                setTargetBitmap(aIPetsGroupInfo.getDstBitmapTag(), dstImage);
            }
            Bitmap srcImage = aIPetsGroupInfo.getSrcImage();
            if (srcImage != null) {
                aIPetsGroupInfo.setSrcBitmapTag("src_pets_list[" + i + "]");
                setTargetBitmap(aIPetsGroupInfo.getSrcBitmapTag(), srcImage);
            }
            i = i2;
        }
        setJsonSource(new Gson().toJson(list));
    }

    public final void bindPluginToCores(boolean z, boolean z2) {
        putActionEvent(AIPetsConstant.ACTION_PETS_BIND_CORES);
        setJsonSource(new Gson().toJson(MapsKt.mapOf(TuplesKt.to("e", Boolean.valueOf(z)), TuplesKt.to("p", Boolean.valueOf(z2)))));
    }

    public final void cluster(List<AIPetsInfo> list) {
        int i;
        Intrinsics.checkNotNullParameter(list, "petsFeatureList");
        putActionEvent(AIPetsConstant.ACTION_PETS_CLUSTER);
        if (AILog.INSTANCE.getDebugMode()) {
            AILog.d(TAG, "cluster petsFeatureList of size " + list.size());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (AIPetsInfo aIPetsInfo : list) {
                Pair[] pairArr = new Pair[2];
                byte[] petsFeature = aIPetsInfo.getPetsFeature();
                int i2 = 0;
                if (petsFeature != null) {
                    i = petsFeature.length;
                } else {
                    i = 0;
                }
                pairArr[0] = TuplesKt.to("petsFeature", Integer.valueOf(i));
                PointF[] petsPoints = aIPetsInfo.getPetsPoints();
                if (petsPoints != null) {
                    i2 = petsPoints.length;
                }
                pairArr[1] = TuplesKt.to("petsPoints", Integer.valueOf(i2));
                arrayList.add(MapsKt.mapOf(pairArr));
            }
            AILog.d(TAG, "cluster petsFeatureList internal sizes " + arrayList);
        }
        long currentTimeMillis = System.currentTimeMillis();
        setJsonSource(new Gson().toJson(list));
        AILog.d(TAG, "cluster jsonSource Gson().toJson in " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
    }

    public final void filtrateFace(List<AIPetsInfo> list) {
        Intrinsics.checkNotNullParameter(list, "faceInfoList");
        putActionEvent(AIPetsConstant.ACTION_CHECK_PETS_IMAGE);
        setJsonSource(new Gson().toJson(list));
    }

    public final void getAlgorithmVersion() {
        putActionEvent(AIPetsConstant.ACTION_GET_ALGORITHM_VERSION_CODE);
    }

    public final void getVersionName() {
        putActionEvent(AIPetsConstant.ACTION_GET_VERSION_CODE);
    }

    public final void imagedetect(Bitmap bitmap, AIPetsOrientation aIPetsOrientation, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(aIPetsOrientation, "orientation");
        putActionEvent(AIPetsConstant.ACTION_PETS_DETECTOR);
        putParam(AIPetsConstant.PARAM_PETS_DETECTOR_ORIENTATION, String.valueOf(aIPetsOrientation.getValue()));
        putParam(AIPetsConstant.PARAM_PETS_DETECTOR_ROTATE_TO_UP, String.valueOf(z ? 1 : 0));
        setValue(bitmap, false);
    }

    public final void uploadFaceImage(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        putActionEvent(AIPetsConstant.ACTION_PETS_UPLOAD);
        setValue(bitmap, false);
    }

    public final void videodetect(String str, AIPetsOrientation aIPetsOrientation) {
        Intrinsics.checkNotNullParameter(str, "videoUriStr");
        Intrinsics.checkNotNullParameter(aIPetsOrientation, "orientation");
        putActionEvent(AIPetsConstant.ACTION_PETS_DETECTOR_VIDEO);
        putParam(AIPetsConstant.PARAM_PETS_DETECTOR_ORIENTATION, String.valueOf(aIPetsOrientation.getValue()));
        putParam(AIPetsConstant.PARAM_PETS_DETECTOR_VIDEOURI, str);
    }
}
