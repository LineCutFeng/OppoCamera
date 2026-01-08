package com.oplus.aiunit.vision;

import androidx.core.content.IntentSanitizer;
import androidx.core.util.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class z6b implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Class f12863a;
    public final /* synthetic */ Predicate b;

    public /* synthetic */ z6b(Class cls, Predicate predicate) {
        this.f12863a = cls;
        this.b = predicate;
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        return IntentSanitizer.Builder.p(this.f12863a, this.b, obj);
    }
}
