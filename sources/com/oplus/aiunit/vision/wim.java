package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.R$id;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ToolbarHelper.kt */
/* loaded from: classes8.dex */
public final class wim extends Lambda implements Function0<Unit> {
    final /* synthetic */ AppBarLayout $appBarLayout;
    final /* synthetic */ boolean $isBackEnabled;
    final /* synthetic */ boolean $isSupportImmersive;
    final /* synthetic */ Function1<Integer, Unit> $onAppBarMeasuredCallback;
    final /* synthetic */ BaseActivity $this_setupToolbar;
    final /* synthetic */ COUIToolbar $toolbar;
    final /* synthetic */ int $topPaddingType;

    /* compiled from: ToolbarHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<View, WindowInsetsCompat, Unit> {
        final /* synthetic */ AppBarLayout $appBarLayout;
        final /* synthetic */ BaseActivity $this_setupToolbar;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseActivity baseActivity, AppBarLayout appBarLayout) {
            super(2);
            this.$this_setupToolbar = baseActivity;
            this.$appBarLayout = appBarLayout;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(View view, WindowInsetsCompat windowInsetsCompat) {
            invoke(view, windowInsetsCompat);
            return Unit.INSTANCE;
        }

        public final void invoke(View view, WindowInsetsCompat windowInsetsCompat) {
            Intrinsics.checkNotNullParameter(view, "v");
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            int B = this.$this_setupToolbar.B(true);
            View view2 = null;
            sum.a("setupToolbar.doOnSystemBarChanged, statusHeight=", B, "ToolbarHelper", null);
            AppBarLayout appBarLayout = this.$appBarLayout;
            int childCount = appBarLayout.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = appBarLayout.getChildAt(i);
                if (childAt.getId() == 999) {
                    view2 = childAt;
                    break;
                }
                i++;
            }
            if (view2 == null) {
                View view3 = new View(this.$this_setupToolbar.getBaseContext());
                view3.setLayoutParams(new ViewGroup.LayoutParams(-1, B));
                view3.setId(999);
                this.$appBarLayout.addView(view3, 0, view3.getLayoutParams());
                return;
            }
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams.height != B) {
                layoutParams.height = B;
                view2.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wim(COUIToolbar cOUIToolbar, BaseActivity baseActivity, AppBarLayout appBarLayout, boolean z, boolean z2, Function1<? super Integer, Unit> function1, int i) {
        super(0);
        this.$toolbar = cOUIToolbar;
        this.$this_setupToolbar = baseActivity;
        this.$appBarLayout = appBarLayout;
        this.$isSupportImmersive = z;
        this.$isBackEnabled = z2;
        this.$onAppBarMeasuredCallback = function1;
        this.$topPaddingType = i;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$2(BaseActivity baseActivity, View view) {
        Intrinsics.checkNotNullParameter(baseActivity, "$this_setupToolbar");
        baseActivity.onBackPressed();
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$4$lambda$3(AppBarLayout appBarLayout, int i, BaseActivity baseActivity, Function1 function1, View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int height;
        int i10;
        Intrinsics.checkNotNullParameter(baseActivity, "$this_setupToolbar");
        Intrinsics.checkNotNullParameter(function1, "$it");
        if (appBarLayout.findViewById(R$id.header_content) == null && (height = appBarLayout.getHeight()) != i9 - i7) {
            if (i == 2) {
                i10 = baseActivity.getResources().getDimensionPixelSize(R$dimen.common_album_set_tab_category_top_padding);
            } else {
                i10 = baseActivity.getResources().getDimensionPixelSize(R$dimen.common_toolbar_category_top_padding);
            }
            function1.invoke(Integer.valueOf(height + i10));
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.$toolbar == null) {
            kg8.o("ToolbarHelper", "AppCompatActivity.setupToolbar. Toolbar shouldn't be null.", null);
            return;
        }
        AppBarLayout appBarLayout = this.$appBarLayout;
        if (appBarLayout == null) {
            kg8.o("ToolbarHelper", "AppCompatActivity.setupToolbar. AppBarLayout shouldn't be null.", null);
            return;
        }
        if (!(appBarLayout.getParent() instanceof CoordinatorLayout)) {
            kg8.o("ToolbarHelper", "AppCompatActivity.setupToolbar. Parent ViewGroup should be CoordinatorLayout, or Behavior can't work.", null);
        }
        if (this.$isSupportImmersive) {
            AppBarLayout appBarLayout2 = this.$appBarLayout;
            a aVar = new a(this.$this_setupToolbar, appBarLayout2);
            if (appBarLayout2 != null) {
                ViewCompat.setOnApplyWindowInsetsListener(appBarLayout2, new o4b(aVar));
            }
        }
        this.$this_setupToolbar.setSupportActionBar(this.$toolbar);
        if (this.$isBackEnabled) {
            ActionBar supportActionBar = this.$this_setupToolbar.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setDisplayHomeAsUpEnabled(true);
            }
            this.$toolbar.setNavigationOnClickListener(new cp3(this.$this_setupToolbar, 2));
        } else {
            ActionBar supportActionBar2 = this.$this_setupToolbar.getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.setDisplayHomeAsUpEnabled(false);
            }
            this.$toolbar.setNavigationOnClickListener(null);
        }
        Function1<Integer, Unit> function1 = this.$onAppBarMeasuredCallback;
        if (function1 != null) {
            AppBarLayout appBarLayout3 = this.$appBarLayout;
            appBarLayout3.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this.$topPaddingType, this.$this_setupToolbar, function1) { // from class: com.oplus.aiunit.vision.vim
                public final /* synthetic */ int b;
                public final /* synthetic */ BaseActivity c;
                public final /* synthetic */ Function1 d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    wim.invoke$lambda$4$lambda$3(AppBarLayout.this, this.b, this.c, this.d, view, i, i2, i3, i4, i5, i6, i7, i8);
                }
            });
        }
    }
}
