package com.oplus.aiunit.vision;

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class fyl implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CharSequence f4345a;

    public /* synthetic */ fyl(String str) {
        this.f4345a = str;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (!jyl.b(charSequence)) {
            return charSequence;
        }
        kim.h(this.f4345a);
        if (spanned != null) {
            return spanned.subSequence(i3, i4);
        }
        return charSequence;
    }
}
