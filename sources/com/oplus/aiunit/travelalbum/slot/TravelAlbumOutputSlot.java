package com.oplus.aiunit.travelalbum.slot;

import android.util.Log;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.travelalbum.data.ClusterResultData;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class TravelAlbumOutputSlot extends FrameOutputSlot {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TravelAlbumOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }

    public final List<ClusterResultData> getResult() {
        Integer num;
        String jsonResult = getJsonResult();
        if (jsonResult != null) {
            num = Integer.valueOf(jsonResult.length());
        } else {
            num = null;
        }
        Log.d("TravelAlbumOutputSlot", "TravelAlbum jsonStr length: " + num + ".");
        if (jsonResult == null) {
            return null;
        }
        try {
            ClusterResultData clusterResultData = new ClusterResultData(0.0f, 0, null, 7, null);
            JSONObject jSONObject = new JSONObject(jsonResult);
            Log.d("TravelAlbumOutputSlot", "travel cluster jsonObject: " + jSONObject);
            String optString = jSONObject.optString("score", "null");
            Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
            clusterResultData.setScore(Float.parseFloat(optString));
            Log.d("TravelAlbumOutputSlot", "travel cluster " + clusterResultData);
            return CollectionsKt.listOf(clusterResultData);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String getVersionName() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(getFramePackage().getParamStr("custom::travel_album_version_code"));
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
