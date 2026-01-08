package com.oplus.aiunit.vision;

import android.content.ClipData;
import androidx.core.util.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class os4 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ java.util.function.Predicate f8201a;

    public /* synthetic */ os4(java.util.function.Predicate predicate) {
        this.f8201a = predicate;
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        return this.f8201a.test((ClipData.Item) obj);
    }
}
