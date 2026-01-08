package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
import com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.oplus.gallery.sharepage.widget.RoundLinearLayout;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class kak extends Lambda implements Function1<lsj<fue>, Unit> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kak(ShareViewBinding shareViewBinding, BaseActivity baseActivity) {
        super(1);
        this.this$0 = shareViewBinding;
        this.$activity = baseActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(lsj<fue> lsj) {
        invoke(lsj);
        return Unit.INSTANCE;
    }

    public final void invoke(lsj<fue> lsj) {
        RoundLinearLayout roundLinearLayout;
        SendByNearbyShare sendByNearbyShare;
        Set<fue> set;
        View inflate;
        int i;
        if (lsj != null) {
            ShareViewBinding shareViewBinding = this.this$0;
            FragmentManager supportFragmentManager = this.$activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            int i2 = ShareViewBinding.a.f15483a[((ShareUtils.OShareShowType) shareViewBinding.o.getValue()).ordinal()];
            View view = shareViewBinding.f15482a;
            if (i2 == 1) {
                kg8.c("ShareViewBinding", 3, yak.INSTANCE);
                i = R$id.send_oshare_fragment;
                View findViewById = view.findViewById(i);
                if (findViewById != null) {
                    findViewById.setVisibility(0);
                }
            } else if (i2 != 2) {
                kg8.c("ShareViewBinding", 3, new abk(shareViewBinding));
                ShareViewBinding shareViewBinding2 = this.this$0;
                BaseActivity baseActivity = this.$activity;
                roundLinearLayout = shareViewBinding2.f;
                if (roundLinearLayout != null && ((Boolean) shareViewBinding2.p.getValue()).booleanValue()) {
                    ViewStub viewStub = (ViewStub) roundLinearLayout.findViewById(R$id.nearby_share_stub);
                    if (!(viewStub == null || (inflate = viewStub.inflate()) == null)) {
                        Intrinsics.checkNotNull(inflate);
                        SendByNearbyShare sendByNearbyShare2 = (SendByNearbyShare) inflate.findViewById(R$id.send_nearbyshare_layout);
                        sendByNearbyShare2.setViewModel(shareViewBinding2.T);
                        shareViewBinding2.s = sendByNearbyShare2;
                    }
                    ShareInnerViewModel shareInnerViewModel = shareViewBinding2.T;
                    if (shareInnerViewModel != null && (sendByNearbyShare = shareViewBinding2.s) != null) {
                        sendByNearbyShare.setDownloadOriginalPhotoTrigger(new Function2<Activity, Function1<? super Set<? extends fue>, ? extends Unit>, Unit>(shareInnerViewModel) { // from class: com.oplus.aiunit.vision.dak
                            /* Return type fixed from 'java.lang.Object' to match base method */
                            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Activity activity, Function1<? super Set<? extends fue>, ? extends Unit> function1) {
                                invoke(activity, (Function1<? super Set<fue>, Unit>) function1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Activity activity, Function1<? super Set<fue>, Unit> function1) {
                                ((ShareInnerViewModel) this.receiver).X(activity, function1);
                            }
                        });
                        sendByNearbyShare.setSecurityShareHelper(shareInnerViewModel.S.o);
                        Intrinsics.checkNotNullParameter(baseActivity, "activity");
                        Intrinsics.checkNotNullParameter(lsj, "selectionDataPath");
                        sendByNearbyShare.i = baseActivity;
                        sendByNearbyShare.d = lsj;
                        iwh iwh = sendByNearbyShare.j;
                        iwh.m();
                        lsj<fue> lsj2 = sendByNearbyShare.d;
                        if (lsj2 != null) {
                            AtomicInteger atomicInteger = lsj.h;
                            set = lsj2.h(false);
                        } else {
                            set = null;
                        }
                        sendByNearbyShare.m = new q6k(baseActivity, iwh, set, new qvj(baseActivity, sendByNearbyShare));
                        View view2 = sendByNearbyShare.f;
                        if (view2 != null) {
                            view2.setOnClickListener(new yo3(sendByNearbyShare, 4));
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                kg8.c("ShareViewBinding", 3, zak.INSTANCE);
                i = R$id.new_send_oshare_fragment;
                View findViewById2 = view.findViewById(i);
                if (findViewById2 != null) {
                    findViewById2.setVisibility(0);
                }
            }
            ShareInnerViewModel shareInnerViewModel2 = shareViewBinding.T;
            if (shareInnerViewModel2 != null) {
                FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction(...)");
                SendByOShareFragment sendByOShareFragment = new SendByOShareFragment();
                sendByOShareFragment.E = new Function2<Activity, Function1<? super Set<? extends fue>, ? extends Unit>, Unit>(shareInnerViewModel2) { // from class: com.oplus.aiunit.vision.xak
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Activity activity, Function1<? super Set<? extends fue>, ? extends Unit> function1) {
                        invoke(activity, (Function1<? super Set<fue>, Unit>) function1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Activity activity, Function1<? super Set<fue>, Unit> function1) {
                        ((ShareInnerViewModel) this.receiver).X(activity, function1);
                    }
                };
                sendByOShareFragment.G = lsj;
                sendByOShareFragment.D = shareInnerViewModel2.S.o;
                sendByOShareFragment.b0 = shareInnerViewModel2;
                beginTransaction.add(i, sendByOShareFragment);
                shareViewBinding.r = sendByOShareFragment;
                beginTransaction.commitAllowingStateLoss();
            }
            ShareViewBinding shareViewBinding2 = this.this$0;
            BaseActivity baseActivity = this.$activity;
            roundLinearLayout = shareViewBinding2.f;
            if (roundLinearLayout != null) {
            }
        }
    }
}
