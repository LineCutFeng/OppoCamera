package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import com.oplus.gallery.business_lib.timeline.viewmodel.j;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseTimeNodeFragment.kt */
/* loaded from: classes8.dex */
public final class gx1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ BaseTimeNodeFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gx1(BaseTimeNodeFragment baseTimeNodeFragment) {
        super(1);
        this.this$0 = baseTimeNodeFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        if (!this.this$0.isDetached() && this.this$0.isAdded() && this.this$0.getContext() != null) {
            if (i == 0) {
                this.this$0.exitSelectionMode();
            } else if (i == 1) {
                TimelineViewModel Q3 = this.this$0.Q3();
                e eVar = Q3.p;
                if (eVar != null) {
                    eVar.a(new j(Q3));
                }
                TimelineViewModel.n0(Q3);
                int selectedItemCount = this.this$0.Q3().getSelectedItemCount();
                this.this$0.A4(selectedItemCount);
                this.this$0.C4(selectedItemCount);
                BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
                OneTouchShareController oneTouchShareController = baseTimeNodeFragment.E0;
                if (oneTouchShareController != null) {
                    oneTouchShareController.j(baseTimeNodeFragment.Q3().getSelectedItems());
                }
            }
        }
    }
}
