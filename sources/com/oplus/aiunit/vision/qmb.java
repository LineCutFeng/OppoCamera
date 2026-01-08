package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AlbumSetMenuManager.kt */
/* loaded from: classes8.dex */
public final class qmb {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f9062a;
    public final CoroutineScope b;
    public final Lifecycle c;

    public qmb(BaseActivity baseActivity, CoroutineScope coroutineScope, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(coroutineScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.f9062a = baseActivity;
        this.b = coroutineScope;
        this.c = lifecycle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qmb)) {
            return false;
        }
        qmb qmb = (qmb) obj;
        if (Intrinsics.areEqual(this.f9062a, qmb.f9062a) && Intrinsics.areEqual(this.b, qmb.b) && Intrinsics.areEqual(this.c, qmb.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        BaseActivity baseActivity = this.f9062a;
        if (baseActivity == null) {
            i = 0;
        } else {
            i = baseActivity.hashCode();
        }
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (i * 31)) * 31);
    }

    public final String toString() {
        return "LifecycleFields(activity=" + this.f9062a + ", lifecycleScope=" + this.b + ", lifecycle=" + this.c + ')';
    }
}
