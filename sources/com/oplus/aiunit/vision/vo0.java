package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: AllAlbumSetViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class vo0 extends lm0 {
    public final Lazy r;
    public final Lazy s;

    /* compiled from: AllAlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Drawable> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.$context.getResources().getDrawable(R$drawable.base_icon_albumfavorite_small, null);
        }
    }

    /* compiled from: AllAlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Drawable> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.$context.getResources().getDrawable(R$drawable.common_share_album_mark, null);
        }
    }

    public /* synthetic */ vo0(Context context, ListViewModel listViewModel, Function0 function0, Function0 function02) {
        this(context, true, listViewModel, function0, function02);
    }

    @Override // com.oplus.aiunit.vision.lm0
    public final void C(AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        if (Intrinsics.areEqual(albumViewData.getModelType(), "/Local/FavoritesAlbum")) {
            SlotView slotView = this.l;
            if (slotView != null) {
                slotView.setShowRightTopMarkIcon(true);
                Object value = this.r.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                slotView.setRightTopMarkIconDrawable((Drawable) value);
                return;
            }
            return;
        }
        SlotView slotView2 = this.l;
        if (slotView2 != null) {
            slotView2.setShowRightTopMarkIcon(false);
        }
    }

    @Override // com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new vo0(context, this.g, this.f, this.h, this.i);
    }

    @Override // com.oplus.aiunit.vision.bob
    public final void l() {
        AlbumViewData albumViewData;
        boolean z;
        float f;
        Object tag = i().getTag();
        if (tag instanceof AlbumViewData) {
            albumViewData = (AlbumViewData) tag;
        } else {
            albumViewData = null;
        }
        if (albumViewData != null) {
            boolean z2 = false;
            if (Intrinsics.areEqual(albumViewData.getModelType(), "/Shared/SharedAlbumSet") || Intrinsics.areEqual(albumViewData.getModelType(), "/Local/OtherAlbumSet")) {
                z = true;
            } else {
                z = false;
            }
            View i = i();
            if (!rmn.b(h()) || !z) {
                z2 = true;
            }
            i.setEnabled(z2);
            View i2 = i();
            if (!rmn.b(h()) || !z) {
                f = 1.0f;
            } else {
                f = 0.3f;
            }
            i2.setAlpha(f);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.graphics.drawable.Drawable, com.oplus.aiunit.vision.uln] */
    @Override // com.oplus.aiunit.vision.ch0
    public final Drawable q(Drawable drawable, AlbumViewData albumViewData) {
        k99 k99;
        int i;
        AlbumViewData albumViewData2 = albumViewData;
        Intrinsics.checkNotNullParameter(albumViewData2, "viewData");
        String modelType = albumViewData2.getModelType();
        if (Intrinsics.areEqual(modelType, "/Local/OtherAlbumSet")) {
            Pair<Integer, Integer> z = z();
            int intValue = z.component1().intValue();
            int intValue2 = z.component2().intValue();
            int i2 = intValue * intValue2;
            Intrinsics.checkNotNullParameter(albumViewData2, "viewData");
            int coerceAtLeast = RangesKt.coerceAtLeast(albumViewData2.getTotalCount() - i2, 0);
            if (coerceAtLeast > 0) {
                k99 = w(new rvl("+" + xxb.b(Integer.valueOf(coerceAtLeast)), this.f4837a.getResources().getDimension(R$dimen.base_grid_drawable_addition_text_size), -1), intValue, intValue2, i2 - 1);
            }
            k99 = null;
        } else {
            if (Intrinsics.areEqual(modelType, "/Shared/SharedAlbumSet")) {
                Pair<Integer, Integer> z2 = z();
                int intValue3 = z2.component1().intValue();
                int intValue4 = z2.component2().intValue();
                int i3 = intValue3 * intValue4;
                Intrinsics.checkNotNullParameter(albumViewData2, "viewData");
                if (albumViewData2.getTotalCount() <= i3) {
                    if (albumViewData2.getTotalCount() > 0) {
                        i3 = albumViewData2.getTotalCount();
                    } else {
                        i = 0;
                        Object value = this.s.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        k99 = w((Drawable) value, intValue3, intValue4, i);
                    }
                }
                i = i3 - 1;
                Object value = this.s.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                k99 = w((Drawable) value, intValue3, intValue4, i);
            }
            k99 = null;
        }
        if (k99 != null) {
            return new LayerDrawable(new Drawable[]{drawable, k99});
        }
        Intrinsics.checkNotNullParameter(albumViewData2, "viewData");
        return drawable;
    }

    @Override // com.oplus.aiunit.vision.lm0
    public final bob v(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new vo0(context, this.g, this.f, this.h, this.i);
    }

    @Override // com.oplus.aiunit.vision.lm0
    public final String y(AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        if (Intrinsics.areEqual(albumViewData.getModelType(), "/Local/OtherAlbumSet") || Intrinsics.areEqual(albumViewData.getModelType(), "/Shared/SharedAlbumSet")) {
            return albumViewData.getSubTitle();
        }
        return super.y(albumViewData);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vo0(Context context, boolean z, ina ina, Function0<Boolean> function0, Function0<Boolean> function02) {
        super(context, z, ina, function0, function02, 0, 32);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "isMaskVisibleGet");
        Intrinsics.checkNotNullParameter(function02, "checkboxAnimEnableGet");
        this.r = LazyKt.lazy(new a(context));
        this.s = LazyKt.lazy(new b(context));
    }
}
