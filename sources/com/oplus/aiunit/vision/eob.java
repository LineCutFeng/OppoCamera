package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: ListWithExpired.kt */
/* loaded from: classes6.dex */
public final class eob<T> {

    /* renamed from: a  reason: collision with root package name */
    public List<? extends T> f3781a;
    public boolean b;

    public final String toString() {
        int i;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        Object[] objArr = new Object[2];
        List<? extends T> list = this.f3781a;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            i = list.size();
        } else {
            i = 0;
        }
        objArr[0] = Integer.valueOf(i);
        objArr[1] = Boolean.valueOf(this.b);
        return dob.a(objArr, 2, locale, "size:%d, expired:%b", "java.lang.String.format(locale, format, *args)");
    }
}
