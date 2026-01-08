package com.oplus.aiunit.vision;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class eyl implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CharSequence f3898a;

    public /* synthetic */ eyl(String str) {
        this.f3898a = str;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        boolean z;
        if (TextUtils.isEmpty(charSequence)) {
            z = false;
        } else {
            z = jyl.b.matcher(charSequence).find();
        }
        if (!z) {
            return charSequence;
        }
        kim.h(this.f3898a);
        if (spanned != null) {
            return spanned.subSequence(i3, i4);
        }
        return charSequence;
    }
}
