package com.oplus.aiunit.vision;

import android.view.MenuItem;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.chip.COUIChipGroup;
import com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseAlbumFragment;
import com.oplus.gallery.business_lib.cardcase.data.CardCaseType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class g53 implements COUIChipGroup.OnCheckedStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CardCaseAlbumFragment f4423a;

    public /* synthetic */ g53(CardCaseAlbumFragment cardCaseAlbumFragment) {
        this.f4423a = cardCaseAlbumFragment;
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.OnCheckedStateChangeListener
    public final void onCheckedChanged(COUIChipGroup cOUIChipGroup, List list) {
        MenuItem menuItem;
        boolean z;
        int i = CardCaseAlbumFragment.h2;
        CardCaseAlbumFragment cardCaseAlbumFragment = this.f4423a;
        Intrinsics.checkNotNullParameter(cardCaseAlbumFragment, "this$0");
        Intrinsics.checkNotNullParameter(cOUIChipGroup, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(list, "checkedIds");
        if (list.isEmpty()) {
            kg8.H("CardCaseAlbumFragment", 3, CardCaseAlbumFragment.b.INSTANCE);
            return;
        }
        COUIChipGroup cOUIChipGroup2 = cardCaseAlbumFragment.Y1;
        if (cOUIChipGroup2 != null) {
            cOUIChipGroup2.post(new vs4(cardCaseAlbumFragment, 1));
        }
        if (cardCaseAlbumFragment.e2 && (menuItem = cardCaseAlbumFragment.G1) != null) {
            if (cardCaseAlbumFragment.i5() != CardCaseType.ALL) {
                z = true;
            } else {
                z = false;
            }
            menuItem.setVisible(z);
        }
        cardCaseAlbumFragment.m5();
        if (cardCaseAlbumFragment.n0) {
            cardCaseAlbumFragment.exitSelectionMode();
        }
        RecyclerView recyclerView = cardCaseAlbumFragment.j0;
        if (recyclerView != null) {
            recyclerView.post(new ct(cardCaseAlbumFragment, 3));
        }
        if (!cardCaseAlbumFragment.d2 && cardCaseAlbumFragment.i5() == CardCaseType.HEALTHCARE) {
            ynm.c(kom.b, "2006002033", "2006002", null, false, p63.INSTANCE, 12);
            cardCaseAlbumFragment.d2 = true;
        }
    }
}
