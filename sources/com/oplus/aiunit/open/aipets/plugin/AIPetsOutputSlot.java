package com.oplus.aiunit.open.aipets.plugin;

import android.graphics.Bitmap;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.open.aipets.AIPetsErrorCode;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAIPetsOutputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPetsOutputSlot.kt\ncom/oplus/aiunit/open/aipets/plugin/AIPetsOutputSlot\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n2634#2:131\n1#3:132\n1#3:133\n*S KotlinDebug\n*F\n+ 1 AIPetsOutputSlot.kt\ncom/oplus/aiunit/open/aipets/plugin/AIPetsOutputSlot\n*L\n98#1:131\n98#1:132\n*E\n"})
/* loaded from: classes7.dex */
public final class AIPetsOutputSlot extends FrameOutputSlot {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AIPetsOutputSlot";

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AIPetsOutputSlot(AIContext aIContext) {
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

    public final String getAlgorithmVersion() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(getFramePackage().getParamStr("custom::ai_pets_plugin_algorithm_version_code"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            AILog.w(TAG, "[getAlgorithmVersion] failed " + r0);
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final List<AIPetsBestFaceInfo> getBestTakeResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return new ArrayList();
        }
        AILog.d(TAG, "[getBestTakeResult] AI SDK, result: ".concat(jsonResult));
        List<AIPetsBestFaceInfo> list = (List) new Gson().fromJson(jsonResult, new TypeToken<List<AIPetsBestFaceInfo>>() { // from class: com.oplus.aiunit.open.aipets.plugin.AIPetsOutputSlot$getBestTakeResult$resultType$1
        }.getType());
        if (list == null) {
            return new ArrayList();
        }
        for (AIPetsBestFaceInfo aIPetsBestFaceInfo : list) {
            aIPetsBestFaceInfo.setDstImg(getFaceBitmap(aIPetsBestFaceInfo.getDstImgTag()));
        }
        return list;
    }

    public final int getBindPluginCoresResult() {
        Object obj;
        String jsonResult = getJsonResult();
        AILog.d(TAG, "[getBindPluginCoresResult] AI SDK, result: " + jsonResult);
        if (jsonResult == null) {
            return AIPetsErrorCode.PLUGIN_NO_RESPONSE.getValue();
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt(jsonResult)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            obj = Integer.valueOf(AIPetsErrorCode.JSON_PARSING_ERROR.getValue());
        }
        return ((Number) obj).intValue();
    }

    public final AIPetsClusterResult getClusterResult() {
        Object obj;
        String jsonResult = getJsonResult();
        AILog.d(TAG, "[getClusterResult] AI SDK, result: " + jsonResult);
        if (jsonResult == null) {
            return new AIPetsClusterResult(AIPetsErrorCode.JSON_PARSING_ERROR.getValue(), null);
        }
        Type type = new TypeToken<AIPetsClusterResult>() { // from class: com.oplus.aiunit.open.aipets.plugin.AIPetsOutputSlot$getClusterResult$resultType$1
        }.getType();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl((AIPetsClusterResult) new Gson().fromJson(jsonResult, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            AILog.w(TAG, "AIPETS [getClusterResult] AI SDK, Gson().fromJson: " + r2);
            obj = new AIPetsClusterResult(AIPetsErrorCode.JSON_PARSING_ERROR.getValue(), null);
        }
        return (AIPetsClusterResult) obj;
    }

    public final AIPetsImageDetectResult getDetectResult() {
        Object obj;
        String jsonResult = getJsonResult();
        AILog.d(TAG, "AIPETS [getDetectResult] AI SDK, result: " + jsonResult);
        if (jsonResult == null) {
            return new AIPetsImageDetectResult(AIPetsErrorCode.JSON_PARSING_ERROR.getValue(), null);
        }
        Type type = new TypeToken<AIPetsImageDetectResult>() { // from class: com.oplus.aiunit.open.aipets.plugin.AIPetsOutputSlot$getDetectResult$resultType$1
        }.getType();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl((AIPetsImageDetectResult) new Gson().fromJson(jsonResult, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            AILog.w(TAG, "AIPETS [getDetectResult] AI SDK, Gson().fromJson: " + r2);
            obj = new AIPetsImageDetectResult(AIPetsErrorCode.JSON_PARSING_ERROR.getValue(), null);
        }
        return (AIPetsImageDetectResult) obj;
    }

    public final List<AIPetsInfo> getFiltrateFaceResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return new ArrayList();
        }
        AILog.d(TAG, "[getFiltrateFaceResult] AI SDK, result: ".concat(jsonResult));
        List<AIPetsInfo> list = (List) new Gson().fromJson(jsonResult, new TypeToken<List<? extends AIPetsInfo>>() { // from class: com.oplus.aiunit.open.aipets.plugin.AIPetsOutputSlot$getFiltrateFaceResult$resultType$1
        }.getType());
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final AIPetsOcsBean getUploadFaceImageResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return null;
        }
        int length = jsonResult.length();
        AILog.d(TAG, "[getUploadFaceImageResult] AI SDK, result: " + length);
        return (AIPetsOcsBean) new Gson().fromJson(jsonResult, (Class<Object>) AIPetsOcsBean.class);
    }

    public final String getVersionName() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(getFramePackage().getParamStr("custom::ai_pets_plugin_version_code"));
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
