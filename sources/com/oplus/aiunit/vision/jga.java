package com.oplus.aiunit.vision;

import android.os.Parcel;
import com.oplus.ocs.gallery.galleryService.IOpenCapability;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class jga implements IntConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Parcel f5887a;
    public final /* synthetic */ Map b;

    public /* synthetic */ jga(Parcel parcel, HashMap hashMap) {
        this.f5887a = parcel;
        this.b = hashMap;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        IOpenCapability.Stub.lambda$onTransact$1(this.f5887a, this.b, i);
    }
}
