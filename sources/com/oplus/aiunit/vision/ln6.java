package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveRecommendLayout;
import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorOliveUIController.kt */
/* loaded from: classes10.dex */
public final class ln6 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ EditorOliveUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ln6(EditorOliveUIController editorOliveUIController) {
        super(1);
        this.this$0 = editorOliveUIController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        Object value = this.this$0.R.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        OLiveRecommendLayout oLiveRecommendLayout = (OLiveRecommendLayout) value;
        a aVar = this.this$0.d0;
        oLiveRecommendLayout.getClass();
        Intrinsics.checkNotNullParameter(aVar, "oliveEditUIConfig");
        if (i != oLiveRecommendLayout.c || !oLiveRecommendLayout.e) {
            oLiveRecommendLayout.c = i;
            oLiveRecommendLayout.a(OLiveRecommendLayout.a.COVER, aVar, i);
        }
    }
}
