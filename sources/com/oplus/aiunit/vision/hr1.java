package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseListFragment.kt */
/* loaded from: classes8.dex */
public final class hr1 extends Lambda implements Function0<String> {
    final /* synthetic */ BaseListFragment<MediaObject, uln> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hr1(BaseListFragment<MediaObject, uln> baseListFragment) {
        super(0);
        this.this$0 = baseListFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("removeAllItemDecorations, itemDecorationCount = ");
        RecyclerView recyclerView = this.this$0.j0;
        sb.append(recyclerView != null ? Integer.valueOf(recyclerView.getItemDecorationCount()) : null);
        return sb.toString();
    }
}
