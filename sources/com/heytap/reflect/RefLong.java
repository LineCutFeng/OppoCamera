package com.heytap.reflect;

import android.util.Log;
import java.lang.reflect.Field;

/* loaded from: classes6.dex */
public class RefLong {
    private static final String TAG = "RefLong";
    private Field mField;

    public RefLong(Class cls, Field field) {
        Field declaredField = cls.getDeclaredField(field.getName());
        this.mField = declaredField;
        declaredField.setAccessible(true);
    }

    public long get(Object obj) {
        try {
            return this.mField.getLong(obj);
        } catch (Exception e) {
            Log.e(TAG, e.toString());
            return 0;
        }
    }

    public long getWithException(Object obj) {
        return this.mField.getLong(obj);
    }

    public void set(Object obj, long j) {
        try {
            this.mField.setLong(obj, j);
        } catch (Exception e) {
            Log.e(TAG, e.toString());
        }
    }
}
