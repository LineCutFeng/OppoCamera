package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.util.ArrayList;

/* compiled from: FileService.java */
/* loaded from: classes5.dex */
public final class ew7 {
    public static ArrayList a(String str, char c) {
        ArrayList arrayList = new ArrayList();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (charArray[i2] == c) {
                if (i2 > i) {
                    arrayList.add(str.substring(i, i2));
                    i = i2 + 1;
                } else {
                    i++;
                }
            }
        }
        if (length - i > 0) {
            arrayList.add(str.substring(i, length));
        }
        return arrayList;
    }

    public static ArrayList b(String str) {
        ArrayList arrayList = new ArrayList();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            try {
                if (charArray[i2] == ',') {
                    if (i2 > i) {
                        arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(i, i2))));
                        i = i2 + 1;
                    } else {
                        i++;
                    }
                }
            } catch (NumberFormatException e) {
                kg8.K("SpecialSplitter", "fastSplitInt NumberFormatException : " + e, null);
                return null;
            }
        }
        if (length - i > 0) {
            arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(i, length))));
        }
        return arrayList;
    }

    public static final boolean c(vbb vbb) {
        ExtraMap extraMap;
        if (vbb == null || (extraMap = vbb.e) == null) {
            return false;
        }
        return extraMap.getBoolean("isSelected", false);
    }

    public static final boolean d(vbb vbb) {
        ExtraMap extraMap;
        if (vbb == null || (extraMap = vbb.e) == null) {
            return true;
        }
        return extraMap.getBoolean("isSelectionEnable", true);
    }
}
