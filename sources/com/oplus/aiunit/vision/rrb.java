package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSSaveResultCode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ILnSSelectedSubsProcess.kt */
/* loaded from: classes8.dex */
public final class rrb {

    /* renamed from: a  reason: collision with root package name */
    public final LnSSaveResultCode f9591a;
    public final Uri b;

    public rrb(LnSSaveResultCode lnSSaveResultCode, Uri uri) {
        Intrinsics.checkNotNullParameter(lnSSaveResultCode, "saveResultCode");
        this.f9591a = lnSSaveResultCode;
        this.b = uri;
    }

    public final boolean equals(Object obj) {
        rrb rrb;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof rrb) && this.f9591a == (rrb = (rrb) obj).f9591a && Intrinsics.areEqual(this.b, rrb.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f9591a.hashCode() * 31;
        Uri uri = this.b;
        if (uri == null) {
            i = 0;
        } else {
            i = uri.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "LnSSaveResult(saveResultCode=" + this.f9591a + ", savedFileUri=" + this.b + ')';
    }
}
