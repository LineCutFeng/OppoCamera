package com.oppo.gallery3d.bitmap;

import android.os.Parcel;
import com.oppo.gallery3d.bitmap.ICameraTransBitmap;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a implements IntConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Parcel f16300a;
    public final /* synthetic */ Map b;

    public /* synthetic */ a(Parcel parcel, HashMap hashMap) {
        this.f16300a = parcel;
        this.b = hashMap;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        ICameraTransBitmap.Stub.Proxy.lambda$getCameraBitmap$0(this.f16300a, this.b, i);
    }
}
