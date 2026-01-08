package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.framework.abilities.caching.xqip.h;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class p7o implements o9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f8376a;

    public /* synthetic */ p7o(h hVar) {
        this.f8376a = hVar;
    }

    @Override // com.oplus.aiunit.vision.o9e
    public final void onContentChanged(a aVar, Uri uri) {
        h hVar = this.f8376a;
        Intrinsics.checkNotNullParameter(hVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "<anonymous parameter 0>");
        hVar.o(true);
    }
}
