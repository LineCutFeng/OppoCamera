package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class up6 extends Lambda implements Function1<eme<f4j>, Unit> {
    final /* synthetic */ EditorRingtoneUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public up6(EditorRingtoneUIController editorRingtoneUIController) {
        super(1);
        this.this$0 = editorRingtoneUIController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(eme<f4j> eme) {
        invoke(eme);
        return Unit.INSTANCE;
    }

    public final void invoke(eme<f4j> eme) {
        EditorRingtoneUIController editorRingtoneUIController = this.this$0;
        Intrinsics.checkNotNull(eme);
        i6i i6i = editorRingtoneUIController.H;
        int i = 1;
        if (i6i != null && i6i.f()) {
            i6i i6i2 = editorRingtoneUIController.H;
            if (i6i2 != null) {
                i6i2.b();
            }
            editorRingtoneUIController.H = null;
        }
        kg8.c("EditorRingtoneUIController", 3, new vp6(eme));
        int i2 = eme.f3756a;
        if (5 == i2) {
            kg8.c("EditorRingtoneUIController", 3, wp6.INSTANCE);
            return;
        }
        if (i2 != 0) {
            i = 0;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new xp6(editorRingtoneUIController, i, eme, null), 2, null);
    }
}
