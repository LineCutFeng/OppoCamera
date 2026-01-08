package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MotionEvent;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseListFragment.kt */
@SourceDebugExtension({"SMAP\nBaseListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseListFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseListFragment$initSimpleSlidingSelectProcessor$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1148:1\n1#2:1149\n*E\n"})
/* loaded from: classes8.dex */
public final class ar1 extends Lambda implements Function2<Integer, MotionEvent, Unit> {
    final /* synthetic */ BaseListFragment<MediaObject, uln> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ar1(BaseListFragment<MediaObject, uln> baseListFragment) {
        super(2);
        this.this$0 = baseListFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, MotionEvent motionEvent) {
        invoke(num.intValue(), motionEvent);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, MotionEvent motionEvent) {
        if (this.this$0.b4() && !this.this$0.C3(i, motionEvent) && i >= 0 && !this.this$0.O3().M(i)) {
            if (!this.this$0.n0) {
                fn0.c(null, null, null, null, null, "1", null, null, null, 991);
                this.this$0.A0 = System.currentTimeMillis();
                this.this$0.D3();
            }
            BaseListFragment<MediaObject, uln> baseListFragment = this.this$0;
            if (!baseListFragment.X3(i - baseListFragment.O3().F())) {
                BaseListFragment<MediaObject, uln> baseListFragment2 = this.this$0;
                baseListFragment2.t4(i - baseListFragment2.O3().F(), true);
            }
            Context context = this.this$0.getContext();
            if (context != null) {
                VibratorUtils.d(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
            }
        }
    }
}
