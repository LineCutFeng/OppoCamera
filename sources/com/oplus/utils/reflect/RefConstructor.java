package com.oplus.utils.reflect;

import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public class RefConstructor<T> extends BaseRef<T> {
    private static final String TAG = "RefConstructor";
    private final Constructor<?> mConstructor;

    public RefConstructor(Class<?> cls, Field field) {
        super(field);
        this.mConstructor = load(cls, field);
    }

    private Constructor<?> load(Class<?> cls, Field field) {
        Constructor<?> constructor;
        Constructor<?> constructor2 = null;
        try {
            if (field.isAnnotationPresent(MethodName.class)) {
                constructor = cls.getDeclaredConstructor(((MethodName) field.getAnnotation(MethodName.class)).params());
            } else {
                int i = 0;
                if (field.isAnnotationPresent(MethodSignature.class)) {
                    String[] params = ((MethodSignature) field.getAnnotation(MethodSignature.class)).params();
                    Class<?>[] clsArr = new Class[params.length];
                    while (i < params.length) {
                        try {
                            clsArr[i] = Class.forName(params[i]);
                            i++;
                        } catch (Exception e) {
                            Log.e(TAG, e.getMessage());
                        }
                    }
                    constructor = cls.getDeclaredConstructor(clsArr);
                } else {
                    constructor = cls.getDeclaredConstructor(new Class[0]);
                }
            }
            constructor2 = constructor;
            if (constructor2 != null && !constructor2.isAccessible()) {
                constructor2.setAccessible(true);
            }
        } catch (Exception e2) {
            Log.e(TAG, e2.getMessage());
        }
        return constructor2;
    }

    private void printCauseMessage(InvocationTargetException invocationTargetException) {
        Throwable cause = invocationTargetException.getCause();
        if (cause != null) {
            Log.e(TAG, cause.getMessage());
        } else {
            Log.e(TAG, invocationTargetException.getMessage());
        }
    }

    @Override // com.oplus.utils.reflect.BaseRef, com.oplus.utils.reflect.IBaseRef
    public /* bridge */ /* synthetic */ void bindStub(Object obj) {
        super.bindStub(obj);
    }

    @Override // com.oplus.utils.reflect.IBaseRef
    public Class<?> getDeclaringClass() {
        if (!isEmpty()) {
            return this.mConstructor.getDeclaringClass();
        }
        return null;
    }

    @Override // com.oplus.utils.reflect.BaseRef, com.oplus.utils.reflect.IBaseRef
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    @Override // com.oplus.utils.reflect.IBaseRef
    public boolean isEmpty() {
        if (this.mConstructor == null) {
            return true;
        }
        return false;
    }

    public T newInstance() {
        try {
            return (T) this.mConstructor.newInstance(new Object[0]);
        } catch (InvocationTargetException e) {
            this.printCauseMessage(e);
            return null;
        } catch (Exception e2) {
            Log.e(TAG, e2.getMessage());
            return null;
        }
    }

    public T newInstance(Object... objArr) {
        try {
            return (T) this.mConstructor.newInstance(objArr);
        } catch (InvocationTargetException e) {
            this.printCauseMessage(e);
            return null;
        } catch (Exception e2) {
            Log.e(TAG, e2.getMessage());
            return null;
        }
    }
}
