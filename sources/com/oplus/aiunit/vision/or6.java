package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.videoeditorpage.video.business.speeder.CurveSpeedRecyclerViewAdapter;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSpeederUIController.kt */
/* loaded from: classes11.dex */
public final class or6 extends Lambda implements Function0<CurveSpeedRecyclerViewAdapter> {
    final /* synthetic */ EditorSpeederUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public or6(EditorSpeederUIController editorSpeederUIController) {
        super(0);
        this.this$0 = editorSpeederUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final CurveSpeedRecyclerViewAdapter invoke() {
        Context context = this.this$0.c;
        Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s-1658275913(...)");
        return new CurveSpeedRecyclerViewAdapter(context, (List) this.this$0.P.getValue());
    }
}
