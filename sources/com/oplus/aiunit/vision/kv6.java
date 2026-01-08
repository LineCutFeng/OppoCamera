package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: EditorTransformVM.kt */
/* loaded from: classes11.dex */
public final /* synthetic */ class kv6 extends FunctionReferenceImpl implements Function0<Unit> {
    public kv6(Object obj) {
        super(0, obj, EditorTransformVM.class, "zoomToCenter", "zoomToCenter()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        rsh rsh = (rsh) ((EditorTransformVM) this.receiver).c;
        rsh.getClass();
        kg8.c("PreviewAnimControllerImpl", 3, new lth(true));
        rsh.d.z();
    }
}
