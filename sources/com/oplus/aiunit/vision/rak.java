package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
import com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class rak extends Lambda implements Function1<kwi, Unit> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ ShareInnerViewModel $this_apply;
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rak(ShareViewBinding shareViewBinding, BaseActivity baseActivity, ShareInnerViewModel shareInnerViewModel) {
        super(1);
        this.this$0 = shareViewBinding;
        this.$activity = baseActivity;
        this.$this_apply = shareInnerViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(kwi kwi) {
        invoke(kwi);
        return Unit.INSTANCE;
    }

    public final void invoke(kwi kwi) {
        List list;
        rpj rpj;
        ShareViewBinding shareViewBinding = this.this$0;
        Intent intent = kwi.f6500a;
        SendByOShareFragment sendByOShareFragment = shareViewBinding.r;
        if (sendByOShareFragment != null) {
            if (intent != null) {
                sendByOShareFragment.H = intent;
            }
            sendByOShareFragment.K2(intent != null);
        }
        SendByNearbyShare sendByNearbyShare = shareViewBinding.s;
        if (sendByNearbyShare != null) {
            sendByNearbyShare.d(intent);
            sendByNearbyShare.c();
            sendByNearbyShare.setTouchable(intent != null);
        }
        ShareInnerViewModel shareInnerViewModel = shareViewBinding.T;
        if (!(shareInnerViewModel == null || (rpj = shareInnerViewModel.S) == null)) {
            rpj.h(rpj);
        }
        ShareViewBinding shareViewBinding2 = this.this$0;
        Intrinsics.checkNotNull(kwi);
        Context baseContext = this.$activity.getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        ArrayList arrayList = shareViewBinding2.x;
        arrayList.clear();
        if (kwi.f6500a == null) {
            shareViewBinding2.n(false);
        } else {
            shareViewBinding2.y = kwi;
            if (kwi.c != null) {
                shareViewBinding2.n(true);
                int i = !shareViewBinding2.f() ? 23 : 12;
                ShareInnerViewModel shareInnerViewModel2 = shareViewBinding2.T;
                if (shareInnerViewModel2 != null) {
                    ArrayList h0 = shareInnerViewModel2.h0();
                    if (h0.size() > i) {
                        list = CollectionsKt.toMutableList((Collection) CollectionsKt.take(h0, i));
                    } else {
                        list = CollectionsKt.toMutableList((Collection) h0);
                    }
                    ResolveInfo resolveInfo = new ResolveInfo();
                    ActivityInfo activityInfo = new ActivityInfo();
                    int i2 = R$string.base_more;
                    activityInfo.packageName = baseContext.getString(i2);
                    activityInfo.name = baseContext.getString(i2);
                    ApplicationInfo applicationInfo = new ApplicationInfo();
                    applicationInfo.packageName = baseContext.getString(i2);
                    applicationInfo.name = baseContext.getString(i2);
                    activityInfo.applicationInfo = applicationInfo;
                    resolveInfo.activityInfo = activityInfo;
                    list.add(resolveInfo);
                    arrayList.addAll(list);
                    if (shareViewBinding2.F) {
                        shareViewBinding2.j();
                    }
                }
            }
        }
        ShareInnerViewModel shareInnerViewModel3 = this.$this_apply;
        Function1<? super Set<fue>, Unit> function1 = shareInnerViewModel3.E;
        if (function1 != null) {
            function1.invoke(shareInnerViewModel3.getSelectedItems());
        }
        shareInnerViewModel3.E = null;
    }
}
