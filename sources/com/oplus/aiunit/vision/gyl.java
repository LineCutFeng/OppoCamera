package com.oplus.aiunit.vision;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class gyl implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4855a;
    public final /* synthetic */ CharSequence b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ gyl(int i, String str, boolean z) {
        this.f4855a = i;
        this.b = str;
        this.c = z;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        int length = charSequence.length() - (i4 - i3);
        boolean isEmpty = TextUtils.isEmpty(spanned);
        int i5 = this.f4855a;
        if (isEmpty && length > i5) {
            return charSequence.subSequence(0, i5);
        }
        int max = Math.max(i5 - spanned.length(), 0);
        if (length <= max) {
            return charSequence;
        }
        CharSequence charSequence2 = this.b;
        if (charSequence2 != null) {
            kim.h(charSequence2);
        }
        if (this.c) {
            return charSequence.subSequence(0, max);
        }
        return spanned.subSequence(i3, i4);
    }
}
