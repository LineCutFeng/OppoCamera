package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class rp6 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ EditorRingtoneUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rp6(EditorRingtoneUIController editorRingtoneUIController) {
        super(1);
        this.this$0 = editorRingtoneUIController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        EditorRingtoneUIController editorRingtoneUIController = this.this$0;
        Intrinsics.checkNotNull(num);
        int intValue = num.intValue();
        editorRingtoneUIController.getClass();
        editorRingtoneUIController.P.postDelayed(new yq1(intValue, 2, editorRingtoneUIController), 50);
    }
}
