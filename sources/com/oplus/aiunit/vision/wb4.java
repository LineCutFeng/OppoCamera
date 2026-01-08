package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.collagepage.ui.CollageMenuFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageMenuFragment.kt */
/* loaded from: classes8.dex */
public final class wb4 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ CollageMenuFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wb4(CollageMenuFragment collageMenuFragment) {
        super(1);
        this.this$0 = collageMenuFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        CollageMenuFragment collageMenuFragment = this.this$0;
        int i = CollageMenuFragment.f;
        collageMenuFragment.S1().U();
        CollageMenuFragment collageMenuFragment2 = this.this$0;
        if (z) {
            FragmentActivity activity = collageMenuFragment2.getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        collageMenuFragment2.S1().P();
    }
}
