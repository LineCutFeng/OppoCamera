package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumSetMenuActionImpl.kt */
/* loaded from: classes8.dex */
public final class pwc {

    /* renamed from: a  reason: collision with root package name */
    public final String f8721a;
    public final Bundle b;

    public pwc(String str, Bundle bundle) {
        this.f8721a = str;
        this.b = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pwc)) {
            return false;
        }
        pwc pwc = (pwc) obj;
        if (Intrinsics.areEqual(this.f8721a, pwc.f8721a) && Intrinsics.areEqual(this.b, pwc.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.f8721a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = i * 31;
        Bundle bundle = this.b;
        if (bundle != null) {
            i2 = bundle.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuActionCallbackParams(actionType=");
        sb.append(this.f8721a);
        sb.append(", bundle=");
        return kjd.a(sb, this.b, ')');
    }
}
