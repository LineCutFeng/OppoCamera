package com.oplus.gallery.albumsetpage.selection.albums.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.asj;
import com.oplus.aiunit.vision.bsj;
import com.oplus.aiunit.vision.bx4;
import com.oplus.aiunit.vision.csj;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.dj0;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.ekb;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fsj;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.i9d;
import com.oplus.aiunit.vision.ina;
import com.oplus.aiunit.vision.j0d;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.k9d;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lm0;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.oya;
import com.oplus.aiunit.vision.p9d;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.pxa;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.rxi;
import com.oplus.aiunit.vision.sxi;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.txi;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.uyk;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.w85;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.zrj;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumPanelDialog;
import com.oplus.gallery.albumsetpage.selection.albums.view.SelectionAlbumSetItemGapDecoration;
import com.oplus.gallery.albumsetpage.selection.albums.viewmodel.SelectionAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionToolBar;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumTitleViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.drag.DraggableListAdapter;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.selectionpage.SelectAlbumInputData;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.framework.abilities.data.sortablemodel.AllSelectableAlbumSetModel;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SelectionAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/albums/ui/SelectionAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/selection/albums/ui/SelectionAlbumSetFragment\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,525:1\n29#2:526\n81#3:527\n147#4,8:528\n*S KotlinDebug\n*F\n+ 1 SelectionAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/selection/albums/ui/SelectionAlbumSetFragment\n*L\n297#1:526\n297#1:527\n364#1:528,8\n*E\n"})
/* loaded from: classes8.dex */
public class SelectionAlbumSetFragment extends BaseAlbumSetFragment {
    public static final /* synthetic */ int Q0 = 0;
    public Context G0;
    public AppCompatImageView H0;
    public SelectAlbumInputData J0;
    public k9d K0;
    public Runnable L0;
    public dj0 P0;
    public final boolean I0 = true;
    public String M0 = "";
    public String N0 = "";
    public final Lazy O0 = LazyKt.lazy(new i(this));

