package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.gallery.albumsetpage.R$drawable;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.allalbum.ui.f;
import com.oplus.gallery.albumsetpage.base.widget.HorizontalSpanLayoutManager;
import com.oplus.gallery.albumsetpage.base.widget.LinearItemGapDecoration;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetAdapter;
import com.oplus.gallery.albumsetpage.picked.viewmodel.PickedAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PickedGroupViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nPickedGroupViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedGroupViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/picked/PickedGroupViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,468:1\n1#2:469\n147#3,8:470\n29#4:478\n81#5:479\n*S KotlinDebug\n*F\n+ 1 PickedGroupViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/picked/PickedGroupViewDataBinding\n*L\n227#1:470,8\n276#1:478\n276#1:479\n*E\n"})
/* loaded from: classes8.dex */
public final class x5h extends gy1<v5h, BaseViewHolder<v5h>> {
    public final FragmentActivity c;
    public final BaseFragment d;
    public final Function0<ViewModelStoreOwner> e;
    public final Function0<LifecycleOwner> f;
    public final Function0<Integer> g;
    public final Function0<Unit> h;
    public m3h i;
    public final PickedAlbumSetViewModel j;
    public final Lazy k;
    public COUITextView l;
    public COUIRecyclerView m;
    public LinearItemGapDecoration n;
    public boolean o;
    public final y5h p;

    /* compiled from: PickedGroupViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreateViewHolder] on create view holder.";
        }
    }

    /* compiled from: PickedGroupViewDataBinding.kt */
    @SourceDebugExtension({"SMAP\nPickedGroupViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedGroupViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/picked/PickedGroupViewDataBinding$onCreateViewHolder$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,468:1\n262#2,2:469\n*S KotlinDebug\n*F\n+ 1 PickedGroupViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/picked/PickedGroupViewDataBinding$onCreateViewHolder$2\n*L\n175#1:469,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<List<j4h>, Unit> {
        final /* synthetic */ x5h this$0;

        /* compiled from: PickedGroupViewDataBinding.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ List<j4h> $list;
            final /* synthetic */ x5h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<j4h> list, x5h x5h) {
                super(0);
                this.$list = list;
                this.this$0 = x5h;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("onCreateViewHolder:observe size=");
                nd5.a(this.$list, sb, " isFirst=");
                sb.append(this.this$0.o);
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(x5h x5h) {
            super(1);
            this.this$0 = x5h;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<j4h> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<j4h> list) {
            if (list == null) {
                list = new ArrayList<>();
            }
            kg8.c("PickedGroupViewDataBinding", 3, new a(list, this.this$0));
            PickedAlbumSetAdapter pickedAlbumSetAdapter = (PickedAlbumSetAdapter) this.this$0.k.getValue();
            pickedAlbumSetAdapter.getClass();
            Intrinsics.checkNotNullParameter(list, "newAlbumList");
            pickedAlbumSetAdapter.d = list;
            pickedAlbumSetAdapter.notifyDataSetChanged();
            x5h x5h = this.this$0;
            if (x5h.o) {
                COUITextView cOUITextView = x5h.l;
                if (cOUITextView != null) {
                    cOUITextView.setVisibility(0);
                }
                this.this$0.o = false;
            }
        }
    }

    /* compiled from: PickedGroupViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ x5h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(x5h x5h) {
            super(0);
            this.this$0 = x5h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.i.f());
        }
    }

    /* compiled from: PickedGroupViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ COUIRecyclerView $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(COUIRecyclerView cOUIRecyclerView) {
            super(0);
            this.$this_apply = cOUIRecyclerView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$this_apply.getContext().getResources().getDimensionPixelSize(R$dimen.base_album_set_item_edge_margin));
        }
    }

    /* compiled from: PickedGroupViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ COUIRecyclerView $this_apply;
        final /* synthetic */ x5h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(x5h x5h, COUIRecyclerView cOUIRecyclerView) {
            super(0);
            this.this$0 = x5h;
            this.$this_apply = cOUIRecyclerView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            m3h m3h = this.this$0.i;
            Context context = this.$this_apply.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return Integer.valueOf(m3h.e(context));
        }
    }

