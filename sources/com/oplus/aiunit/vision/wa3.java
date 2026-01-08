package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.util.SparseArray;
import com.oplus.gallery.framework.datatmp.R$array;

/* compiled from: ChineseNumber.java */
/* loaded from: classes9.dex */
public final class wa3 {

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray<String[]> f11615a;

    public wa3(Resources resources) {
        SparseArray<String[]> sparseArray = new SparseArray<>();
        this.f11615a = sparseArray;
        sparseArray.put(0, resources.getStringArray(R$array.model_str_cn_num_0));
        sparseArray.put(1, resources.getStringArray(R$array.model_str_cn_num_1));
        sparseArray.put(2, resources.getStringArray(R$array.model_str_cn_num_2));
        sparseArray.put(3, resources.getStringArray(R$array.model_str_cn_num_3));
        sparseArray.put(4, resources.getStringArray(R$array.model_str_cn_num_4));
        sparseArray.put(5, resources.getStringArray(R$array.model_str_cn_num_5));
        sparseArray.put(6, resources.getStringArray(R$array.model_str_cn_num_6));
        sparseArray.put(7, resources.getStringArray(R$array.model_str_cn_num_7));
        sparseArray.put(8, resources.getStringArray(R$array.model_str_cn_num_8));
        sparseArray.put(9, resources.getStringArray(R$array.model_str_cn_num_9));
        sparseArray.put(10, resources.getStringArray(R$array.model_str_cn_num_10));
        sparseArray.put(100, resources.getStringArray(R$array.model_str_cn_num_100));
        sparseArray.put(1000, resources.getStringArray(R$array.model_str_cn_num_1000));
    }

    public final int a(String str) {
        int i;
        if (str != null) {
            i = str.length();
        } else {
            i = 0;
        }
        if (i == 0) {
            return -1;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int b = b(str.charAt(i3) + "");
            if (b < 0) {
                return -1;
            }
            if (b >= 10) {
                int length = str.length();
                int i4 = 1;
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < length; i7++) {
                    int b2 = b(str.charAt(i7) + "");
                    if (b2 < 0) {
                        return -1;
                    }
                    if (b2 >= 10) {
                        i5 += i4 * b2;
                        i4 = 0;
                        i6 = b2;
                    } else {
                        if (b2 == 0) {
                            i6 = 10;
                        }
                        i4 = b2;
                    }
                }
                if (i4 > 0) {
                    return x93.a(i4, i6, 10, i5);
                }
                return i5;
            }
            i2 = (i2 * 10) + b;
        }
        return i2;
    }

    public final int b(String str) {
        SparseArray<String[]> sparseArray = this.f11615a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            String[] strArr = sparseArray.get(keyAt);
            if (strArr != null) {
                for (String str2 : strArr) {
                    if (str2.equals(str)) {
                        return keyAt;
                    }
                    if (str.equals(keyAt + "")) {
                        return keyAt;
                    }
                }
                continue;
            }
        }
        return -1;
    }
}
