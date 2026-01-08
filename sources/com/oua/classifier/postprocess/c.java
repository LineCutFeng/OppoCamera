package com.oua.classifier.postprocess;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.dcm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public class c extends b {
    public static final Set<String> HIDDEN_LABELS = new HashSet(Arrays.asList("休闲活动", "电器", "场景", "证件", "阅读", "文档", "其他", "过山车", "悬崖", "亲吻"));
    public Map<String, Long> accLabelCount = new HashMap();
    public int inferFrameCount = 0;

    public c(@NonNull Context context, String str, String str2, String str3, String str4) {
        super(context, str, str2, str3, str4);
    }

    public List<Map.Entry<String, Float>> a() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, Long> entry : this.accLabelCount.entrySet()) {
            if (entry.getValue().longValue() >= 3 || entry.getValue().longValue() == ((long) this.inferFrameCount)) {
                if (!HIDDEN_LABELS.contains(entry.getKey())) {
                    hashMap.put(entry.getKey(), Float.valueOf(((float) entry.getValue().longValue()) / ((float) this.inferFrameCount)));
                }
            }
        }
        ArrayList arrayList = new ArrayList(hashMap.entrySet());
        arrayList.sort(new dcm(1));
        return arrayList;
    }
}
