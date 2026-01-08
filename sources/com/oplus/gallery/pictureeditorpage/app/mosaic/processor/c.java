package com.oplus.gallery.pictureeditorpage.app.mosaic.processor;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.rd5;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.MosaicEntry;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutoMosaicCallback.kt */
/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f15306a;
    public final boolean b;
    public final MosaicEntry.Pattern c;
    public final Set<SensitiveRegion> d;
    public final boolean e;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.util.Set<? extends com.oplus.stdmpp.pixelatesdk.SensitiveRegion> */
    /* JADX WARN: Multi-variable type inference failed */
    public c(Bitmap bitmap, boolean z, MosaicEntry.Pattern pattern, Set<? extends SensitiveRegion> set, boolean z2) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(set, "mosaicRegions");
        this.f15306a = bitmap;
        this.b = z;
        this.c = pattern;
        this.d = set;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.areEqual(this.f15306a, cVar.f15306a) && this.b == cVar.b && this.c == cVar.c && Intrinsics.areEqual(this.d, cVar.d) && this.e == cVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Bitmap bitmap = this.f15306a;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int a2 = rd5.a(this.b, i * 31, 31);
        int hashCode = this.d.hashCode();
        return Boolean.hashCode(this.e) + ((hashCode + ((this.c.hashCode() + a2) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AutoMosaicResult(bitmap=");
        sb.append(this.f15306a);
        sb.append(", needPushStack=");
        sb.append(this.b);
        sb.append(", pattern=");
        sb.append(this.c);
        sb.append(", mosaicRegions=");
        sb.append(this.d);
        sb.append(", isSuccess=");
        return lg2.c(sb, this.e, ')');
    }
}
