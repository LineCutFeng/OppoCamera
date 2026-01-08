package com.heytap.reflect;

import android.util.Log;
import java.lang.reflect.Field;

/* loaded from: classes6.dex */
public class RefStaticObject<T> {
    private static final String TAG = "RefStaticObject";
    private Field mField;

    public RefStaticObject(Class<?> cls, Field field) {
        Field declaredField = cls.getDeclaredField(field.getName());
        this.mField = declaredField;
        declaredField.setAccessible(true);
    }

    public T get() {
        try {
            return (T) this.mField.get(null);
        } catch (Exception e) {
            Log.e(TAG, e.toString());
            return null;
        }
    }

    public T getWithException() {
        return (T) this.mField.get(null);
    }

    public void set(T t) {
        try {
            this.mField.set(null, t);
        } catch (Exception e) {
            Log.e(TAG, e.toString());
        }
    }

    public Class<?> type() {
        return this.mField.getType();
    }
}
