package com.oplus.aiunit.vision;

import com.oplus.travelengine.IFeatureCallback;
import com.oplus.travelengine.api.IOCarService;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class ond implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        IFeatureCallback.Stub stub = (IFeatureCallback.Stub) obj;
        Intrinsics.checkNotNullParameter(stub, "it");
        qnd.j.getClass();
        IOCarService f = qnd.f();
        if (f != null) {
            f.addressCollectFeatureAvailable(stub);
        }
    }
}
