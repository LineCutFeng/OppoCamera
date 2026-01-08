package com.oplus.gallery.albumsetpage.travel.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.oplus.aiunit.vision.c2l;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.gwm;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.travel.viewdata.TravelAlbumViewData;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$integer;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.IOUtils;

/* compiled from: TravelYearAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/travel/ui/TravelYearAlbumSetFragment;", "Lcom/oplus/gallery/albumsetpage/travel/ui/BaseTravelChipAlbumSetFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class TravelYearAlbumSetFragment extends BaseTravelChipAlbumSetFragment {
    public static final /* synthetic */ int N0 = 0;

    /* compiled from: TravelYearAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $year;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num) {
            super(0);
            this.$year = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doViewCreated. year: " + this.$year;
        }
    }

    /* compiled from: TravelYearAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ TravelYearAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TravelYearAlbumSetFragment travelYearAlbumSetFragment) {
            super(0);
            this.this$0 = travelYearAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            TravelYearAlbumSetFragment travelYearAlbumSetFragment = this.this$0;
            int i = TravelYearAlbumSetFragment.N0;
            return Boolean.valueOf(travelYearAlbumSetFragment.B4());
        }
    }

    /* compiled from: TravelYearAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ TravelYearAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TravelYearAlbumSetFragment travelYearAlbumSetFragment) {
            super(0);
            this.this$0 = travelYearAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            TravelYearAlbumSetFragment travelYearAlbumSetFragment = this.this$0;
            int i = TravelYearAlbumSetFragment.N0;
            return Boolean.valueOf(travelYearAlbumSetFragment.z4());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<AlbumViewData>> F3() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(TravelAlbumViewData.class, new gwm(context, false, this.k0, new b(this), new c(this), R$layout.albumsetpage_item_travel_year, 2)));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        int i;
        ResponsiveUIModel responsiveUIModel;
        Intrinsics.checkNotNullParameter(context, "context");
        l99.a aVar = new l99.a();
        aVar.f(S2());
        int integer = context.getResources().getInteger(R$integer.basebiz_travel_album_set_edge_columns_num);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.basebiz_travel_album_set_fragment_item_edge_width);
        if (ogj.l(context) && G4() && (responsiveUIModel = this.G0) != null) {
            dimensionPixelSize = responsiveUIModel.calculateGridWidth(integer);
        }
        aVar.d = dimensionPixelSize;
        aVar.e(context.getResources().getDimensionPixelSize(R$dimen.basebiz_travel_album_set_fragment_item_view_gap));
        if (!ogj.n(context)) {
            i = context.getResources().getInteger(R$integer.basebiz_travel_album_set_year_columns_num);
        } else if (G4()) {
            i = 3;
        } else {
            i = 2;
        }
        aVar.g(i);
        l99 a2 = aVar.a();
        a2.g.top = context.getResources().getDimension(R$dimen.base_album_set_fragment_item_view_horizontal_gap);
        return a2;
    }

    @Override // com.oplus.gallery.albumsetpage.travel.ui.BaseTravelChipAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Integer num;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            num = Integer.valueOf(arguments.getInt("year"));
        } else {
            num = null;
        }
        kg8.c("TravelYearAlbumSetFragment", 3, new a(num));
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            ListViewModel.setViewData$default(listViewModel, new TravelAlbumViewData(c2l.b.toString() + IOUtils.DIR_SEPARATOR_UNIX + num, 0, "/Travel/TravelYearAlbumSet", true, 0, 0, "", null, null, null, null, null, null, null, 16256, null), null, 2, null);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        super.l4(listViewModel);
        Context context = getContext();
        if (context != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(getResources().getDimension(com.oplus.gallery.albumsetpage.R$dimen.albumsetpage_travel_album_set_year_item_radius)));
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.d(K3().h)));
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(context.getColor(R$color.common_round_drawable_frame_stroke_color)));
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, R$attr.gColorPressBackground)));
            Boolean bool = Boolean.FALSE;
            styleData.put(StyleData.KEY_THUMB_LAYOUT_APPLY_BOTTOM_LEFT_CORNER_RADIUS, bool);
            styleData.put(StyleData.KEY_THUMB_LAYOUT_APPLY_BOTTOM_RIGHT_CORNER_RADIUS, bool);
            listViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
        }
    }
}
