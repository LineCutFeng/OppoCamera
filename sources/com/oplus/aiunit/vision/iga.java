package com.oplus.aiunit.vision;

import android.os.Parcel;
import com.oplus.ocs.gallery.galleryService.IOpenCapability;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class iga implements IntConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Parcel f5481a;
    public final /* synthetic */ Map b;

    public /* synthetic */ iga(Parcel parcel, HashMap hashMap) {
        this.f5481a = parcel;
        this.b = hashMap;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        IOpenCapability.Stub.lambda$onTransact$0(this.f5481a, this.b, i);
    }
}
