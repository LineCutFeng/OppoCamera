package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import com.oplus.gallery.pictureeditorpage.app.olive.OLiveEditViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorOliveUIController.kt */
/* loaded from: classes10.dex */
public final class in6 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ EditorOliveUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public in6(EditorOliveUIController editorOliveUIController) {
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
        OLiveEditViewModel B0 = this.this$0.B0();
        long j = this.this$0.e0;
        B0.getClass();
        kg8.K("OLiveEditViewModel", "[loadThumbnailListData] oLiveThumbnailLoader is null", null);
    }
}
