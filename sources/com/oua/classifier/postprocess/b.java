package com.oua.classifier.postprocess;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.jec;
import com.oua.classifier.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/* loaded from: classes4.dex */
public abstract class b implements a {
    public List<String> labels = new ArrayList();
    public List<Float> thresholds = new ArrayList();
    public Map<String, List<String>> label2ParentLabels = new HashMap();

    public b(@NonNull Context context, String str, String str2, String str3, String str4) {
        List<Float> list;
        Float f;
        try {
            Iterator it = ((ArrayList) Util.a(str, str2, context, str4)).iterator();
            while (it.hasNext()) {
                String[] strArr = (String[]) it.next();
                this.labels.add(strArr[0].trim());
                if (strArr.length >= 2) {
                    list = this.thresholds;
                    f = Float.valueOf(strArr[1]);
                } else {
                    list = this.thresholds;
                    f = Float.valueOf(0.5f);
                }
                list.add(f);
            }
            Iterator it2 = ((ArrayList) Util.a(str, str3, context, str4)).iterator();
            while (it2.hasNext()) {
                String[] strArr2 = (String[]) it2.next();
                if (strArr2.length >= 2) {
                    this.label2ParentLabels.put(strArr2[0].trim(), (List) Arrays.stream(strArr2, 1, strArr2.length).map(new jec(3)).collect(Collectors.toList()));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
