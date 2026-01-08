package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FontCharacter.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes7.dex */
public final class n48 {

    /* renamed from: a  reason: collision with root package name */
    public final List<k5k> f7430a;
    public final char b;
    public final double c;
    public final String d;
    public final String e;

    public n48(ArrayList arrayList, char c, double d, String str, String str2) {
        this.f7430a = arrayList;
        this.b = c;
        this.c = d;
        this.d = str;
        this.e = str2;
    }

    public final int hashCode() {
        return this.d.hashCode() + nl.b(this.e, this.b * TimeNerCollection.TIME_SPLIT_CHAR, 31);
    }
}
