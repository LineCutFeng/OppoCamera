package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.google.android.material.search.SearchView;
import com.oplus.aiunit.vision.leo;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionFragment;
import com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionSorter;
import com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class anj implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2005a;
    public final /* synthetic */ Object b;

    public /* synthetic */ anj(Object obj, int i) {
        this.f2005a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        List list;
        int i = this.f2005a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((SearchView) obj).lambda$setUpBackButton$1(view);
                return;
            case 1:
            default:
                leo leo = (leo) obj;
                leo.c cVar = leo.b;
                if (cVar != null) {
                    cVar.feedbacka();
                }
                leo.dismiss();
                return;
            case 2:
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = (PhotoCastingDeviceListDialog) obj;
                PathInterpolator pathInterpolator = PhotoCastingDeviceListDialog.A;
                Intrinsics.checkNotNullParameter(photoCastingDeviceListDialog, "this$0");
                photoCastingDeviceListDialog.j();
                photoCastingDeviceListDialog.dismiss();
                return;
            case 3:
                MosaicSection mosaicSection = (MosaicSection) obj;
                COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
                Intrinsics.checkNotNullParameter(mosaicSection, "this$0");
                mosaicSection.M0(a.c.d, false);
                return;
            case 4:
                LocationSuggestionFragment locationSuggestionFragment = (LocationSuggestionFragment) obj;
                int i2 = LocationSuggestionFragment.G;
                Intrinsics.checkNotNullParameter(locationSuggestionFragment, "this$0");
                kg8.e("LocationSuggestionFragment", "onArrowClick.", null);
                tij tij = locationSuggestionFragment.F;
                if (tij != null) {
                    ((SearchActivity) tij).B0();
                }
                pkh pkh = new pkh("router://main/location_fragment");
                int[] iArr = mp7.h;
                Bundle bundle = new Bundle();
                bundle.putBoolean("from_search_activity", true);
                LocationSuggestionViewModel G2 = locationSuggestionFragment.G2();
                if (G2 != null) {
                    list = new ArrayList(G2.f);
                } else {
                    list = CollectionsKt.emptyList();
                }
                bundle.putSerializable("key_location_sorter", new LocationSuggestionSorter(list));
                bundle.putIntArray("key_jump_detail_anim", iArr);
                BaseFragment.D2(locationSuggestionFragment, null, 0, pkh, null, null, bundle, iArr, 27);
                return;
        }
    }
}
