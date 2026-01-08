package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoFuncViewModel.kt */
/* loaded from: classes8.dex */
public final class gtf implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f4736a;

    public gtf(c cVar) {
        this.f4736a = cVar;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "configId");
        List emptyList = CollectionsKt.emptyList();
        c cVar = this.f4736a;
        cVar.getClass();
        kg8.c("PhotoFuncViewModel", 3, new ctf(cVar, emptyList));
        fw4.d(new dtf(cVar, emptyList));
    }
}
