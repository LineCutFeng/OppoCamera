package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.graphics.ColorUtils;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.bottomnavigation.COUINavigationMenuView;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.material.navigation.NavigationBarItemView;
import com.coui.appcompat.material.navigation.NavigationBarMenuView;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.COUISubMenuClickListener;
import com.coui.appcompat.poplist.PopupListItem;
import com.google.android.material.R;
import com.oplus.aiunit.vision.kyg;
import com.oplus.aiunit.vision.wcg;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photo_page.R$color;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.h;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageAnimationEvent;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.support.bottomnavigation.R$dimen;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoBottomMenuDecoration.kt */
@ExperimentalUnsignedTypes
@SourceDebugExtension({"SMAP\nPhotoBottomMenuDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBottomMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoBottomMenuDecoration\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 6 Menu.kt\nandroidx/core/view/MenuKt\n+ 7 View.kt\nandroidx/core/view/ViewKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n*L\n1#1,1025:1\n215#2,2:1026\n45#3,4:1028\n1549#4:1032\n1620#4,3:1033\n36#5:1036\n56#6,4:1037\n162#7,8:1041\n84#7:1049\n1#8:1050\n1#8:1053\n72#9,2:1051\n*S KotlinDebug\n*F\n+ 1 PhotoBottomMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoBottomMenuDecoration\n*L\n416#1:1026,2\n470#1:1028,4\n553#1:1032\n553#1:1033,3\n589#1:1036\n645#1:1037,4\n671#1:1041,8\n806#1:1049\n952#1:1053\n952#1:1051,2\n*E\n"})
/* loaded from: classes9.dex */
public final class y6f implements dia {
    public static final int D = R$id.view_icon_tip;
    public Integer A;

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f12427a;
    public final v6f b;
    public final kia c;
    public final Function1<Integer, Unit> d;
    public final k9g e;
    public BottomNavigationView f;
    public qxc i;
    public COUIPopupListWindow j;
    public View q;
    public twc r;
    public COUISpringForce s;
    public COUISpringAnimation t;
    public Boolean y;
    public boolean z;
    public final kyg g = new kyg(R$id.action_more);
    public final HashMap<Integer, com.oplus.gallery.photo_page.viewmodel.menucontrol.a> h = new HashMap<>();
    public final ConcurrentHashMap k = new ConcurrentHashMap();
    public final gyi<Integer, Integer> l = new gyi<>(new a7f(this));
    public final gyi<Integer, ColorStateList> m = new gyi<>(new b7f(this));
    public final ConcurrentHashMap<Integer, ImageView> n = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, EffectiveAnimationView> o = new ConcurrentHashMap<>();
    public int p = -1;
    public final Lazy u = LazyKt.lazy(new i7f(this));
    public final Lazy v = LazyKt.lazy(new h7f(this));
    public boolean w = true;
    public final ArrayList x = new ArrayList();
    public final Lazy B = LazyKt.lazy(e7f.INSTANCE);
    public final LinkedHashMap C = new LinkedHashMap();

