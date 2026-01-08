package com.platform.usercenter.common.util;

import android.text.TextUtils;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class AcSignHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String IGNORE_JACO = "$jacocoData";
    private static final String TAG = "AcSignHelper";

    private static ArrayList<String> filterSourceList(Object obj, String str) {
        Object obj2;
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            ArrayList arrayList2 = new ArrayList();
            for (Class<?> cls = obj.getClass(); cls != Object.class; cls = cls.getSuperclass()) {
                arrayList2.addAll(Arrays.asList(cls.getDeclaredFields()));
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Field field = (Field) it.next();
                field.setAccessible(true);
                if (field.getAnnotation(AcNoSign.class) == null && (obj2 = field.get(obj)) != null && obj2 != "" && !TextUtils.isEmpty(obj2.toString())) {
                    if (obj2 instanceof String[]) {
                        obj2 = Arrays.toString((String[]) obj2);
                    }
                    String name = field.getName();
                    if (TextUtils.isEmpty(str) || !str.equals(name)) {
                        if (!IGNORE_JACO.equals(name)) {
                            arrayList.add(name + "=" + obj2 + BuildHeader.CONNECT_CHAR);
                        }
                    }
                }
            }
        } catch (IllegalAccessException e) {
            AcLogUtil.e(TAG, "filterSourceList 2" + e.getMessage());
        } catch (IllegalArgumentException e2) {
            AcLogUtil.e(TAG, "filterSourceList 1" + e2.getMessage());
        }
        return arrayList;
    }

    public static String signWithAnnotation(Object obj) {
        if (obj == null) {
            return null;
        }
        ArrayList<String> filterSourceList = filterSourceList(obj, null);
        if (filterSourceList.isEmpty()) {
            return null;
        }
        int size = filterSourceList.size();
        String[] strArr = (String[]) filterSourceList.toArray(new String[size]);
        Arrays.sort(strArr, String.CASE_INSENSITIVE_ORDER);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append(strArr[i]);
        }
        return sb.toString();
    }
}
