package co.polarr.processing.a;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class d {
    public static float a(Object obj) {
        if (obj instanceof Integer) {
            return (float) ((Integer) obj).intValue();
        }
        if (obj instanceof Double) {
            return (float) ((Double) obj).doubleValue();
        }
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        if (obj instanceof Long) {
            return (float) ((Long) obj).longValue();
        }
        return 0.0f;
    }

    public static Float[] b(Object obj) {
        if ((obj instanceof float[]) || (obj instanceof Float[])) {
            return (Float[]) obj;
        }
        if (!(obj instanceof ArrayList)) {
            return null;
        }
        ArrayList arrayList = (ArrayList) obj;
        int size = arrayList.size();
        Float[] fArr = new Float[size];
        for (int i = 0; i < size; i++) {
            fArr[i] = Float.valueOf(a(arrayList.get(i)));
        }
        return fArr;
    }

    public static String a(List list, String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) {
                sb.append(str);
            }
        }
        return sb.toString();
    }
}
