package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.core.content.IntentSanitizer;
import androidx.core.util.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c7b implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f2666a;

    public /* synthetic */ c7b(String str) {
        this.f2666a = str;
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        return IntentSanitizer.Builder.c((Uri) obj, this.f2666a);
    }
}
