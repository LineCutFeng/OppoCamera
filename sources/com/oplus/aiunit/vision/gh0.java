package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.R$drawable;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.support.appcompat.R$attr;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumOrderBinding.kt */
@SourceDebugExtension({"SMAP\nAlbumOrderBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumOrderBinding.kt\ncom/oplus/gallery/business_lib/ui/fragment/AlbumOrderBinding\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n1855#2,2:159\n*S KotlinDebug\n*F\n+ 1 AlbumOrderBinding.kt\ncom/oplus/gallery/business_lib/ui/fragment/AlbumOrderBinding\n*L\n102#1:159,2\n*E\n"})
/* loaded from: classes8.dex */
public final class gh0 {

    /* renamed from: a  reason: collision with root package name */
    public final LifecycleOwner f4580a;
    public final COUIToolbar b;
    public final AlbumViewModel c;
    public int e;
    public final Lazy d = LazyKt.lazy(new b(this));
    public final Lazy f = LazyKt.lazy(new c(this));
    public final Lazy g = LazyKt.lazy(new d(this));

    /* compiled from: AlbumOrderBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Pair<? extends Boolean, ? extends Integer>, Unit> {
        final /* synthetic */ gh0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gh0 gh0) {
            super(1);
            this.this$0 = gh0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Boolean, ? extends Integer> pair) {
            invoke((Pair<Boolean, Integer>) pair);
            return Unit.INSTANCE;
        }

        public final void invoke(Pair<Boolean, Integer> pair) {
            if (pair.getFirst().booleanValue()) {
                this.this$0.d(pair.getSecond().intValue());
            }
        }
    }

    /* compiled from: AlbumOrderBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Context> {
        final /* synthetic */ gh0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gh0 gh0) {
            super(0);
            this.this$0 = gh0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Context invoke() {
            return this.this$0.b.getContext();
        }
    }

    /* compiled from: AlbumOrderBinding.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Map<Integer, ? extends Drawable>> {
        final /* synthetic */ gh0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(gh0 gh0) {
            super(0);
            this.this$0 = gh0;
        }

        /* Return type fixed from 'java.util.Map<java.lang.Integer, android.graphics.drawable.Drawable>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, ? extends Drawable> invoke() {
            return MapsKt.mapOf(TuplesKt.to(0, this.this$0.a().getDrawable(R$drawable.base_album_sort_menu_place_holder)), TuplesKt.to(1, this.this$0.a().getDrawable(R$drawable.base_album_sort_menu_up)), TuplesKt.to(2, this.this$0.a().getDrawable(R$drawable.base_album_sort_menu_down)));
        }
    }

    /* compiled from: AlbumOrderBinding.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Map<Integer, ? extends PopupListItem>> {
        final /* synthetic */ gh0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(gh0 gh0) {
            super(0);
            this.this$0 = gh0;
        }

        /* Return type fixed from 'java.util.Map<java.lang.Integer, com.coui.appcompat.poplist.PopupListItem>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, ? extends PopupListItem> invoke() {
            return MapsKt.mapOf(TuplesKt.to(0, new PopupListItem.Builder().setTitle(this.this$0.a().getString(R$string.base_album_sort_type_taken_time)).setIsChecked(false).setIsEnable(true).setStateIcon(this.this$0.b().get(0)).build()), TuplesKt.to(1, new PopupListItem.Builder().setTitle(this.this$0.a().getString(R$string.base_album_sort_type_modify_time)).setIsChecked(false).setIsEnable(true).setStateIcon(this.this$0.b().get(0)).build()), TuplesKt.to(2, new PopupListItem.Builder().setTitle(this.this$0.a().getString(R$string.base_album_sort_type_name)).setIsChecked(false).setIsEnable(true).setStateIcon(this.this$0.b().get(0)).build()));
        }
    }

    /* compiled from: AlbumOrderBinding.kt */
    /* loaded from: classes8.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f4581a;

        public e(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f4581a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f4581a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f4581a;
        }

        public final int hashCode() {
            return this.f4581a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f4581a.invoke(obj);
        }
    }

    public gh0(LifecycleOwner lifecycleOwner, COUIToolbar cOUIToolbar, AlbumViewModel albumViewModel) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        Intrinsics.checkNotNullParameter(cOUIToolbar, "toolbar");
        Intrinsics.checkNotNullParameter(albumViewModel, "albumViewModel");
        this.f4580a = lifecycleOwner;
        this.b = cOUIToolbar;
        this.c = albumViewModel;
        albumViewModel.f13727a.observe(lifecycleOwner, new e(new a(this)));
    }

    public final Context a() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    public final Map<Integer, Drawable> b() {
        return (Map) this.f.getValue();
    }

    public final Map<Integer, PopupListItem> c() {
        return (Map) this.g.getValue();
    }

    public final void d(int i) {
        boolean z;
        Drawable drawable;
        int i2;
        if (i <= 0) {
            i = this.c.E();
        }
        if (i != this.e) {
            ColorStateList themeAttrColorStateList = COUIThemeUtils.getThemeAttrColorStateList(a(), R$attr.couiColorPrimary);
            boolean contains = fh0.f4130a.contains(Integer.valueOf(i));
            int i3 = 2;
            if (fh0.b(i) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Map<Integer, Drawable> b2 = b();
                if (!contains) {
                    i3 = 1;
                }
                drawable = b2.get(Integer.valueOf(i3));
            } else {
                Map<Integer, Drawable> b3 = b();
                if (contains) {
                    i3 = 1;
                }
                drawable = b3.get(Integer.valueOf(i3));
            }
            if (drawable != null) {
                DrawableCompat.setTintList(drawable, themeAttrColorStateList);
                int b4 = fh0.b(this.e);
                int b5 = fh0.b(i);
                PopupListItem popupListItem = c().get(Integer.valueOf(b4));
                if (popupListItem != null) {
                    popupListItem.setChecked(false);
                }
                PopupListItem popupListItem2 = c().get(Integer.valueOf(b4));
                if (popupListItem2 != null) {
                    popupListItem2.setStateIcon(b().get(0));
                }
                PopupListItem popupListItem3 = c().get(Integer.valueOf(b4));
                if (popupListItem3 != null) {
                    if (COUIDarkModeUtil.isNightMode(a())) {
                        i2 = -1;
                    } else {
                        i2 = ViewCompat.MEASURED_STATE_MASK;
                    }
                    popupListItem3.setTitleColorList(ColorStateList.valueOf(i2));
                }
                PopupListItem popupListItem4 = c().get(Integer.valueOf(b5));
                if (popupListItem4 != null) {
                    popupListItem4.setChecked(true);
                }
                PopupListItem popupListItem5 = c().get(Integer.valueOf(b5));
                if (popupListItem5 != null) {
                    popupListItem5.setStateIcon(drawable);
                }
                PopupListItem popupListItem6 = c().get(Integer.valueOf(b5));
                if (popupListItem6 != null) {
                    popupListItem6.setTitleColorList(themeAttrColorStateList);
                }
                this.e = i;
            }
        }
    }
}
