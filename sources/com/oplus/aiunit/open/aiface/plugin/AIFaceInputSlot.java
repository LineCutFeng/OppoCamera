package com.oplus.aiunit.open.aiface.plugin;

import android.graphics.Bitmap;
import android.util.Log;
import com.google.gson.Gson;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.open.aiface.AIFaceOrientation;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAIFaceInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIFaceInputSlot.kt\ncom/oplus/aiunit/open/aiface/plugin/AIFaceInputSlot\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,155:1\n1864#2,3:156\n*S KotlinDebug\n*F\n+ 1 AIFaceInputSlot.kt\ncom/oplus/aiunit/open/aiface/plugin/AIFaceInputSlot\n*L\n85#1:156,3\n*E\n"})
/* loaded from: classes7.dex */
public final class AIFaceInputSlot extends BitmapInputSlot {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AIFaceInputSlot";

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIFaceInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    private final void putActionEvent(String str) {
        putParam(AIFaceConstant.PARAM_ACTION_NAME, str);
    }

    private final void putParam(String str, String str2) {
        Log.d(TAG, "[putParam] AI SDK, paramName: " + str + " param: " + str2);
        setCustomParam(str, str2);
    }

    private final void setTargetBitmap(String str, Bitmap bitmap) {
        getCustomParam().setParam(str, new IBitmap.Stub(bitmap) { // from class: com.oplus.aiunit.open.aiface.plugin.AIFaceInputSlot$setTargetBitmap$1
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

    public final void bestTake(List<AIFaceGroupInfo> list) {
        Intrinsics.checkNotNullParameter(list, "groupInfoList");
        putActionEvent(AIFaceConstant.ACTION_BEST_TAKE);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AIFaceGroupInfo aIFaceGroupInfo = (AIFaceGroupInfo) obj;
            Bitmap dstImage = aIFaceGroupInfo.getDstImage();
            if (dstImage != null) {
                aIFaceGroupInfo.setDstBitmapTag("dst_face_list[" + i + "]");
                setTargetBitmap(aIFaceGroupInfo.getDstBitmapTag(), dstImage);
            }
            Bitmap srcImage = aIFaceGroupInfo.getSrcImage();
            if (srcImage != null) {
                aIFaceGroupInfo.setSrcBitmapTag("src_face_list[" + i + "]");
                setTargetBitmap(aIFaceGroupInfo.getSrcBitmapTag(), srcImage);
            }
            i = i2;
        }
        setJsonSource(new Gson().toJson(list));
    }

    public final void cluster(List<AIFaceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "faceFeatureList");
        putActionEvent(AIFaceConstant.ACTION_FACE_CLUSTER);
        setJsonSource(new Gson().toJson(list));
    }

    public final void detect(Bitmap bitmap, AIFaceOrientation aIFaceOrientation) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(aIFaceOrientation, "orientation");
        putActionEvent(AIFaceConstant.ACTION_FACE_DETECTOR);
        putParam(AIFaceConstant.PARAM_FACE_DETECTOR_ORIENTATION, String.valueOf(aIFaceOrientation.getValue()));
        setValue(bitmap, false);
    }

    public final void filtrateFace(List<AIFaceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "faceInfoList");
        putActionEvent(AIFaceConstant.ACTION_CHECK_FACE_IMAGE);
        setJsonSource(new Gson().toJson(list));
    }

    public final void filtrateFaceV2(List<AIFaceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "faceInfoList");
        putActionEvent(AIFaceConstant.ACTION_CHECK_FACE_IMAGE_V2);
        setJsonSource(new Gson().toJson(list));
    }

    public final void getVersionName() {
        putActionEvent(AIFaceConstant.ACTION_GET_VERSION_CODE);
    }

    public final void uploadFaceImage(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        putActionEvent(AIFaceConstant.ACTION_FACE_UPLOAD);
        setValue(bitmap, false);
    }
}
