package com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort;

import android.content.Context;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.vf0;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.support.appcompat.R$color;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumGroupSortDialog.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/ui/albumgroupsort/AlbumGroupSortDialog;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog$g;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAlbumGroupSortDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumGroupSortDialog.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/albumgroupsort/AlbumGroupSortDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
/* loaded from: classes8.dex */
public final class AlbumGroupSortDialog extends PanelDialog implements PanelDialog.g {
    public static final /* synthetic */ int s = 0;
    public final Lazy r = LazyKt.lazy(new a(this));

    /* compiled from: AlbumGroupSortDialog.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<AlbumGroupSortFragment> {
        final /* synthetic */ AlbumGroupSortDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AlbumGroupSortDialog albumGroupSortDialog) {
            super(0);
            this.this$0 = albumGroupSortDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AlbumGroupSortFragment invoke() {
            int i = AlbumGroupSortFragment.P;
            AlbumGroupSortDialog albumGroupSortDialog = this.this$0;
            Intrinsics.checkNotNullParameter(albumGroupSortDialog, "panelDialogCallback");
            AlbumGroupSortFragment albumGroupSortFragment = new AlbumGroupSortFragment();
            albumGroupSortFragment.D = albumGroupSortDialog;
            return albumGroupSortFragment;
        }
    }

    public AlbumGroupSortDialog() {
        setIsShowInMaxHeight(false);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Integer num;
        Integer num2;
        super.onCreate(bundle);
        AlbumGroupSortFragment albumGroupSortFragment = (AlbumGroupSortFragment) this.r.getValue();
        Context context = getContext();
        if (context != null) {
            num = Integer.valueOf(ContextCompat.getColor(context, R$color.coui_color_background_elevatedWithCard));
        } else {
            num = null;
        }
        Context context2 = getContext();
        if (context2 != null) {
            num2 = Integer.valueOf(ContextCompat.getColor(context2, R$color.coui_color_background_elevatedWithCard));
        } else {
            num2 = null;
        }
        PanelFragment panelFragment = new PanelFragment();
        panelFragment.setContentFragment(albumGroupSortFragment);
        panelFragment.setToolbarEnable(false);
        panelFragment.setTitle(null);
        panelFragment.setPreventDismissEnable(false);
        panelFragment.setDefaultMenuEnable(false);
        panelFragment.setMenuLayoutId(0);
        panelFragment.setDragViewVisibility(0);
        panelFragment.setBackgroundColor(num);
        panelFragment.setNavColor(num2);
        setFirstShowCollapsed(false);
        setSkipCollapsed(true);
        panelFragment.setDragViewVisibility(0);
        panelFragment.setIsShowInMaxHeight(false);
        S1(panelFragment);
        this.f = new vf0(this, 0);
    }
}
