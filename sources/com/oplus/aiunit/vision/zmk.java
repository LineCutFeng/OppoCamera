package com.oplus.aiunit.vision;

import java.lang.reflect.Field;
import java.util.Comparator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class zmk implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((Field) obj).getName().compareToIgnoreCase(((Field) obj2).getName());
    }
}
