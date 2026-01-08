package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import com.oplus.gallery.albumsetpage.allalbum.ui.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyAlbumsViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class m3c {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7025a;
    public final FragmentActivity b;
    public final Function0<ViewModelStoreOwner> c;
    public final Function0<LifecycleOwner> d;

    public m3c(Context context, FragmentActivity fragmentActivity, f.j jVar, f.j jVar2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jVar, "onStoreOwnerGet");
        Intrinsics.checkNotNullParameter(jVar2, "onLifecycleOwnerGet");
        this.f7025a = context;
        this.b = fragmentActivity;
        this.c = jVar;
        this.d = jVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m3c)) {
            return false;
        }
        m3c m3c = (m3c) obj;
        if (Intrinsics.areEqual(this.f7025a, m3c.f7025a) && Intrinsics.areEqual(this.b, m3c.b) && Intrinsics.areEqual(this.c, m3c.c) && Intrinsics.areEqual(this.d, m3c.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f7025a.hashCode() * 31;
        FragmentActivity fragmentActivity = this.b;
        if (fragmentActivity == null) {
            i = 0;
        } else {
            i = fragmentActivity.hashCode();
        }
        int hashCode2 = this.c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + i) * 31)) * 31);
    }

    public final String toString() {
        return "MainAlbumTabMyAlbumLifecycleFields(context=" + this.f7025a + ", activity=" + this.b + ", onStoreOwnerGet=" + this.c + ", onLifecycleOwnerGet=" + this.d + ')';
    }
}
