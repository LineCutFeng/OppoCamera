package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.core.content.IntentSanitizer;
import androidx.core.util.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v6b implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f11111a;

    public /* synthetic */ v6b(String str) {
        this.f11111a = str;
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        return IntentSanitizer.Builder.g((Uri) obj, this.f11111a);
    }
}