    /* compiled from: PickedGroupViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f11983a;

        public f(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "function");
            this.f11983a = bVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f11983a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f11983a;
        }

        public final int hashCode() {
            return this.f11983a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f11983a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x5h(Context context, FragmentActivity fragmentActivity, BaseFragment baseFragment, f.j jVar, f.j jVar2, f.i iVar, f.a aVar) {
        super(context);
        m3h m3h;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jVar, "onStoreOwnerGet");
        Intrinsics.checkNotNullParameter(jVar2, "onLifecycleOwnerGet");
        Intrinsics.checkNotNullParameter(iVar, "onParentWidthGet");
        Intrinsics.checkNotNullParameter(aVar, "onItemClickBefore");
        this.c = fragmentActivity;
        this.d = baseFragment;
        this.e = jVar;
        this.f = jVar2;
        this.g = iVar;
        this.h = aVar;
        int intValue = iVar.invoke().intValue();
        if (ogj.q(intValue) < 600) {
            m3h = new wyk(intValue);
        } else if (ogj.q(intValue) < 840) {
            m3h = new k0d(intValue);
        } else {
            m3h = new fkb(intValue);
        }
        this.i = m3h;
        PickedAlbumSetViewModel pickedAlbumSetViewModel = (PickedAlbumSetViewModel) new ViewModelProvider(jVar.invoke()).get(PickedAlbumSetViewModel.class);
        k(pickedAlbumSetViewModel);
        this.j = pickedAlbumSetViewModel;
        this.k = LazyKt.lazy(new w5h(context, this));
        this.o = true;
        this.p = new y5h(this);
    }

    public static final void h(x5h x5h, String str, View view) {
        BaseFragment baseFragment;
        FragmentManager supportFragmentManager;
        int[] iArr;
        View view2;
        View rootView;
        BaseFragment baseFragment2 = x5h.d;
        if (baseFragment2 != null) {
            Fragment parentFragment = baseFragment2.getParentFragment();
            if (parentFragment instanceof BaseFragment) {
                baseFragment = (BaseFragment) parentFragment;
            } else {
                baseFragment = null;
            }
            if (baseFragment != null) {
                baseFragment.w2(baseFragment2.getResources().getConfiguration().orientation, baseFragment2.getResources().getConfiguration().screenWidthDp, baseFragment2.getResources().getConfiguration().screenHeightDp);
            }
            int[] iArr2 = new int[2];
            if (!(!baseFragment2.i2() || (view2 = baseFragment2.getView()) == null || (rootView = view2.getRootView()) == null)) {
                rootView.getLocationOnScreen(iArr2);
            }
            FragmentActivity fragmentActivity = x5h.c;
            if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                pkh pkh = new pkh(str);
                int i = R$id.base_fragment_container;
                int[] iArr3 = thj.n;
                Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
                uaa uaa = (uaa) fragmentActivity;
                Bundle bundle = new Bundle();
                if (view != null) {
                    SlotView slotView = (SlotView) view.findViewById(com.oplus.gallery.albumsetpage.R$id.image_album_set_cover);
                    Context context = x5h.f4837a;
                    iArr = iArr3;
                    s58.L(bundle, new TriggerViewRectGetter(view, iArr2, 0.0f, false, 12, null), s58.D(slotView, context.getResources().getDimension(com.oplus.gallery.albumsetpage.R$dimen.picked_album_set_gird_cover_corner_radius)), s58.v(slotView, context));
                } else {
                    iArr = iArr3;
                }
                i58.e(supportFragmentManager, 1, i, pkh, null, null, bundle, uaa, true, iArr, 0, 536);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1<v5h, BaseViewHolder<v5h>> c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder, int, com.oplus.aiunit.vision.uln] */
    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder<v5h> baseViewHolder, int i, v5h v5h) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "itemViewHolder");
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final BaseViewHolder<v5h> f(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        kg8.c("PickedGroupViewDataBinding", 3, a.INSTANCE);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.album_group_picked_item, viewGroup, false);
        this.l = (COUITextView) inflate.findViewById(com.oplus.gallery.albumsetpage.R$id.tv_title);
        this.m = (COUIRecyclerView) inflate.findViewById(com.oplus.gallery.albumsetpage.R$id.picked_album_set_recycler_view);
        PickedAlbumSetViewModel pickedAlbumSetViewModel = this.j;
        pickedAlbumSetViewModel.l.observe(this.f.invoke(), new f(new b(this)));
        COUIRecyclerView cOUIRecyclerView = this.m;
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setAdapter((PickedAlbumSetAdapter) this.k.getValue());
            boolean e2 = ResourceUtils.e(cOUIRecyclerView.getContext());
            m3h m3h = this.i;
            Context context = cOUIRecyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LinearItemGapDecoration linearItemGapDecoration = new LinearItemGapDecoration(m3h.e(context), cOUIRecyclerView.getContext().getResources().getDimensionPixelSize(com.oplus.gallery.albumsetpage.R$dimen.picked_album_set_item_edgwidth), e2);
            this.n = linearItemGapDecoration;
            cOUIRecyclerView.addItemDecoration(linearItemGapDecoration);
            Context context2 = cOUIRecyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            cOUIRecyclerView.setLayoutManager(new HorizontalSpanLayoutManager(context2, new c(this), new d(cOUIRecyclerView), new e(this, cOUIRecyclerView)));
        }
        Intrinsics.checkNotNullParameter("onCreate", "entrance");
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(pickedAlbumSetViewModel), Dispatchers.getIO(), null, new b4h(pickedAlbumSetViewModel, "onCreate", null), 2, null);
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(pickedAlbumSetViewModel), Dispatchers.getIO(), null, new a4h(pickedAlbumSetViewModel, "onCreate", null), 2, null);
        Job unused3 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(pickedAlbumSetViewModel), Dispatchers.getIO(), null, new y3h(pickedAlbumSetViewModel, "onCreate", null), 2, null);
        Intrinsics.checkNotNull(inflate);
        return new BaseViewHolder<>(inflate, this);
    }

    public final void i(String str, View view, Bundle bundle) {
        BaseFragment baseFragment;
        FragmentManager supportFragmentManager;
        View view2;
        View rootView;
        BaseFragment baseFragment2 = this.d;
        if (baseFragment2 != null) {
            Fragment parentFragment = baseFragment2.getParentFragment();
            if (parentFragment instanceof BaseFragment) {
                baseFragment = (BaseFragment) parentFragment;
            } else {
                baseFragment = null;
            }
            if (baseFragment != null) {
                baseFragment.w2(baseFragment2.getResources().getConfiguration().orientation, baseFragment2.getResources().getConfiguration().screenWidthDp, baseFragment2.getResources().getConfiguration().screenHeightDp);
            }
            int[] iArr = new int[2];
            if (!(!baseFragment2.i2() || (view2 = baseFragment2.getView()) == null || (rootView = view2.getRootView()) == null)) {
                rootView.getLocationOnScreen(iArr);
            }
            FragmentActivity fragmentActivity = this.c;
            if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                pkh pkh = new pkh(str);
                int d2 = e65.d(fragmentActivity);
                int[] iArr2 = thj.n;
                Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
                uaa uaa = (uaa) fragmentActivity;
                if (view != null) {
                    SlotView slotView = (SlotView) view.findViewById(com.oplus.gallery.albumsetpage.R$id.image_album_set_cover);
                    Context context = this.f4837a;
                    s58.L(bundle, new TriggerViewRectGetter(view, iArr, 0.0f, false, 12, null), s58.D(slotView, context.getResources().getDimension(com.oplus.gallery.albumsetpage.R$dimen.picked_album_set_gird_cover_corner_radius)), s58.v(slotView, context));
                }
                i58.e(supportFragmentManager, null, d2, pkh, null, null, bundle, uaa, true, iArr2, 0, 537);
            }
        }
    }

    public final void j() {
        m3h m3h;
        boolean z;
        int intValue = this.g.invoke().intValue();
        if (ogj.q(intValue) < 600) {
            m3h = new wyk(intValue);
        } else if (ogj.q(intValue) < 840) {
            m3h = new k0d(intValue);
        } else {
            m3h = new fkb(intValue);
        }
        this.i = m3h;
        COUIRecyclerView cOUIRecyclerView = this.m;
        Context context = this.f4837a;
        if (cOUIRecyclerView != null) {
            LinearItemGapDecoration linearItemGapDecoration = this.n;
            if (linearItemGapDecoration != null) {
                cOUIRecyclerView.removeItemDecoration(linearItemGapDecoration);
            }
            LinearItemGapDecoration linearItemGapDecoration2 = new LinearItemGapDecoration(this.i.e(context), context.getResources().getDimensionPixelSize(R$dimen.base_album_set_item_edge_margin), ResourceUtils.e(context));
            this.n = linearItemGapDecoration2;
            cOUIRecyclerView.addItemDecoration(linearItemGapDecoration2);
        }
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(com.oplus.gallery.albumsetpage.R$dimen.album_set_title_padding_horizontal);
        COUITextView cOUITextView = this.l;
        if (cOUITextView != null) {
            cOUITextView.setPaddingRelative(dimensionPixelOffset, cOUITextView.getPaddingTop(), dimensionPixelOffset, cOUITextView.getPaddingBottom());
        }
        StyleType styleType = StyleType.TYPE_THUMB_STYLE;
        PickedAlbumSetViewModel pickedAlbumSetViewModel = this.j;
        if (StyleData.getFloat$default(pickedAlbumSetViewModel.getStyle(styleType), StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null) == this.i.c(context)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            k(pickedAlbumSetViewModel);
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(pickedAlbumSetViewModel), pickedAlbumSetViewModel.getReloadTask(Dispatchers.INSTANCE), null, new e4h(pickedAlbumSetViewModel, null), 2, null);
        }
    }

    public final void k(PickedAlbumSetViewModel pickedAlbumSetViewModel) {
        Context context = this.f4837a;
        int dimension = (int) context.getResources().getDimension(com.oplus.gallery.albumsetpage.R$dimen.picked_album_set_item_width);
        StyleData styleData = new StyleData();
        styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
        styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.d(dimension)));
        styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(this.i.c(context)));
        styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(context.getResources().getDimension(com.oplus.gallery.albumsetpage.R$dimen.picked_album_set_round_drawable_frame_stroke_width)));
        styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(context.getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
        int i = R$attr.couiColorCardBackground;
        styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, i)));
        styleData.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getAttrColor(context, i)));
        StyleData copy = styleData.copy();
        copy.put(StyleData.KEY_THUMB_LAYOUT_GAP_BETWEEN_CHILD, Float.valueOf(context.getResources().getDimension(com.oplus.gallery.albumsetpage.R$dimen.picked_album_set_grid_child_thumbnail_rect_gap)));
        copy.put(StyleData.KEY_THUMB_LAYOUT_PADDING_BORDER, Float.valueOf(context.getResources().getDimension(com.oplus.gallery.albumsetpage.R$dimen.picked_album_set_grid_child_rect_padding)));
        copy.put(StyleData.KEY_THUMB_SIZE_WIDTH, Integer.valueOf(dimension));
        copy.put(StyleData.KEY_THUMB_SIZE_HEIGHT, Integer.valueOf(dimension));
        Drawable drawable = context.getResources().getDrawable(R$drawable.album_picked_person_pet_empty_status, context.getTheme());
        Resources resources = context.getResources();
        int i2 = com.oplus.gallery.albumsetpage.R$dimen.picked_album_set_gird_cover_corner_radius;
        copy.put(StyleData.KEY_THUMB_BACKGROUND_DEFAULT, new LayerDrawable(new Drawable[]{new ColorDrawable(COUIContextUtil.getAttrColor(context, i)), new InsetDrawable(drawable, resources.getDimensionPixelSize(i2))}));
        StyleData copy2 = styleData.copy();
        copy2.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 1);
        copy2.put(StyleData.KEY_THUMB_SIZE_TYPE, 8);
        int i3 = com.oplus.gallery.foundation.ui.R$attr.gColorPressBackground;
        copy2.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, i3)));
        copy2.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getAttrColor(context, i3)));
        Unit unit = Unit.INSTANCE;
        copy.put(StyleData.KEY_SUB_STYLE, copy2);
        StyleData copy3 = styleData.copy();
        copy3.put(StyleData.KEY_THUMB_LAYOUT_GAP_BETWEEN_CHILD, Float.valueOf(this.i.a(context)));
        copy3.put(StyleData.KEY_THUMB_LAYOUT_PADDING_BORDER, Float.valueOf(this.i.d(context)));
        copy3.put(StyleData.KEY_THUMB_SIZE_WIDTH, Integer.valueOf(dimension));
        copy3.put(StyleData.KEY_THUMB_SIZE_HEIGHT, Integer.valueOf(dimension));
        copy3.put(StyleData.KEY_THUMB_BACKGROUND_DEFAULT, new LayerDrawable(new Drawable[]{new ColorDrawable(COUIContextUtil.getAttrColor(context, i)), new InsetDrawable(context.getResources().getDrawable(R$drawable.album_picked_travel_empty_status, context.getTheme()), context.getResources().getDimensionPixelSize(i2))}));
        StyleData copy4 = styleData.copy();
        copy4.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.d(0)));
        copy4.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(context.getResources().getDimension(com.oplus.gallery.albumsetpage.R$dimen.picked_album_set_grid_child_thumbnail_corner_radius)));
        copy4.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(context, i3)));
        copy4.put(StyleData.KEY_THUMB_BACKGROUND, new ColorDrawable(COUIContextUtil.getAttrColor(context, i3)));
        copy3.put(StyleData.KEY_SUB_STYLE, copy4);
        StyleData copy5 = copy3.copy();
        copy5.put(StyleData.KEY_THUMB_BACKGROUND_DEFAULT, new LayerDrawable(new Drawable[]{new ColorDrawable(COUIContextUtil.getAttrColor(context, i)), new InsetDrawable(context.getResources().getDrawable(R$drawable.album_picked_memories_empty_status, context.getTheme()), context.getResources().getDimensionPixelSize(i2))}));
        StyleData copy6 = copy3.copy();
        copy6.put(StyleData.KEY_THUMB_BACKGROUND_DEFAULT, new LayerDrawable(new Drawable[]{new ColorDrawable(COUIContextUtil.getAttrColor(context, i)), new InsetDrawable(context.getResources().getDrawable(R$drawable.album_picked_label_empty_status, context.getTheme()), context.getResources().getDimensionPixelSize(i2))}));
        pickedAlbumSetViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
        pickedAlbumSetViewModel.addStyle(StyleType.TYPE_PICKED_PERSON_PET_THUMB_STYLE, copy);
        pickedAlbumSetViewModel.addStyle(StyleType.TYPE_PICKED_TRAVEL_THUMB_STYLE, copy3);
        pickedAlbumSetViewModel.addStyle(StyleType.TYPE_PICKED_MEMORIES_THUMB_STYLE, copy5);
        pickedAlbumSetViewModel.addStyle(StyleType.TYPE_PICKED_LABEL_THUMB_STYLE, copy6);
    }
}
