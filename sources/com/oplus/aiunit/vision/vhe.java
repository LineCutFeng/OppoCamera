package com.oplus.aiunit.vision;

import java.util.Locale;

/* compiled from: OplusSearchIndexableData.java */
/* loaded from: classes11.dex */
public abstract class vhe {

    /* renamed from: a  reason: collision with root package name */
    public final Locale f11265a = Locale.getDefault();
    public final boolean b = true;
    public String c;
    public String d;
    public String e;
    public String f;

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchIndexableData[context: null, locale: ");
        sb.append(this.f11265a);
        sb.append(", enabled: ");
        sb.append(this.b);
        sb.append(", rank: 0, key: ");
        sb.append(this.c);
        sb.append(", userId: -1, className: null, packageName: null, iconResId: 0, intentAction: ");
        sb.append(this.d);
        sb.append(", intentTargetPackage: ");
        sb.append(this.e);
        sb.append(", intentTargetClass: ");
        return vdo.a(sb, this.f, "]");
    }
}
