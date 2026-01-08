package com.oplus.gallery.explorepage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.ag7;
import com.oplus.aiunit.vision.bc3;
import com.oplus.aiunit.vision.bg7;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.cg7;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.dg7;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.eg7;
import com.oplus.aiunit.vision.fg7;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.gg7;
import com.oplus.aiunit.vision.ggl;
import com.oplus.aiunit.vision.gja;
import com.oplus.aiunit.vision.gnb;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.hg7;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.mf7;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.nf7;
import com.oplus.aiunit.vision.o5c;
import com.oplus.aiunit.vision.o79;
import com.oplus.aiunit.vision.ohm;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.sd3;
import com.oplus.aiunit.vision.sf7;
import com.oplus.aiunit.vision.sg7;
import com.oplus.aiunit.vision.tf7;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wj5;
import com.oplus.aiunit.vision.xf7;
import com.oplus.aiunit.vision.xna;
import com.oplus.aiunit.vision.yf7;
import com.oplus.aiunit.vision.z7c;
import com.oplus.aiunit.vision.zf7;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.PageLayoutDisabledAdjust;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.util.draganddrop.DropAlbumSetManager;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.explorepage.ExplorerTabFragment;
import com.oplus.gallery.explorepage.view.ExplorerCardLayout;
import com.oplus.gallery.explorepage.view.SingleLineLayout;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.support.toolbar.R$dimen;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: ExplorerTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/explorepage/ExplorerTabFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/gallery/basebiz/sidepane/a;", "Lcom/oplus/aiunit/vision/xna;", "<init>", "()V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nExplorerTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExplorerTabFragment.kt\ncom/oplus/gallery/explorepage/ExplorerTabFragment\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,953:1\n29#2:954\n81#3:955\n1#4:956\n*S KotlinDebug\n*F\n+ 1 ExplorerTabFragment.kt\ncom/oplus/gallery/explorepage/ExplorerTabFragment\n*L\n503#1:954\n503#1:955\n*E\n"})
/* loaded from: classes8.dex */
public final class ExplorerTabFragment extends TemplateFragment implements com.oplus.gallery.basebiz.sidepane.a, xna {
    public static final /* synthetic */ int q0 = 0;
    public COUIScrollView e0;
    public ExplorerViewModel f0;
    public ExplorerCardLayout g0;
    public ExplorerCardLayout h0;
    public ExplorerCardLayout i0;
    public gxc.a j0;
    public boolean k0;
    public Bitmap o0;
    public ConstraintLayout p0;
    public final String d0 = "explore_fragment";
    public final Lazy l0 = LazyKt.lazy(e.INSTANCE);
    public final Lazy m0 = LazyKt.lazy(new d(this));
    public final Lazy n0 = LazyKt.lazy(i.INSTANCE);

