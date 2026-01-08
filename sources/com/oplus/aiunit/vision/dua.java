package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopoutEntities.kt */
/* loaded from: classes8.dex */
public final class dua implements fih {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f3420a;
    public final Bundle b;

    public dua(Uri uri) {
        Bundle bundleOf = BundleKt.bundleOf();
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bundleOf, "inputOptions");
        this.f3420a = uri;
        this.b = bundleOf;
    }

    @Override // com.oplus.aiunit.vision.fih
    public final Uri a() {
        return this.f3420a;
    }

    @Override // com.oplus.aiunit.vision.fih
    public final Uri b() {
        Uri uri = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(uri, "EMPTY");
        return uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dua)) {
            return false;
        }
        dua dua = (dua) obj;
        if (Intrinsics.areEqual(this.f3420a, dua.f3420a) && Intrinsics.areEqual(this.b, dua.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f3420a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageInput(uri=");
        sb.append(this.f3420a);
        sb.append(", inputOptions=");
        return kjd.a(sb, this.b, ')');
    }
}
