package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.GalleryShareDialog;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.SendMediaFragment;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import com.oplus.gallery.sharepage.widget.ShareScrollView;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SendMediaFragment.kt */
/* loaded from: classes10.dex */
public final class fwj extends Lambda implements Function0<Unit> {
    final /* synthetic */ View $view;
    final /* synthetic */ SendMediaFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fwj(SendMediaFragment sendMediaFragment, View view) {
        super(0);
        this.this$0 = sendMediaFragment;
        this.$view = view;
    }

    public static final void invoke$lambda$0(SendMediaFragment sendMediaFragment, View view) {
        Intrinsics.checkNotNullParameter(sendMediaFragment, "this$0");
        GalleryShareDialog galleryShareDialog = sendMediaFragment.E;
        if (galleryShareDialog != null) {
            galleryShareDialog.V1(true);
        }
    }

    public static final void invoke$lambda$1(SendMediaFragment sendMediaFragment, View view) {
        Intrinsics.checkNotNullParameter(sendMediaFragment, "this$0");
        int i = SendMediaFragment.j0;
        FragmentActivity activity = sendMediaFragment.getActivity();
        if (activity != null) {
            if (sendMediaFragment.U == null) {
                sendMediaFragment.U = new kpj(activity);
            }
            kpj kpj = sendMediaFragment.U;
            if (kpj != null) {
                if (!kpj.a() && !activity.isFinishing() && !activity.isDestroyed()) {
                    kpj.b(sendMediaFragment.J2().a(), sendMediaFragment.K2().a(), sendMediaFragment.I2().a(), sendMediaFragment.L2().a());
                }
                kpj.b = new nwj(sendMediaFragment);
            }
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Set<fue> set;
        View inflate;
        this.this$0.R = (TextView) this.$view.findViewById(R$id.tv_title);
        this.$view.findViewById(R$id.iv_cancel).setOnClickListener(new uj2(this.this$0, 5));
        this.this$0.S = (TextView) this.$view.findViewById(R$id.tv_security_share_title);
        SendMediaFragment sendMediaFragment = this.this$0;
        TextView textView = sendMediaFragment.S;
        if (textView != null) {
            textView.setOnClickListener(new zlk(sendMediaFragment, 6));
        }
        GalleryShareDialog galleryShareDialog = this.this$0.E;
        if (galleryShareDialog != null) {
            galleryShareDialog.A = new Function0<Unit>(this.this$0) { // from class: com.oplus.aiunit.vision.fwj.a
                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    OneTouchShareController oneTouchShareController = ((SendMediaFragment) this.receiver).W;
                    if (oneTouchShareController != null) {
                        oneTouchShareController.k();
                    }
                }
            };
        }
        SendMediaFragment sendMediaFragment2 = this.this$0;
        View view = this.$view;
        int i = SendMediaFragment.a.f15463a[((ShareUtils.OShareShowType) sendMediaFragment2.Y.getValue()).ordinal()];
        boolean z = true;
        if (i == 1) {
            View findViewById = view.findViewById(R$id.send_oshare_fragment);
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
            View findViewById2 = view.findViewById(R$id.new_send_oshare_fragment);
            if (findViewById2 != null) {
                findViewById2.setVisibility(8);
            }
        } else if (i == 2) {
            View findViewById3 = view.findViewById(R$id.send_oshare_fragment);
            if (findViewById3 != null) {
                findViewById3.setVisibility(8);
            }
            View findViewById4 = view.findViewById(R$id.new_send_oshare_fragment);
            if (findViewById4 != null) {
                findViewById4.setVisibility(0);
            }
        } else if (i == 3 || i == 4) {
            View findViewById5 = view.findViewById(R$id.send_oshare_fragment);
            if (findViewById5 != null) {
                findViewById5.setVisibility(8);
            }
            View findViewById6 = view.findViewById(R$id.new_send_oshare_fragment);
            if (findViewById6 != null) {
                findViewById6.setVisibility(8);
            }
        }
        SendMediaFragment sendMediaFragment3 = this.this$0;
        View view2 = this.$view;
        if (a71.b(sendMediaFragment3.getContext())) {
            ViewStub viewStub = (ViewStub) view2.findViewById(R$id.nearby_share_stub);
            if (!(viewStub == null || (inflate = viewStub.inflate()) == null)) {
                sendMediaFragment3.O = (SendByNearbyShare) inflate.findViewById(R$id.send_nearbyshare_layout);
            }
            SendByNearbyShare sendByNearbyShare = sendMediaFragment3.O;
            if (sendByNearbyShare != null) {
                sendByNearbyShare.setDownloadOriginalPhotoTrigger(new Function2<Activity, Function1<? super Set<? extends fue>, ? extends Unit>, Unit>(sendMediaFragment3) { // from class: com.oplus.aiunit.vision.dwj
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Activity activity, Function1<? super Set<? extends fue>, ? extends Unit> function1) {
                        invoke(activity, (Function1<? super Set<fue>, Unit>) function1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Activity activity, Function1<? super Set<fue>, Unit> function1) {
                        SendMediaFragment.G2((SendMediaFragment) this.receiver, function1);
                    }
                });
                FragmentActivity activity = sendMediaFragment3.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
                BaseActivity baseActivity = (BaseActivity) activity;
                GalleryShareDialog galleryShareDialog2 = sendMediaFragment3.E;
                Intrinsics.checkNotNull(galleryShareDialog2);
                Intrinsics.checkNotNullParameter(baseActivity, "activity");
                Intrinsics.checkNotNullParameter(galleryShareDialog2, "panelDialog");
                sendByNearbyShare.i = baseActivity;
                sendByNearbyShare.c = galleryShareDialog2;
                sendByNearbyShare.l = galleryShareDialog2.getDialog();
                sendByNearbyShare.d = galleryShareDialog2.u;
                iwh iwh = sendByNearbyShare.j;
                iwh.m();
                lsj<fue> lsj = sendByNearbyShare.d;
                if (lsj != null) {
                    AtomicInteger atomicInteger = lsj.h;
                    set = lsj.h(false);
                } else {
                    set = null;
                }
                sendByNearbyShare.m = new q6k(baseActivity, iwh, set, new pvj(baseActivity, sendByNearbyShare));
                View view3 = sendByNearbyShare.f;
                if (view3 != null) {
                    view3.setOnClickListener(new cp3(sendByNearbyShare, 4));
                }
            }
        }
        SendMediaFragment sendMediaFragment4 = this.this$0;
        View view4 = this.$view;
        sendMediaFragment4.getClass();
        ShareScrollView shareScrollView = (ShareScrollView) view4.findViewById(R$id.scroll_view);
        sendMediaFragment4.P = shareScrollView;
        if (shareScrollView != null) {
            GalleryShareDialog galleryShareDialog3 = sendMediaFragment4.E;
            shareScrollView.setSmartDrag(galleryShareDialog3 != null ? galleryShareDialog3.getDialog() : null);
        }
        SendMediaFragment sendMediaFragment5 = this.this$0;
        View view5 = this.$view;
        sendMediaFragment5.getClass();
        ShareGalleryRecyclerView shareGalleryRecyclerView = (ShareGalleryRecyclerView) view5.findViewById(R$id.resolver_gallery_view);
        GalleryShareDialog galleryShareDialog4 = sendMediaFragment5.E;
        if (galleryShareDialog4 == null || !galleryShareDialog4.x) {
            z = false;
        }
        shareGalleryRecyclerView.setReverseLayout(z);
        Intrinsics.checkNotNull(shareGalleryRecyclerView);
        shareGalleryRecyclerView.setVisibility(4);
        Context context = shareGalleryRecyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ShareGalleryAdapter shareGalleryAdapter = new ShareGalleryAdapter(context, LifecycleOwnerKt.getLifecycleScope(sendMediaFragment5), sendMediaFragment5.M2(), new cwj(sendMediaFragment5));
        sendMediaFragment5.F = shareGalleryAdapter;
        shareGalleryRecyclerView.setAdapter(shareGalleryAdapter);
        sendMediaFragment5.Z = new mj5(shareGalleryAdapter);
        vf9 vf9 = new vf9(sendMediaFragment5, 2);
        Intrinsics.checkNotNullParameter(vf9, "listener");
        shareGalleryAdapter.j = vf9;
        Context context2 = shareGalleryRecyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Intrinsics.checkNotNullParameter(context2, "context");
        for (int i2 = 0; i2 < 4; i2++) {
            shareGalleryAdapter.n.add(shareGalleryAdapter.A(context2));
        }
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = sendMediaFragment5.D;
        if (aVar != null) {
            Integer num = sendMediaFragment5.C;
            if (num != null) {
                sendMediaFragment5.M2().enterSelectionMode(num.intValue());
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sendMediaFragment5), tfj.f(Dispatchers.INSTANCE), null, new hwj(sendMediaFragment5, aVar, new jwj(sendMediaFragment5, shareGalleryRecyclerView), null), 2, null);
        }
        shareGalleryRecyclerView.addOnLayoutChangeListener((View.OnLayoutChangeListener) sendMediaFragment5.f0.getValue());
        sendMediaFragment5.Q = shareGalleryRecyclerView;
        SendMediaFragment sendMediaFragment6 = this.this$0;
        sendMediaFragment6.getClass();
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sendMediaFragment6), tfj.f(Dispatchers.INSTANCE), null, new mwj(sendMediaFragment6, null), 2, null);
    }
}
