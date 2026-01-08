package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DragDataAdapter.kt */
/* loaded from: classes9.dex */
public final class f7n implements lu5<Uri> {

    /* renamed from: a  reason: collision with root package name */
    public final List<Uri> f4026a;
    public final Function1<List<? extends Uri>, List<Bitmap>> b;

    public f7n(List list, i2g i2g) {
        Intrinsics.checkNotNullParameter(list, "photoUris");
        Intrinsics.checkNotNullParameter(i2g, "onGetPictures");
        this.f4026a = list;
        this.b = i2g;
    }

    @Override // com.oplus.aiunit.vision.lu5
    public final List<Bitmap> a(List<? extends Uri> list) {
        Intrinsics.checkNotNullParameter(list, "data");
        return this.b.invoke(list);
    }

    @Override // com.oplus.aiunit.vision.lu5
    public final List<Uri> b() {
        return this.f4026a;
    }

    @Override // com.oplus.aiunit.vision.lu5
    public final int getCount() {
        return this.f4026a.size();
    }
}
