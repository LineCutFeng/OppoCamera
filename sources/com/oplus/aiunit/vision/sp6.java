package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class sp6 extends Lambda implements Function1<Long, Unit> {
    final /* synthetic */ EditorRingtoneUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sp6(EditorRingtoneUIController editorRingtoneUIController) {
        super(1);
        this.this$0 = editorRingtoneUIController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l);
        return Unit.INSTANCE;
    }

    public final void invoke(Long l) {
        EditorRingtoneUIController editorRingtoneUIController = this.this$0;
        long s = editorRingtoneUIController.o0().f15787a.s();
        editorRingtoneUIController.s0(s);
        editorRingtoneUIController.t0((long) Math.max((double) (s - editorRingtoneUIController.q0()), 0.0d));
    }
}
