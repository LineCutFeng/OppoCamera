package com.oplus.aiunit.vision;

import android.content.ComponentName;
import androidx.core.util.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d7b implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ComponentName f3142a;

    public /* synthetic */ d7b(ComponentName componentName) {
        this.f3142a = componentName;
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        return this.f3142a.equals((ComponentName) obj);
    }
}
