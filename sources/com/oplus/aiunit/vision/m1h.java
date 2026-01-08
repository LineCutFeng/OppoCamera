package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.MainThread;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.lifecycle.LifecycleKt;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.COUISubMenuClickListener;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.kyg;
import com.oplus.aiunit.vision.udg;
import com.oplus.aiunit.vision.ywc;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.R$color;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageAnimationEvent;
import com.oplus.gallery.photo_page.widget.menu.MenuActionView;
import com.oplus.gallery.photo_page.widget.menu.MenuAnimateView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoTopMenuDecoration.kt */
@ExperimentalUnsignedTypes
@SourceDebugExtension({"SMAP\nPhotoTopMenuDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 5 Menu.kt\nandroidx/core/view/MenuKt\n+ 6 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 7 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 10 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n*L\n1#1,1782:1\n1#2:1783\n1#2:1833\n162#3,8:1784\n162#3,8:1792\n147#3,8:1804\n45#4,4:1800\n56#5,4:1812\n76#6,2:1816\n28#7:1818\n1549#8:1819\n1620#8,3:1820\n1855#8,2:1823\n1855#8,2:1829\n215#9,2:1825\n215#9,2:1827\n72#10,2:1831\n*S KotlinDebug\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration\n*L\n1466#1:1833\n357#1:1784,8\n372#1:1792,8\n422#1:1804,8\n395#1:1800,4\n683#1:1812,4\n826#1:1816,2\n836#1:1818\n901#1:1819\n901#1:1820,3\n947#1:1823,2\n999#1:1829,2\n981#1:1825,2\n991#1:1827,2\n1466#1:1831,2\n*E\n"})
/* loaded from: classes9.dex */
public final class m1h implements pia {
    public static final int F = R$id.view_icon_tip;
    public boolean C;
    public COUISpringAnimation D;
    public Integer E;

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f7006a;
    public final Function0<Boolean> b;
    public final j1h c;
    public final kia d;
    public final Function1<Integer, Unit> e;
    public final Function1<Integer, Unit> f;
    public final k9g g;
    public qxc h;
    public twc i;
    public COUIToolbar j;
    public xeg l;
    public COUIPopupListWindow m;
    public a n;
    public MenuItem v;
    public Boolean z;
    public final kyg k = new kyg(R$id.action_more);
    public final LinkedHashMap o = new LinkedHashMap();
    public final ConcurrentHashMap p = new ConcurrentHashMap();
    public final ConcurrentHashMap q = new ConcurrentHashMap();
    public final gyi<Integer, Integer> r = new gyi<>(new r1h(this));
    public final gyi<Integer, Integer> s = new gyi<>(new o1h(this));
    public final gyi<Integer, ColorStateList> t = new gyi<>(new p1h(this));
    public final ArrayList u = new ArrayList();
    public final ConcurrentHashMap<Integer, MenuAnimateView> w = new ConcurrentHashMap<>();
    public final ArrayList x = new ArrayList();
    public final ConcurrentHashMap y = new ConcurrentHashMap();
    public boolean A = true;
    public final Lazy B = LazyKt.lazy(q1h.INSTANCE);

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f7007a;
        public final Drawable b;

