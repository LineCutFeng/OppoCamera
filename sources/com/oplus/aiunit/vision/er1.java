package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseListFragment.kt */
/* loaded from: classes8.dex */
public final class er1 extends Lambda implements Function2<Integer, Integer, Boolean> {
    final /* synthetic */ BaseListFragment<MediaObject, uln> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public er1(BaseListFragment<MediaObject, uln> baseListFragment) {
        super(2);
        this.this$0 = baseListFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }

    public final Boolean invoke(int i, int i2) {
        boolean z = false;
        if (this.this$0.b4()) {
            BaseListFragment<MediaObject, uln> baseListFragment = this.this$0;
            baseListFragment.getClass();
            if (System.currentTimeMillis() - baseListFragment.A0 > 500) {
                BaseListFragment<MediaObject, uln> baseListFragment2 = this.this$0;
                baseListFragment2.o(i, i2, null, MultiTypeListAdapter.J(baseListFragment2.O3(), i));
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
