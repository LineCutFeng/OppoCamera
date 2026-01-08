package com.oplus.aiunit.studyalbum.slot;

import android.util.Log;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseOutputSlot;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.studyalbum.data.StudyAlbumRspData;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nStudyAlbumOutputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudyAlbumOutputSlot.kt\ncom/oplus/aiunit/studyalbum/slot/StudyAlbumOutputSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
/* loaded from: classes7.dex */
public final class StudyAlbumOutputSlot extends BaseOutputSlot {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "StudyAlbumOutputSlot";

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StudyAlbumOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }

    public final List<StudyAlbumRspData> getResult() {
        Integer num;
        String jsonResult = getJsonResult();
        if (jsonResult != null) {
            num = Integer.valueOf(jsonResult.length());
        } else {
            num = null;
        }
        Log.d(TAG, "StudyAlbum jsonStr length: " + num + ".");
        if (jsonResult == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonResult);
            Log.d(TAG, "study cluster jsonObject: " + jSONObject);
            JSONArray optJSONArray = jSONObject.optJSONArray("score");
            ArrayList arrayList = new ArrayList();
            if (optJSONArray != null) {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(Float.valueOf((float) optJSONArray.optDouble(i, 0.0d)));
                }
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray(TriggerEvent.NOTIFICATION_TAG);
            ArrayList arrayList2 = new ArrayList();
            if (optJSONArray2 != null) {
                int length2 = optJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    String optString = optJSONArray2.optString(i2);
                    if (optString != null) {
                        arrayList2.add(optString);
                    }
                }
            }
            StudyAlbumRspData studyAlbumRspData = new StudyAlbumRspData(arrayList2, arrayList);
            Log.d(TAG, "study cluster " + studyAlbumRspData);
            return CollectionsKt.listOf(studyAlbumRspData);
        } catch (Exception unused) {
            return null;
        }
    }
}
