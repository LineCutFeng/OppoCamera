package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateAvatarMsgEntry.kt */
/* loaded from: classes10.dex */
public final class x5n {

    /* renamed from: a  reason: collision with root package name */
    public final ImageView f11987a;
    public final Bitmap b;
    public final int c;

    public x5n(ImageView imageView, Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f11987a = imageView;
        this.b = bitmap;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x5n)) {
            return false;
        }
        x5n x5n = (x5n) obj;
        if (Intrinsics.areEqual(this.f11987a, x5n.f11987a) && Intrinsics.areEqual(this.b, x5n.b) && this.c == x5n.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + mi.a(this.b, this.f11987a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdateAvatarMsgEntry(imageView=");
        sb.append(this.f11987a);
        sb.append(", bitmap=");
        sb.append(this.b);
        sb.append(", type=");
        return kj1.a(sb, this.c, ')');
    }
}
