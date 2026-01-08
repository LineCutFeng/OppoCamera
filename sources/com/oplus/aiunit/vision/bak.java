package com.oplus.aiunit.vision;

import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class bak extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ ResolveInfo $resolveInfo;
    final /* synthetic */ Set<fue> $selectedItems;
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bak(ResolveInfo resolveInfo, ShareViewBinding shareViewBinding, BaseActivity baseActivity, Set<fue> set) {
        super(1);
        this.$resolveInfo = resolveInfo;
        this.this$0 = shareViewBinding;
        this.$activity = baseActivity;
        this.$selectedItems = set;
    }

    public final void invoke(int i) {
        ShareInnerViewModel shareInnerViewModel;
        HashMap hashMap = k6k.b;
        ActivityInfo activityInfo = this.$resolveInfo.activityInfo;
        ResolveInfo resolveInfo = null;
        List list = (List) hashMap.get(activityInfo != null ? activityInfo.packageName : null);
        int size = list != null ? list.size() : 0;
        mq.b("handleItemClick size ", size, "ShareViewBinding", 3);
        if (i < size && (shareInnerViewModel = this.this$0.T) != null) {
            BaseActivity baseActivity = this.$activity;
            if (list != null) {
                resolveInfo = (ResolveInfo) list.get(i);
            }
            shareInnerViewModel.e0(baseActivity, i, resolveInfo, this.$selectedItems);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
