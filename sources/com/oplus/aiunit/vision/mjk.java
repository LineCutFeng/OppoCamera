package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.aiunit.vision.r65;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmField;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: ShootDateTime.kt */
/* loaded from: classes9.dex */
public final class mjk {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public String f7208a;
    @JvmField
    public String b;
    @JvmField
    public String c;
    @JvmField
    public r65.b d;
    @JvmField
    public final ArrayList e = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof mjk) || TextUtils.isEmpty(this.c) || !(StringsKt__StringsJVMKt.equals(this.c, ((mjk) obj).c, true))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        int i4 = 0;
        if (!TextUtils.isEmpty(this.f7208a) && (str3 = this.f7208a) != null) {
            i = str3.hashCode();
        } else {
            i = 0;
        }
        int i5 = (i + 31) * 31;
        if (!TextUtils.isEmpty(this.b) && (str2 = this.b) != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        if (!TextUtils.isEmpty(this.c) && (str = this.c) != null) {
            i3 = str.hashCode();
        } else {
            i3 = 0;
        }
        int i7 = (i6 + i3) * 31;
        r65.b bVar = this.d;
        if (bVar != null) {
            i4 = bVar.hashCode();
        }
        int i8 = i7 + i4;
        ArrayList arrayList = this.e;
        if (arrayList.size() <= 0) {
            return i8 * 31;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i8 = (i8 * 31) + ((jlc) it.next()).hashCode();
        }
        return i8;
    }

    public final String toString() {
        return "ShootDateTime(format=" + this.f7208a + ", conditions=" + this.b + ", shootKeyword=" + this.c + ", dateRange=" + this.d + ", mediaIdEntries=" + this.e + ')';
    }
}
