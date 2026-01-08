package com.oplus.aiunit.vision;

import android.content.ComponentName;
import androidx.core.content.IntentSanitizer;
import androidx.core.util.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a7b implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f1814a;

    public /* synthetic */ a7b(String str) {
        this.f1814a = str;
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        return IntentSanitizer.Builder.m(this.f1814a, (ComponentName) obj);
    }
}
