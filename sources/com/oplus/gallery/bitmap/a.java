package com.oplus.gallery.bitmap;

import android.os.Parcel;
import com.oplus.gallery.bitmap.ICameraTransBitmap;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class a implements IntConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Parcel f13534a;
    public final /* synthetic */ Map b;

    public /* synthetic */ a(Parcel parcel, HashMap hashMap) {
        this.f13534a = parcel;
        this.b = hashMap;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        ICameraTransBitmap.Stub.Proxy.lambda$getCameraBitmap$0(this.f13534a, this.b, i);
    }
}
