package com.platform.usercenter.tools.algorithm;

import android.text.TextUtils;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.platform.usercenter.basic.annotation.NoSign;
import com.platform.usercenter.tools.datastructure.Lists;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class UCSignHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String IGNORE_JACO = "$jacocoData";
    private static final String TAG = "UCSignHelper";

    private static ArrayList<String> filterSourceList(Object obj, String str) {
        Object obj2;
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            ArrayList<Field> newArrayList = Lists.newArrayList();
            for (Class<?> cls = obj.getClass(); cls != Object.class; cls = cls.getSuperclass()) {
                newArrayList.addAll(Arrays.asList(cls.getDeclaredFields()));
            }
            for (Field field : newArrayList) {
                field.setAccessible(true);
                if (field.getAnnotation(NoSign.class) == null && (obj2 = field.get(obj)) != null && obj2 != "" && !TextUtils.isEmpty(obj2.toString())) {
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
            UCLogUtil.e(TAG, "filterSourceList 2" + e.getMessage());
        } catch (IllegalArgumentException e2) {
            UCLogUtil.e(TAG, "filterSourceList 1" + e2.getMessage());
        }
        return arrayList;
    }

    private static ArrayList<String> getSourceList(Object obj, String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            for (Field field : declaredFields) {
                field.setAccessible(true);
                Object obj2 = field.get(obj);
                if (!(obj2 == null || obj2 == "")) {
                    if (obj2 instanceof String[]) {
                        obj2 = Arrays.toString((String[]) obj2);
                    }
                    String name = field.getName();
                    if ((TextUtils.isEmpty(str) || !str.equals(name)) && !IGNORE_JACO.equals(name)) {
                        arrayList.add(name + "=" + obj2 + BuildHeader.CONNECT_CHAR);
                    }
                }
            }
        } catch (IllegalAccessException e) {
            UCLogUtil.e(TAG, "getSourceList 2" + e.getMessage());
        } catch (IllegalArgumentException e2) {
            UCLogUtil.e(TAG, "getSourceList 1" + e2.getMessage());
        }
        return arrayList;
    }

    public static String signStrOrderByString(Object obj, String str) {
        ArrayList<String> sourceList = getSourceList(obj, str);
        if (sourceList.isEmpty()) {
            return null;
        }
        int size = sourceList.size();
        String[] strArr = (String[]) sourceList.toArray(new String[size]);
        Arrays.sort(strArr, String.CASE_INSENSITIVE_ORDER);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append(strArr[i]);
        }
        return sb.toString();
    }

    public static String signWithAnnotation(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        ArrayList<String> filterSourceList = filterSourceList(obj, str);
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

    public static String signStrOrderByString(Object obj, ArrayList<String> arrayList) {
        ArrayList<String> sourceList = getSourceList(obj, arrayList);
        if (sourceList.isEmpty()) {
            return null;
        }
        int size = sourceList.size();
        String[] strArr = (String[]) sourceList.toArray(new String[size]);
        Arrays.sort(strArr, String.CASE_INSENSITIVE_ORDER);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append(strArr[i]);
        }
        return sb.toString();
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

    private static ArrayList<String> getSourceList(Object obj, ArrayList<String> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        try {
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            for (Field field : declaredFields) {
                boolean z = true;
                field.setAccessible(true);
                Object obj2 = field.get(obj);
                if (obj2 != null && !"".equals(obj2)) {
                    if (obj2 instanceof String[]) {
                        obj2 = Arrays.toString((String[]) obj2);
                    }
                    String name = field.getName();
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(IGNORE_JACO);
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            z = false;
                            break;
                        }
                        String str = arrayList.get(i);
                        if (!TextUtils.isEmpty(str) && str.equals(name)) {
                            break;
                        }
                        i++;
                    }
                    if (!z) {
                        arrayList2.add(name + "=" + obj2 + BuildHeader.CONNECT_CHAR);
                    }
                }
            }
        } catch (IllegalAccessException e) {
            UCLogUtil.e(TAG, "getSourceList 4" + e.getMessage());
        } catch (IllegalArgumentException e2) {
            UCLogUtil.e(TAG, "getSourceList 3" + e2.getMessage());
        }
        return arrayList2;
    }
}
