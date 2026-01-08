package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FontCharacter.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class o48 {

    /* renamed from: a  reason: collision with root package name */
    public final List<l5k> f7883a;
    public final char b;
    public final double c;
    public final String d;
    public final String e;

    public o48(ArrayList arrayList, char c, double d, String str, String str2) {
        this.f7883a = arrayList;
        this.b = c;
        this.c = d;
        this.d = str;
        this.e = str2;
    }

    public static int a(String str, char c, String str2) {
        return str2.hashCode() + nl.b(str, (c + 0) * 31, 31);
    }

    public final int hashCode() {
        return a(this.e, this.b, this.d);
    }
}
