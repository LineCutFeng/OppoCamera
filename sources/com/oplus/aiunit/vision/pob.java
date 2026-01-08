package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopoutEntities.kt */
/* loaded from: classes8.dex */
public final class pob implements fih {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f8589a;
    public final Uri b;
    public final Bundle c;

    public pob(Uri uri, Uri uri2) {
        Bundle bundleOf = BundleKt.bundleOf();
        Intrinsics.checkNotNullParameter(uri, "coverUri");
        Intrinsics.checkNotNullParameter(uri2, "contentUri");
        Intrinsics.checkNotNullParameter(bundleOf, "inputOptions");
        this.f8589a = uri;
        this.b = uri2;
        this.c = bundleOf;
    }

    @Override // com.oplus.aiunit.vision.fih
    public final Uri a() {
        return this.f8589a;
    }

    @Override // com.oplus.aiunit.vision.fih
    public final Uri b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pob)) {
            return false;
        }
        pob pob = (pob) obj;
        if (Intrinsics.areEqual(this.f8589a, pob.f8589a) && Intrinsics.areEqual(this.b, pob.b) && Intrinsics.areEqual(this.c, pob.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f8589a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LivePhotoInput(coverUri=");
        sb.append(this.f8589a);
        sb.append(", contentUri=");
        sb.append(this.b);
        sb.append(", inputOptions=");
        return kjd.a(sb, this.c, ')');
    }
}
