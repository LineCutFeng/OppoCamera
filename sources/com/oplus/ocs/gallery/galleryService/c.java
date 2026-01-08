package com.oplus.ocs.gallery.galleryService;

import android.os.Parcel;
import com.oplus.ocs.gallery.galleryService.IOpenCapability;
import java.util.function.BiConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class c implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Parcel f15991a;

    public /* synthetic */ c(Parcel parcel) {
        this.f15991a = parcel;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        IOpenCapability.Stub.Proxy.lambda$getVirtualAlbums$1(this.f15991a, (String) obj, (String) obj2);
    }
}
