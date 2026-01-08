package com.oplus.aiunit.open.aiface.plugin;

import android.graphics.Bitmap;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAIFaceOutputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIFaceOutputSlot.kt\ncom/oplus/aiunit/open/aiface/plugin/AIFaceOutputSlot\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n2634#2:89\n1#3:90\n*S KotlinDebug\n*F\n+ 1 AIFaceOutputSlot.kt\ncom/oplus/aiunit/open/aiface/plugin/AIFaceOutputSlot\n*L\n64#1:89\n64#1:90\n*E\n"})
/* loaded from: classes7.dex */
public final class AIFaceOutputSlot extends FrameOutputSlot {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AIFaceOutputSlot";

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AIFaceOutputSlot(AIContext aIContext) {
        super(aIContext);
    }

    private final Bitmap getFaceBitmap(String str) {
        Bitmap bitmap;
        Integer num;
        IBitmap iBitmap = (IBitmap) getFramePackage().getParamPackage().getParamCallback(str);
        Integer num2 = null;
        if (iBitmap != null) {
            bitmap = iBitmap.getBitmap();
        } else {
            bitmap = null;
        }
        if (bitmap != null) {
            num = Integer.valueOf(bitmap.getWidth());
        } else {
            num = null;
        }
        if (bitmap != null) {
            num2 = Integer.valueOf(bitmap.getHeight());
        }
        AILog.d(TAG, "[getFaceBitmap] AI SDK, tag: " + str + " resultBitmap: " + num + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + num2);
        return bitmap;
    }

    public final List<AIFaceBestFaceInfo> getBestTakeResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return new ArrayList();
        }
        AILog.d(TAG, "[getBestTakeResult] AI SDK, result: ".concat(jsonResult));
        List<AIFaceBestFaceInfo> list = (List) new Gson().fromJson(jsonResult, new TypeToken<List<AIFaceBestFaceInfo>>() { // from class: com.oplus.aiunit.open.aiface.plugin.AIFaceOutputSlot$getBestTakeResult$resultType$1
        }.getType());
        if (list == null) {
            return new ArrayList();
        }
        for (AIFaceBestFaceInfo aIFaceBestFaceInfo : list) {
            aIFaceBestFaceInfo.setDstImg(getFaceBitmap(aIFaceBestFaceInfo.getDstImgTag()));
        }
        return list;
    }

    public final int[] getClusterResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return new int[0];
        }
        AILog.d(TAG, "[getClusterResult] AI SDK, result: ".concat(jsonResult));
        int[] iArr = (int[]) new Gson().fromJson(jsonResult, new TypeToken<int[]>() { // from class: com.oplus.aiunit.open.aiface.plugin.AIFaceOutputSlot$getClusterResult$resultType$1
        }.getType());
        if (iArr == null) {
            return new int[0];
        }
        return iArr;
    }

    public final List<AIFaceInfo> getDetectResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return new ArrayList();
        }
        int length = jsonResult.length();
        AILog.d(TAG, "[getDetectResult] AI SDK, result: " + length);
        List<AIFaceInfo> list = (List) new Gson().fromJson(jsonResult, new TypeToken<List<? extends AIFaceInfo>>() { // from class: com.oplus.aiunit.open.aiface.plugin.AIFaceOutputSlot$getDetectResult$resultType$1
        }.getType());
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final List<AIFaceInfo> getFiltrateFaceResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return new ArrayList();
        }
        AILog.d(TAG, "[getFiltrateFaceResult] AI SDK, result: ".concat(jsonResult));
        List<AIFaceInfo> list = (List) new Gson().fromJson(jsonResult, new TypeToken<List<? extends AIFaceInfo>>() { // from class: com.oplus.aiunit.open.aiface.plugin.AIFaceOutputSlot$getFiltrateFaceResult$resultType$1
        }.getType());
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final AIFaceOcsBean getUploadFaceImageResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return null;
        }
        int length = jsonResult.length();
        AILog.d(TAG, "[getUploadFaceImageResult] AI SDK, result: " + length);
        return (AIFaceOcsBean) new Gson().fromJson(jsonResult, (Class<Object>) AIFaceOcsBean.class);
    }

    public final String getVersionName() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(getFramePackage().getParamStr("custom::ai_face_plugin_version_code"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            return "1000";
        }
        return str;
    }
}
