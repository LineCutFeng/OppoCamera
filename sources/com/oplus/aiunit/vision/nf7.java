package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExplorerCardLiveBindingData.kt */
/* loaded from: classes8.dex */
public final class nf7 {

    /* renamed from: a  reason: collision with root package name */
    public final MutableLiveData<Integer> f7575a;
    public final MutableLiveData<List<ac0>> b;

    public nf7() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf7)) {
            return false;
        }
        nf7 nf7 = (nf7) obj;
        if (Intrinsics.areEqual(this.f7575a, nf7.f7575a) && Intrinsics.areEqual(this.b, nf7.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f7575a.hashCode() * 31);
    }

    public final String toString() {
        return "ExplorerCardLiveBindingData(count=" + this.f7575a + ", datas=" + this.b + ')';
    }

    public nf7(Object obj) {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>(0);
        MutableLiveData<List<ac0>> mutableLiveData2 = new MutableLiveData<>(CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(mutableLiveData, GalleryOpenProvider.COLUMN_COUNT);
        Intrinsics.checkNotNullParameter(mutableLiveData2, "datas");
        this.f7575a = mutableLiveData;
        this.b = mutableLiveData2;
    }
}
