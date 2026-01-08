package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementContentFragment;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class o2i implements n2l.a, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f7877a;

    public /* synthetic */ o2i(Object obj) {
        this.f7877a = obj;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return ((Appendable) this.f7877a).append((CharSequence) obj);
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        PrivacyStatementContentFragment.a.invoke$lambda$0((PrivacyStatementContentFragment) this.f7877a);
    }
}
