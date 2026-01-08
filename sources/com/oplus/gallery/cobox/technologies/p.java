package com.oplus.gallery.cobox.technologies;

import com.oplus.gallery.cobox.technologies.ImageRenderingScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageTechnology.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class p extends FunctionReferenceImpl implements Function1<ImageRenderingScope.Usage, Unit> {
    public p(Object obj) {
        super(1, obj, i.class, "updateUsageInternal", "updateUsageInternal(Lcom/oplus/gallery/cobox/technologies/ImageRenderingScope$Usage;)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ImageRenderingScope.Usage usage) {
        invoke(usage);
        return Unit.INSTANCE;
    }

    public final void invoke(ImageRenderingScope.Usage usage) {
        Intrinsics.checkNotNullParameter(usage, "p0");
        i iVar = (i) this.receiver;
        c cVar = iVar.f;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(usage, "<set-?>");
        cVar.N.setValue(cVar, c.W[11], usage);
        f fVar = iVar.g;
        fVar.getClass();
        Intrinsics.checkNotNullParameter(usage, "<set-?>");
        fVar.E.setValue(fVar, f.G[9], usage);
    }
}
