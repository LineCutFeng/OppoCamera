package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class kzg implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoThumbLineSection.c f6560a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ kzg(PhotoThumbLineSection.c cVar, int i, int i2) {
        this.f6560a = cVar;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoThumbLineSection.c cVar = this.f6560a;
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        cVar.g(this.b, this.c);
    }
}
