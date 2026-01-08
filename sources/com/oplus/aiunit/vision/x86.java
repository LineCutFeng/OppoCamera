package com.oplus.aiunit.vision;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.editingvvm.operating.BackType;
import com.support.appcompat.R$anim;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingFragment.kt */
/* loaded from: classes10.dex */
public final class x86 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ BackType $backType;
    final /* synthetic */ EditingFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x86(BackType backType, EditingFragment editingFragment) {
        super(1);
        this.$backType = backType;
        this.this$0 = editingFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        xpa xpa;
        Intent intent;
        BackType backType = BackType.LAST_PAGE;
        BackType backType2 = this.$backType;
        if ((backType == backType2 && z) || BackType.FINISH_PAGE == backType2) {
            EditingFragment.B3(this.this$0);
        } else if (BackType.TO_PHOTO_PAGE == backType2 && z) {
            EditingFragment editingFragment = this.this$0;
            int i = EditingFragment.s0;
            FragmentActivity activity = editingFragment.getActivity();
            if (!(activity == null || (xpa = editingFragment.X().x) == null || (intent = (Intent) han.d(xpa, "OutputVM/CollectIntentForLaunch", new Object[0])) == null)) {
                activity.startActivity(intent);
                activity.overridePendingTransition(R$anim.coui_open_slide_enter, com.oplus.gallery.photoeditor.R$anim.picture3d_open_slide_exit);
            }
            EditingFragment.B3(this.this$0);
        }
    }
}
