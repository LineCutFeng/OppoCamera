package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetectingVM.kt */
/* loaded from: classes10.dex */
public final class mg5 {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f7173a;
    public final Function1<ng5, Unit> b;

    public mg5(Bitmap bitmap, a.f.C0907a aVar) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(aVar, "result");
        this.f7173a = bitmap;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mg5)) {
            return false;
        }
        mg5 mg5 = (mg5) obj;
        if (Intrinsics.areEqual(this.f7173a, mg5.f7173a) && Intrinsics.areEqual(this.b, mg5.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f7173a.hashCode() * 31);
    }

    public final String toString() {
        return "DetectingBitmapArg(bitmap=" + this.f7173a + ", result=" + this.b + ')';
    }
}
