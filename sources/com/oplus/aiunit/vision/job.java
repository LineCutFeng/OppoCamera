package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: LiveDataBus.java */
/* loaded from: classes11.dex */
public final class job {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f5975a = new HashMap();

    /* compiled from: LiveDataBus.java */
    /* loaded from: classes11.dex */
    public static class a<T> extends MutableLiveData<T> {

        /* renamed from: a  reason: collision with root package name */
        public final HashMap f5976a = new HashMap();

        public final void a(@NonNull Observer<? super T> observer) {
            Object obj;
            Field declaredField = LiveData.class.getDeclaredField("mObservers");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(this);
            Method declaredMethod = obj2.getClass().getDeclaredMethod("get", Object.class);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(obj2, observer);
            if (invoke instanceof Map.Entry) {
                obj = ((Map.Entry) invoke).getValue();
            } else {
                obj = null;
            }
            Objects.requireNonNull(obj, "Wrapper can not be bull!");
            Field declaredField2 = obj.getClass().getSuperclass().getDeclaredField("mLastVersion");
            declaredField2.setAccessible(true);
            Field declaredField3 = LiveData.class.getDeclaredField("mVersion");
            declaredField3.setAccessible(true);
            declaredField2.set(obj, declaredField3.get(this));
        }

        @Override // androidx.lifecycle.LiveData
        public final void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
            super.observe(lifecycleOwner, observer);
            try {
                a(observer);
            } catch (Exception e) {
                kg8.j(3, "LiveDataBus", "BusMutableLiveData, fail:" + e.getMessage());
            }
        }

        @Override // androidx.lifecycle.LiveData
        public final void observeForever(@NonNull Observer<? super T> observer) {
            HashMap hashMap = this.f5976a;
            if (!hashMap.containsKey(observer)) {
                hashMap.put(observer, new b(observer));
            }
            super.observeForever((Observer) hashMap.get(observer));
        }

        @Override // androidx.lifecycle.LiveData
        public final void removeObserver(@NonNull Observer<? super T> observer) {
            HashMap hashMap = this.f5976a;
            if (hashMap.containsKey(observer)) {
                observer = (Observer) hashMap.remove(observer);
            }
            super.removeObserver(observer);
        }
    }

    /* compiled from: LiveDataBus.java */
    /* loaded from: classes11.dex */
    public static class b<T> implements Observer<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Observer<T> f5977a;

        public b(Observer<T> observer) {
            this.f5977a = observer;
        }

        @Override // androidx.lifecycle.Observer
        public final void onChanged(@Nullable T t) {
            Observer<T> observer = this.f5977a;
            if (observer != null) {
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                boolean z = false;
                if (stackTrace != null && stackTrace.length > 0) {
                    int length = stackTrace.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        StackTraceElement stackTraceElement = stackTrace[i];
                        if ("androidx.lifecycle.LiveData".equals(stackTraceElement.getClassName()) && "observeForever".equals(stackTraceElement.getMethodName())) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
                if (!z) {
                    observer.onChanged(t);
                }
            }
        }
    }

    /* compiled from: LiveDataBus.java */
    /* loaded from: classes11.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public static final job f5978a = new job();
    }

    public final MutableLiveData a() {
        HashMap hashMap = this.f5975a;
        if (!hashMap.containsKey("com.heytap.NAVIGATIONBAR_VISIBILITY_CHANGED")) {
            hashMap.put("com.heytap.NAVIGATIONBAR_VISIBILITY_CHANGED", new a());
        }
        return (MutableLiveData) hashMap.get("com.heytap.NAVIGATIONBAR_VISIBILITY_CHANGED");
    }
}