    /* compiled from: ExplorerTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Long> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return 100L;
        }
    }

    /* compiled from: ExplorerTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends n58 {
        public final /* synthetic */ ExplorerTabFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ExplorerTabFragment explorerTabFragment) {
            super(explorerTabFragment);
            this.b = explorerTabFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            ExplorerTabFragment explorerTabFragment = this.b;
            if (z) {
                explorerTabFragment.q(explorerTabFragment.h3());
                hma.d(explorerTabFragment.Z2(), explorerTabFragment.getContext(), explorerTabFragment.P);
            }
            int B = explorerTabFragment.B(true) + explorerTabFragment.getResources().getDimensionPixelSize(R$dimen.toolbar_min_height);
            int i2 = ExplorerTabFragment.q0;
            if (hma.k(explorerTabFragment.Z2())) {
                i = 0;
            } else {
                i = explorerTabFragment.getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.common_bottom_navigation_menu_height);
            }
            explorerTabFragment.I0(0, B, 0, i);
        }
    }

    /* compiled from: ExplorerTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "domestic and below OS12.1, initPersonAndLocation return";
        }
    }

    /* compiled from: ExplorerTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<LocationManager> {
        final /* synthetic */ ExplorerTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ExplorerTabFragment explorerTabFragment) {
            super(0);
            this.this$0 = explorerTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LocationManager invoke() {
            Context context = this.this$0.getContext();
            Object systemService = context != null ? context.getSystemService("location") : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
            return (LocationManager) systemService;
        }
    }

    /* compiled from: ExplorerTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<z7c> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final z7c invoke() {
            return new z7c();
        }
    }

    /* compiled from: ExplorerTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ExplorerViewModel $vm;
        final /* synthetic */ ExplorerTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ExplorerTabFragment explorerTabFragment, ExplorerViewModel explorerViewModel) {
            super(1);
            this.this$0 = explorerTabFragment;
            this.$vm = explorerViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            int i2;
            SingleLineLayout slSingleLine;
            SingleLineLayout slSingleLine2;
            ExplorerTabFragment explorerTabFragment = this.this$0;
            ExplorerViewModel explorerViewModel = this.$vm;
            int i3 = ExplorerTabFragment.q0;
            explorerTabFragment.D3(explorerViewModel);
            ExplorerCardLayout explorerCardLayout = this.this$0.h0;
            if (!(explorerCardLayout == null || (slSingleLine = explorerCardLayout.getSlSingleLine()) == null)) {
                int maxCount = slSingleLine.getMaxCount();
                ExplorerTabFragment explorerTabFragment2 = this.this$0;
                ExplorerViewModel explorerViewModel2 = this.$vm;
                ExplorerCardLayout explorerCardLayout2 = explorerTabFragment2.i0;
                if (!(explorerCardLayout2 == null || (slSingleLine2 = explorerCardLayout2.getSlSingleLine()) == null)) {
                    int maxCount2 = slSingleLine2.getMaxCount();
                    explorerViewModel2.n = maxCount;
                    explorerViewModel2.o = maxCount2;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(explorerViewModel2, null, null, new sg7(explorerViewModel2, null), 3, null);
                }
            }
            ExplorerTabFragment explorerTabFragment3 = this.this$0;
            int dimensionPixelSize = explorerTabFragment3.getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.base_album_set_fragment_item_view_horizontal_page_margin);
            int dimensionPixelSize2 = explorerTabFragment3.getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.base_album_set_fragment_item_view_title_end_margin);
            if (explorerTabFragment3.getContext() == null || !ResourceUtils.e(explorerTabFragment3.getContext())) {
                i2 = dimensionPixelSize2;
                dimensionPixelSize2 = dimensionPixelSize;
            } else {
                i2 = dimensionPixelSize;
            }
            ExplorerCardLayout explorerCardLayout3 = explorerTabFragment3.g0;
            if (explorerCardLayout3 != null) {
                zln.p(explorerCardLayout3.getSlSingleLine(), dimensionPixelSize, 0, dimensionPixelSize, 0, 10);
                zln.p(explorerCardLayout3.getTitleContainer(), dimensionPixelSize2, 0, i2, 0, 10);
            }
            ExplorerCardLayout explorerCardLayout4 = explorerTabFragment3.h0;
            if (explorerCardLayout4 != null) {
                zln.p(explorerCardLayout4.getSlSingleLine(), dimensionPixelSize, 0, dimensionPixelSize, 0, 10);
                zln.p(explorerCardLayout4.getTitleContainer(), dimensionPixelSize2, 0, i2, 0, 10);
            }
            ExplorerCardLayout explorerCardLayout5 = explorerTabFragment3.i0;
            if (explorerCardLayout5 != null) {
                zln.p(explorerCardLayout5.getSlSingleLine(), dimensionPixelSize, 0, dimensionPixelSize, 0, 10);
                zln.p(explorerCardLayout5.getTitleContainer(), dimensionPixelSize2, 0, i2, 0, 10);
            }
            gxc.a aVar = this.this$0.j0;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    /* compiled from: ExplorerTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ExplorerTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ExplorerTabFragment explorerTabFragment) {
            super(1);
            this.this$0 = explorerTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            SingleLineLayout slSingleLine;
            Sequence<View> children;
            ExplorerCardLayout explorerCardLayout = this.this$0.i0;
            if (!(explorerCardLayout == null || (slSingleLine = explorerCardLayout.getSlSingleLine()) == null || (children = ViewGroupKt.getChildren(slSingleLine)) == null)) {
                ExplorerTabFragment explorerTabFragment = this.this$0;
                for (View view : children) {
                    explorerTabFragment.E3(view);
                }
            }
        }
    }

    /* compiled from: ExplorerTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ ExplorerTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ExplorerTabFragment explorerTabFragment) {
            super(2);
            this.this$0 = explorerTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke(str, map);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Map<String, ? extends Object> map) {
            SingleLineLayout slSingleLine;
            SingleLineLayout slSingleLine2;
            Intrinsics.checkNotNullParameter(str, "result");
            if (Intrinsics.areEqual(str, "result_success")) {
                ExplorerTabFragment explorerTabFragment = this.this$0;
                ExplorerViewModel explorerViewModel = explorerTabFragment.f0;
                if (explorerViewModel != null) {
                    ExplorerCardLayout explorerCardLayout = explorerTabFragment.h0;
                    int i = 0;
                    int maxCount = (explorerCardLayout == null || (slSingleLine2 = explorerCardLayout.getSlSingleLine()) == null) ? 0 : slSingleLine2.getMaxCount();
                    ExplorerCardLayout explorerCardLayout2 = this.this$0.i0;
                    if (!(explorerCardLayout2 == null || (slSingleLine = explorerCardLayout2.getSlSingleLine()) == null)) {
                        i = slSingleLine.getMaxCount();
                    }
                    explorerViewModel.H(maxCount, i, "createAlbum", "memories_album_refresh");
                }
                fn0.c(null, null, String.valueOf(map != null ? map.get("album_name") : null), null, null, null, null, "create_memory", String.valueOf(map != null ? map.get("create_memory_image_count") : null), 635);
                this.this$0.j0 = null;
            }
        }
    }

    /* compiled from: ExplorerTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: ExplorerTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13920a;

        public j(zf7 zf7) {
            Intrinsics.checkNotNullParameter(zf7, "function");
            this.f13920a = zf7;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13920a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13920a;
        }

        public final int hashCode() {
            return this.f13920a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13920a.invoke(obj);
        }
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    public final z7c B3() {
        return (z7c) this.l0.getValue();
    }

    public final void C3(SingleLineLayout singleLineLayout, int i2) {
        if (i2 == 2 && ((Boolean) this.n0.getValue()).booleanValue()) {
            if (!csd.b(24)) {
                kg8.c("ExplorerTabFragment", 3, c.INSTANCE);
                return;
            }
            ConstraintLayout constraintLayout = this.p0;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(4);
            }
        }
        View inflate = LayoutInflater.from(singleLineLayout.getContext()).inflate(R$layout.main_explorer_album_set_item, (ViewGroup) singleLineLayout, false);
        ExplorerViewModel explorerViewModel = this.f0;
        if (explorerViewModel != null) {
            if (i2 == 0) {
                Intrinsics.checkNotNull(inflate);
                tf7 tf7 = explorerViewModel.q;
                tf7.f10322a.setValue(ggl.e(new ggl(explorerViewModel.getStyle(StyleType.TYPE_EXPLORE_PERSON_THUMB_STYLE)), null, new Drawable[0], 5));
                tf7.b.setValue(inflate.getResources().getString(R$string.main_face_album_set));
                new sf7(inflate).a(this, tf7);
            }
            if (i2 == 1) {
                Intrinsics.checkNotNull(inflate);
                tf7 tf72 = explorerViewModel.r;
                tf72.f10322a.setValue(ggl.e(new ggl(explorerViewModel.getStyle(StyleType.TYPE_EXPLORE_LOCATION_THUMB_STYLE)), null, new Drawable[0], 5));
                tf72.b.setValue(inflate.getResources().getString(R$string.main_location));
                new sf7(inflate).a(this, tf72);
            }
            if (i2 == 2) {
                Intrinsics.checkNotNull(inflate);
                ((TextView) inflate.findViewById(R$id.main_explorer_album_set_item_title_text)).setText(inflate.getResources().getString(R$string.main_map));
                ImageView imageView = (ImageView) inflate.findViewById(R$id.main_explorer_album_set_item_image);
                Intrinsics.checkNotNull(imageView);
                float dimension = getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_item_sub_cover_image_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(ColorStateList.valueOf(0));
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setStroke((int) getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width), getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null));
                imageView.setForeground(gradientDrawable);
                imageView.setOutlineProvider(new hg7(dimension));
                imageView.setClipToOutline(true);
                bt7.a(null, inflate, new COUIPressFeedbackHelper(imageView, 0));
                imageView.setImageResource(R$drawable.map_entrance);
                B3().b(this.p0, new yf7(this, imageView), LifecycleOwnerKt.getLifecycleScope(this));
                explorerViewModel.p.observe(this, new j(new zf7((ConstraintLayout) inflate.findViewById(R$id.main_explorer_album_set_layout), this, imageView)));
            }
        }
        singleLineLayout.addView(inflate);
    }

    public final void D3(ExplorerViewModel explorerViewModel) {
        int i2;
        Object obj;
        Resources.Theme theme;
        Resources.Theme theme2;
        SingleLineLayout slSingleLine;
        Context context = getContext();
        if (context != null) {
            ExplorerCardLayout explorerCardLayout = this.g0;
            if (explorerCardLayout == null || (slSingleLine = explorerCardLayout.getSlSingleLine()) == null) {
                i2 = 0;
            } else {
                i2 = (((k().f14055a.f14056a.intValue() - slSingleLine.getPaddingStart()) - slSingleLine.getPaddingEnd()) - ((slSingleLine.getMaxCount() - 1) * slSingleLine.getGap())) / slSingleLine.getMaxCount();
            }
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.d(i2)));
            Resources resources = getResources();
            int i3 = com.oplus.gallery.basebiz.R$dimen.base_album_item_sub_cover_image_corner_radius;
            styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(resources.getDimension(i3)));
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
            int i4 = R$attr.gColorPressBackground;
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, i4)));
            styleData.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getAttrColor(context, i4)));
            StyleData copy = styleData.copy();
            Resources resources2 = getResources();
            int i5 = com.oplus.gallery.basebiz.R$dimen.common_grid_drawable_child_rect_gap;
            copy.put(StyleData.KEY_THUMB_LAYOUT_GAP_BETWEEN_CHILD, Float.valueOf(resources2.getDimension(i5)));
            Resources resources3 = getResources();
            int i6 = com.oplus.gallery.basebiz.R$dimen.common_grid_drawable_child_rect_padding;
            copy.put(StyleData.KEY_THUMB_LAYOUT_PADDING_BORDER, Float.valueOf(resources3.getDimension(i6)));
            copy.put(StyleData.KEY_THUMB_SIZE_WIDTH, Integer.valueOf(i2));
            copy.put(StyleData.KEY_THUMB_SIZE_HEIGHT, Integer.valueOf(i2));
            Drawable[] drawableArr = new Drawable[2];
            drawableArr[0] = new ColorDrawable(COUIContextUtil.getAttrColor(getContext(), i4));
            Resources resources4 = getResources();
            int i7 = R$drawable.main_intelligence_label_pic_people;
            Context context2 = getContext();
            if (context2 != null) {
                Resources.Theme theme3 = context2.getTheme();
                obj = StyleData.KEY_THUMB_SIZE_WIDTH;
                theme = theme3;
            } else {
                obj = StyleData.KEY_THUMB_SIZE_WIDTH;
                theme = null;
            }
            drawableArr[1] = new InsetDrawable(resources4.getDrawable(i7, theme), getResources().getDimensionPixelSize(i3));
            copy.put(StyleData.KEY_THUMB_BACKGROUND_DEFAULT, new LayerDrawable(drawableArr));
            StyleData copy2 = styleData.copy();
            copy2.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 1);
            copy2.put(StyleData.KEY_THUMB_SIZE_TYPE, 8);
            Unit unit = Unit.INSTANCE;
            copy.put(StyleData.KEY_SUB_STYLE, copy2);
            StyleData copy3 = styleData.copy();
            copy3.put(StyleData.KEY_THUMB_LAYOUT_GAP_BETWEEN_CHILD, Float.valueOf(getResources().getDimension(i5)));
            copy3.put(StyleData.KEY_THUMB_LAYOUT_PADDING_BORDER, Float.valueOf(getResources().getDimension(i6)));
            copy3.put(obj, Integer.valueOf(i2));
            copy3.put(StyleData.KEY_THUMB_SIZE_HEIGHT, Integer.valueOf(i2));
            Drawable[] drawableArr2 = new Drawable[2];
            drawableArr2[0] = new ColorDrawable(COUIContextUtil.getAttrColor(getContext(), i4));
            Resources resources5 = getResources();
            int i8 = R$drawable.main_intelligence_label_pic_location;
            Context context3 = getContext();
            if (context3 != null) {
                theme2 = context3.getTheme();
            } else {
                theme2 = null;
            }
            drawableArr2[1] = new InsetDrawable(resources5.getDrawable(i8, theme2), getResources().getDimensionPixelSize(i3));
            copy3.put(StyleData.KEY_THUMB_BACKGROUND_DEFAULT, new LayerDrawable(drawableArr2));
            StyleData copy4 = styleData.copy();
            copy4.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(getResources().getDimension(i3)));
            copy3.put(StyleData.KEY_SUB_STYLE, copy4);
            explorerViewModel.addStyle(StyleType.TYPE_EXPLORE_PERSON_THUMB_STYLE, copy);
            explorerViewModel.addStyle(StyleType.TYPE_EXPLORE_LOCATION_THUMB_STYLE, copy3);
            explorerViewModel.addStyle(StyleType.TYPE_EXPLORE_LABEL_THUMB_STYLE, styleData);
            StyleType styleType = StyleType.TYPE_EXPLORE_MEMORY_THUMB_STYLE;
            StyleData copy5 = styleData.copy();
            copy5.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            copy5.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.b()));
            copy5.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.main_memories_album_fragment_cover_image_corner_radius)));
            explorerViewModel.addStyle(styleType, copy5);
        }
    }

    public final void E3(View view) {
        int i2;
        float f2;
        StyleData style;
        ImageView imageView = (ImageView) view.findViewById(R$id.main_explorer_album_set_item_image);
        if (imageView != null) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.toolbar_min_height);
            int B = B(true);
            int intValue = k().b.f14056a.intValue();
            float dimension = getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_memory_album_vertical_gap);
            if (hma.k(Z2())) {
                i2 = 0;
            } else {
                i2 = R2();
            }
            int i3 = (int) ((((float) ((intValue - B) - dimensionPixelSize)) - (dimension * ((float) 2))) - ((float) i2));
            kg8.e("ExplorerTabFragment", "updateMemoriesItemHeight: memories max height: " + i3, null);
            imageView.setMaxHeight(i3);
            Drawable drawable = imageView.getResources().getDrawable(R$drawable.main_memories_album_set_cover_foreground, imageView.getContext().getTheme());
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            ExplorerViewModel explorerViewModel = this.f0;
            if (explorerViewModel == null || (style = explorerViewModel.getStyle(StyleType.TYPE_EXPLORE_MEMORY_THUMB_STYLE)) == null) {
                f2 = 0.0f;
            } else {
                f2 = StyleData.getFloat$default(style, StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null);
            }
            imageView.setForeground(e93.e(drawable, null, 0.0f, f2, 0.0f, 0, null, 59));
        }
    }

    @Override // com.oplus.aiunit.vision.xna
    public final ViewGroup F1() {
        return null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean F2() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    @Override // com.oplus.aiunit.vision.taa
    public final boolean I1() {
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        View view2;
        int i2;
        SingleLineLayout slSingleLine;
        SingleLineLayout slSingleLine2;
        nf7 nf7;
        nf7 nf72;
        SingleLineLayout slSingleLine3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.f0 = (ExplorerViewModel) new ViewModelProvider(this).get(ExplorerViewModel.class);
        this.e0 = (COUIScrollView) view.findViewById(R$id.explorer_scroll_view);
        this.p0 = (ConstraintLayout) view.findViewById(R$id.map_layout);
        COUIScrollView cOUIScrollView = this.e0;
        if (cOUIScrollView != null) {
            this.g0 = (ExplorerCardLayout) cOUIScrollView.findViewById(R$id.explorer_person_location_container);
            this.h0 = (ExplorerCardLayout) cOUIScrollView.findViewById(R$id.explorer_label_container);
            this.i0 = (ExplorerCardLayout) cOUIScrollView.findViewById(R$id.explorer_memories_container);
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R$id.explorer_container);
        qi8.d("initPersonAndLocation");
        ExplorerCardLayout explorerCardLayout = this.g0;
        int i3 = 0;
        if (!(explorerCardLayout == null || (slSingleLine3 = explorerCardLayout.getSlSingleLine()) == null)) {
            C3(slSingleLine3, 0);
            C3(slSingleLine3, 1);
            C3(slSingleLine3, 2);
            slSingleLine3.setOnItemClick(new gg7(this));
        }
        qi8.g();
        qi8.d("initLabelContainer");
        ExplorerCardLayout explorerCardLayout2 = this.h0;
        if (explorerCardLayout2 != null) {
            explorerCardLayout2.getTvRightTitle().setOnClickListener(new xf7(this, 0));
            explorerCardLayout2.getSlSingleLine().setOnItemClick(new ag7(this, explorerCardLayout2));
            mf7 mf7 = new mf7(explorerCardLayout2, bg7.INSTANCE, new cg7(explorerCardLayout2));
            ExplorerViewModel explorerViewModel = this.f0;
            if (!(explorerViewModel == null || (nf72 = explorerViewModel.s) == null)) {
                mf7.a(this, nf72);
            }
        }
        qi8.g();
        qi8.d("initMemoriesContainer");
        ExplorerCardLayout explorerCardLayout3 = this.i0;
        if (explorerCardLayout3 != null) {
            explorerCardLayout3.getTvRightTitle().setOnClickListener(new sd3(this, 1));
            explorerCardLayout3.getSlSingleLine().setOnItemClick(new dg7(this));
            mf7 mf72 = new mf7(explorerCardLayout3, new eg7(this), fg7.INSTANCE);
            ExplorerViewModel explorerViewModel2 = this.f0;
            if (!(explorerViewModel2 == null || (nf7 = explorerViewModel2.t) == null)) {
                mf72.a(this, nf7);
            }
        }
        qi8.g();
        ExplorerViewModel explorerViewModel3 = this.f0;
        if (explorerViewModel3 != null) {
            D3(explorerViewModel3);
            ExplorerCardLayout explorerCardLayout4 = this.h0;
            if (explorerCardLayout4 == null || (slSingleLine2 = explorerCardLayout4.getSlSingleLine()) == null) {
                i2 = 0;
            } else {
                i2 = slSingleLine2.getMaxCount();
            }
            ExplorerCardLayout explorerCardLayout5 = this.i0;
            if (!(explorerCardLayout5 == null || (slSingleLine = explorerCardLayout5.getSlSingleLine()) == null)) {
                i3 = slSingleLine.getMaxCount();
            }
            explorerViewModel3.H(i2, i3, "onCreate", null);
        }
        COUIScrollView cOUIScrollView2 = this.e0;
        if (cOUIScrollView2 != null) {
            cOUIScrollView2.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.uf7
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view3, int i4, int i5, int i6, int i7) {
                    int i8 = ExplorerTabFragment.q0;
                    ExplorerTabFragment explorerTabFragment = ExplorerTabFragment.this;
                    Intrinsics.checkNotNullParameter(explorerTabFragment, "this$0");
                    TemplateFragment.a aVar = explorerTabFragment.T;
                    if (aVar != null) {
                        aVar.V(i5);
                    }
                    TemplateFragment.I2(explorerTabFragment, i5, false, true, 10);
                }
            });
        }
        fma Z2 = Z2();
        if (!(Z2 == null || !g3() || (view2 = this.v) == null)) {
            new PageLayoutDisabledAdjust(this, Z2, a.INSTANCE).v(view2);
        }
        List<String> list = zu5.f13140a;
        View view3 = this.v;
        if (view3 != null) {
            new DropAlbumSetManager(this).f(view3);
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_album_tips;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.explore_main_fragment_layout;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        ExplorerViewModel explorerViewModel = this.f0;
        if (explorerViewModel != null) {
            com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new f(this, explorerViewModel));
        }
        g gVar = new g(this);
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(gVar, "block");
        AppUiResponder.c<Integer> cVar = bVar.b;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(gVar, "block");
        if (!cVar.b()) {
            cVar = null;
        }
        if (cVar != null) {
            gVar.invoke((g) cVar.f14056a);
        }
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        ExplorerCardLayout explorerCardLayout;
        SingleLineLayout slSingleLine;
        Sequence<View> children;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState2, "oldState");
        if (!(sidePaneState.isVisible() == sidePaneState2.isVisible() || (explorerCardLayout = this.i0) == null || (slSingleLine = explorerCardLayout.getSlSingleLine()) == null || (children = ViewGroupKt.getChildren(slSingleLine)) == null)) {
            for (View view : children) {
                E3(view);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        throw null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        Intrinsics.areEqual(str, "2006002");
        return "recommend_page";
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean g3() {
        return hma.j(Z2());
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new b(this);
    }

    @Override // com.oplus.aiunit.vision.xna
    public final boolean j1() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.xna
    public final String l0(String str) {
        return "";
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.c6a
    public final void m0() {
        COUIScrollView cOUIScrollView = this.e0;
        if (cOUIScrollView != null) {
            cOUIScrollView.smoothCOUIScrollTo(0, 0);
        }
    }

    @Override // com.oplus.aiunit.vision.xna
    public final int m1(String str) {
        return -1;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void m3(gnb gnb, wj5 wj5, ArrayList arrayList) {
        Drawable overflowIcon;
        Intrinsics.checkNotNullParameter(gnb, "lightNightDriver");
        Intrinsics.checkNotNullParameter(wj5, "directionAnimDriver");
        Intrinsics.checkNotNullParameter(arrayList, "elementList");
        super.m3(gnb, wj5, arrayList);
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null && (overflowIcon = cOUIToolbar.getOverflowIcon()) != null) {
            ohm ohm = new ohm(overflowIcon, (gja) gnb, false, 12);
            ohm.f();
            arrayList.add(ohm);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        throw null;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        ExplorerViewModel explorerViewModel = this.f0;
        if (explorerViewModel != null) {
            D3(explorerViewModel);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z7c B3 = B3();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        B3.getClass();
        Intrinsics.checkNotNullParameter(requireContext, "context");
        B3.a(requireContext);
        IMapAbility iMapAbility = B3.f12872a;
        if (iMapAbility != null) {
            iMapAbility.u4(requireContext);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            menu.clear();
            menuInflater.inflate(R$menu.main_explorer_menu, menu);
            COUIScrollView cOUIScrollView = this.e0;
            if (cOUIScrollView != null) {
                TemplateFragment.I2(this, cOUIScrollView.getScrollY(), true, false, 8);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.o0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.j0 = null;
        this.k0 = false;
        B3().c();
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        TrackCallerEntry trackCallerEntry = new TrackCallerEntry(this.d0, null, null, null, null, 30, null);
        int itemId = menuItem.getItemId();
        if (itemId == R$id.main_tab_settings) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                o79 o79 = new o79();
                o79.e(activity);
                o79.f8198a = trackCallerEntry;
                jxc.f(13, o79.a(), null, 12);
            }
        } else if (itemId != R$id.explorer_create_album) {
            kim.h(menuItem.getTitle());
        } else if (!bc3.a()) {
            return true;
        } else {
            this.j0 = new gxc.a();
            o5c o5c = new o5c();
            Intrinsics.checkNotNullParameter(this, "fragment");
            o5c.d = new WeakReference<>(this);
            o5c.c(this.j0);
            o5c.f8198a = trackCallerEntry;
            jxc.f(9, o5c.a(), new h(this), 8);
        }
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        int i2;
        SingleLineLayout slSingleLine;
        SingleLineLayout slSingleLine2;
        super.onResume();
        setHasOptionsMenu(true);
        TemplateFragment.a aVar = this.T;
        if (aVar != null) {
            aVar.x(true);
            COUIScrollView cOUIScrollView = this.e0;
            if (cOUIScrollView != null) {
                aVar.V(cOUIScrollView.getScrollY());
            }
        }
        ExplorerViewModel explorerViewModel = this.f0;
        if (explorerViewModel != null) {
            ExplorerCardLayout explorerCardLayout = this.h0;
            int i3 = 0;
            if (explorerCardLayout == null || (slSingleLine2 = explorerCardLayout.getSlSingleLine()) == null) {
                i2 = 0;
            } else {
                i2 = slSingleLine2.getMaxCount();
            }
            ExplorerCardLayout explorerCardLayout2 = this.i0;
            if (!(explorerCardLayout2 == null || (slSingleLine = explorerCardLayout2.getSlSingleLine()) == null)) {
                i3 = slSingleLine.getMaxCount();
            }
            explorerViewModel.H(i2, i3, "onResume", null);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        c2().h(new BaseFragment.a());
        B3().e();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    public final void onStatusBarClicked() {
        COUIScrollView cOUIScrollView = this.e0;
        if (cOUIScrollView != null) {
            cOUIScrollView.smoothCOUIScrollTo(0, 0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        B3().d();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.taa
    public final boolean u() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.xna
    @ColorRes
    public final int v() {
        return R$color.base_blur_button_color_bottom_tab;
    }

    @Override // com.oplus.aiunit.vision.xna
    public final String x0(String str) {
        return "";
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void D() {
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void J() {
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final com.oplus.gallery.basebiz.sidepane.a K2() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void n() {
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i2) {
    }
}
