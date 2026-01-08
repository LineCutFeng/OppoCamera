package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumBindingData.kt */
/* loaded from: classes8.dex */
public final class ac0 {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable f1857a;
    public final CharSequence b;
    public final CharSequence c;
    public final boolean d;

    public ac0() {
        this((Drawable) null, (String) null, (String) null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac0)) {
            return false;
        }
        ac0 ac0 = (ac0) obj;
        if (Intrinsics.areEqual(this.f1857a, ac0.f1857a) && Intrinsics.areEqual(this.b, ac0.b) && Intrinsics.areEqual(this.c, ac0.c) && this.d == ac0.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        Drawable drawable = this.f1857a;
        if (drawable == null) {
            i = 0;
        } else {
            i = drawable.hashCode();
        }
        int i4 = i * 31;
        CharSequence charSequence = this.b;
        if (charSequence == null) {
            i2 = 0;
        } else {
            i2 = charSequence.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        CharSequence charSequence2 = this.c;
        if (charSequence2 != null) {
            i3 = charSequence2.hashCode();
        }
        return Boolean.hashCode(this.d) + ((i5 + i3) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AlbumBindingData(drawable=");
        sb.append(this.f1857a);
        sb.append(", title=");
        sb.append((Object) this.b);
        sb.append(", subTitle=");
        sb.append((Object) this.c);
        sb.append(", talkbackNeedUnit=");
        return lg2.c(sb, this.d, ')');
    }

    public ac0(Drawable drawable, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.f1857a = drawable;
        this.b = charSequence;
        this.c = charSequence2;
        this.d = z;
    }

    public /* synthetic */ ac0(Drawable drawable, String str, String str2, int i) {
        this((i & 1) != 0 ? null : drawable, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0);
    }
}
