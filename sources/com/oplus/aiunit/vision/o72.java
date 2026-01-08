package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class o72 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f7917a;
    public final /* synthetic */ q72 b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ o72(Context context, ViewGroup viewGroup, q72 q72) {
        this.f7917a = context;
        this.b = q72;
        this.c = viewGroup;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        q72.b(this.f7917a, this.b, this.c, ((Boolean) obj).booleanValue());
    }
}
