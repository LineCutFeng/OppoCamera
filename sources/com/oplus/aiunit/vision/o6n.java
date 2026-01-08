package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UploadFileInfo.kt */
/* loaded from: classes9.dex */
public final class o6n {

    /* renamed from: a  reason: collision with root package name */
    public final a f7912a;
    public final Uri b;
    public int c = 0;

    public o6n(a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(aVar, "imageFile");
        this.f7912a = aVar;
        this.b = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o6n)) {
            return false;
        }
        o6n o6n = (o6n) obj;
        if (Intrinsics.areEqual(this.f7912a, o6n.f7912a) && Intrinsics.areEqual(this.b, o6n.b) && this.c == o6n.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f7912a.hashCode() * 31;
        Uri uri = this.b;
        if (uri == null) {
            i = 0;
        } else {
            i = uri.hashCode();
        }
        return Integer.hashCode(this.c) + ((hashCode + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UploadFileInfo(imageFile=");
        sb.append(this.f7912a);
        sb.append(", fileUri=");
        sb.append(this.b);
        sb.append(", result=");
        return kj1.a(sb, this.c, ')');
    }
}
