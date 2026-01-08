package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DetectingVM.kt */
@SourceDebugExtension({"SMAP\nDetectingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetectingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/detect/DetectingVM$detectingByBeauty$1\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,777:1\n46#2,3:778\n*S KotlinDebug\n*F\n+ 1 DetectingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/detect/DetectingVM$detectingByBeauty$1\n*L\n341#1:778,3\n*E\n"})
/* loaded from: classes10.dex */
public final class zg5 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ lg5 $arg;
    final /* synthetic */ vg5 this$0;

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<List<? extends Rect>, Unit> {
        final /* synthetic */ lg5 $arg;
        final /* synthetic */ Boolean $hasFace;
        final /* synthetic */ vg5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vg5 vg5, Boolean bool, lg5 lg5) {
            super(1);
            this.this$0 = vg5;
            this.$hasFace = bool;
            this.$arg = lg5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Rect> list) {
            invoke((List<Rect>) list);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
            if (r1 == null) goto L_0x0016;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(java.util.List<android.graphics.Rect> r4) {
            /*
                r3 = this;
                com.oplus.aiunit.vision.vg5 r0 = r3.this$0
                java.lang.Boolean r1 = r3.$hasFace
                r0.getClass()
                if (r1 == 0) goto L_0x0016
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L_0x0012
                com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r1 = com.oplus.gallery.photoeditor.editingvvm.detect.FaceState.FACE
                goto L_0x0014
            L_0x0012:
                com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r1 = com.oplus.gallery.photoeditor.editingvvm.detect.FaceState.NO_FACE
            L_0x0014:
                if (r1 != 0) goto L_0x0018
            L_0x0016:
                com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r1 = com.oplus.gallery.photoeditor.editingvvm.detect.FaceState.UNKNOWN
            L_0x0018:
                com.oplus.aiunit.vision.ng5$a r2 = new com.oplus.aiunit.vision.ng5$a
                r2.<init>(r1, r4)
                java.util.LinkedHashMap r4 = r0.f
                com.oplus.gallery.photoeditor.editingvvm.detect.DetectAlgo r0 = com.oplus.gallery.photoeditor.editingvvm.detect.DetectAlgo.DETECT_BEAUTY
                r4.put(r0, r2)
                com.oplus.aiunit.vision.lg5 r4 = r3.$arg
                com.oplus.aiunit.vision.vg5 r3 = r3.this$0
                java.util.LinkedHashMap r3 = r3.g
                r4.a(r3, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zg5.a.invoke(java.util.List):void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zg5(vg5 vg5, lg5 lg5) {
        super(1);
        this.this$0 = vg5;
        this.$arg = lg5;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        xpa xpa = this.this$0.c;
        ioa ioa = null;
        ioa ioa2 = xpa != null ? (ioa) han.b(xpa, "Pipeline/MainTexture") : null;
        if (ioa2 == null) {
            kg8.K("DetectingVM", "getOrLog: detectingByBeauty texture is null.", null);
        } else {
            ioa = ioa2;
        }
        if (ioa != null) {
            vg5 vg5 = this.this$0;
            vg5.q(ioa, new a(vg5, bool, this.$arg));
        }
    }
}
