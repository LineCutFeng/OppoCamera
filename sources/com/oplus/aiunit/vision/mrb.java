package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSMenuAction;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSSaveResultCode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnSMenuState.kt */
/* loaded from: classes8.dex */
public final class mrb {

    /* renamed from: a  reason: collision with root package name */
    public final LnSMenuAction f7298a;
    public final Uri b;
    public final LnSSaveResultCode c;
    public final Bitmap d = null;

    public mrb(LnSMenuAction lnSMenuAction, Uri uri, LnSSaveResultCode lnSSaveResultCode) {
        Intrinsics.checkNotNullParameter(lnSMenuAction, "fromAction");
        Intrinsics.checkNotNullParameter(lnSSaveResultCode, "saveResultCode");
        this.f7298a = lnSMenuAction;
        this.b = uri;
        this.c = lnSSaveResultCode;
    }

    public final boolean equals(Object obj) {
        mrb mrb;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof mrb) && this.f7298a == (mrb = (mrb) obj).f7298a && Intrinsics.areEqual(this.b, mrb.b) && this.c == mrb.c && Intrinsics.areEqual(this.d, mrb.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f7298a.hashCode() * 31;
        int i2 = 0;
        Uri uri = this.b;
        if (uri == null) {
            i = 0;
        } else {
            i = uri.hashCode();
        }
        int hashCode2 = (this.c.hashCode() + ((hashCode + i) * 31)) * 31;
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            i2 = bitmap.hashCode();
        }
        return hashCode2 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LnSMenuActionState(fromAction=");
        sb.append(this.f7298a);
        sb.append(", savedUri=");
        sb.append(this.b);
        sb.append(", saveResultCode=");
        sb.append(this.c);
        sb.append(", composedBitmap=");
        return lg2.b(sb, this.d, ')');
    }
}
