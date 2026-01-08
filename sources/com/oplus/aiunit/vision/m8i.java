package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PublisherChannelImpl.kt */
/* loaded from: classes9.dex */
public final class m8i<T> implements k8i<T> {

    /* renamed from: a  reason: collision with root package name */
    public final LifecycleOwner f7081a;
    public final MutableLiveData<T> b;
    public final LinkedHashMap c;

    public m8i(LifecycleOwner lifecycleOwner, T t) {
        MutableLiveData<T> mutableLiveData;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        this.f7081a = lifecycleOwner;
        if (t != null) {
            mutableLiveData = new MutableLiveData<>(t);
        } else {
            mutableLiveData = new MutableLiveData<>();
        }
        this.b = mutableLiveData;
        this.c = new LinkedHashMap();
    }

    @Override // com.oplus.aiunit.vision.k8i
    public final void a(T t) {
        bd2.f(this.b, t);
    }
}
