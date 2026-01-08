package com.oplus.gallery.pictureeditorpage.app.sticker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import com.oplus.aiunit.vision.aql;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.ccl;
import com.oplus.aiunit.vision.dcl;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.ecl;
import com.oplus.aiunit.vision.g4j;
import com.oplus.aiunit.vision.hok;
import com.oplus.aiunit.vision.iae;
import com.oplus.aiunit.vision.j42;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.k53;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.ks6;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.ls6;
import com.oplus.aiunit.vision.ms6;
import com.oplus.aiunit.vision.ns6;
import com.oplus.aiunit.vision.os6;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.ps6;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.qr5;
import com.oplus.aiunit.vision.qs6;
import com.oplus.aiunit.vision.qtj;
import com.oplus.aiunit.vision.r86;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.sal;
import com.oplus.aiunit.vision.ss6;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.ts6;
import com.oplus.aiunit.vision.ucj;
import com.oplus.aiunit.vision.vrf;
import com.oplus.aiunit.vision.ws6;
import com.oplus.aiunit.vision.xs6;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerCategoryAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerViewPagerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.pictureeditorpage.PhotoEditorActivity;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import com.oplus.gallery.pictureeditorpage.app.sticker.ui.StickerView;
import com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel;
import com.oplus.gallery.pictureeditorpage.common.EnterEditType;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import org.apache.commons.io.IOUtils;

/* compiled from: EditorStickerUIController.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/sticker/EditorStickerUIController;", "Lcom/oplus/aiunit/vision/pe6;", "Lcom/oplus/aiunit/vision/qr5$b;", "Lcom/oplus/aiunit/vision/iae;", "Landroidx/lifecycle/LifecycleOwner;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorStickerUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorStickerUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/sticker/EditorStickerUIController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,667:1\n1#2:668\n1855#3,2:669\n*S KotlinDebug\n*F\n+ 1 EditorStickerUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/sticker/EditorStickerUIController\n*L\n294#1:669,2\n*E\n"})
/* loaded from: classes10.dex */
public final class EditorStickerUIController extends pe6 implements qr5.b, iae, LifecycleOwner {
    public static final int a0 = bq4.f("sticker_quantity_limit", 10);
    public final ks6 A;
    public boolean B;
    public boolean C;
    public EditorLinearListView G;
    public StickerView H;
    public j42 O;
    public ViewPager2 P;
    public EditorStickerUIController$initViewPager$1 Q;
    public StickerViewPagerAdapter R;
    public StickerCategoryAdapter S;
    public StickerViewModel T;
    public final LifecycleRegistry U;
    public boolean V;
    public Function1<? super Boolean, Unit> W;
    public final Lazy Y;
    public boolean D = true;
    public final sal E = new sal(0);
    public final int F = 1;
    public final Lazy X = LazyKt.lazy(new c(this));
    public final Lazy Z = LazyKt.lazy(new a(this));

