package com.heytap.cloudkit.libcommon.livedata;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public class UnPeekLiveData<T> extends LiveData<T> {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f1507a = new AtomicInteger(-1);
    public final boolean b = true;

    @Override // androidx.lifecycle.LiveData
    public final void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
        super.observe(lifecycleOwner, new a(observer, this.f1507a.get()));
    }

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(@NonNull Observer<? super T> observer) {
        super.observeForever(new a(this, observer, this.f1507a.get(), 0));
    }

    @Override // androidx.lifecycle.LiveData
    public final void postValue(T t) {
        super.postValue(t);
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(@NonNull Observer<? super T> observer) {
        if (TextUtils.isEmpty(observer.toString())) {
            super.removeObserver(observer);
        } else {
            super.removeObserver(new a(observer, -1));
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void setValue(T t) {
        this.f1507a.getAndIncrement();
        super.setValue(t);
    }

    /* loaded from: classes6.dex */
    public class a implements Observer<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Observer<? super T> f1508a;
        public final int b;
        public final boolean c;

        public a(@NonNull UnPeekLiveData unPeekLiveData, Observer observer, int i, int i2) {
            this(observer, i);
            this.c = true;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            return Objects.equals(this.f1508a, ((a) obj).f1508a);
        }

        public final int hashCode() {
            return Objects.hash(this.f1508a);
        }

        @Override // androidx.lifecycle.Observer
        public final void onChanged(T t) {
            UnPeekLiveData unPeekLiveData = UnPeekLiveData.this;
            if (unPeekLiveData.f1507a.get() <= this.b) {
                return;
            }
            if (t != null || unPeekLiveData.b) {
                this.f1508a.onChanged(t);
            }
        }

        @NonNull
        public final String toString() {
            if (this.c) {
                return "IS_FOREVER";
            }
            return "";
        }

        public a(@NonNull Observer<? super T> observer, int i) {
            this.b = -1;
            this.f1508a = observer;
            this.b = i;
        }
    }
}
