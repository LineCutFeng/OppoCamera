package com.oplus.gallery.sharedalbumpage.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.support.appcompat.R$attr;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedDynamicPanelDialog.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedDynamicPanelDialog;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog$g;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedDynamicPanelDialog extends PanelDialog implements PanelDialog.g {
    public final Lazy r = LazyKt.lazy(new a(this));

    /* compiled from: SharedDynamicPanelDialog.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<SharedAlbumDynamicFragment> {
        final /* synthetic */ SharedDynamicPanelDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedDynamicPanelDialog sharedDynamicPanelDialog) {
            super(0);
            this.this$0 = sharedDynamicPanelDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SharedAlbumDynamicFragment invoke() {
            int i = SharedAlbumDynamicFragment.Y;
            SharedDynamicPanelDialog sharedDynamicPanelDialog = this.this$0;
            Intrinsics.checkNotNullParameter(sharedDynamicPanelDialog, "panelDialogDismissCallback");
            SharedAlbumDynamicFragment sharedAlbumDynamicFragment = new SharedAlbumDynamicFragment();
            sharedAlbumDynamicFragment.V = sharedDynamicPanelDialog;
            return sharedAlbumDynamicFragment;
        }
    }

    public SharedDynamicPanelDialog() {
        setIsShowInMaxHeight(true);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        int i = R$attr.couiColorBackgroundElevatedWithCard;
        Integer valueOf = Integer.valueOf(COUIContextUtil.getAttrColor(context, i));
        Integer valueOf2 = Integer.valueOf(COUIContextUtil.getAttrColor(getContext(), i));
        PanelFragment panelFragment = new PanelFragment();
        panelFragment.setContentFragment((SharedAlbumDynamicFragment) this.r.getValue());
        panelFragment.setToolbarEnable(false);
        panelFragment.setTitle(null);
        panelFragment.setPreventDismissEnable(false);
        panelFragment.setDefaultMenuEnable(false);
        panelFragment.setMenuLayoutId(0);
        panelFragment.setDragViewVisibility(0);
        panelFragment.setBackgroundColor(valueOf);
        panelFragment.setNavColor(valueOf2);
        S1(panelFragment);
    }

    @Override // androidx.fragment.app.DialogFragment, com.oplus.gallery.standard_lib.ui.panel.PanelDialog.g
    public final void t0() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