    /* compiled from: EditorStickerUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<View.OnLayoutChangeListener> {
        final /* synthetic */ EditorStickerUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorStickerUIController editorStickerUIController) {
            super(0);
            this.this$0 = editorStickerUIController;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(EditorStickerUIController editorStickerUIController, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Intrinsics.checkNotNullParameter(editorStickerUIController, "this$0");
            int i9 = EditorStickerUIController.a0;
            int findLastCompletelyVisibleItemPosition = ((GalleryLinearLayoutManager) editorStickerUIController.Y.getValue()).findLastCompletelyVisibleItemPosition();
            Lazy lazy = editorStickerUIController.Y;
            int findFirstCompletelyVisibleItemPosition = findLastCompletelyVisibleItemPosition - ((GalleryLinearLayoutManager) lazy.getValue()).findFirstCompletelyVisibleItemPosition();
            StickerCategoryAdapter stickerCategoryAdapter = editorStickerUIController.S;
            if (stickerCategoryAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
                stickerCategoryAdapter = null;
            }
            int size = stickerCategoryAdapter.getCurrentList().size();
            GalleryLinearLayoutManager galleryLinearLayoutManager = (GalleryLinearLayoutManager) lazy.getValue();
            boolean z = true;
            if (findFirstCompletelyVisibleItemPosition == size - 1) {
                z = false;
            }
            galleryLinearLayoutManager.setScrollHorizontalEnabled(z);
        }

        @Override // kotlin.jvm.functions.Function0
        public final View.OnLayoutChangeListener invoke() {
            return new qtj(this.this$0, 1);
        }
    }

    /* compiled from: EditorStickerUIController.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<GalleryLinearLayoutManager> {
        final /* synthetic */ EditorStickerUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditorStickerUIController editorStickerUIController) {
            super(0);
            this.this$0 = editorStickerUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GalleryLinearLayoutManager invoke() {
            EditorStickerUIController editorStickerUIController = this.this$0;
            int i = EditorStickerUIController.a0;
            Context context = editorStickerUIController.c;
            Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s-1544297408(...)");
            return new GalleryLinearLayoutManager(context);
        }
    }

    /* compiled from: EditorStickerUIController.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Float> {
        final /* synthetic */ EditorStickerUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditorStickerUIController editorStickerUIController) {
            super(0);
            this.this$0 = editorStickerUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            EditorStickerUIController editorStickerUIController = this.this$0;
            int i = EditorStickerUIController.a0;
            return Float.valueOf((float) editorStickerUIController.c.getResources().getDimensionPixelSize(R$dimen.pciture3d_editor_default_sticker_size));
        }
    }

    /* compiled from: EditorStickerUIController.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController$enterAddStickerSelectDialog$1", f = "EditorStickerUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EditorStickerUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditorStickerUIController editorStickerUIController, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = editorStickerUIController;
        }

        /* access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2$lambda$1(EditorStickerUIController editorStickerUIController, String str, Bundle bundle) {
            int i = EditorStickerUIController.a0;
            editorStickerUIController.getClass();
            if (bundle == null) {
                kg8.K("EditorStickerUIController", "onSelectionFinished: resultBundle is null", null);
            } else if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
                kg8.K("EditorStickerUIController", "onSelectionFinished: result code is not ok", null);
            } else if (bundle.getInt("result_type") == 0) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editorStickerUIController), Dispatchers.getIO(), null, new xs6(bundle, editorStickerUIController, null), 2, null);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EditorStickerUIController editorStickerUIController = this.this$0;
                int i = EditorStickerUIController.a0;
                Context context = editorStickerUIController.c;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.PhotoEditorActivity");
                FragmentManager supportFragmentManager = ((PhotoEditorActivity) context).getSupportFragmentManager();
                Bundle createBundle = new SelectInputData(0, false, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, BundleKt.bundleOf(TuplesKt.to("is_need_dismiss_anim", Boxing.boxBoolean(false))), "from_picture_editor", null, false, 0, 0, false, false, 132644853, null).createBundle();
                createBundle.putString("request_key", "saveAsStickerOperation.requestKey");
                PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
                if (panelDialog != null) {
                    panelDialog.R1("saveAsStickerOperation.requestKey", new qs6(this.this$0));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorStickerUIController(q8h q8h, ViewGroup viewGroup, ks6 ks6) {
        super(q8h, viewGroup, ks6);
        Intrinsics.checkNotNullParameter(q8h, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(ks6, "state");
        this.A = ks6;
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.U = lifecycleRegistry;
        Lazy lazy = LazyKt.lazy(new b(this));
        ((GalleryLinearLayoutManager) lazy.getValue()).setOrientation(0);
        this.Y = lazy;
        lifecycleRegistry.setCurrentState(Lifecycle.State.INITIALIZED);
    }

    public final void A0(Bitmap bitmap, int i, String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        ucj ucj = new ucj();
        if (bitmap != null) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            ucj.e = bitmap;
            ucj.g = Long.valueOf(System.currentTimeMillis());
        }
        Intrinsics.checkNotNullParameter(str, "path");
        ucj.d = str;
        ucj.f = Integer.valueOf(i);
        Unit unit = Unit.INSTANCE;
        jxc.f(46, ucj.a(), new ps6(this), 8);
    }

    public final void B0() {
        int i;
        StickerViewModel stickerViewModel = this.T;
        if (stickerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
            stickerViewModel = null;
        }
        List list = (List) stickerViewModel.f.getValue();
        if (list != null) {
            i = list.size();
        } else {
            i = 0;
        }
        if (i >= 300) {
            kim.g(R$string.picture_editor_sticker_total_num_upper_limit_remind);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.i(Dispatchers.INSTANCE), null, new d(this, null), 2, null);
        }
    }

    public final void C0() {
        if (this.V) {
            this.V = false;
            Function1<? super Boolean, Unit> function1 = this.W;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void D(boolean z) {
        if (z) {
            if (this.R != null && !this.D) {
                g0(new aql(this, 8));
            }
            this.D = false;
        }
    }

    public final void D0() {
        Context context = this.c;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.picture3d_sticker_grid_view_spacing);
        sal sal = this.E;
        sal.f9827a = dimensionPixelSize;
        sal.b = context.getResources().getDimensionPixelSize(R$dimen.picture_sticker_grid_min_item_width);
        sal.c = context.getResources().getDimensionPixelSize(R$dimen.picture_sticker_grid_max_item_width);
        sal.d = context.getResources().getInteger(R$integer.picture_sticker_design_column);
        sal.e = L().f14055a.f14056a.intValue();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        ViewPager2 viewPager2 = this.P;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            viewPager2 = null;
        }
        EditorStickerUIController$initViewPager$1 editorStickerUIController$initViewPager$1 = this.Q;
        if (editorStickerUIController$initViewPager$1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpagerChangeCallback");
            editorStickerUIController$initViewPager$1 = null;
        }
        viewPager2.unregisterOnPageChangeCallback(editorStickerUIController$initViewPager$1);
        j42 j42 = this.O;
        if (j42 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmapIconPack");
            j42 = null;
        }
        j42.d();
        EditorLinearListView editorLinearListView = this.G;
        if (editorLinearListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryListView");
            editorLinearListView = null;
        }
        editorLinearListView.removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.Z.getValue());
        if (!this.C) {
            StickerView stickerView = this.H;
            if (stickerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerView");
                stickerView = null;
            }
            i0(stickerView, false);
            this.C = true;
        }
        ViewPager2 viewPager22 = this.P;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            viewPager22 = null;
        }
        i0(viewPager22, false);
        this.U.setCurrentState(Lifecycle.State.DESTROYED);
        StickerView stickerView2 = this.H;
        if (stickerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView2 = null;
        }
        stickerView2.d = null;
        super.G();
    }

    @Override // com.oplus.aiunit.vision.iae
    public final void M(StickerAdapter.a aVar, boolean z) {
        Intrinsics.checkNotNullParameter(aVar, "block");
        this.V = z;
        this.W = aVar;
        aVar.invoke((StickerAdapter.a) Boolean.valueOf(z));
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int N() {
        return R$layout.picture3d_editor_sticker_bottom_action_bar_layout;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return R$dimen.picture3d_sticker_container_bar_height;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return 0;
    }

    @Override // com.oplus.aiunit.vision.iae
    public final void W(StickerItem stickerItem, String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "type");
        StickerViewModel stickerViewModel = null;
        Unit unit = null;
        switch (str.hashCode()) {
            case -2099521352:
                if (str.equals("enter_add_sticker")) {
                    B0();
                    return;
                }
                break;
            case -1649648983:
                if (str.equals("delete_sticker")) {
                    if (!e8k.g()) {
                        if (stickerItem != null) {
                            ViewPager2 viewPager2 = this.P;
                            if (viewPager2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewpager");
                                viewPager2 = null;
                            }
                            if (viewPager2.getCurrentItem() == 1) {
                                StickerViewModel stickerViewModel2 = this.T;
                                if (stickerViewModel2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
                                    stickerViewModel2 = null;
                                }
                                stickerViewModel2.getClass();
                                Intrinsics.checkNotNullParameter(stickerItem, "stickerItem");
                                Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(stickerViewModel2), Dispatchers.getIO(), null, new ccl(stickerViewModel2.getContext().getFilesDir().getPath() + IOUtils.DIR_SEPARATOR_UNIX + stickerItem.getFilePath(), stickerViewModel2, stickerItem, null), 2, null);
                            } else {
                                StickerViewModel stickerViewModel3 = this.T;
                                if (stickerViewModel3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
                                    stickerViewModel3 = null;
                                }
                                stickerViewModel3.getClass();
                                Intrinsics.checkNotNullParameter(stickerItem, "stickerItem");
                                Job unused2 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(stickerViewModel3), Dispatchers.getIO(), null, new dcl(stickerViewModel3, stickerItem, null), 2, null);
                            }
                            unit = Unit.INSTANCE;
                        }
                        if (unit == null) {
                            kg8.H("EditorStickerUIController", 3, os6.INSTANCE);
                            return;
                        }
                        return;
                    }
                    return;
                }
                break;
            case 50511102:
                if (str.equals("category")) {
                    return;
                }
                break;
            case 1868519096:
                if (str.equals("exit_manage_state")) {
                    C0();
                    return;
                }
                break;
        }
        StickerViewModel stickerViewModel4 = this.T;
        if (stickerViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
        } else {
            stickerViewModel = stickerViewModel4;
        }
        if (stickerItem != null) {
            stickerViewModel.i.postValue(stickerItem);
        } else {
            stickerViewModel.getClass();
        }
    }

    @Override // com.oplus.aiunit.vision.qr5.b
    public final Bitmap a(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        StickerView stickerView = this.H;
        Bitmap bitmap2 = null;
        if (stickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView = null;
        }
        stickerView.getClass();
        if (bitmap != null && !bitmap.isRecycled()) {
            if (!bitmap.isMutable()) {
                bitmap2 = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            } else {
                bitmap2 = bitmap;
            }
            Canvas canvas = new Canvas(bitmap2);
            canvas.save();
            int i = 0;
            while (true) {
                Stack<EditableDrawable> stack = stickerView.v;
                if (i >= stack.size()) {
                    break;
                }
                stack.get(i).d(canvas, false);
                i++;
            }
            canvas.restore();
            if (bitmap2 != bitmap) {
                bitmap.recycle();
            }
        }
        Intrinsics.checkNotNullExpressionValue(bitmap2, "save(...)");
        return bitmap2;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        boolean z = !kw6.t(baseActivity.k());
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (editorBottomActionBar != null) {
            editorBottomActionBar.setTextViewStyle(z);
        }
        AppUiResponder.b bVar = pd6.f8441a;
        ViewPager2 viewPager2 = this.P;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            viewPager2 = null;
        }
        ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
        int i2 = R$dimen.picture3d_sticker_container_bar_height;
        Resources resources = this.q;
        int dimensionPixelOffset = resources.getDimensionPixelOffset(i2);
        if (kw6.t(bVar)) {
            dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.picture3d_sticker_bottom_container_bar_height_landscape);
        }
        if (layoutParams.height != dimensionPixelOffset) {
            layoutParams.height = dimensionPixelOffset;
            ViewPager2 viewPager23 = this.P;
            if (viewPager23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            } else {
                viewPager22 = viewPager23;
            }
            viewPager22.setLayoutParams(layoutParams);
        }
        D0();
        StickerViewPagerAdapter stickerViewPagerAdapter = this.R;
        if (stickerViewPagerAdapter != null) {
            sal sal = this.E;
            Intrinsics.checkNotNullParameter(sal, "stickerRecyclerViewConfig");
            stickerViewPagerAdapter.f = sal;
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void d0() {
        StickerView stickerView = null;
        if (s6o.j()) {
            StickerView stickerView2 = this.H;
            if (stickerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            } else {
                stickerView = stickerView2;
            }
            stickerView.invalidate();
            return;
        }
        StickerView stickerView3 = this.H;
        if (stickerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
        } else {
            stickerView = stickerView3;
        }
        stickerView.postInvalidateOnAnimation();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        boolean z;
        Pair pair;
        Bitmap bitmap;
        this.U.setCurrentState(Lifecycle.State.CREATED);
        Context context = this.c;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.PhotoEditorActivity");
        this.T = (StickerViewModel) new ViewModelProvider((PhotoEditorActivity) context).get(StickerViewModel.class);
        this.k.setTextViewMaxWidth(context.getResources().getDimensionPixelSize(R$dimen.picture_sticker_button_width));
        boolean z2 = !kw6.t(L());
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (editorBottomActionBar != null) {
            editorBottomActionBar.setTextViewStyle(z2);
        }
        this.h.setBackgroundResource(R$color.picture3d_editor_title_bar_background);
        zd6 zd6 = this.p;
        if (zd6.b.m0 == EnterEditType.EXTERNAL_DROP_PICTURE) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.k.setDoneText(context.getString(R$string.picture3d_button_save));
        }
        View findViewById = this.h.findViewById(R$id.sticker_category_list);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        EditorLinearListView editorLinearListView = (EditorLinearListView) findViewById;
        this.G = editorLinearListView;
        StickerViewModel stickerViewModel = null;
        if (editorLinearListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryListView");
            editorLinearListView = null;
        }
        editorLinearListView.setItemChangeAnimationEnable(true);
        EditorLinearListView editorLinearListView2 = this.G;
        if (editorLinearListView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryListView");
            editorLinearListView2 = null;
        }
        editorLinearListView2.setOrientation(0);
        StickerCategoryAdapter stickerCategoryAdapter = new StickerCategoryAdapter();
        this.S = stickerCategoryAdapter;
        stickerCategoryAdapter.b = new ss6(this);
        EditorLinearListView editorLinearListView3 = this.G;
        if (editorLinearListView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryListView");
            editorLinearListView3 = null;
        }
        editorLinearListView3.setLayoutManager((GalleryLinearLayoutManager) this.Y.getValue());
        EditorLinearListView editorLinearListView4 = this.G;
        if (editorLinearListView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryListView");
            editorLinearListView4 = null;
        }
        StickerCategoryAdapter stickerCategoryAdapter2 = this.S;
        if (stickerCategoryAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
            stickerCategoryAdapter2 = null;
        }
        editorLinearListView4.setAdapter(stickerCategoryAdapter2);
        EditorLinearListView editorLinearListView5 = this.G;
        if (editorLinearListView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryListView");
            editorLinearListView5 = null;
        }
        editorLinearListView5.addOnLayoutChangeListener((View.OnLayoutChangeListener) this.Z.getValue());
        View inflate = this.e.inflate(R$layout.picture3d_editor_sticker_view_pager_container_layout, this.f, false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        ViewPager2 viewPager2 = (ViewPager2) inflate;
        this.P = viewPager2;
        vrf.b bVar = vrf.l;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            viewPager2 = null;
        }
        bVar.getClass();
        vrf.b.a(viewPager2);
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        StickerViewModel stickerViewModel2 = this.T;
        if (stickerViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
            stickerViewModel2 = null;
        }
        this.R = new StickerViewPagerAdapter(context, this, ViewModelKt.getViewModelScope(stickerViewModel2));
        ViewPager2 viewPager22 = this.P;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            viewPager22 = null;
        }
        StickerViewPagerAdapter stickerViewPagerAdapter = this.R;
        if (stickerViewPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpagerAdapter");
            stickerViewPagerAdapter = null;
        }
        viewPager22.setAdapter(stickerViewPagerAdapter);
        this.Q = new EditorStickerUIController$initViewPager$1(this);
        ViewPager2 viewPager23 = this.P;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            viewPager23 = null;
        }
        EditorStickerUIController$initViewPager$1 editorStickerUIController$initViewPager$1 = this.Q;
        if (editorStickerUIController$initViewPager$1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpagerChangeCallback");
            editorStickerUIController$initViewPager$1 = null;
        }
        viewPager23.registerOnPageChangeCallback(editorStickerUIController$initViewPager$1);
        D0();
        StickerViewPagerAdapter stickerViewPagerAdapter2 = this.R;
        if (stickerViewPagerAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpagerAdapter");
            stickerViewPagerAdapter2 = null;
        }
        stickerViewPagerAdapter2.getClass();
        sal sal = this.E;
        Intrinsics.checkNotNullParameter(sal, "stickerRecyclerViewConfig");
        stickerViewPagerAdapter2.f = sal;
        ViewPager2 viewPager24 = this.P;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            viewPager24 = null;
        }
        viewPager24.setBackgroundResource(R$color.picture3d_editor_watermark_title_bar_bg_color);
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        Lazy lazy = this.X;
        StickerView stickerView = new StickerView(context, ((Number) lazy.getValue()).floatValue());
        this.H = stickerView;
        this.O = new j42(context);
        stickerView.setForceDarkAllowed(false);
        StickerView stickerView2 = this.H;
        if (stickerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView2 = null;
        }
        j42 j42 = this.O;
        if (j42 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmapIconPack");
            j42 = null;
        }
        stickerView2.setDelIcon(j42.a());
        StickerView stickerView3 = this.H;
        if (stickerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView3 = null;
        }
        j42 j422 = this.O;
        if (j422 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmapIconPack");
            j422 = null;
        }
        stickerView3.setRotateIcon(j422.b());
        StickerView stickerView4 = this.H;
        if (stickerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView4 = null;
        }
        j42 j423 = this.O;
        if (j423 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmapIconPack");
            j423 = null;
        }
        stickerView4.setStretchIcon(j423.c());
        StickerView stickerView5 = this.H;
        if (stickerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView5 = null;
        }
        j42 j424 = this.O;
        if (j424 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmapIconPack");
            j424 = null;
        }
        stickerView5.setOpIconWidth((float) j424.a().getIntrinsicWidth());
        StickerView stickerView6 = this.H;
        if (stickerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView6 = null;
        }
        stickerView6.setGestureAnimator(zd6.b.O);
        StickerView stickerView7 = this.H;
        if (stickerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView7 = null;
        }
        stickerView7.setGLInvalidateRequest(new hok(this, 5));
        StickerView stickerView8 = this.H;
        if (stickerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView8 = null;
        }
        float floatValue = ((Number) lazy.getValue()).floatValue();
        g4j k = this.A.b.G.k();
        if (k == null || (bitmap = k.c) == null) {
            pair = new Pair(0, 0);
        } else {
            float x = zd6.b.O.x();
            pair = new Pair(Float.valueOf(((float) bitmap.getWidth()) * x), Float.valueOf(((float) bitmap.getHeight()) * x));
        }
        if (Intrinsics.areEqual(pair.getFirst(), (Object) 0) || Intrinsics.areEqual(pair.getSecond(), (Object) 0)) {
            kg8.o("EditorStickerUIController", "[calculateRealSize] bitmapWidthHeightPair size is wrong.", null);
            floatValue = ((Number) lazy.getValue()).floatValue();
        } else {
            float min = Math.min(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
            if (floatValue > min) {
                j42 j425 = this.O;
                if (j425 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bitmapIconPack");
                    j425 = null;
                }
                floatValue = min - ((float) j425.a().getIntrinsicWidth());
            }
        }
        stickerView8.setDefaultStickerSize(floatValue);
        StickerView stickerView9 = this.H;
        if (stickerView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView9 = null;
        }
        stickerView9.B();
        StickerView stickerView10 = this.H;
        if (stickerView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView10 = null;
        }
        stickerView10.setSimpleGestureListener(new ws6(this));
        StickerView stickerView11 = this.H;
        if (stickerView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView11 = null;
        }
        x(stickerView11, true, false);
        ViewPager2 viewPager25 = this.P;
        if (viewPager25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            viewPager25 = null;
        }
        x(viewPager25, true, true);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ts6(this, null), 3, null);
        ls6 ls6 = new ls6(this, 0);
        StickerViewModel stickerViewModel3 = this.T;
        if (stickerViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
            stickerViewModel3 = null;
        }
        FlowLiveDataConversions.asLiveData$default(stickerViewModel3.b.b.l(), (CoroutineContext) null, 0, 3, (Object) null).observe(this, ls6);
        ms6 ms6 = new Observer() { // from class: com.oplus.aiunit.vision.ms6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Map map = (Map) obj;
                int i = EditorStickerUIController.a0;
                EditorStickerUIController editorStickerUIController = EditorStickerUIController.this;
                Intrinsics.checkNotNullParameter(editorStickerUIController, "this$0");
                Intrinsics.checkNotNullParameter(map, "stickerMap");
                for (Map.Entry entry : map.entrySet()) {
                    editorStickerUIController.getClass();
                    boolean z3 = true;
                    if (!((((Number) entry.getKey()).intValue() == 0 && ((List) entry.getValue()).size() == 0) || (((Number) entry.getKey()).intValue() == 1 && ((List) entry.getValue()).size() == 1))) {
                        z3 = false;
                    }
                    if (z3) {
                        editorStickerUIController.C0();
                    }
                    StickerViewPagerAdapter stickerViewPagerAdapter3 = editorStickerUIController.R;
                    if (stickerViewPagerAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewpagerAdapter");
                        stickerViewPagerAdapter3 = null;
                    }
                    stickerViewPagerAdapter3.z(((Number) entry.getKey()).intValue(), (List) entry.getValue());
                }
            }
        };
        StickerViewModel stickerViewModel4 = this.T;
        if (stickerViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
            stickerViewModel4 = null;
        }
        stickerViewModel4.k.observe(this, ms6);
        ns6 ns6 = new ns6(this, 0);
        StickerViewModel stickerViewModel5 = this.T;
        if (stickerViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
        } else {
            stickerViewModel = stickerViewModel5;
        }
        stickerViewModel.j.observe(this, ns6);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.U;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void m0(boolean z) {
        super.m0(z);
        this.U.setCurrentState(Lifecycle.State.RESUMED);
    }

    @Override // com.oplus.aiunit.vision.qr5.b
    public final boolean q() {
        StickerView stickerView = this.H;
        if (stickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView = null;
        }
        return !stickerView.v.empty();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void t0() {
        this.U.setCurrentState(Lifecycle.State.STARTED);
    }

    public final void z0(Drawable drawable, StickerItem stickerItem) {
        Object obj;
        if (drawable != null) {
            r86.b bVar = this.A.b.E;
            bVar.getClass();
            RectF rectF = new RectF(bVar.o);
            StickerView stickerView = this.H;
            if (stickerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerView");
                stickerView = null;
            }
            stickerView.t();
            StickerView stickerView2 = this.H;
            if (stickerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerView");
                stickerView2 = null;
            }
            if (stickerItem != null) {
                obj = Integer.valueOf(stickerItem.getId());
            } else {
                obj = "EditorStickerUIController";
            }
            stickerView2.C(drawable, String.valueOf(obj), rectF);
        }
        if (stickerItem != null) {
            StickerViewModel stickerViewModel = this.T;
            if (stickerViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
                stickerViewModel = null;
            }
            stickerViewModel.getClass();
            Intrinsics.checkNotNullParameter(stickerItem, "stickerItem");
            Long requestTime = stickerItem.getRequestTime();
            if (requestTime == null || requestTime.longValue() == 0) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(stickerViewModel), Dispatchers.getIO(), null, new ecl(stickerItem, stickerViewModel, null), 2, null);
            }
        }
    }
}
