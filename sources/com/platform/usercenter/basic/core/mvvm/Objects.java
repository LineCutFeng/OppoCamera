package com.platform.usercenter.basic.core.mvvm;

/* loaded from: classes4.dex */
public class Objects {
    public static boolean equals(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 == null) {
                return true;
            }
            return false;
        } else if (obj2 == null) {
            return false;
        } else {
            return obj.equals(obj2);
        }
    }
}