    /* compiled from: PhotoBottomMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12428a;

        static {
            int[] iArr = new int[PhotoPageAnimationEvent.values().length];
            try {
                iArr[PhotoPageAnimationEvent.ANIMATION_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPageAnimationEvent.ANIMATION_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12428a = iArr;
        }
    }

    /* compiled from: PhotoBottomMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function2<Integer, oa1<Drawable>, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, oa1<Drawable> oa1) {
            invoke(num, oa1);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num, oa1<Drawable> oa1) {
            Intrinsics.checkNotNullParameter(num, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(oa1, "asyncObj");
            oa1.a();
        }
    }

    /* compiled from: PhotoBottomMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBottomMenuItemClicked] item clicked, but canItemClick is false";
        }
    }

    /* compiled from: PhotoBottomMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $newHeight;
        final /* synthetic */ y6f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, y6f y6f) {
            super(0);
            this.$newHeight = i;
            this.this$0 = y6f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBottomMenuLayout] newHeight:" + this.$newHeight + ", currentBottomMenuHeight:" + this.this$0.p;
        }
    }

    /* compiled from: PhotoBottomMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function2<Integer, PopupListItem, Unit> {
        final /* synthetic */ kyg.b $subMenu;
        final /* synthetic */ y6f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(y6f y6f, kyg.b bVar) {
            super(2);
            this.this$0 = y6f;
            this.$subMenu = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, PopupListItem popupListItem) {
            invoke(num.intValue(), popupListItem);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, PopupListItem popupListItem) {
            Intrinsics.checkNotNullParameter(popupListItem, "<anonymous parameter 1>");
            this.this$0.d.invoke(Integer.valueOf(this.$subMenu.b.get(i).f6539a));
            COUIPopupListWindow cOUIPopupListWindow = this.this$0.j;
            if (cOUIPopupListWindow != null) {
                cOUIPopupListWindow.dismiss();
            }
        }
    }

    /* compiled from: PhotoBottomMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMenuIconDrawable] drawableResId ID_NULL ";
        }
    }

    /* compiled from: PhotoBottomMenuDecoration.kt */
    @SourceDebugExtension({"SMAP\nPhotoBottomMenuDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBottomMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoBottomMenuDecoration$updateMenuIconDrawable$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1025:1\n1#2:1026\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ int $drawableResId;
        final /* synthetic */ MenuItem $menuItem;
        final /* synthetic */ y6f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(y6f y6f, MenuItem menuItem, int i) {
            super(1);
            this.this$0 = y6f;
            this.$menuItem = menuItem;
            this.$drawableResId = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            invoke(drawable);
            return Unit.INSTANCE;
        }

        public final void invoke(Drawable drawable) {
            this.this$0.C.remove(Integer.valueOf(this.$menuItem.getItemId()));
            EffectiveAnimationView effectiveAnimationView = this.this$0.o.get(Integer.valueOf(this.$menuItem.getItemId()));
            if (effectiveAnimationView != null) {
                ViewParent parent = effectiveAnimationView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(effectiveAnimationView);
                }
                effectiveAnimationView.removeAllAnimatorListeners();
            }
            if (drawable == null || this.$menuItem.setIcon(drawable) == null) {
                this.$menuItem.setIcon(this.$drawableResId);
            }
        }
    }

    public y6f(cla cla, v6f v6f, kia kia, wcg.a aVar, k9g k9g) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        Intrinsics.checkNotNullParameter(v6f, "photoBottomMenu");
        Intrinsics.checkNotNullParameter(kia, "textTips");
        Intrinsics.checkNotNullParameter(aVar, "onItemClicked");
        Intrinsics.checkNotNullParameter(k9g, "photoMenuExecutor");
        this.f12427a = cla;
        this.b = v6f;
        this.c = kia;
        this.d = aVar;
        this.e = k9g;
        this.r = ((PhotoViewModel) cla.B0()).S().f.b.getValue().c;
        v6f.a(this);
    }

    public static final COUIPopupListWindow h(Context context) {
        COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(context);
        cOUIPopupListWindow.setUseBackgroundBlur(true);
        cOUIPopupListWindow.setDismissTouchOutside(true);
        cOUIPopupListWindow.setDismissWhenWindowSizeChange(false);
        cOUIPopupListWindow.setWindowLayoutType(1002);
        cOUIPopupListWindow.getListView().setVerticalScrollBarEnabled(true);
        return cOUIPopupListWindow;
    }

    @Override // com.oplus.aiunit.vision.dia
    public final void a() {
        this.h.clear();
        this.k.clear();
        ConcurrentHashMap<Integer, EffectiveAnimationView> concurrentHashMap = this.o;
        for (Map.Entry<Integer, EffectiveAnimationView> entry : concurrentHashMap.entrySet()) {
            entry.getValue().cancelAnimation();
            entry.getValue().removeAllAnimatorListeners();
        }
        concurrentHashMap.clear();
        this.n.clear();
        this.l.b.clear();
        this.m.b.clear();
        LinkedHashMap linkedHashMap = this.C;
        linkedHashMap.forEach(new BiConsumer(b.INSTANCE) { // from class: com.oplus.aiunit.vision.w6f

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function2 f11583a;

            {
                this.f11583a = r1;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Function2 function2 = this.f11583a;
                Intrinsics.checkNotNullParameter(function2, "$tmp0");
                function2.invoke(obj, obj2);
            }
        });
        linkedHashMap.clear();
        this.x.clear();
        COUISpringAnimation cOUISpringAnimation = this.t;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
    }

    @Override // com.oplus.aiunit.vision.dia
    @SuppressLint({"RestrictedApi"})
    public final void b(View view) {
        int i;
        BottomNavigationView bottomNavigationView;
        COUINavigationView cOUINavigationView;
        COUINavigationMenuView cOUINavigationMenuView;
        NavigationBarMenuView navigationBarMenuView;
        ViewGroup.LayoutParams layoutParams;
        boolean z;
        PhotoReactiveFoldViewModel.FoldStatus foldStatus;
        Intrinsics.checkNotNullParameter(view, "bottomMenu");
        cla<PhotoFragment, PhotoViewModel> cla = this.f12427a;
        PhotoReactiveFoldViewModel W = cla.B0().W();
        if (((Boolean) W.f.getValue()).booleanValue()) {
            PhotoReactiveFoldViewModel.b value = W.d.getValue();
            if (value == null || (foldStatus = value.b) == null || !foldStatus.isOpened()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return;
            }
        }
        if (cla.w1().D3() || cla.w1().o1()) {
            i = cla.w1().i1(true);
        } else {
            i = 0;
        }
        int intValue = ((Number) this.u.getValue()).intValue() + i;
        bd2.f(cla.B0().L().S, Integer.valueOf(intValue));
        kg8.c("PhotoBottomMenuDecoration", 3, new d(intValue, this));
        if ((intValue != this.p || view.getHeight() == 0) && (layoutParams = view.getLayoutParams()) != null) {
            this.p = intValue;
            layoutParams.height = intValue;
            view.setLayoutParams(layoutParams);
        }
        FrameLayout.LayoutParams layoutParams2 = null;
        if (view instanceof BottomNavigationView) {
            bottomNavigationView = (BottomNavigationView) view;
        } else {
            bottomNavigationView = null;
        }
        if (bottomNavigationView != null) {
            MenuView menuView = bottomNavigationView.getMenuView();
            if (menuView instanceof NavigationBarMenuView) {
                navigationBarMenuView = (NavigationBarMenuView) menuView;
            } else {
                navigationBarMenuView = null;
            }
            if (navigationBarMenuView != null) {
                Menu menu = bottomNavigationView.getMenu();
                Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
                int size = menu.size();
                for (int i2 = 0; i2 < size; i2++) {
                    NavigationBarItemView findItemView = navigationBarMenuView.findItemView(menu.getItem(i2).getItemId());
                    if (findItemView != null) {
                        findItemView.findViewById(R.id.navigation_bar_item_labels_group).setVisibility(8);
                        int intValue2 = ((Number) this.v.getValue()).intValue() - navigationBarMenuView.getContext().getResources().getDimensionPixelSize(R$dimen.coui_navigation_icon_margin_top);
                        View findViewById = findItemView.findViewById(R.id.navigation_bar_item_icon_container);
                        Intrinsics.checkNotNull(findViewById);
                        findViewById.setPadding(findViewById.getPaddingLeft(), intValue2, findViewById.getPaddingRight(), findViewById.getPaddingBottom());
                        ((ViewGroup) findItemView.findViewById(com.support.bottomnavigation.R$id.fl_root)).findViewById(com.support.bottomnavigation.R$id.red_dot).setTranslationY((float) intValue2);
                    }
                }
            }
        }
        if (view instanceof COUINavigationView) {
            cOUINavigationView = (COUINavigationView) view;
        } else {
            cOUINavigationView = null;
        }
        if (!(cOUINavigationView == null || (cOUINavigationMenuView = cOUINavigationView.getCOUINavigationMenuView()) == null)) {
            ViewGroup.LayoutParams layoutParams3 = cOUINavigationMenuView.getLayoutParams();
            if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                layoutParams2 = (FrameLayout.LayoutParams) layoutParams3;
            }
            if (layoutParams2 != null) {
                layoutParams2.gravity = 49;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.dia
    public final void c(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!this.w) {
            kg8.H("PhotoBottomMenuDecoration", 3, c.INSTANCE);
            return;
        }
        boolean g2 = e8k.g();
        cla<PhotoFragment, PhotoViewModel> cla = this.f12427a;
        if (g2) {
            PhotoMenuControlViewModel L = cla.B0().L();
            if (!ArraysKt.contains((int[]) L.X.getValue(), menuItem.getItemId())) {
                return;
            }
        }
        if (menuItem.getItemId() == R$id.action_more) {
            l();
            h2h a0 = cla.B0().a0();
            a0.n(a0, "more");
            return;
        }
        this.d.invoke(Integer.valueOf(menuItem.getItemId()));
    }

    @Override // com.oplus.aiunit.vision.dia
    public final void d() {
        while (true) {
            ArrayList arrayList = this.x;
            if (!arrayList.isEmpty()) {
                ((Function0) CollectionsKt.removeLast(arrayList)).invoke();
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.dia
    public final void e(BottomNavigationView bottomNavigationView) {
        float f2;
        Intrinsics.checkNotNullParameter(bottomNavigationView, "navigationView");
        this.f = bottomNavigationView;
        COUISpringAnimation cOUISpringAnimation = this.t;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        this.t = null;
        View dividerView = bottomNavigationView.getDividerView();
        if (this.z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        dividerView.setAlpha(f2);
        k(bottomNavigationView);
        bottomNavigationView.setItemIconTintList(null);
    }

    @Override // com.oplus.aiunit.vision.dia
    public final int f() {
        h value = this.f12427a.B0().J().q.getValue();
        if (value != null) {
            return value.b;
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.dia
    public final void g(BottomNavigationView bottomNavigationView) {
        Intrinsics.checkNotNullParameter(bottomNavigationView, "menuView");
        n();
        Menu menu = bottomNavigationView.getMenu();
        Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
        qi8.b("PhotoBottomMenuDecoration - onPrepareBottomMenu", new j7f(this, menu));
    }

    public final int i(boolean z) {
        if (!z) {
            return this.r.c;
        }
        twc twc = this.r;
        twc twc2 = twc.l;
        if (Intrinsics.areEqual(twc, twc.l)) {
            return R$color.photopage_menu_detail_display_background_color;
        }
        return R$color.photopage_menu_detail_display_background_color_night;
    }

    @SuppressLint({"RestrictedApi"})
    public final void j(MenuItem menuItem) {
        COUINavigationMenuView cOUINavigationMenuView;
        NavigationBarItemView findItemView;
        View findViewById;
        BottomNavigationView bottomNavigationView = this.f;
        if (bottomNavigationView != null && (cOUINavigationMenuView = bottomNavigationView.getCOUINavigationMenuView()) != null && (findItemView = cOUINavigationMenuView.findItemView(menuItem.getItemId())) != null && (findViewById = findItemView.findViewById(D)) != null) {
            Intrinsics.checkNotNull(findViewById);
            findItemView.removeView(findViewById);
        }
    }

    public final void k(BottomNavigationView bottomNavigationView) {
        float f2;
        int i = i(this.z);
        COUISpringAnimation cOUISpringAnimation = this.t;
        boolean z = false;
        if (cOUISpringAnimation != null && cOUISpringAnimation.isRunning()) {
            z = true;
        }
        if (z) {
            this.A = Integer.valueOf(bottomNavigationView.getContext().getColor(i));
            return;
        }
        View dividerView = bottomNavigationView.getDividerView();
        if (this.z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        dividerView.setAlpha(f2);
        bottomNavigationView.getDividerView().setBackgroundColor(bottomNavigationView.getContext().getColor(R$color.photopage_menu_diver_background_color));
        bottomNavigationView.setBackgroundColor(bottomNavigationView.getContext().getColor(i));
    }

    public final void l() {
        qxc qxc;
        View findViewById;
        boolean z;
        String str;
        cla<PhotoFragment, PhotoViewModel> cla = this.f12427a;
        Context P = cla.P();
        if (!(P == null || (qxc = this.i) == null)) {
            kyg kyg = this.g;
            kyg.getClass();
            kyg.b b2 = kyg.b(kyg.a(cla.B0()), qxc);
            BottomNavigationView bottomNavigationView = this.f;
            if (!(bottomNavigationView == null || (findViewById = bottomNavigationView.findViewById(b2.f6538a)) == null)) {
                Intrinsics.checkNotNull(findViewById);
                boolean isNightMode = COUIDarkModeUtil.isNightMode(P);
                if (!Intrinsics.areEqual(Boolean.valueOf(isNightMode), this.y)) {
                    COUIPopupListWindow cOUIPopupListWindow = this.j;
                    if (cOUIPopupListWindow != null) {
                        cOUIPopupListWindow.setOnItemClickListener(null);
                    }
                    COUIPopupListWindow cOUIPopupListWindow2 = this.j;
                    if (cOUIPopupListWindow2 != null) {
                        cOUIPopupListWindow2.setSubMenuClickListener((COUISubMenuClickListener) null);
                    }
                    COUIPopupListWindow cOUIPopupListWindow3 = this.j;
                    if (cOUIPopupListWindow3 != null) {
                        cOUIPopupListWindow3.setOnDismissListener(null);
                    }
                    this.j = h(P);
                    this.y = Boolean.valueOf(isNightMode);
                }
                COUIPopupListWindow cOUIPopupListWindow4 = this.j;
                if (cOUIPopupListWindow4 == null) {
                    cOUIPopupListWindow4 = h(P);
                    this.j = cOUIPopupListWindow4;
                }
                List<kyg.c> list = b2.b;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (kyg.c cVar : list) {
                    Resources resources = findViewById.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    Integer valueOf = Integer.valueOf(kyg.c(cla.B0(), cVar));
                    int i = 0;
                    if (valueOf.intValue() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        valueOf = null;
                    }
                    if (valueOf == null || (str = resources.getString(valueOf.intValue())) == null) {
                        str = "";
                    }
                    if (!cVar.f) {
                        i = -1;
                    }
                    arrayList.add(new kyg.a(str, i, cVar.e));
                }
                mjh.a(cOUIPopupListWindow4, findViewById, arrayList, new e(this, b2));
            }
        }
    }

    public final void m(MenuItem menuItem, int i) {
        if (i == 0) {
            kg8.c("PhotoBottomMenuDecoration", 3, f.INSTANCE);
            return;
        }
        oa1 oa1 = new oa1(this.f12427a.B0(), null, false, new z6f(this, i), 6);
        LinkedHashMap linkedHashMap = this.C;
        oa1 oa12 = (oa1) linkedHashMap.get(Integer.valueOf(menuItem.getItemId()));
        if (oa12 != null) {
            oa12.a();
        }
        linkedHashMap.put(Integer.valueOf(menuItem.getItemId()), oa1);
        oa1.b(new g(this, menuItem, i));
    }

    public final void n() {
        ColorDrawable colorDrawable;
        int i;
        float f2;
        cla<PhotoFragment, PhotoViewModel> cla = this.f12427a;
        boolean j = brf.j(cla.B0().I());
        if (this.z != j) {
            this.z = j;
            boolean z = cla.B0().I().s;
            BottomNavigationView bottomNavigationView = this.f;
            if (bottomNavigationView != null) {
                Drawable background = bottomNavigationView.getBackground();
                if (background instanceof ColorDrawable) {
                    colorDrawable = (ColorDrawable) background;
                } else {
                    colorDrawable = null;
                }
                if (colorDrawable != null) {
                    i = colorDrawable.getColor();
                } else {
                    i = i(j);
                }
                this.A = Integer.valueOf(bottomNavigationView.getContext().getColor(i(j)));
                COUISpringAnimation cOUISpringAnimation = this.t;
                if (cOUISpringAnimation != null) {
                    cOUISpringAnimation.cancel();
                }
                if (Intrinsics.areEqual(this.r, twc.l)) {
                    bottomNavigationView.getDividerView().setBackgroundColor(bottomNavigationView.getContext().getColor(R$color.photopage_menu_diver_background_color));
                } else {
                    bottomNavigationView.getDividerView().setBackgroundColor(bottomNavigationView.getContext().getColor(R$color.photopage_menu_diver_background_color_night));
                }
                float f3 = 1.0f;
                if (!z) {
                    View dividerView = bottomNavigationView.getDividerView();
                    if (!j) {
                        f3 = 0.0f;
                    }
                    dividerView.setAlpha(f3);
                    Integer num = this.A;
                    if (num != null) {
                        bottomNavigationView.setBackgroundColor(num.intValue());
                        return;
                    }
                    return;
                }
                COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(bottomNavigationView.getDividerView(), COUIDynamicAnimation.ALPHA);
                cOUISpringAnimation2.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener(j, this, bottomNavigationView, i) { // from class: com.oplus.aiunit.vision.x6f

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ boolean f11994a;
                    public final /* synthetic */ y6f b;
                    public final /* synthetic */ BottomNavigationView c;
                    public final /* synthetic */ int d;

                    {
                        this.f11994a = r1;
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                    }

                    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f4, float f5) {
                        y6f y6f = this.b;
                        Intrinsics.checkNotNullParameter(y6f, "this$0");
                        BottomNavigationView bottomNavigationView2 = this.c;
                        Intrinsics.checkNotNullParameter(bottomNavigationView2, "$menuView");
                        if (!this.f11994a) {
                            f4 = 1.0f - f4;
                        }
                        Integer num2 = y6f.A;
                        if (num2 != null) {
                            bottomNavigationView2.setBackgroundColor(ColorUtils.blendARGB(this.d, num2.intValue(), f4));
                        }
                    }
                });
                cOUISpringAnimation2.setStartVelocity(0.0f);
                COUISpringForce cOUISpringForce = this.s;
                if (cOUISpringForce == null) {
                    cOUISpringForce = new COUISpringForce().setBounce(0.0f);
                }
                if (j) {
                    f2 = 0.3f;
                } else {
                    f2 = 0.25f;
                }
                cOUISpringForce.setResponse(f2);
                if (!j) {
                    f3 = 0.0f;
                }
                cOUISpringForce.setFinalPosition(f3);
                this.s = cOUISpringForce;
                cOUISpringAnimation2.setSpring(cOUISpringForce);
                cOUISpringAnimation2.start();
                this.t = cOUISpringAnimation2;
                return;
            }
            return;
        }
        BottomNavigationView bottomNavigationView2 = this.f;
        if (bottomNavigationView2 != null) {
            k(bottomNavigationView2);
        }
    }
}
