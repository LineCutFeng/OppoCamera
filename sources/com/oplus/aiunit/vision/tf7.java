package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExplorerItemLiveBindingData.kt */
/* loaded from: classes8.dex */
public final class tf7 {

    /* renamed from: a  reason: collision with root package name */
    public final MutableLiveData<Drawable> f10322a;
    public final MutableLiveData<CharSequence> b;
    public final MutableLiveData<CharSequence> c;

    public tf7() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf7)) {
            return false;
        }
        tf7 tf7 = (tf7) obj;
        if (Intrinsics.areEqual(this.f10322a, tf7.f10322a) && Intrinsics.areEqual(this.b, tf7.b) && Intrinsics.areEqual(this.c, tf7.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f10322a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ExplorerItemLiveBindingData(drawable=" + this.f10322a + ", title=" + this.b + ", subTitle=" + this.c + ')';
    }

    public tf7(Object obj) {
        MutableLiveData<Drawable> mutableLiveData = new MutableLiveData<>(null);
        MutableLiveData<CharSequence> mutableLiveData2 = new MutableLiveData<>(null);
        MutableLiveData<CharSequence> mutableLiveData3 = new MutableLiveData<>(null);
        Intrinsics.checkNotNullParameter(mutableLiveData, "drawable");
        Intrinsics.checkNotNullParameter(mutableLiveData2, "title");
        Intrinsics.checkNotNullParameter(mutableLiveData3, "subTitle");
        this.f10322a = mutableLiveData;
        this.b = mutableLiveData2;
        this.c = mutableLiveData3;
    }
}
