package com.oplus.tbluniformeditor.plugins.aibesttake.data;

import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.aiunit.open.aiface.plugin.AIFaceBestFaceInfo;
import com.oplus.aiunit.open.aiface.plugin.AIFaceGroupInfo;
import com.oplus.aiunit.open.aiface.plugin.AIFaceInfo;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FaceDataConvert.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001\u001a.\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00010\u0005*\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00010\u0005\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\t\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\u0002\u001a\n\u0010\f\u001a\u00020\r*\u00020\u0006\u001a\n\u0010\u000e\u001a\u00020\u0006*\u00020\r¨\u0006\u000f"}, d2 = {"asAIFaceGroupInfoMirrors", "", "Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/AIFaceGroupInfoMirror;", "", "asAIFaceInfoMaps", "", "Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/AIFaceInfoMirror;", "asBestFaceInfoMirror", "Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/AIFaceBestFaceInfoMirror;", "Lcom/oplus/aiunit/open/aiface/plugin/AIFaceBestFaceInfo;", "asFaceGroupInfo", "Lcom/oplus/aiunit/open/aiface/plugin/AIFaceGroupInfo;", "asFaceInfo", "Lcom/oplus/aiunit/open/aiface/plugin/AIFaceInfo;", "asFaceInfoMirror", "libaibesttakeplugin_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFaceDataConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceDataConvert.kt\ncom/oplus/tbluniformeditor/plugins/aibesttake/data/FaceDataConvertKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n215#2:165\n216#2:179\n1603#3,9:166\n1855#3:175\n1856#3:177\n1612#3:178\n1603#3,9:180\n1855#3:189\n1856#3:191\n1612#3:192\n1#4:176\n1#4:190\n*S KotlinDebug\n*F\n+ 1 FaceDataConvert.kt\ncom/oplus/tbluniformeditor/plugins/aibesttake/data/FaceDataConvertKt\n*L\n146#1:165\n146#1:179\n148#1:166,9\n148#1:175\n148#1:177\n148#1:178\n163#1:180,9\n163#1:189\n163#1:191\n163#1:192\n148#1:176\n163#1:190\n*E\n"})
/* loaded from: classes12.dex */
public final class FaceDataConvertKt {
    public static final List<AIFaceGroupInfoMirror> asAIFaceGroupInfoMirrors(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            AIFaceGroupInfoMirror aIFaceGroupInfoMirror = (AIFaceGroupInfoMirror) JsonHelper.INSTANCE.fromJson(str, AIFaceGroupInfoMirror.class);
            if (aIFaceGroupInfoMirror != null) {
                arrayList.add(aIFaceGroupInfoMirror);
            }
        }
        return arrayList;
    }

    public static final Map<AIFaceInfoMirror, List<AIFaceInfoMirror>> asAIFaceInfoMaps(Map<String, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
            List<String> list = (List) entry.getValue();
            AIFaceInfoMirror aIFaceInfoMirror = (AIFaceInfoMirror) JsonHelper.INSTANCE.fromJson(entry.getKey(), AIFaceInfoMirror.class);
            if (aIFaceInfoMirror == null) {
                aIFaceInfoMirror = new AIFaceInfoMirror(null, null, null, null, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0, 0, 0, false, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, null, 0, 0, -1, 1, null);
            }
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                AIFaceInfoMirror aIFaceInfoMirror2 = (AIFaceInfoMirror) JsonHelper.INSTANCE.fromJson(str, AIFaceInfoMirror.class);
                if (aIFaceInfoMirror2 != null) {
                    arrayList.add(aIFaceInfoMirror2);
                }
            }
            linkedHashMap.put(aIFaceInfoMirror, arrayList);
        }
        return linkedHashMap;
    }

    public static final AIFaceBestFaceInfoMirror asBestFaceInfoMirror(AIFaceBestFaceInfo aIFaceBestFaceInfo) {
        Intrinsics.checkNotNullParameter(aIFaceBestFaceInfo, "<this>");
        return new AIFaceBestFaceInfoMirror(aIFaceBestFaceInfo.getId(), aIFaceBestFaceInfo.getFaceId(), aIFaceBestFaceInfo.getRect(), aIFaceBestFaceInfo.getDstImg(), aIFaceBestFaceInfo.getError(), aIFaceBestFaceInfo.getDstImgTag(), aIFaceBestFaceInfo.getTags(), aIFaceBestFaceInfo.getMessage(), aIFaceBestFaceInfo.getUnionRect());
    }

    public static final AIFaceGroupInfo asFaceGroupInfo(AIFaceGroupInfoMirror aIFaceGroupInfoMirror) {
        Intrinsics.checkNotNullParameter(aIFaceGroupInfoMirror, "<this>");
        return new AIFaceGroupInfo(aIFaceGroupInfoMirror.getFaceId(), aIFaceGroupInfoMirror.getId(), aIFaceGroupInfoMirror.getDstImage(), aIFaceGroupInfoMirror.getDstRect(), aIFaceGroupInfoMirror.getDstPoints(), aIFaceGroupInfoMirror.getSrcImage(), aIFaceGroupInfoMirror.getSrcPoints(), aIFaceGroupInfoMirror.getDstBitmapTag(), aIFaceGroupInfoMirror.getSrcBitmapTag(), aIFaceGroupInfoMirror.isAutoEdit(), aIFaceGroupInfoMirror.getDstHappyScore(), aIFaceGroupInfoMirror.getSrcHappyScore(), null, null, aIFaceGroupInfoMirror.getFileWidth(), aIFaceGroupInfoMirror.getFileHeight());
    }

    public static final AIFaceInfo asFaceInfo(AIFaceInfoMirror aIFaceInfoMirror) {
        Intrinsics.checkNotNullParameter(aIFaceInfoMirror, "<this>");
        return new AIFaceInfo(aIFaceInfoMirror.getFaceFeature(), aIFaceInfoMirror.getFaceEmb(), aIFaceInfoMirror.getAge(), aIFaceInfoMirror.getFaceRect(), aIFaceInfoMirror.getFaceLandmark(), aIFaceInfoMirror.isEyeOpen(), aIFaceInfoMirror.getEyeOpenWidth(), aIFaceInfoMirror.getPitch(), aIFaceInfoMirror.getYaw(), aIFaceInfoMirror.getRoll(), aIFaceInfoMirror.getFacePixelMean(), aIFaceInfoMirror.getFaceExpressionScore(), aIFaceInfoMirror.getFaceVisible(), aIFaceInfoMirror.getFaceQuality(), aIFaceInfoMirror.getOrgWidth(), aIFaceInfoMirror.getOrgHeight(), aIFaceInfoMirror.getAutoEdit(), aIFaceInfoMirror.getTag(), aIFaceInfoMirror.getMouthOpenInnerScore(), aIFaceInfoMirror.getVisMouthRatio(), aIFaceInfoMirror.getMaxPupilCenterOffset(), aIFaceInfoMirror.getMaxPupilEdgeOffset(), aIFaceInfoMirror.getAvgPupilCenterOffset(), aIFaceInfoMirror.getAvgPupilAvgCorner(), aIFaceInfoMirror.getMouthDownHScore(), aIFaceInfoMirror.getMouthOpenOuterScore(), aIFaceInfoMirror.getExpreClass(), aIFaceInfoMirror.getFaceHappyScore(), aIFaceInfoMirror.getError(), aIFaceInfoMirror.getMessages(), aIFaceInfoMirror.getFileWidth(), aIFaceInfoMirror.getFileHeight());
    }

    public static final AIFaceInfoMirror asFaceInfoMirror(AIFaceInfo aIFaceInfo) {
        Intrinsics.checkNotNullParameter(aIFaceInfo, "<this>");
        byte[] faceFeature = aIFaceInfo.getFaceFeature();
        float[] faceEmb = aIFaceInfo.getFaceEmb();
        Integer age = aIFaceInfo.getAge();
        Rect faceRect = aIFaceInfo.getFaceRect();
        PointF[] faceLandmark = aIFaceInfo.getFaceLandmark();
        boolean isEyeOpen = aIFaceInfo.isEyeOpen();
        float eyeOpenWidth = aIFaceInfo.getEyeOpenWidth();
        float pitch = aIFaceInfo.getPitch();
        float yaw = aIFaceInfo.getYaw();
        float roll = aIFaceInfo.getRoll();
        float facePixelMean = aIFaceInfo.getFacePixelMean();
        float faceExpressionScore = aIFaceInfo.getFaceExpressionScore();
        byte[] faceVisible = aIFaceInfo.getFaceVisible();
        int faceQuality = aIFaceInfo.getFaceQuality();
        int orgWidth = aIFaceInfo.getOrgWidth();
        int orgHeight = aIFaceInfo.getOrgHeight();
        boolean autoEdit = aIFaceInfo.getAutoEdit();
        String tag = aIFaceInfo.getTag();
        float mouthOpenInnerScore = aIFaceInfo.getMouthOpenInnerScore();
        float visMouthRatio = aIFaceInfo.getVisMouthRatio();
        float maxPupilCenterOffset = aIFaceInfo.getMaxPupilCenterOffset();
        float maxPupilEdgeOffset = aIFaceInfo.getMaxPupilEdgeOffset();
        float avgPupilCenterOffset = aIFaceInfo.getAvgPupilCenterOffset();
        float avgPupilAvgCorner = aIFaceInfo.getAvgPupilAvgCorner();
        float mouthDownHScore = aIFaceInfo.getMouthDownHScore();
        float mouthOpenOuterScore = aIFaceInfo.getMouthOpenOuterScore();
        int expreClass = aIFaceInfo.getExpreClass();
        float faceHappyScore = aIFaceInfo.getFaceHappyScore();
        int error = aIFaceInfo.getError();
        String message = aIFaceInfo.getMessage();
        Intrinsics.checkNotNullExpressionValue(tag, TriggerEvent.NOTIFICATION_TAG);
        return new AIFaceInfoMirror(faceFeature, faceEmb, age, faceRect, faceLandmark, isEyeOpen, eyeOpenWidth, pitch, yaw, roll, facePixelMean, 0.0f, faceExpressionScore, faceHappyScore, faceVisible, faceQuality, orgWidth, orgHeight, autoEdit, tag, mouthOpenInnerScore, visMouthRatio, avgPupilCenterOffset, avgPupilAvgCorner, mouthDownHScore, maxPupilCenterOffset, maxPupilEdgeOffset, mouthOpenOuterScore, expreClass, error, message, 0, 0, -2147481600, 1, null);
    }
}
