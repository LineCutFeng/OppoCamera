package com.oplus.aiunit.vision;

import android.location.Location;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class vyb implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ androidx.core.util.Consumer f11478a;

    public /* synthetic */ vyb(androidx.core.util.Consumer consumer) {
        this.f11478a = consumer;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f11478a.accept((Location) obj);
    }
}
