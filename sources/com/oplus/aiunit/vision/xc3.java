package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.heytap.cloudkit.libcommon.db.track.CloudTrackEntity;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ClodStartState.kt */
/* loaded from: classes9.dex */
public final class xc3 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f12048a;
    public static Uri b;
    public static final e3l c = new e3l(true, true);

    public static ArrayMap a(List list) {
        ArrayMap arrayMap = new ArrayMap();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String trackContent = ((CloudTrackEntity) list.get(i)).getTrackContent();
            if (!TextUtils.isEmpty(trackContent)) {
                ArrayMap arrayMap2 = new ArrayMap();
                JSONObject jSONObject = new JSONObject(trackContent);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    arrayMap2.put(next, jSONObject.optString(next));
                }
                arrayList.add(arrayMap2);
            }
        }
        arrayMap.put("eventTrackInfoList", arrayList);
        return arrayMap;
    }

    public static Uri b() {
        if (b == null) {
            Context context = tsb.b;
            b = Uri.parse(UriUtils.CONTENT_PREFIX + (context.getPackageName() + ".CloudAcrossProcDataProvider") + "/public/CloudTrackEntity");
        }
        return b;
    }
}
