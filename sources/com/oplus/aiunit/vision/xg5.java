package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DetectingVM.kt */
@SourceDebugExtension({"SMAP\nDetectingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetectingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/detect/DetectingVM$detectingBitmapRep$1$onSingleReply$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,777:1\n1#2:778\n*E\n"})
/* loaded from: classes10.dex */
public final class xg5 extends Lambda implements Function1<List<? extends Rect>, Unit> {
    final /* synthetic */ mg5 $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xg5(mg5 mg5) {
        super(1);
        this.$arg = mg5;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Rect> list) {
        invoke((List<Rect>) list);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0016, code lost:
        if (r0 == null) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(java.util.List<android.graphics.Rect> r3) {
        /*
            r2 = this;
            com.oplus.aiunit.vision.mg5 r2 = r2.$arg
            kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.ng5, kotlin.Unit> r2 = r2.b
            if (r3 == 0) goto L_0x0018
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x0014
            com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r0 = com.oplus.gallery.photoeditor.editingvvm.detect.FaceState.FACE
            goto L_0x0016
        L_0x0014:
            com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r0 = com.oplus.gallery.photoeditor.editingvvm.detect.FaceState.NO_FACE
        L_0x0016:
            if (r0 != 0) goto L_0x001a
        L_0x0018:
            com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r0 = com.oplus.gallery.photoeditor.editingvvm.detect.FaceState.NO_FACE
        L_0x001a:
            com.oplus.aiunit.vision.ng5$a r1 = new com.oplus.aiunit.vision.ng5$a
            r1.<init>(r0, r3)
            r2.invoke(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xg5.invoke(java.util.List):void");
    }
}
