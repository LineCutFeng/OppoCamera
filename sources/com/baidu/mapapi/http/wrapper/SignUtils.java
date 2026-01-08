package com.baidu.mapapi.http.wrapper;

import android.text.TextUtils;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.oplus.aiunit.vision.k35;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class SignUtils {
    public static String signParams(BaseParams baseParams, Map<String, String> map, boolean z) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        Field[] fields = baseParams.getClass().getFields();
        for (Field field : fields) {
            Properties properties = (Properties) field.getAnnotation(Properties.class);
            if (properties == null) {
                str2 = field.getName();
            } else {
                str2 = properties.name();
            }
            Object obj = field.get(baseParams);
            if (!BuildHeader.SIGN.equals(str2) && obj != null && !TextUtils.isEmpty(String.valueOf(obj))) {
                sb.append(str2);
                sb.append("=");
                sb.append(toValue(obj, z));
                sb.append(BuildHeader.CONNECT_CHAR);
            }
        }
        Field[] declaredFields = baseParams.getClass().getDeclaredFields();
        for (Field field2 : declaredFields) {
            field2.setAccessible(true);
            Properties properties2 = (Properties) field2.getAnnotation(Properties.class);
            if (properties2 == null) {
                str = field2.getName();
            } else {
                str = properties2.name();
            }
            Object obj2 = field2.get(baseParams);
            if (!BuildHeader.SIGN.equals(str) && obj2 != null && !TextUtils.isEmpty(String.valueOf(obj2))) {
                sb.append(str);
                sb.append("=");
                sb.append(toValue(obj2, z));
                sb.append(BuildHeader.CONNECT_CHAR);
            }
            field2.setAccessible(false);
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!(entry.getKey() == null || entry.getValue() == null || TextUtils.isEmpty(entry.getValue()))) {
                    sb.append(entry.getKey());
                    sb.append("=");
                    sb.append(toValue(entry.getValue(), z));
                    sb.append(BuildHeader.CONNECT_CHAR);
                }
            }
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '&') {
            sb.deleteCharAt(sb.length() - 1);
        }
        return AppMD5.getSignMD5StringUTF8(sb.toString());
    }

    public static String toValue(Object obj, boolean z) {
        if (obj == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (obj.getClass().isArray()) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                int length = objArr.length;
                while (i < length) {
                    sb.append(ParamsUtils.getValue(objArr[i], z));
                    sb.append(",");
                    i++;
                }
                k35.b(sb, -1);
            }
        } else if (obj instanceof List) {
            List list = (List) obj;
            if (!list.isEmpty()) {
                while (i < list.size()) {
                    sb.append(ParamsUtils.getValue(list.get(i), z));
                    sb.append(",");
                    i++;
                }
                k35.b(sb, -1);
            }
        } else if (obj instanceof Set) {
            Set<Object> set = (Set) obj;
            if (!set.isEmpty()) {
                for (Object obj2 : set) {
                    sb.append(ParamsUtils.getValue(obj2, z));
                    sb.append(",");
                }
                k35.b(sb, -1);
            }
        } else {
            sb.append(ParamsUtils.getValue(obj, z));
        }
        return sb.toString();
    }
}