        public a(int i, Drawable drawable) {
            Intrinsics.checkNotNullParameter(drawable, "resDrawable");
            this.f7007a = i;
            this.b = drawable;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f7007a == (aVar = (a) obj).f7007a && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Integer.hashCode(this.f7007a) * 31);
        }

        public final String toString() {
            return "NavigationIconCache(resId=" + this.f7007a + ", resDrawable=" + this.b + ')';
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f7008a;
        public final int b;

        public b(int i, int i2) {
            this.f7008a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f7008a == (bVar = (b) obj).f7008a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f7008a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SizedDrawableKey(resId=");
            sb.append(this.f7008a);
            sb.append(", size=");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7009a;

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
            f7009a = iArr;
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "invalidateMenu isResetMenuStatus";
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ m1h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(m1h m1h) {
            super(0);
            this.this$0 = m1h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[invalidateMenu] currentTitle = ");
            xeg xeg = this.this$0.l;
            sb.append(xeg != null ? xeg.b : null);
            return sb.toString();
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldShowTopMenu] return, because topToolbar or context is null";
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onItemClick] item clicked, but canItemClick is false";
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onItemClick] item clicked, but is not visible by user";
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function2<Integer, oa1<Drawable>, Unit> {
        public static final i INSTANCE = new i();

        public i() {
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

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setupNavigationIcon] iconId is invalid. failed to set navi icon.";
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setupNavigationIcon] use currentNaviIconCache";
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isIconIdNotChanged;
        final /* synthetic */ boolean $isIconNotLoaded;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z, boolean z2) {
            super(0);
            this.$isIconIdNotChanged = z;
            this.$isIconNotLoaded = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setupNavigationIcon] updating, isIconIdNotChanged=" + this.$isIconIdNotChanged + ", isIconNotLoaded=" + this.$isIconNotLoaded;
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$setupNavigationIcon$4", f = "PhotoTopMenuDecoration.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $iconId;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ m1h this$0;

        /* compiled from: PhotoTopMenuDecoration.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$setupNavigationIcon$4$1", f = "PhotoTopMenuDecoration.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ a $newNaviIconCache;
            int label;
            final /* synthetic */ m1h this$0;

            /* compiled from: PhotoTopMenuDecoration.kt */
            /* renamed from: com.oplus.aiunit.vision.m1h$m$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0320a extends Lambda implements Function0<Unit> {
                final /* synthetic */ a $newNaviIconCache;
                final /* synthetic */ m1h this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0320a(m1h m1h, a aVar) {
                    super(0);
                    this.this$0 = m1h;
                    this.$newNaviIconCache = aVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    m1h m1h = this.this$0;
                    COUIToolbar cOUIToolbar = m1h.j;
                    if (cOUIToolbar != null) {
                        a aVar = this.$newNaviIconCache;
                        m1h.n = aVar;
                        qi8.b("PhotoTopMenuDecoration.setupNavView", new a2h(cOUIToolbar, m1h, aVar));
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(m1h m1h, a aVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = m1h;
                this.$newNaviIconCache = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$newNaviIconCache, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    qi8.b("PhotoTopMenuDecoration.setupNavigationIcon", new C0320a(this.this$0, this.$newNaviIconCache));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: PhotoTopMenuDecoration.kt */
        @SourceDebugExtension({"SMAP\nPhotoTopMenuDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$setupNavigationIcon$4$newNaviIconCache$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1782:1\n1#2:1783\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<a> {
            final /* synthetic */ int $iconId;
            final /* synthetic */ m1h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(m1h m1h, int i) {
                super(0);
                this.this$0 = m1h;
                this.$iconId = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final a invoke() {
                int i;
                Drawable drawable;
                Context P = this.this$0.f7006a.P();
                if (P == null || (drawable = AppCompatResources.getDrawable(P, (i = this.$iconId))) == null) {
                    return null;
                }
                return new a(i, drawable);
            }
        }

        /* compiled from: PhotoTopMenuDecoration.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ int $iconId;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i) {
                super(0);
                this.$iconId = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return kj1.a(new StringBuilder("[setupNavigationIcon] failed to load naviIcon("), this.$iconId, ')');
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(m1h m1h, int i, Continuation<? super m> continuation) {
            super(2, continuation);
            this.this$0 = m1h;
            this.$iconId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            m mVar = new m(this.this$0, this.$iconId, continuation);
            mVar.L$0 = obj;
            return mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                a aVar = (a) qi8.b("PhotoTopMenuDecoration.NavigationIconCache", new b(this.this$0, this.$iconId));
                if (aVar == null) {
                    kg8.P("PhotoTopMenuDecoration", null, new c(this.$iconId), 2);
                    return Unit.INSTANCE;
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(this.this$0.f7006a.d()), tfj.a(Dispatchers.INSTANCE), null, new a(this.this$0, aVar, null), 2, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function2<Integer, PopupListItem, Unit> {
        final /* synthetic */ kyg.b $subMenu;
        final /* synthetic */ m1h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(m1h m1h, kyg.b bVar) {
            super(2);
            this.this$0 = m1h;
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
            this.this$0.e.invoke(Integer.valueOf(this.$subMenu.b.get(i).f6539a));
            COUIPopupListWindow cOUIPopupListWindow = this.this$0.m;
            if (cOUIPopupListWindow != null) {
                cOUIPopupListWindow.dismiss();
            }
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMenuIconDrawable] drawableResId ID_NULL";
        }
    }

    /* compiled from: PhotoTopMenuDecoration.kt */
    @SourceDebugExtension({"SMAP\nPhotoTopMenuDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$updateMenuIconDrawable$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1782:1\n1#2:1783\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ int $drawableResId;
        final /* synthetic */ MenuItem $menuItem;
        final /* synthetic */ Function0<Unit> $onContentShown;
        final /* synthetic */ m1h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(m1h m1h, MenuItem menuItem, int i, Function0<Unit> function0) {
            super(1);
            this.this$0 = m1h;
            this.$menuItem = menuItem;
            this.$drawableResId = i;
            this.$onContentShown = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            invoke(drawable);
            return Unit.INSTANCE;
        }

        public final void invoke(Drawable drawable) {
            this.this$0.o.remove(Integer.valueOf(this.$menuItem.getItemId()));
            if (drawable == null || this.$menuItem.setIcon(drawable) == null) {
                this.$menuItem.setIcon(this.$drawableResId);
            }
            m1h m1h = this.this$0;
            MenuItem menuItem = this.$menuItem;
            int i = this.$drawableResId;
            Drawable icon = menuItem.getIcon();
            Function0<Unit> function0 = this.$onContentShown;
            cla<PhotoFragment, PhotoViewModel> cla = m1h.f7006a;
            Boolean value = cla.B0().I().l.getValue();
            Boolean bool = Boolean.TRUE;
            boolean z = false;
            boolean z2 = m1h.k() && !Intrinsics.areEqual(value, bool);
            boolean areEqual = Intrinsics.areEqual(cla.B0().S().f0.getValue(), bool);
            long j = areEqual ? 350 : 0;
            jj5 value2 = cla.B0().H().f.getValue();
            if ((value2 != null ? value2.f5920a : null) == null) {
                z = true;
            }
            View actionView = menuItem.getActionView();
            MenuActionView menuActionView = actionView instanceof MenuActionView ? (MenuActionView) actionView : null;
            if (menuActionView != null) {
                MenuActionView.i(menuActionView, menuItem, String.valueOf(i), icon, z2, areEqual, z, j, function0);
            }
        }
    }

    public m1h(cla cla, udg.a aVar, j1h j1h, kia kia, udg.b bVar, udg.c cVar, k9g k9g) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        Intrinsics.checkNotNullParameter(aVar, "isShowAllMenuItems");
        Intrinsics.checkNotNullParameter(j1h, "photoTopMenu");
        Intrinsics.checkNotNullParameter(kia, "textTips");
        Intrinsics.checkNotNullParameter(bVar, "onItemClicked");
        Intrinsics.checkNotNullParameter(cVar, "onItemLongClickUp");
        Intrinsics.checkNotNullParameter(k9g, "photoMenuExecutor");
        this.f7006a = cla;
        this.b = aVar;
        this.c = j1h;
        this.d = kia;
        this.e = bVar;
        this.f = cVar;
        this.g = k9g;
        this.i = ((PhotoViewModel) cla.B0()).S().f.b.getValue().c;
        j1h.a(this);
    }

    public static final void i(m1h m1h, MenuItem menuItem) {
        MenuActionView menuActionView;
        View actionView = menuItem.getActionView();
        if (actionView instanceof MenuActionView) {
            menuActionView = (MenuActionView) actionView;
        } else {
            menuActionView = null;
        }
        if (menuActionView != null) {
            menuActionView.a(new t1h(m1h, menuItem, menuActionView), true);
            menuActionView.j = null;
            menuActionView.k = null;
            Unit unit = Unit.INSTANCE;
            return;
        }
        Intrinsics.checkNotNullExpressionValue(menuItem.setVisible(false), "let(...)");
    }

    public static void m(MenuItem menuItem) {
        MenuActionView menuActionView;
        ImageView imageView;
        View actionView = menuItem.getActionView();
        if (actionView instanceof MenuActionView) {
            menuActionView = (MenuActionView) actionView;
        } else {
            menuActionView = null;
        }
        if (menuActionView != null && (imageView = (ImageView) menuActionView.findViewById(F)) != null) {
            Intrinsics.checkNotNull(imageView);
            menuActionView.removeView(imageView);
        }
    }

    public static Drawable q(Context context, int i2, Drawable drawable) {
        Drawable drawable2;
        Bitmap bitmap;
        if (drawable instanceof StateListDrawable) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            StateListDrawable stateListDrawable2 = (StateListDrawable) drawable;
            int stateCount = stateListDrawable2.getStateCount();
            for (int i3 = 0; i3 < stateCount; i3++) {
                int[] stateSet = stateListDrawable2.getStateSet(i3);
                Intrinsics.checkNotNullExpressionValue(stateSet, "getStateSet(...)");
                Drawable stateDrawable = stateListDrawable2.getStateDrawable(i3);
                if (stateDrawable != null) {
                    Intrinsics.checkNotNull(stateDrawable);
                    stateListDrawable.addState(stateSet, q(context, i2, stateDrawable));
                }
            }
            return stateListDrawable;
        }
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Drawable.ConstantState constantState = bitmapDrawable.getConstantState();
            Unit unit = null;
            if (constantState != null) {
                drawable2 = constantState.newDrawable(context.getResources());
            } else {
                drawable2 = null;
            }
            if (drawable2 instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) drawable2;
                Bitmap bitmap2 = bitmapDrawable.getBitmap();
                if (bitmap2 != null) {
                    bitmap = Bitmap.createScaledBitmap(bitmap2, i2, i2, true);
                } else {
                    bitmap = null;
                }
                bitmapDrawable2.setBitmap(bitmap);
                Bitmap bitmap3 = bitmapDrawable2.getBitmap();
                if (bitmap3 != null) {
                    bitmapDrawable2.setTargetDensity(bitmap3.getDensity());
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    kg8.H("PhotoTopMenuDecoration", 3, y1h.INSTANCE);
                }
                return drawable2;
            }
        }
        Bitmap bitmap$default = DrawableKt.toBitmap$default(drawable, i2, i2, null, 4, null);
        bitmap$default.setDensity(context.getResources().getDisplayMetrics().densityDpi);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new BitmapDrawable(resources, bitmap$default);
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void a(COUIToolbar cOUIToolbar) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        Intrinsics.checkNotNullParameter(cOUIToolbar, "menuView");
        cla<PhotoFragment, PhotoViewModel> cla = this.f7006a;
        if (!cla.w1().isLandscape() || cla.w1().o1()) {
            i2 = 0;
        } else {
            i2 = cla.B0().getContext().getResources().getDimensionPixelSize(R$dimen.photopage_top_menu_horizontal_padding_in_landscape_mode);
        }
        ViewParent parent = cOUIToolbar.getParent();
        ViewGroup viewGroup2 = null;
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            Integer valueOf = Integer.valueOf(cla.w1().O0(true));
            if (valueOf.intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                i3 = valueOf.intValue();
            } else {
                i3 = i2;
            }
            Integer valueOf2 = Integer.valueOf(cla.w1().k1(true));
            if (valueOf2.intValue() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                valueOf2 = null;
            }
            if (valueOf2 != null) {
                i2 = valueOf2.intValue();
            }
            if (cla.w1().D3()) {
                i4 = cla.w1().B(true);
            } else {
                i4 = 0;
            }
            viewGroup.setPadding(i3, i4, i2, viewGroup.getPaddingBottom());
        }
        cOUIToolbar.setUseResponsivePadding(false);
        if (!p()) {
            cOUIToolbar.setPadding(cOUIToolbar.getPaddingLeft(), cla.w1().getResources().getDimensionPixelSize(R$dimen.concisephoto_menu_toolbar_padding_top), cOUIToolbar.getPaddingRight(), cOUIToolbar.getPaddingBottom());
        }
        ViewParent parent2 = cOUIToolbar.getParent();
        if (parent2 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent2;
        }
        if (viewGroup2 != null) {
            viewGroup2.post(new s1c(1, cOUIToolbar, this));
        }
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void b(COUIToolbar cOUIToolbar) {
        Intrinsics.checkNotNullParameter(cOUIToolbar, "menuView");
        this.j = cOUIToolbar;
        COUISpringAnimation cOUISpringAnimation = this.D;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        cOUIToolbar.setNavigationOnClickListener(new hof(this, 1));
        cla<PhotoFragment, PhotoViewModel> cla = this.f7006a;
        LifecycleKt.getCoroutineScope(cla.d()).launchWhenStarted(new PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1(cla.B0(), this, null));
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void c(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        if (!this.A) {
            kg8.H("PhotoTopMenuDecoration", 3, g.INSTANCE);
        } else if (!this.c.b()) {
            kg8.H("PhotoTopMenuDecoration", 3, h.INSTANCE);
        } else {
            boolean g2 = e8k.g();
            cla<PhotoFragment, PhotoViewModel> cla = this.f7006a;
            if (g2) {
                PhotoMenuControlViewModel L = cla.B0().L();
                if (!ArraysKt.contains((int[]) L.X.getValue(), menuItem.getItemId())) {
                    return;
                }
            }
            if (menuItem.getItemId() == R$id.action_more) {
                t();
                h2h a0 = cla.B0().a0();
                a0.n(a0, "more");
                return;
            }
            this.e.invoke(Integer.valueOf(menuItem.getItemId()));
        }
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void d(COUIToolbar cOUIToolbar) {
        Intrinsics.checkNotNullParameter(cOUIToolbar, "menuView");
        v();
        Context context = cOUIToolbar.getContext();
        Integer valueOf = Integer.valueOf(this.i.h);
        gyi<Integer, Integer> gyi = this.r;
        cOUIToolbar.setPaddingRelative(((Number) gyi.a(valueOf, 0)).intValue(), cOUIToolbar.getPaddingTop(), ((Number) gyi.a(Integer.valueOf(this.i.i), 0)).intValue(), cOUIToolbar.getPaddingBottom());
        int intValue = ((Number) gyi.a(Integer.valueOf(this.i.j), 0)).intValue();
        cOUIToolbar.setTitleMarginStart(intValue);
        cOUIToolbar.setTitleMarginEnd(intValue);
        cOUIToolbar.setTitleTextAppearance(context, this.i.f);
        Integer valueOf2 = Integer.valueOf(this.i.d);
        gyi<Integer, Integer> gyi2 = this.s;
        ConcurrentHashMap concurrentHashMap = gyi2.b;
        Object obj = concurrentHashMap.get(valueOf2);
        Integer num = null;
        if (obj == null) {
            obj = gyi2.f4849a.invoke(valueOf2);
            if (obj != null) {
                concurrentHashMap.put(valueOf2, obj);
            } else {
                obj = null;
            }
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            cOUIToolbar.setTitleTextColor(num2.intValue());
        }
        cOUIToolbar.setSubtitleTextAppearance(context, this.i.g);
        Integer valueOf3 = Integer.valueOf(this.i.e);
        ConcurrentHashMap concurrentHashMap2 = gyi2.b;
        Object obj2 = concurrentHashMap2.get(valueOf3);
        if (obj2 == null) {
            Integer invoke = gyi2.f4849a.invoke(valueOf3);
            if (invoke != null) {
                concurrentHashMap2.put(valueOf3, invoke);
                num = invoke;
            }
        } else {
            num = obj2;
        }
        Integer num3 = (Integer) num;
        if (num3 != null) {
            cOUIToolbar.setSubtitleTextColor(num3.intValue());
        }
        r(this.f7006a.B0().L().u.getValue());
        Context context2 = cOUIToolbar.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Menu menu = cOUIToolbar.getMenu();
        Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
        qi8.b("PhotoTopMenuDecoration - onPrepareTopMenu", new w1h(this, context2, menu));
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void e() {
        while (true) {
            ArrayList arrayList = this.u;
            if (!arrayList.isEmpty()) {
                ((Function0) CollectionsKt.removeLast(arrayList)).invoke();
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void f() {
        j();
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void g() {
        this.u.clear();
        this.p.clear();
        ConcurrentHashMap<Integer, MenuAnimateView> concurrentHashMap = this.w;
        for (Map.Entry<Integer, MenuAnimateView> entry : concurrentHashMap.entrySet()) {
            entry.getValue().f14663a.cancelAnimation();
        }
        concurrentHashMap.clear();
        LinkedHashMap linkedHashMap = this.o;
        linkedHashMap.forEach(new BiConsumer(i.INSTANCE) { // from class: com.oplus.aiunit.vision.l1h

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function2 f6585a;

            {
                this.f6585a = r1;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Function2 function2 = this.f6585a;
                Intrinsics.checkNotNullParameter(function2, "$tmp0");
                function2.invoke(obj, obj2);
            }
        });
        linkedHashMap.clear();
        this.r.b.clear();
        this.s.b.clear();
        this.t.b.clear();
        ConcurrentHashMap concurrentHashMap2 = this.q;
        for (Map.Entry entry2 : concurrentHashMap2.entrySet()) {
            xv5.e((Drawable) entry2.getValue());
        }
        concurrentHashMap2.clear();
        j();
        this.y.clear();
        COUISpringAnimation cOUISpringAnimation = this.D;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
    }

    @Override // com.oplus.aiunit.vision.pia
    public final List<Integer> h() {
        com.oplus.gallery.photo_page.viewmodel.menucontrol.h value = this.f7006a.B0().J().q.getValue();
        int i2 = 0;
        if (this.b.invoke().booleanValue() && value != null) {
            return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(value.f14625a), Integer.valueOf(value.b)});
        }
        if (value != null) {
            i2 = value.f14625a;
        }
        return CollectionsKt.listOf(Integer.valueOf(i2));
    }

    public final void j() {
        ArrayList arrayList = this.x;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MenuActionView menuActionView = (MenuActionView) it.next();
            MenuItem menuItem = menuActionView.i;
            if (menuItem != null) {
                menuItem.setActionView((View) null);
            }
            menuActionView.i = null;
        }
        arrayList.clear();
        this.y.clear();
    }

    public final boolean k() {
        twc twc = this.i;
        twc twc2 = twc.l;
        return Intrinsics.areEqual(twc, twc.n);
    }

    public final Integer l() {
        int i2;
        Context P = this.f7006a.P();
        if (P == null) {
            return null;
        }
        if (!this.C || !o()) {
            i2 = this.i.c;
        } else {
            twc twc = this.i;
            twc twc2 = twc.l;
            if (Intrinsics.areEqual(twc, twc.l)) {
                i2 = R$color.photopage_menu_detail_display_background_color;
            } else {
                i2 = R$color.photopage_menu_detail_display_background_color_night;
            }
        }
        return Integer.valueOf(P.getColor(i2));
    }

    public final void n(boolean z) {
        if (z) {
            kg8.i("PhotoTopMenuDecoration", d.INSTANCE, 2);
            Iterator it = this.x.iterator();
            while (it.hasNext()) {
                ((MenuActionView) it.next()).setMenuItemState$photo_page_opporealmeDeviceallDomesticApilevelallRelease(null);
            }
        }
        this.c.invalidateMenu();
        kg8.i("PhotoTopMenuDecoration", new e(this), 2);
    }

    public final boolean o() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Context context;
        COUIToolbar cOUIToolbar = this.j;
        boolean z5 = false;
        if (cOUIToolbar == null || (context = cOUIToolbar.getContext()) == null) {
            kg8.c("PhotoTopMenuDecoration", 3, f.INSTANCE);
            z = false;
        } else {
            z = ogj.k(context);
        }
        cla<PhotoFragment, PhotoViewModel> cla = this.f7006a;
        if (!((Boolean) cla.w1().f0.getValue()).booleanValue() || !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (((Boolean) cla.w1().g0.getValue()).booleanValue()) {
            if (cla.w1().k().g.f14056a == AppUiResponder.ScreenMode.LARGE) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 && z) {
                z3 = true;
                if (!z2 && !z3) {
                    z5 = true;
                }
                return !z5;
            }
        }
        z3 = false;
        if (!z2) {
            z5 = true;
        }
        return !z5;
    }

    public final boolean p() {
        PhotoInputArgumentsViewModel.c value = this.f7006a.B0().J().n.getValue();
        if (value != null) {
            return value.w;
        }
        return true;
    }

    @MainThread
    public final void r(xeg xeg) {
        int i2;
        Context context;
        boolean z;
        boolean z2;
        a aVar;
        int i3;
        ywc ywc = xeg.f12079a;
        boolean z3 = false;
        if (ywc instanceof ywc.c) {
            i2 = ((ywc.c) ywc).a(this.i);
        } else {
            i2 = 0;
        }
        COUIToolbar cOUIToolbar = this.j;
        if (cOUIToolbar != null) {
            context = cOUIToolbar.getContext();
        } else {
            context = null;
        }
        if (context == null && (context = zt4.f13129a) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (this.n == null) {
            if (Intrinsics.areEqual(this.i, twc.l)) {
                Drawable drawable = this.c.c().b(context).e;
                if (drawable != null) {
                    this.n = new a(R$drawable.photopage_ic_menu_back_selector_light, drawable);
                }
            } else {
                Drawable drawable2 = this.c.c().a(context).e;
                if (drawable2 != null) {
                    this.n = new a(R$drawable.photopage_ic_menu_back_selector, drawable2);
                }
            }
        }
        a aVar2 = this.n;
        if (i2 == 0) {
            kg8.H("PhotoTopMenuDecoration", 3, j.INSTANCE);
            return;
        }
        if (aVar2 == null || i2 != aVar2.f7007a) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            COUIToolbar cOUIToolbar2 = this.j;
            if (cOUIToolbar2 != null) {
                kg8.H("PhotoTopMenuDecoration", 3, k.INSTANCE);
                qi8.b("PhotoTopMenuDecoration.setupNavView", new a2h(cOUIToolbar2, this, aVar2));
                return;
            }
            return;
        }
        this.n = null;
        xeg xeg2 = this.l;
        if (xeg2 != null) {
            ywc ywc2 = xeg2.f12079a;
            if (ywc2 instanceof ywc.c) {
                i3 = ((ywc.c) ywc2).a(this.i);
            } else {
                i3 = 0;
            }
            if (i2 == i3) {
                z2 = true;
                aVar = this.n;
                if (aVar != null && i2 == aVar.f7007a) {
                    z3 = true;
                }
                boolean z4 = !z3;
                kg8.i("PhotoTopMenuDecoration", new l(z2, z4), 2);
                if (z2 && z4) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(this.f7006a.d()), Dispatchers.getIO(), null, new m(this, i2, null), 2, null);
                    return;
                }
            }
        }
        z2 = false;
        aVar = this.n;
        if (aVar != null) {
            z3 = true;
        }
        boolean z4 = !z3;
        kg8.i("PhotoTopMenuDecoration", new l(z2, z4), 2);
        if (z2) {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0028, code lost:
        if (r0.isRunning() == true) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s(android.view.ViewGroup r3) {
        /*
            r2 = this;
            boolean r0 = r2.p()
            if (r0 != 0) goto L_0x0014
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r2 = r2.D
            if (r2 == 0) goto L_0x000d
            r2.cancel()
        L_0x000d:
            r2 = 17170445(0x106000d, float:2.461195E-38)
            r3.setBackgroundResource(r2)
            return
        L_0x0014:
            boolean r0 = r2.C
            if (r0 == 0) goto L_0x001f
            boolean r0 = r2.o()
            if (r0 != 0) goto L_0x001f
            return
        L_0x001f:
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r0 = r2.D
            if (r0 == 0) goto L_0x002b
            boolean r0 = r0.isRunning()
            r1 = 1
            if (r0 != r1) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r1 = 0
        L_0x002c:
            if (r1 == 0) goto L_0x0035
            java.lang.Integer r3 = r2.l()
            r2.E = r3
            return
        L_0x0035:
            java.lang.Integer r2 = r2.l()
            if (r2 == 0) goto L_0x0042
            int r2 = r2.intValue()
            r3.setBackgroundColor(r2)
        L_0x0042:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m1h.s(android.view.ViewGroup):void");
    }

    public final void t() {
        COUIToolbar cOUIToolbar;
        boolean z;
        String str;
        int i2;
        qxc qxc = this.h;
        if (!(qxc == null || (cOUIToolbar = this.j) == null)) {
            cla<PhotoFragment, PhotoViewModel> cla = this.f7006a;
            kyg kyg = this.k;
            kyg.getClass();
            kyg.b b2 = kyg.b(kyg.a(cla.B0()), qxc);
            View findViewById = cOUIToolbar.findViewById(b2.f6538a);
            if (findViewById != null) {
                Intrinsics.checkNotNull(findViewById);
                cOUIToolbar.getResources().getDimensionPixelSize(R$dimen.photopage_sub_menu_horizontal_margin_for_top_menu);
                cla.w1().k().b.f14056a.intValue();
                Context context = cOUIToolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                boolean isNightMode = COUIDarkModeUtil.isNightMode(context);
                if (!Intrinsics.areEqual(Boolean.valueOf(isNightMode), this.z)) {
                    COUIPopupListWindow cOUIPopupListWindow = this.m;
                    if (cOUIPopupListWindow != null) {
                        cOUIPopupListWindow.setOnItemClickListener(null);
                    }
                    COUIPopupListWindow cOUIPopupListWindow2 = this.m;
                    if (cOUIPopupListWindow2 != null) {
                        cOUIPopupListWindow2.setSubMenuClickListener((COUISubMenuClickListener) null);
                    }
                    COUIPopupListWindow cOUIPopupListWindow3 = this.m;
                    if (cOUIPopupListWindow3 != null) {
                        cOUIPopupListWindow3.setOnDismissListener(null);
                    }
                    COUIPopupListWindow cOUIPopupListWindow4 = new COUIPopupListWindow(context);
                    cOUIPopupListWindow4.setUseBackgroundBlur(true);
                    cOUIPopupListWindow4.setDismissTouchOutside(true);
                    cOUIPopupListWindow4.setDismissWhenWindowSizeChange(false);
                    cOUIPopupListWindow4.getListView().setVerticalScrollBarEnabled(true);
                    this.m = cOUIPopupListWindow4;
                    this.z = Boolean.valueOf(isNightMode);
                }
                COUIPopupListWindow cOUIPopupListWindow5 = this.m;
                if (cOUIPopupListWindow5 == null) {
                    cOUIPopupListWindow5 = new COUIPopupListWindow(context);
                    cOUIPopupListWindow5.setUseBackgroundBlur(true);
                    cOUIPopupListWindow5.setDismissTouchOutside(true);
                    cOUIPopupListWindow5.setDismissWhenWindowSizeChange(false);
                    cOUIPopupListWindow5.getListView().setVerticalScrollBarEnabled(true);
                    this.m = cOUIPopupListWindow5;
                }
                List<kyg.c> list = b2.b;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (kyg.c cVar : list) {
                    Resources resources = cOUIToolbar.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    Integer valueOf = Integer.valueOf(kyg.c(cla.B0(), cVar));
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
                    if (cVar.f) {
                        i2 = 0;
                    } else {
                        i2 = -1;
                    }
                    arrayList.add(new kyg.a(str, i2, cVar.e));
                }
                mjh.a(cOUIPopupListWindow5, findViewById, arrayList, new n(this, b2));
            }
        }
    }

    public final void u(MenuItem menuItem, int i2, Function0<Unit> function0) {
        if (i2 == 0) {
            kg8.c("PhotoTopMenuDecoration", 3, o.INSTANCE);
            return;
        }
        oa1 oa1 = new oa1(this.f7006a.B0(), null, false, new n1h(this, i2), 6);
        LinkedHashMap linkedHashMap = this.o;
        oa1 oa12 = (oa1) linkedHashMap.get(Integer.valueOf(menuItem.getItemId()));
        if (oa12 != null) {
            oa12.a();
        }
        linkedHashMap.put(Integer.valueOf(menuItem.getItemId()), oa1);
        oa1.b(new p(this, menuItem, i2, function0));
    }

    public final void v() {
        ViewParent viewParent;
        ViewGroup viewGroup;
        boolean z;
        ViewParent viewParent2;
        ViewGroup viewGroup2;
        int i2;
        float f2;
        COUIToolbar cOUIToolbar = this.j;
        ColorDrawable colorDrawable = null;
        if (cOUIToolbar != null) {
            viewParent = cOUIToolbar.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewParent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            if (!p()) {
                viewGroup.setBackgroundResource(17170445);
                return;
            }
            cla<PhotoFragment, PhotoViewModel> cla = this.f7006a;
            boolean j2 = brf.j(cla.B0().I());
            if (this.C != j2) {
                z = true;
            } else {
                z = false;
            }
            if (!z || !o()) {
                this.C = j2;
                s(viewGroup);
                return;
            }
            this.C = j2;
            Integer l2 = l();
            if (l2 != null) {
                int intValue = l2.intValue();
                boolean z2 = cla.B0().I().s;
                COUIToolbar cOUIToolbar2 = this.j;
                if (cOUIToolbar2 != null) {
                    viewParent2 = cOUIToolbar2.getParent();
                } else {
                    viewParent2 = null;
                }
                if (viewParent2 instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) viewParent2;
                } else {
                    viewGroup2 = null;
                }
                if (viewGroup2 != null) {
                    Drawable background = viewGroup2.getBackground();
                    if (background instanceof ColorDrawable) {
                        colorDrawable = (ColorDrawable) background;
                    }
                    if (colorDrawable != null) {
                        i2 = colorDrawable.getColor();
                    } else {
                        i2 = intValue;
                    }
                    this.E = Integer.valueOf(intValue);
                    if (!z2 || i2 == intValue) {
                        viewGroup2.setBackgroundColor(intValue);
                        return;
                    }
                    COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                    cOUISpringAnimation.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener(viewGroup2, i2) { // from class: com.oplus.aiunit.vision.k1h
                        public final /* synthetic */ ViewGroup b;
                        public final /* synthetic */ int c;

                        {
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                        public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f3, float f4) {
                            m1h m1h = m1h.this;
                            Intrinsics.checkNotNullParameter(m1h, "this$0");
                            ViewGroup viewGroup3 = this.b;
                            Intrinsics.checkNotNullParameter(viewGroup3, "$toolbarParent");
                            Integer num = m1h.E;
                            if (num != null) {
                                viewGroup3.setBackgroundColor(ColorUtils.blendARGB(this.c, num.intValue(), f3));
                            }
                        }
                    });
                    cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
                    this.D = cOUISpringAnimation;
                    COUISpringForce cOUISpringForce = new COUISpringForce();
                    cOUISpringForce.setBounce(0.0f);
                    if (this.C) {
                        f2 = 0.3f;
                    } else {
                        f2 = 0.25f;
                    }
                    cOUISpringForce.setResponse(f2);
                    COUISpringAnimation cOUISpringAnimation2 = this.D;
                    if (cOUISpringAnimation2 != null) {
                        cOUISpringAnimation2.setSpring(cOUISpringForce);
                    }
                    COUISpringAnimation cOUISpringAnimation3 = this.D;
                    if (cOUISpringAnimation3 != null) {
                        cOUISpringAnimation3.setStartValue(0.0f);
                    }
                    COUISpringAnimation cOUISpringAnimation4 = this.D;
                    if (cOUISpringAnimation4 != null) {
                        cOUISpringAnimation4.setStartVelocity(0.0f);
                    }
                    COUISpringAnimation cOUISpringAnimation5 = this.D;
                    if (cOUISpringAnimation5 != null) {
                        cOUISpringAnimation5.animateToFinalPosition(1.0f);
                    }
                }
            }
        }
    }
}