    /* compiled from: SelectionAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public final class a extends TemplateFragment.b {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void L0() {
            SelectionToolBar selectionToolBar;
            int i = SelectionAlbumSetFragment.Q0;
            SelectionAlbumSetFragment selectionAlbumSetFragment = SelectionAlbumSetFragment.this;
            COUIToolbar cOUIToolbar = selectionAlbumSetFragment.F;
            if (cOUIToolbar instanceof SelectionToolBar) {
                selectionToolBar = (SelectionToolBar) cOUIToolbar;
            } else {
                selectionToolBar = null;
            }
            if (selectionToolBar != null) {
                selectionToolBar.setHavePaddingTop(!(selectionAlbumSetFragment.getParentFragment() instanceof PanelFragment));
            }
            TemplateFragment.t3(selectionAlbumSetFragment, false);
            selectionAlbumSetFragment.setHasOptionsMenu(true);
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void f1(boolean z) {
            int i = SelectionAlbumSetFragment.Q0;
            COUIToolbar cOUIToolbar = SelectionAlbumSetFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setIsTitleCenterStyle(z);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void h(boolean z) {
            CharSequence charSequence;
            SelectionAlbumSetFragment selectionAlbumSetFragment = SelectionAlbumSetFragment.this;
            if (selectionAlbumSetFragment.J0 == null) {
                charSequence = selectionAlbumSetFragment.getText(R$string.base_move_to_album);
            } else {
                charSequence = selectionAlbumSetFragment.J4().getTitle();
            }
            int i = SelectionAlbumSetFragment.Q0;
            COUIToolbar cOUIToolbar = selectionAlbumSetFragment.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(charSequence);
            }
            f1(true);
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setTitle(CharSequence charSequence) {
            int i = SelectionAlbumSetFragment.Q0;
            COUIToolbar cOUIToolbar = SelectionAlbumSetFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(charSequence);
            }
        }
    }

    /* compiled from: SelectionAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ SelectionAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SelectionAlbumSetFragment selectionAlbumSetFragment) {
            super(0);
            this.this$0 = selectionAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            SelectionAlbumSetFragment selectionAlbumSetFragment = this.this$0;
            int i2 = SelectionAlbumSetFragment.Q0;
            SelectionAlbumSetViewModel K4 = selectionAlbumSetFragment.K4();
            AllSelectableAlbumSetModel allSelectableAlbumSetModel = null;
            if (K4 == null) {
                return null;
            }
            if (K4.getModel() == null) {
                kg8.o("SelectionAlbumSetViewModel", "Call getNewAlbumIndex error : model is null !", null);
            } else {
                com.oplus.gallery.framework.abilities.data.model.a<wmc> model = K4.getModel();
                if (model instanceof AllSelectableAlbumSetModel) {
                    allSelectableAlbumSetModel = (AllSelectableAlbumSetModel) model;
                }
                if (allSelectableAlbumSetModel != null) {
                    i = allSelectableAlbumSetModel.getMyAlbumTitleIndex();
                    return Integer.valueOf(i);
                }
            }
            i = -1;
            return Integer.valueOf(i);
        }
    }

    /* compiled from: SelectionAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SelectionAlbumSetFragment selectionAlbumSetFragment) {
            super(0);
            this.this$0 = selectionAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionAlbumSetFragment selectionAlbumSetFragment = this.this$0;
            int i = SelectionAlbumSetFragment.Q0;
            return Boolean.valueOf(selectionAlbumSetFragment.B4());
        }
    }

    /* compiled from: SelectionAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionAlbumSetFragment selectionAlbumSetFragment) {
            super(0);
            this.this$0 = selectionAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionAlbumSetFragment selectionAlbumSetFragment = this.this$0;
            int i = SelectionAlbumSetFragment.Q0;
            return Boolean.valueOf(selectionAlbumSetFragment.z4());
        }
    }

    /* compiled from: SelectionAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ SelectionAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SelectionAlbumSetFragment selectionAlbumSetFragment) {
            super(0);
            this.this$0 = selectionAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            SelectionAlbumSetFragment selectionAlbumSetFragment = this.this$0;
            int i = SelectionAlbumSetFragment.Q0;
            return Integer.valueOf(selectionAlbumSetFragment.G3());
        }
    }

    /* compiled from: SelectionAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SelectionAlbumSetFragment selectionAlbumSetFragment) {
            super(0);
            this.this$0 = selectionAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionAlbumSetFragment selectionAlbumSetFragment = this.this$0;
            int i = SelectionAlbumSetFragment.Q0;
            return Boolean.valueOf(selectionAlbumSetFragment.B4());
        }
    }

    /* compiled from: SelectionAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SelectionAlbumSetFragment selectionAlbumSetFragment) {
            super(0);
            this.this$0 = selectionAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionAlbumSetFragment selectionAlbumSetFragment = this.this$0;
            int i = SelectionAlbumSetFragment.Q0;
            return Boolean.valueOf(selectionAlbumSetFragment.z4());
        }
    }

    /* compiled from: SelectionAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends n58 {
        public final /* synthetic */ SelectionAlbumSetFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SelectionAlbumSetFragment selectionAlbumSetFragment) {
            super(selectionAlbumSetFragment);
            this.b = selectionAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            SelectionAlbumSetFragment selectionAlbumSetFragment = this.b;
            selectionAlbumSetFragment.O1(!(selectionAlbumSetFragment.getParentFragment() instanceof PanelFragment));
            selectionAlbumSetFragment.y(0);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            SelectionAlbumSetFragment selectionAlbumSetFragment = this.b;
            int i = 0;
            selectionAlbumSetFragment.y(0);
            if (!(selectionAlbumSetFragment.getParentFragment() instanceof PanelFragment)) {
                selectionAlbumSetFragment.q(!COUIDarkModeUtil.isNightMode(selectionAlbumSetFragment.getContext()));
                Insets d = qol.d(windowInsetsCompat, true);
                if (selectionAlbumSetFragment.W()) {
                    i = d.bottom;
                }
                selectionAlbumSetFragment.I0(d.left, d.top, d.right, i);
            }
        }
    }

    /* compiled from: SelectionAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Integer> {
        final /* synthetic */ SelectionAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(SelectionAlbumSetFragment selectionAlbumSetFragment) {
            super(0);
            this.this$0 = selectionAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = this.this$0.G0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customContext");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.album_move_to_drawable_size));
        }
    }

    /* compiled from: SelectionAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ SelectionAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(SelectionAlbumSetFragment selectionAlbumSetFragment) {
            super(0);
            this.this$0 = selectionAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Fragment parentFragment = this.this$0.getParentFragment();
            SelectionAlbumPanelDialog selectionAlbumPanelDialog = null;
            Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            if (parentFragment2 instanceof SelectionAlbumPanelDialog) {
                selectionAlbumPanelDialog = (SelectionAlbumPanelDialog) parentFragment2;
            }
            if (selectionAlbumPanelDialog != null) {
                selectionAlbumPanelDialog.z = true;
                selectionAlbumPanelDialog.dismiss();
            }
        }
    }

    public SelectionAlbumSetFragment() {
        dj0 dj0;
        int S2 = S2();
        Rect rect = ogj.f8043a;
        if (ogj.q(S2) < 600) {
            dj0 = new uyk(S2);
        } else if (ogj.q(S2) < 840) {
            dj0 = new j0d(S2);
        } else {
            dj0 = new ekb(S2);
        }
        this.P0 = dj0;
    }

    public static final Bitmap G4(SelectionAlbumSetFragment selectionAlbumSetFragment, fue fue) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        pxa a2;
        Context context = selectionAlbumSetFragment.getContext();
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(dka.class);
        } else {
            autoCloseable = null;
        }
        dka dka = (dka) autoCloseable;
        if (dka == null) {
            return null;
        }
        MediaObject g2 = j45.g(fue);
        Intrinsics.checkNotNull(g2, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
        sxi b2 = txi.b((qlc) g2);
        if (b2 == null || (a2 = dka.a.a(dka, b2, new rxi(m6m.d(0), 0, 0, null, null, null, 62), null, 12)) == null) {
            return null;
        }
        return (Bitmap) a2.f8733a;
    }

    public static final Bitmap H4(SelectionAlbumSetFragment selectionAlbumSetFragment, Uri uri) {
        Context context = selectionAlbumSetFragment.G0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customContext");
            context = null;
        }
        String c2 = t0d.c(context, uri);
        try {
            Result.Companion companion = Result.Companion;
            if (t0d.n(c2)) {
                Context context2 = selectionAlbumSetFragment.G0;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("customContext");
                    context2 = null;
                }
                ParcelFileDescriptor openFileDescriptor = context2.getContentResolver().openFileDescriptor(uri, "r");
                if (openFileDescriptor == null) {
                    return null;
                }
                Bitmap d2 = w85.d(openFileDescriptor, true);
                CloseableKt.closeFinally(openFileDescriptor, null);
                return d2;
            } else if (!t0d.j(c2)) {
                return null;
            } else {
                Context context3 = selectionAlbumSetFragment.G0;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("customContext");
                    context3 = null;
                }
                ParcelFileDescriptor openFileDescriptor2 = context3.getContentResolver().openFileDescriptor(uri, "r");
                if (openFileDescriptor2 == null) {
                    return null;
                }
                Context context4 = selectionAlbumSetFragment.G0;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("customContext");
                    context4 = null;
                }
                int dimensionPixelSize = context4.getResources().getDimensionPixelSize(R$dimen.album_move_to_drawable_single_drawable_size);
                Bitmap h2 = oya.h(openFileDescriptor2, dimensionPixelSize, dimensionPixelSize);
                CloseableKt.closeFinally(openFileDescriptor2, null);
                return h2;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c3 = vp1.c(th);
            if (c3 == null) {
                return null;
            }
            kg8.e("SelectionAlbumSetFragment", "getBitmapFromUri-e:", c3);
            return null;
        }
    }

    public static final void I4(SelectionAlbumSetFragment selectionAlbumSetFragment, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3) {
        AppCompatImageView appCompatImageView = selectionAlbumSetFragment.H0;
        Context context = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbnailView");
            appCompatImageView = null;
        }
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        Lazy lazy = selectionAlbumSetFragment.O0;
        layoutParams.width = ((Number) lazy.getValue()).intValue();
        layoutParams.height = ((Number) lazy.getValue()).intValue();
        AppCompatImageView appCompatImageView2 = selectionAlbumSetFragment.H0;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbnailView");
            appCompatImageView2 = null;
        }
        Context context2 = selectionAlbumSetFragment.G0;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customContext");
        } else {
            context = context2;
        }
        appCompatImageView2.setImageDrawable(new p9d(context, CollectionsKt.arrayListOf(bitmap, bitmap2, bitmap3)));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    public final int A4(int i2) {
        Integer thumbnailType = J4().getThumbnailType();
        if (thumbnailType != null) {
            return thumbnailType.intValue();
        }
        return m6m.d(i2);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void B3() {
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new SelectionAlbumSetItemGapDecoration(new b(this)));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    @SuppressLint({"WrongConstant"})
    /* renamed from: C4 */
    public final void o(int i2, int i3, View view, AlbumViewData albumViewData) {
        Fragment fragment;
        SelectionAlbumPanelDialog selectionAlbumPanelDialog;
        SelectionOtherAlbumSetFragment selectionOtherAlbumSetFragment;
        String str = null;
        kg8.e("SelectionAlbumSetFragment", "onItemClick: viewData: " + albumViewData, null);
        Context context = getContext();
        if (context != null && !e8k.g() && albumViewData != null) {
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            if (Intrinsics.areEqual(albumViewData.getModelType(), "/Local/OtherAlbumSet")) {
                Fragment parentFragment = getParentFragment();
                if (parentFragment != null) {
                    fragment = parentFragment.getParentFragment();
                } else {
                    fragment = null;
                }
                if (fragment instanceof SelectionAlbumPanelDialog) {
                    selectionAlbumPanelDialog = (SelectionAlbumPanelDialog) fragment;
                } else {
                    selectionAlbumPanelDialog = null;
                }
                if (selectionAlbumPanelDialog != null) {
                    Fragment a2 = i58.a(new pkh("router://base/selection_other_album_set_fragment"));
                    if (a2 instanceof SelectionOtherAlbumSetFragment) {
                        selectionOtherAlbumSetFragment = (SelectionOtherAlbumSetFragment) a2;
                    } else {
                        selectionOtherAlbumSetFragment = null;
                    }
                    if (selectionOtherAlbumSetFragment != null) {
                        selectionOtherAlbumSetFragment.setArguments(getArguments());
                        Intrinsics.checkNotNullParameter(selectionOtherAlbumSetFragment, "fragment");
                        selectionAlbumPanelDialog.B++;
                        Integer valueOf = Integer.valueOf(selectionAlbumPanelDialog.V1());
                        Integer valueOf2 = Integer.valueOf(selectionAlbumPanelDialog.V1());
                        PanelFragment panelFragment = new PanelFragment();
                        panelFragment.setContentFragment(selectionOtherAlbumSetFragment);
                        panelFragment.setToolbarEnable(false);
                        panelFragment.setTitle(null);
                        panelFragment.setPreventDismissEnable(false);
                        panelFragment.setDefaultMenuEnable(false);
                        panelFragment.setMenuLayoutId(0);
                        panelFragment.setDragViewVisibility(4);
                        panelFragment.setBackgroundColor(valueOf);
                        panelFragment.setNavColor(valueOf2);
                        panelFragment.setDialogOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.wrj
                            @Override // android.content.DialogInterface.OnKeyListener
                            public final boolean onKey(DialogInterface dialogInterface, int i4, KeyEvent keyEvent) {
                                int i5 = SelectionAlbumPanelDialog.C;
                                SelectionAlbumPanelDialog selectionAlbumPanelDialog2 = SelectionAlbumPanelDialog.this;
                                Intrinsics.checkNotNullParameter(selectionAlbumPanelDialog2, "this$0");
                                if (i4 != 4 || keyEvent.getAction() != 1) {
                                    return false;
                                }
                                selectionAlbumPanelDialog2.backToFirstPanel();
                                return true;
                            }
                        });
                        selectionAlbumPanelDialog.replacePanelFragment(panelFragment);
                    }
                }
            } else if (Intrinsics.areEqual(albumViewData.getModelType(), "/Local/CreateNewAlbumModel")) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    new bx4(activity, new zrj(this)).a();
                }
            } else {
                fue b2 = fue.b(albumViewData.getId());
                Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
                wmc h2 = j45.h(b2);
                if (h2 != null) {
                    if ((h2.h() & 17179869184L) != 0 && (J4().getMediaType() & 1) == 0) {
                        int i4 = J4().getModelBundle().getInt("not_support_tip_id", 0);
                        if (i4 == 0) {
                            kg8.K("SelectionAlbumSetFragment", "onItemClick: tip id is invalid", null);
                        } else {
                            kim.g(i4);
                        }
                    } else if (Intrinsics.areEqual(J4().getFromPath(), albumViewData.getId())) {
                        kim.h(context.getResources().getQuantityString(R$plurals.base_item_already_exist, J4().getMoveCount()));
                    } else {
                        if (K4() != null) {
                            str = SelectionAlbumSetViewModel.C(albumViewData, h2);
                        }
                        String title = albumViewData.getTitle();
                        if (!(title == null || str == null)) {
                            fn0.b(this.N0, this.M0, title, str);
                        }
                        M4(i2, new asj(this, i2));
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final TemplateFragment.b E3() {
        return new a();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<AlbumViewData>> F3() {
        int i2;
        SelectInputData selectInputData;
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            ina ina = this.k0;
            c cVar = new c(this);
            d dVar = new d(this);
            Bundle arguments = getArguments();
            if (arguments == null || (selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key", SelectInputData.class)) == null) {
                i2 = 0;
            } else {
                i2 = selectInputData.getPlaceHolderResId();
            }
            arrayList.add(new dbb(AlbumViewData.class, new lm0(context, false, ina, cVar, dVar, i2)));
            Context context2 = this.G0;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customContext");
                context2 = null;
            }
            fsj fsj = new fsj(context2, this.k0, new e(this), new f(this), new g(this));
            fsj.t = true;
            Unit unit = Unit.INSTANCE;
            arrayList.add(new dbb(AlbumTitleViewData.class, fsj));
        }
        return arrayList;
    }

    public final SelectAlbumInputData J4() {
        SelectAlbumInputData selectAlbumInputData = this.J0;
        if (selectAlbumInputData != null) {
            return selectAlbumInputData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectAlbumInputData");
        return null;
    }

    public final SelectionAlbumSetViewModel K4() {
        AndroidViewModel androidViewModel = this.k0;
        if (androidViewModel instanceof SelectionAlbumSetViewModel) {
            return (SelectionAlbumSetViewModel) androidViewModel;
        }
        return null;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final BaseListAdapter<AlbumViewData> L3() {
        DraggableListAdapter draggableListAdapter;
        BaseListAdapter<AlbumViewData> L3 = super.L3();
        if (L3 instanceof DraggableListAdapter) {
            draggableListAdapter = (DraggableListAdapter) L3;
        } else {
            draggableListAdapter = null;
        }
        if (draggableListAdapter != null) {
            ((DraggableListAdapter) L3).D = false;
        }
        return L3;
    }

    public final Context L4() {
        Context requireContext = requireContext();
        Configuration configuration = new Configuration(requireContext().getResources().getConfiguration());
        Rect rect = ogj.f8043a;
        configuration.screenWidthDp = ogj.q(S2());
        Context createConfigurationContext = requireContext.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(createConfigurationContext, "createConfigurationContext(...)");
        return createConfigurationContext;
    }

    public final void M4(int i2, Function0<Unit> function0) {
        AllSelectableAlbumSetModel allSelectableAlbumSetModel;
        Fragment fragment;
        View H = O3().H(i2);
        AppCompatImageView appCompatImageView = null;
        PanelDialog panelDialog = null;
        if (H == null) {
            kg8.e("SelectionAlbumSetFragment", "startAnimation: targetView is null", null);
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null) {
                fragment = parentFragment.getParentFragment();
            } else {
                fragment = null;
            }
            if (fragment instanceof PanelDialog) {
                panelDialog = (PanelDialog) fragment;
            }
            if (panelDialog != null) {
                panelDialog.dismiss();
                return;
            }
            return;
        }
        O3().n = null;
        SelectionAlbumSetViewModel K4 = K4();
        if (K4 != null) {
            if (K4.getModel() == null) {
                kg8.o("SelectionAlbumSetViewModel", "Call unregisterContentChangedListener error : model is null !", null);
            } else {
                com.oplus.gallery.framework.abilities.data.model.a<wmc> model = K4.getModel();
                if (model instanceof AllSelectableAlbumSetModel) {
                    allSelectableAlbumSetModel = (AllSelectableAlbumSetModel) model;
                } else {
                    allSelectableAlbumSetModel = null;
                }
                if (allSelectableAlbumSetModel != null) {
                    allSelectableAlbumSetModel.unregisterContentChangedListener();
                }
            }
        }
        function0.invoke();
        AppCompatImageView appCompatImageView2 = this.H0;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbnailView");
        } else {
            appCompatImageView = appCompatImageView2;
        }
        k9d k9d = new k9d(appCompatImageView, H);
        j jVar = new j(this);
        int[] iArr = new int[2];
        View view = k9d.f6235a;
        view.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        View view2 = k9d.b;
        view2.getLocationInWindow(iArr2);
        float f2 = (float) iArr[0];
        float f3 = (float) iArr[1];
        float width = (float) (((view2.getWidth() / 2) + iArr2[0]) - (view.getWidth() / 2));
        int height = view2.getHeight();
        if (height == 0) {
            height = view2.getWidth();
        }
        float height2 = (float) (((height / 2) + iArr2[1]) - (view.getHeight() / 2));
        Path path = new Path();
        path.moveTo(f2, f3);
        path.quadTo((f2 + width) / ((float) 2), (f3 + height2) / ((float) 6), width, height2);
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, pathMeasure.getLength());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(pathMeasure, k9d, iArr, jVar) { // from class: com.oplus.aiunit.vision.h9d

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ PathMeasure f4981a;
            public final /* synthetic */ k9d b;
            public final /* synthetic */ int[] c;
            public final /* synthetic */ Function0 d;

            {
                this.f4981a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PathMeasure pathMeasure2 = this.f4981a;
                Intrinsics.checkNotNullParameter(pathMeasure2, "$pathMeasure");
                k9d k9d2 = this.b;
                Intrinsics.checkNotNullParameter(k9d2, "this$0");
                int[] iArr3 = this.c;
                Intrinsics.checkNotNullParameter(iArr3, "$startPos");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                pathMeasure2.getPosTan(floatValue, k9d2.d, null);
                float[] fArr = k9d2.d;
                float f4 = fArr[0] - ((float) iArr3[0]);
                View view3 = k9d2.f6235a;
                view3.setTranslationX(f4);
                view3.setTranslationY(fArr[1] - ((float) iArr3[1]));
                if (((double) floatValue) > ((double) pathMeasure2.getLength()) * 0.7d) {
                    Rect rect = new Rect();
                    Rect rect2 = new Rect();
                    View view4 = k9d2.b;
                    view4.getGlobalVisibleRect(rect2);
                    view3.getGlobalVisibleRect(rect);
                    if (Rect.intersects(rect, rect2) && !k9d2.c) {
                        k9d2.c = true;
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view4, "scaleX", 1.0f, 1.08f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view4, "scaleY", 1.0f, 1.08f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view4, "scaleX", 1.08f, 1.0f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view4, "scaleY", 1.08f, 1.0f);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ofFloat2, ofFloat3);
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.playTogether(ofFloat4, ofFloat5);
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        animatorSet3.setDuration(200L);
                        animatorSet3.playSequentially(animatorSet, animatorSet2);
                        animatorSet3.setInterpolator(k9d.g);
                        animatorSet3.addListener(new j9d(this.d));
                        animatorSet3.start();
                        k9d2.f = animatorSet3;
                    }
                }
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ofFloat2.setStartDelay(200);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(k9d.h);
        animatorSet.setDuration(400L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.addListener(new i9d(k9d, jVar));
        animatorSet.start();
        k9d.e = animatorSet;
        this.K0 = k9d;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int S2() {
        Fragment fragment;
        PanelDialog panelDialog;
        Fragment parentFragment = getParentFragment();
        Integer num = null;
        if (parentFragment != null) {
            fragment = parentFragment.getParentFragment();
        } else {
            fragment = null;
        }
        if (fragment instanceof PanelDialog) {
            panelDialog = (PanelDialog) fragment;
        } else {
            panelDialog = null;
        }
        if (panelDialog != null) {
            num = panelDialog.O1();
        }
        if (num == null) {
            return super.S2();
        }
        return num.intValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int S3(int i2, uln uln, int i3) {
        AllSelectableAlbumSetModel allSelectableAlbumSetModel;
        SelectionAlbumSetViewModel K4 = K4();
        if (K4 == null) {
            return 1;
        }
        com.oplus.gallery.framework.abilities.data.model.a<wmc> model = K4.getModel();
        Integer num = null;
        if (model instanceof AllSelectableAlbumSetModel) {
            allSelectableAlbumSetModel = (AllSelectableAlbumSetModel) model;
        } else {
            allSelectableAlbumSetModel = null;
        }
        if (allSelectableAlbumSetModel == null) {
            kg8.o("SelectionAlbumSetViewModel", "Call unregisterContentChangedListener error : model is null !", null);
        } else if (i2 == allSelectableAlbumSetModel.getMyAlbumTitleIndex()) {
            num = Integer.valueOf(i3);
        } else {
            num = 1;
        }
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean T3() {
        return this.I0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        dj0 dj0;
        Intrinsics.checkNotNullParameter(context, "context");
        int S2 = S2();
        Rect rect = ogj.f8043a;
        if (ogj.q(S2) < 600) {
            dj0 = new uyk(S2);
        } else if (ogj.q(S2) < 840) {
            dj0 = new j0d(S2);
        } else {
            dj0 = new ekb(S2);
        }
        this.P0 = dj0;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.album_selection_set_recyclerview_horizontal_padding);
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setPaddingRelative(dimensionPixelSize, recyclerView.getPaddingTop(), dimensionPixelSize, recyclerView.getPaddingBottom());
        }
        l99.a aVar = new l99.a();
        aVar.f(S2());
        aVar.d = (int) context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_set_fragment_item_view_horizontal_page_margin);
        aVar.e(this.P0.e(context));
        aVar.g(this.P0.f());
        l99 a2 = aVar.a();
        RectF rectF = a2.g;
        rectF.top = context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_set_fragment_item_view_top_gap);
        rectF.bottom = context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_set_fragment_item_view_bottom_gap);
        return a2;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void W1(View view, Bundle bundle) {
        ArrayList parcelableArrayList;
        ArrayList<String> stringArrayList;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        u4(false);
        ((SuitableSizeTextView) view.findViewById(R$id.tv_thumbView_nums)).setText(getResources().getQuantityString(R$plurals.base_title_items_selected, J4().getMoveCount(), Integer.valueOf(J4().getMoveCount())));
        View findViewById = view.findViewById(R$id.thumbnail_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.H0 = (AppCompatImageView) findViewById;
        Bundle arguments = getArguments();
        if (arguments == null || (stringArrayList = arguments.getStringArrayList("path_list")) == null) {
            Bundle arguments2 = getArguments();
            if (!(arguments2 == null || (parcelableArrayList = arguments2.getParcelableArrayList("uri_list")) == null)) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(parcelableArrayList);
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new bsj(arrayList, this, null), 2, null);
            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(stringArrayList);
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new csj(arrayList2, this, null), 2, null);
        }
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            AlbumViewData albumViewData = new AlbumViewData("", 0, J4().getModelType(), false, 0, 0, null, null, null, null, null, null, 0, 8160, null);
            Bundle bundle2 = new Bundle(J4().getModelBundle());
            bundle2.putInt(RequestParamConstant.RSP_KEY_MODE, bundle2.getInt(RequestParamConstant.RSP_KEY_MODE, 3) | 1024);
            Unit unit = Unit.INSTANCE;
            listViewModel.setViewData(albumViewData, bundle2);
        }
        ListViewModel<Data, TViewData> listViewModel2 = this.k0;
        if (listViewModel2 != 0) {
            listViewModel2.enterSelectionMode(J4().getSelectionDataId());
        }
        c3();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_album_set;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(SelectionAlbumSetViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new h(this);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        super.l4(listViewModel);
        StyleType styleType = StyleType.TYPE_THUMB_STYLE;
        listViewModel.getStyle(styleType).put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(A4(K3().h)));
        listViewModel.getStyle(styleType).put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(A4(K3().h)));
        Context context = getContext();
        if (context != null) {
            listViewModel.getStyle(StyleType.TYPE_DRAWABLE_THUMB_STYLE).put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(this.P0.c(context)));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        this.G0 = L4();
        super.onConfigurationChanged(configuration);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.G0 = L4();
        Bundle arguments = getArguments();
        if (arguments != null) {
            Parcelable parcelable = arguments.getParcelable("selectionAlbumData.key");
            Intrinsics.checkNotNull(parcelable);
            SelectAlbumInputData selectAlbumInputData = (SelectAlbumInputData) parcelable;
            Intrinsics.checkNotNullParameter(selectAlbumInputData, "<set-?>");
            this.J0 = selectAlbumInputData;
            String string = arguments.getString("create_album_add_type");
            String str = "";
            if (string == null) {
                string = str;
            } else {
                Intrinsics.checkNotNull(string);
            }
            this.M0 = string;
            String string2 = arguments.getString("create_album_res_count");
            if (string2 != null) {
                Intrinsics.checkNotNull(string2);
                str = string2;
            }
            this.N0 = str;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        if (isResumed()) {
            menu.clear();
            menuInflater.inflate(R$menu.common_menu_cancel_none, menu);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View view;
        super.onDestroyView();
        if (!(this.L0 == null || (view = getView()) == null)) {
            view.removeCallbacks(this.L0);
        }
        k9d k9d = this.K0;
        if (k9d != null) {
            AnimatorSet animatorSet = k9d.e;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = k9d.f;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void p4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = this.G0;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customContext");
            context2 = null;
        }
        super.p4(context2);
    }
}
