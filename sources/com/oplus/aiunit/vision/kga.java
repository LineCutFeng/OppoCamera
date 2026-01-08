package com.oplus.aiunit.vision;

import android.os.Parcel;
import com.oplus.ocs.gallery.galleryService.IOpenCapability;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class kga implements IntConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Parcel f6300a;
    public final /* synthetic */ Map b;

    public /* synthetic */ kga(Parcel parcel, HashMap hashMap) {
        this.f6300a = parcel;
        this.b = hashMap;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        IOpenCapability.Stub.lambda$onTransact$2(this.f6300a, this.b, i);
    }
}
