package com.oplus.aiunit.vision;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GalleryGridLayoutManager;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.l99;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$menu;
import com.oplus.gallery.photoeditor.R$style;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter;
import com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StickerManagement.kt */
@SourceDebugExtension({"SMAP\nStickerManagement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerManagement.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/ui/StickerManagement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,355:1\n1#2:356\n*E\n"})
/* loaded from: classes10.dex */
public class ial extends Dialog {
    public static final /* synthetic */ int v = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f5411a;
    public View b;
    public SystemBarController c;
    public l99 d;
    public GalleryGridLayoutManager e;
    public int f;
    public sal g;
    public final kw6.b h = new kw6.b(0);
    public final Lazy i = LazyKt.lazy(new b(this));
    public final Lazy j = LazyKt.lazy(new a(this));
    public COUIToolbar k;
    public MenuItem l;
    public MenuItem m;
    public MenuItem n;
    public ImageView o;
    public View p;
    public TextView q;
    public COUIRecyclerView r;
    public StickerManagementAdapter s;
    public er4 t;
    public boolean u;

    /* compiled from: StickerManagement.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Float> {
        final /* synthetic */ ial this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ial ial) {
            super(0);
            this.this$0 = ial;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf((float) Math.ceil((double) this.this$0.f5411a.getResources().getDimension(R$dimen.picture3d_sticker_recycle_bin_grid_padding_top)));
        }
    }

    /* compiled from: StickerManagement.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ ial this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ial ial) {
            super(0);
            this.this$0 = ial;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getContext().getResources().getDimensionPixelSize(R$dimen.picture3d_sticker_grid_view_select_padding));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ial(Context context) {
        super(context, R$style.picture3d_StickerRecycleDialogStyle_UpDown_NoActionBar);
        Intrinsics.checkNotNullParameter(context, "stickerContext");
        this.f5411a = context;
    }

    public void a() {
        throw null;
    }

    public final int b() {
        return ((Number) this.i.getValue()).intValue();
    }

    public final void c(MenuItem menuItem) {
        Integer num;
        if (menuItem != null) {
            num = Integer.valueOf(menuItem.getItemId());
        } else {
            num = null;
        }
        int i = R$id.sticker_manage_add;
        if (num == null || num.intValue() != i) {
            int i2 = R$id.sticker_manage_edit;
            if (num != null && num.intValue() == i2) {
                a();
                return;
            }
            int i3 = R$id.sticker_manage_select_all;
            if (num != null && num.intValue() == i3) {
                ((qal) this).y.P(!this.u);
            }
        }
    }

    public final void d(int i) {
        sal sal = this.g;
        if (sal != null) {
            if (i <= 0) {
                i = sal.e;
            }
            this.h.a(i, kw6.g(i), sal.d, sal.b, sal.c, sal.f9827a);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        View view;
        View view2;
        ImageView imageView;
        int i;
        int i2;
        sal sal;
        MenuItem menuItem;
        MenuItem menuItem2;
        MenuItem menuItem3;
        boolean z;
        super.onCreate(bundle);
        COUIThemeOverlay.getInstance().applyThemeOverlays(getContext());
        Window window = getWindow();
        COUIRecyclerView cOUIRecyclerView = null;
        if (window != null) {
            view = window.getDecorView();
        } else {
            view = null;
        }
        if (view != null) {
            view.setSystemUiVisibility(1024);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setUiOptions(1);
        }
        SystemBarController systemBarController = new SystemBarController(getWindow());
        Context context = getContext();
        int i3 = R$color.picture3d_editor_background_editable;
        int color = context.getColor(i3);
        SystemBarController.Impl impl = systemBarController.b;
        SystemBarController systemBarController2 = SystemBarController.this;
        qol.a(impl, systemBarController2.f14020a, "setStatusBarColor");
        Window window3 = systemBarController2.f14020a;
        int i4 = 0;
        if (window3 != null) {
            window3.setStatusBarColor(color);
            if (color != 0) {
                z = true;
            } else {
                z = false;
            }
            window3.setStatusBarContrastEnforced(z);
        }
        systemBarController.y(getContext().getColor(i3));
        this.c = systemBarController;
        Resources resources = getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        md5.e(resources, false, false);
        setContentView(R$layout.picture3d_editor_sticker_recycle_bin_layout);
        View findViewById = findViewById(R$id.sticker_recycle_layout);
        hal hal = new hal(this, findViewById);
        if (findViewById != null) {
            ViewCompat.setOnApplyWindowInsetsListener(findViewById, new o4b(hal));
        }
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar_sticker_manage);
        if (cOUIToolbar != null) {
            cOUIToolbar.inflateMenu(R$menu.picture3d_sticker_management_menu);
            int i5 = R$color.picture3d_sticker_management_toolbar_title_color;
            Context context2 = this.f5411a;
            cOUIToolbar.setTitleTextColor(ContextCompat.getColor(context2, i5));
            cOUIToolbar.setSubtitleTextColor(ContextCompat.getColor(context2, R$color.picture3d_sticker_management_toolbar_subtitle_color));
            cOUIToolbar.setOverflowIcon(ContextCompat.getDrawable(context2, R$drawable.base_menu_ic_more_sliding_up));
            Menu menu = cOUIToolbar.getMenu();
            if (menu != null) {
                menuItem = menu.findItem(R$id.sticker_manage_add);
            } else {
                menuItem = null;
            }
            this.l = menuItem;
            Menu menu2 = cOUIToolbar.getMenu();
            if (menu2 != null) {
                menuItem2 = menu2.findItem(R$id.sticker_manage_edit);
            } else {
                menuItem2 = null;
            }
            this.m = menuItem2;
            Menu menu3 = cOUIToolbar.getMenu();
            if (menu3 != null) {
                menuItem3 = menu3.findItem(R$id.sticker_manage_select_all);
            } else {
                menuItem3 = null;
            }
            this.n = menuItem3;
            cOUIToolbar.setOnMenuItemClickListener(new uij(this, 4));
        } else {
            cOUIToolbar = null;
        }
        this.k = cOUIToolbar;
        MenuItem menuItem4 = this.n;
        if (menuItem4 != null) {
            view2 = menuItem4.getActionView();
        } else {
            view2 = null;
        }
        if (view2 instanceof ImageView) {
            imageView = (ImageView) view2;
        } else {
            imageView = null;
        }
        this.o = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new g36(this, 3));
        }
        this.b = findViewById(R$id.divider);
        this.p = findViewById(R$id.view_divider);
        TextView textView = (TextView) findViewById(R$id.delete_sticker);
        this.q = textView;
        if (textView != null) {
            textView.setOnClickListener(new fal(this, 0));
        }
        COUIRecyclerView cOUIRecyclerView2 = (COUIRecyclerView) findViewById(R$id.sticker_recycle_bin_recycler_view);
        if (cOUIRecyclerView2 != null) {
            d(cOUIRecyclerView2.getWidth());
            int width = cOUIRecyclerView2.getWidth();
            if (width <= 0 && (sal = this.g) != null) {
                width = sal.e;
            }
            int g = kw6.g(width);
            l99.a aVar = new l99.a();
            kw6.b bVar = this.h;
            aVar.g(bVar.b);
            sal sal2 = this.g;
            if (sal2 != null) {
                i4 = sal2.e;
            }
            aVar.f(i4);
            int i6 = bVar.b;
            if (i6 == 1) {
                i = b() + bVar.e;
            } else {
                i = bVar.e + ((b() * i6) / (bVar.b - 1));
            }
            aVar.e(i);
            aVar.d = g;
            l99 a2 = aVar.a();
            a2.h = bVar.c - b();
            RectF rectF = a2.g;
            int i7 = bVar.b;
            if (i7 == 1) {
                i2 = b() + bVar.d;
            } else {
                i2 = ((b() * i7) / (bVar.b - 1)) + bVar.d;
            }
            rectF.bottom = (float) i2;
            this.d = a2;
            GalleryGridLayoutManager galleryGridLayoutManager = new GalleryGridLayoutManager(cOUIRecyclerView2, a2);
            this.e = galleryGridLayoutManager;
            cOUIRecyclerView2.setLayoutManager(galleryGridLayoutManager);
            cOUIRecyclerView2.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.gal
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view3, int i8, int i9, int i10, int i11) {
                    View view4;
                    ial ial = ial.this;
                    Intrinsics.checkNotNullParameter(ial, "this$0");
                    ial.getClass();
                    GalleryGridLayoutManager galleryGridLayoutManager2 = ial.e;
                    if (galleryGridLayoutManager2 != null) {
                        ial.f = qmi.a(galleryGridLayoutManager2);
                    }
                    View view5 = ial.b;
                    if (view5 != null) {
                        COUIRecyclerView cOUIRecyclerView3 = ial.r;
                        if (cOUIRecyclerView3 != null) {
                            view4 = cOUIRecyclerView3.getChildAt(0);
                        } else {
                            view4 = null;
                        }
                        if (ial.f == 0 && view4 != null && ((float) view4.getTop()) <= ((Number) ial.j.getValue()).floatValue() && view4.getTop() > 0) {
                            view5.setVisibility(4);
                        } else if (view5.getVisibility() == 4) {
                            view5.setVisibility(0);
                        }
                    }
                }
            });
            cOUIRecyclerView = cOUIRecyclerView2;
        }
        this.r = cOUIRecyclerView;
        l99 l99 = this.d;
        if (l99 != null && cOUIRecyclerView != null) {
            cOUIRecyclerView.addItemDecoration(new GridItemGapDecoration(l99));
        }
    }
}
