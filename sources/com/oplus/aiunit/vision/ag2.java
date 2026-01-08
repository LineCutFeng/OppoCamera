package com.oplus.aiunit.vision;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuDefinition.kt */
/* loaded from: classes8.dex */
public final class ag2 {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable f1918a;
    public final Bundle b;
    public final Function1<ag2, Unit> c;

    public ag2(BitmapDrawable bitmapDrawable, Bundle bundle, v9g v9g) {
        Intrinsics.checkNotNullParameter(bitmapDrawable, "actionPreview");
        Intrinsics.checkNotNullParameter(v9g, "onAction");
        this.f1918a = bitmapDrawable;
        this.b = bundle;
        this.c = v9g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag2)) {
            return false;
        }
        ag2 ag2 = (ag2) obj;
        if (Intrinsics.areEqual(this.f1918a, ag2.f1918a) && Intrinsics.areEqual(this.b, ag2.b) && Intrinsics.areEqual(this.c, ag2.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f1918a.hashCode() * 31;
        Bundle bundle = this.b;
        if (bundle == null) {
            i = 0;
        } else {
            i = bundle.hashCode();
        }
        return this.c.hashCode() + ((hashCode + i) * 31);
    }

    public final String toString() {
        return "BubbleAction(actionPreview=" + this.f1918a + ", payload=" + this.b + ", onAction=" + this.c + ')';
    }
}
