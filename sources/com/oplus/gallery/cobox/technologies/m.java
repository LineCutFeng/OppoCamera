package com.oplus.gallery.cobox.technologies;

import com.oplus.gallery.cobox.technologies.ImageRenderingScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageTechnology.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class m extends FunctionReferenceImpl implements Function1<ImageRenderingScope.a, Unit> {
    public m(Object obj) {
        super(1, obj, i.class, "updateCameraPoseInternal", "updateCameraPoseInternal(Lcom/oplus/gallery/cobox/technologies/ImageRenderingScope$CameraPose;)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ImageRenderingScope.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(ImageRenderingScope.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "p0");
        i iVar = (i) this.receiver;
        c cVar = iVar.f;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        cVar.F.setValue(cVar, c.W[3], aVar);
        f fVar = iVar.g;
        fVar.getClass();
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        fVar.x.setValue(fVar, f.G[2], aVar);
    }
}
