package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DragDataAdapter.kt */
/* loaded from: classes9.dex */
public final class kue implements lu5<fue> {

    /* renamed from: a  reason: collision with root package name */
    public final List<fue> f6475a;
    public final Function1<List<fue>, List<Bitmap>> b;

    public kue(List list, ddf ddf) {
        Intrinsics.checkNotNullParameter(list, "photoPaths");
        Intrinsics.checkNotNullParameter(ddf, "onGetPictures");
        this.f6475a = list;
        this.b = ddf;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.fue>] */
    @Override // com.oplus.aiunit.vision.lu5
    public final List<Bitmap> a(List<? extends fue> list) {
        Intrinsics.checkNotNullParameter(list, "data");
        return this.b.invoke(list);
    }

    @Override // com.oplus.aiunit.vision.lu5
    public final List<fue> b() {
        return this.f6475a;
    }

    @Override // com.oplus.aiunit.vision.lu5
    public final int getCount() {
        return this.f6475a.size();
    }
}
