package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.aiunit.vision.y3l;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.params.SpeederMode;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSpeederUIController.kt */
/* loaded from: classes11.dex */
public final class rr6 extends Lambda implements Function2<View, Integer, Unit> {
    final /* synthetic */ EditorSpeederUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rr6(EditorSpeederUIController editorSpeederUIController) {
        super(2);
        this.this$0 = editorSpeederUIController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num) {
        invoke(view, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(View view, int i) {
        y3l y3l;
        x3l x3l = (x3l) ((List) this.this$0.P.getValue()).get(i);
        if (hyl.a(x3l.b)) {
            y3l = y3l.a.b(0.0d, 3);
        } else {
            String str = x3l.b;
            String str2 = x3l.f11957a;
            Intrinsics.checkNotNullParameter(str, "speedCurveRawData");
            Intrinsics.checkNotNullParameter(str2, "speedCurveTemplateDesc");
            y3l = new y3l(1.0d, str, str2, true, SpeederMode.SPEEDER_CURVE);
        }
        this.this$0.q0().A(this.this$0.Q, y3l, false);
    }
}
