package com.oplus.ocs.gallery.galleryService;

import android.os.Parcel;
import com.oplus.ocs.gallery.galleryService.IOpenCapability;
import java.util.function.BiConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class a implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Parcel f15989a;

    public /* synthetic */ a(Parcel parcel) {
        this.f15989a = parcel;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        IOpenCapability.Stub.Proxy.lambda$getAlbumDetail$0(this.f15989a, (String) obj, (String) obj2);
    }
}
