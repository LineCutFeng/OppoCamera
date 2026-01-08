package com.oplus.aiuint.open.bestface.plugin;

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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoOutputSlot.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoOutputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoOutputSlot.kt\ncom/oplus/aiuint/open/bestface/plugin/GroupPhotoOutputSlot\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1855#2,2:92\n*S KotlinDebug\n*F\n+ 1 GroupPhotoOutputSlot.kt\ncom/oplus/aiuint/open/bestface/plugin/GroupPhotoOutputSlot\n*L\n59#1:92,2\n*E\n"})
/* loaded from: classes6.dex */
public final class GroupPhotoOutputSlot extends FrameOutputSlot {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "GroupPhotoOutputSlot";

    /* compiled from: GroupPhotoOutputSlot.kt */
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public GroupPhotoOutputSlot(AIContext aIContext) {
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

    public final List<GroupPhotoBestFace> getBestFaceResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return new ArrayList();
        }
        AILog.d(TAG, "[getBestFaceResult] AI SDK, result: ".concat(jsonResult));
        List<GroupPhotoFaceResponse> list = (List) new Gson().fromJson(jsonResult, new TypeToken<List<GroupPhotoFaceResponse>>() { // from class: com.oplus.aiuint.open.bestface.plugin.GroupPhotoOutputSlot$getBestFaceResult$resultType$1
        }.getType());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (GroupPhotoFaceResponse groupPhotoFaceResponse : list) {
            arrayList.add(new GroupPhotoBestFace(groupPhotoFaceResponse.getGroupId(), groupPhotoFaceResponse.getRect(), getFaceBitmap(groupPhotoFaceResponse.getDstImgTag()), groupPhotoFaceResponse.getError()));
        }
        return arrayList;
    }

    public final List<GroupPhotoFeature> getClusterResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return new ArrayList();
        }
        AILog.d(TAG, "[getClusterResult] AI SDK, result: ".concat(jsonResult));
        List<GroupPhotoFeature> list = (List) new Gson().fromJson(jsonResult, new TypeToken<List<GroupPhotoFeature>>() { // from class: com.oplus.aiuint.open.bestface.plugin.GroupPhotoOutputSlot$getClusterResult$resultType$1
        }.getType());
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final List<GroupPhotoFeature> getDetectResult() {
        String jsonResult = getJsonResult();
        if (jsonResult == null) {
            return new ArrayList();
        }
        AILog.d(TAG, "[getDetectResult] AI SDK, result: ".concat(jsonResult));
        List<GroupPhotoFeature> list = (List) new Gson().fromJson(jsonResult, new TypeToken<List<GroupPhotoFeature>>() { // from class: com.oplus.aiuint.open.bestface.plugin.GroupPhotoOutputSlot$getDetectResult$resultType$1
        }.getType());
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final int getVersionCode() {
        Object obj;
        Integer num;
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            String paramStr = getFramePackage().getParamStr("custom::face_feature_plugin_version_code");
            if (paramStr != null) {
                Intrinsics.checkNotNullExpressionValue(paramStr, "getParamStr(\"custom::${G…ant.PARAM_VERSION_CODE}\")");
                num = Integer.valueOf(Integer.parseInt(paramStr));
            } else {
                num = null;
            }
            obj = Result.m99constructorimpl(num);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m105isFailureimpl(obj)) {
            num2 = obj;
        }
        Integer num3 = num2;
        if (num3 != null) {
            return num3.intValue();
        }
        return 1000;
    }
}
