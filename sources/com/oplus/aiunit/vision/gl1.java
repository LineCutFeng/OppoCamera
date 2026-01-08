package com.oplus.aiunit.vision;

import androidx.lifecycle.AndroidViewModel;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuCheckButton;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseAlbumFragment.kt */
@SourceDebugExtension({"SMAP\nBaseAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment$onBottomNavBarItemClicked$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2964:1\n1#2:2965\n*E\n"})
/* loaded from: classes8.dex */
public final class gl1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ BaseAlbumFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gl1(BaseAlbumFragment baseAlbumFragment) {
        super(1);
        this.this$0 = baseAlbumFragment;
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
                BaseAlbumFragment baseAlbumFragment = this.this$0;
                if (baseAlbumFragment.n0) {
                    baseAlbumFragment.exitSelectionMode();
                }
            } else if (i == 1) {
                AndroidViewModel androidViewModel = this.this$0.k0;
                AlbumViewModel albumViewModel = androidViewModel instanceof AlbumViewModel ? (AlbumViewModel) androidViewModel : null;
                if (albumViewModel != null) {
                    albumViewModel.S();
                }
                ListViewModel<Data, TViewData> listViewModel = this.this$0.k0;
                if (listViewModel != 0) {
                    int selectedItemCount = listViewModel.getSelectedItemCount();
                    BaseAlbumFragment baseAlbumFragment2 = this.this$0;
                    int i2 = BaseAlbumFragment.R1;
                    baseAlbumFragment2.e5(null, selectedItemCount);
                }
                BaseAlbumFragment baseAlbumFragment3 = this.this$0;
                int i3 = R$string.base_title_select_image;
                int i4 = R$plurals.base_title_has_select;
                ListViewModel<Data, TViewData> listViewModel2 = baseAlbumFragment3.k0;
                int i5 = 0;
                int selectedItemCount2 = listViewModel2 != 0 ? listViewModel2.getSelectedItemCount() : 0;
                int i6 = BaseAlbumFragment.R1;
                baseAlbumFragment3.g5(i3, i4, selectedItemCount2);
                BaseAlbumFragment baseAlbumFragment4 = this.this$0;
                MenuCheckButton menuCheckButton = baseAlbumFragment4.R0;
                if (menuCheckButton != null) {
                    if (baseAlbumFragment4.a4()) {
                        i5 = 2;
                    }
                    menuCheckButton.setState(i5);
                }
            }
        }
    }
}
