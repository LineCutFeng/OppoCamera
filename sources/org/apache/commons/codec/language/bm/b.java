package org.apache.commons.codec.language.bm;

import java.util.function.Consumer;
import org.apache.commons.codec.language.bm.Rule;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CharSequence f16373a;

    public /* synthetic */ b(CharSequence charSequence) {
        this.f16373a = charSequence;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((Rule.Phoneme) obj).append(this.f16373a);
    }
}
