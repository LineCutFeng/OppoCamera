package com.oplus.aiunit.vision;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MultiLiveData.kt */
@SourceDebugExtension({"SMAP\nMultiLiveData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiLiveData.kt\ncom/oplus/gallery/foundation/uikit/binding/MultiLiveData\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,64:1\n215#2,2:65\n215#2,2:67\n215#2,2:69\n*S KotlinDebug\n*F\n+ 1 MultiLiveData.kt\ncom/oplus/gallery/foundation/uikit/binding/MultiLiveData\n*L\n43#1:65,2\n52#1:67,2\n60#1:69,2\n*E\n"})
/* loaded from: classes9.dex */
public final class obd {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f7970a = new LinkedHashMap();

    @MainThread
    public final void a(@NonNull MutableLiveData mutableLiveData, @NonNull Observer observer) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "source");
        Intrinsics.checkNotNullParameter(observer, IndexProtocol.METHOD_ON_CHANGED);
        this.f7970a.putIfAbsent(mutableLiveData, observer);
    }

    @MainThread
    public final void b(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        for (Map.Entry entry : this.f7970a.entrySet()) {
            Object value = entry.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.lifecycle.Observer<in kotlin.Any>");
            ((LiveData) entry.getKey()).observe(lifecycleOwner, (Observer) value);
        }
    }

    @MainThread
    public final void c() {
        LinkedHashMap linkedHashMap = this.f7970a;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object value = entry.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.lifecycle.Observer<in kotlin.Any>");
            ((LiveData) entry.getKey()).removeObserver((Observer) value);
        }
        linkedHashMap.clear();
    }
}
