package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Parcel;
import com.oppo.gallery3d.bitmap.ICameraTransBitmap;
import java.util.function.BiConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class i5a implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Parcel f5355a;

    public /* synthetic */ i5a(Parcel parcel) {
        this.f5355a = parcel;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ICameraTransBitmap.Stub.lambda$onTransact$0(this.f5355a, (String) obj, (Bitmap) obj2);
    }
}
