package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionProxyImpl.kt */
@SourceDebugExtension({"SMAP\nAiCompositionProxyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionProxyImpl$initAiCompositionSession$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,670:1\n1#2:671\n46#3,3:672\n*S KotlinDebug\n*F\n+ 1 AiCompositionProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionProxyImpl$initAiCompositionSession$2$1\n*L\n399#1:672,3\n*E\n"})
/* loaded from: classes10.dex */
public final class ay extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ c9a $this_apply;
    final /* synthetic */ px this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ay(px pxVar, c9a c9a) {
        super(4);
        this.this$0 = pxVar;
        this.$this_apply = c9a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        bh1 a2;
        String str;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        w42.g(bitmap);
        px pxVar = this.this$0;
        ai1 ai1 = null;
        pxVar.z = null;
        c9a c9a = pxVar.l;
        if (!(c9a == null || (a2 = c9a.a()) == null)) {
            a aVar = pxVar.p;
            if (aVar == null || (str = IAvSink.a.a(aVar)) == null) {
                str = "";
            }
            a2.a1(str, new jy(pxVar));
        }
        a aVar2 = this.this$0.p;
        if (aVar2 != null) {
            ai1 ai12 = this.$this_apply.X().f12982a;
            if (ai12 == null) {
                kg8.K("AiCompositionProxy", "getOrLog: removeSink is null.", null);
            } else {
                ai1 = ai12;
            }
            if (ai1 != null) {
                ai1.d(IAvSink.AvSinkType.BITMAP, aVar2);
            }
        }
    }
}
