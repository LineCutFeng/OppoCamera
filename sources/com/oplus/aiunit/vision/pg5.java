package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.aiunit.vision.ng5;
import com.oplus.gallery.photoeditor.editingvvm.detect.FaceState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetectingVM.kt */
/* loaded from: classes10.dex */
public final class pg5 extends Lambda implements Function1<List<? extends Rect>, Unit> {
    final /* synthetic */ vg5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pg5(vg5 vg5) {
        super(1);
        this.this$0 = vg5;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Rect> list) {
        invoke((List<Rect>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<Rect> list) {
        boolean z;
        vg5.p(this.this$0, list);
        LinkedHashMap linkedHashMap = this.this$0.f;
        int i = 0;
        if (!linkedHashMap.isEmpty()) {
            Iterator it = linkedHashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object value = ((Map.Entry) it.next()).getValue();
                FaceState faceState = null;
                ng5.a aVar = value instanceof ng5.a ? (ng5.a) value : null;
                if (aVar != null) {
                    faceState = aVar.f7586a;
                }
                if (faceState == FaceState.FACE) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    i = 1;
                    break;
                }
            }
        }
        gm4.b = i;
    }
}
