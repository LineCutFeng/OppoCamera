package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.oplus.aiunit.vision.b29;
import com.oplus.aiunit.vision.cm7;
import com.oplus.aiunit.vision.dw4;
import com.oplus.aiunit.vision.dxf;
import com.oplus.aiunit.vision.f29;
import com.oplus.aiunit.vision.fl2;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.g29;
import com.oplus.aiunit.vision.g5j;
import com.oplus.aiunit.vision.g69;
import com.oplus.aiunit.vision.h29;
import com.oplus.aiunit.vision.h69;
import com.oplus.aiunit.vision.i29;
import com.oplus.aiunit.vision.i69;
import com.oplus.aiunit.vision.j69;
import com.oplus.aiunit.vision.k53;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r86;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.basebiz.helper.itemtouch.ItemTouchHelperCallback;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.ThumbnailRecyclerView;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.GifPhotoAddEditorUIController;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.c;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.o;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.p;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GifPhotoAddEditorUIController.kt */
@SourceDebugExtension({"SMAP\nGifPhotoAddEditorUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifPhotoAddEditorUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/addphoto/GifPhotoAddEditorUIController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,654:1\n562#1,6:656\n562#1,6:662\n562#1,6:680\n1#2:655\n1549#3:668\n1620#3,3:669\n1549#3:672\n1620#3,3:673\n1549#3:676\n1620#3,3:677\n46#4,3:686\n*S KotlinDebug\n*F\n+ 1 GifPhotoAddEditorUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/addphoto/GifPhotoAddEditorUIController\n*L\n255#1:656,6\n403#1:662,6\n600#1:680,6\n456#1:668\n456#1:669,3\n590#1:672\n590#1:673,3\n598#1:676\n598#1:677,3\n636#1:686,3\n*E\n"})
/* loaded from: classes10.dex */
public final class GifPhotoAddEditorUIController extends pe6 {
    public r86 D;
    public ThumbnailRecyclerView E;
    public PhotoMenuThumbAdapter F;
    public boolean G;
    public boolean H;
    public RelativeLayout P;
    public final Lazy A = LazyKt.lazy(b.INSTANCE);
    public final Lazy B = LazyKt.lazy(d.INSTANCE);
    public final ArrayList C = new ArrayList();
    public boolean O = true;
    public final fl2 Q = new fl2(this, 3);
    public final a R = new a(this);
    public final GifPhotoAddEditorUIController$onScrollListener$1 S = new GifPhotoAddEditorUIController$onScrollListener$1(this);

    /* compiled from: GifPhotoAddEditorUIController.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(R$layout.picture_gif_add_editor_menu_layout_landscape);
        }
    }

    /* compiled from: GifPhotoAddEditorUIController.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onClick] No items to delete.";
        }
    }

    /* compiled from: GifPhotoAddEditorUIController.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(R$layout.picture_gif_add_editor_menu_layout);
        }
    }

    /* compiled from: GifPhotoAddEditorUIController.kt */
    /* loaded from: classes10.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15269a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15269a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15269a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15269a;
        }

        public final int hashCode() {
            return this.f15269a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15269a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GifPhotoAddEditorUIController(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.menu_layout), Integer.valueOf(R$id.editor_img_action_add), Integer.valueOf(R$id.editor_img_action_delete), Integer.valueOf(R$id.photo_list)});
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture_gif_synthesis_preview_manage_photo;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return ((Number) this.A.getValue()).intValue();
        }
        return ((Number) this.B.getValue()).intValue();
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        int i2;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        boolean t = kw6.t(pd6.f8441a);
        RelativeLayout relativeLayout = null;
        kg8.e("GifPhotoAddEditorUIController", "onUIConfigChanged  " + pd6.f8441a.e.f14056a.intValue() + "  isLandscape = " + t, null);
        ControlledRelativeLayout controlledRelativeLayout = this.g;
        Intrinsics.checkNotNull(controlledRelativeLayout, "null cannot be cast to non-null type android.widget.RelativeLayout");
        Resources resources = baseActivity.getResources();
        int i3 = R$dimen.picture3d_gif_layout_margin_bottom;
        int dimensionPixelOffset = resources.getDimensionPixelOffset(i3);
        int dimensionPixelOffset2 = baseActivity.getResources().getDimensionPixelOffset(i3);
        if (t) {
            controlledRelativeLayout.setGravity(21);
            dimensionPixelOffset2 = 0;
        } else {
            controlledRelativeLayout.setGravity(81);
            dimensionPixelOffset = 0;
        }
        RelativeLayout relativeLayout2 = this.P;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuContentView");
            relativeLayout2 = null;
        }
        relativeLayout2.setPadding(0, 0, dimensionPixelOffset, dimensionPixelOffset2);
        int intValue = pd6.f8441a.f14055a.f14056a.intValue();
        int dimensionPixelOffset3 = baseActivity.getResources().getDimensionPixelOffset(R$dimen.picture3d_bottom_action_bar_height);
        if (t) {
            intValue = (pd6.f8441a.f14055a.f14056a.intValue() - dimensionPixelOffset3) - baseActivity.i1(false);
        }
        int a2 = ogj.a(kw6.l(ogj.q(intValue), t));
        int i4 = -2;
        if (t) {
            i2 = 5;
            i4 = a2;
            a2 = -2;
        } else {
            i2 = 1;
        }
        RelativeLayout relativeLayout3 = this.P;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuContentView");
            relativeLayout3 = null;
        }
        relativeLayout3.setGravity(i2);
        RelativeLayout relativeLayout4 = this.P;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuContentView");
            relativeLayout4 = null;
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout4.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.width = a2;
        layoutParams2.height = i4;
        RelativeLayout relativeLayout5 = this.P;
        if (relativeLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuContentView");
        } else {
            relativeLayout = relativeLayout5;
        }
        relativeLayout.setLayoutParams(layoutParams2);
        int dimensionPixelOffset4 = baseActivity.getResources().getDimensionPixelOffset(R$dimen.picture3d_gif_fading_edge);
        ThumbnailRecyclerView thumbnailRecyclerView = this.E;
        if (thumbnailRecyclerView != null) {
            if (t) {
                thumbnailRecyclerView.setOrientation(1);
                thumbnailRecyclerView.setPadding(0, dimensionPixelOffset4, 0, dimensionPixelOffset4);
            } else {
                thumbnailRecyclerView.setOrientation(0);
                thumbnailRecyclerView.setPadding(dimensionPixelOffset4, 0, dimensionPixelOffset4, 0);
            }
        }
        super.b0(baseActivity, i, pd6);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        int i;
        b29 b29;
        r86 r86;
        GifSynthesisDataManager gifSynthesisDataManager;
        GifSynthesisDataManager gifSynthesisDataManager2;
        GifSynthesisAddPhotoViewModel a2;
        GifSynthesisDataManager gifSynthesisDataManager3;
        r86 r862;
        GifSynthesisDataManager gifSynthesisDataManager4;
        GifSynthesisDataManager gifSynthesisDataManager5;
        GifSynthesisAddPhotoViewModel a3;
        GifSynthesisDataManager gifSynthesisDataManager6;
        GifSynthesisAddPhotoViewModel a4;
        GifSynthesisDataManager gifSynthesisDataManager7;
        GifSynthesisDataManager.a aVar;
        this.E = (ThumbnailRecyclerView) this.g.findViewById(R$id.photo_list);
        Context context = this.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        ArrayList arrayList = this.C;
        r86 r863 = this.D;
        if (r863 == null || (gifSynthesisDataManager7 = r863.H) == null || (aVar = gifSynthesisDataManager7.f) == null) {
            i = 0;
        } else {
            i = aVar.f15273a;
        }
        this.F = new PhotoMenuThumbAdapter(arrayList, context, i);
        View findViewById = this.g.findViewById(R$id.editor_img_action_add);
        ImageButton imageButton = (ImageButton) findViewById;
        fl2 fl2 = this.Q;
        imageButton.setOnClickListener(fl2);
        Intrinsics.checkNotNullExpressionValue(findViewById, "apply(...)");
        g5j.g(imageButton);
        View findViewById2 = this.g.findViewById(R$id.editor_img_action_delete);
        ImageButton imageButton2 = (ImageButton) findViewById2;
        imageButton2.setOnClickListener(fl2);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "apply(...)");
        g5j.g(imageButton2);
        View findViewById3 = this.g.findViewById(R$id.menu_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.P = (RelativeLayout) findViewById3;
        this.O = true;
        zd6 zd6 = this.p;
        PhotoMenuThumbAdapter photoMenuThumbAdapter = null;
        if (zd6 instanceof b29) {
            b29 = (b29) zd6;
        } else {
            b29 = null;
        }
        if (b29 != null) {
            r86 = b29.b;
        } else {
            r86 = null;
        }
        this.D = r86;
        if (!(r86 == null || (gifSynthesisDataManager3 = r86.H) == null)) {
            if (!gifSynthesisDataManager3.a().d) {
                GifSynthesisDataManager.a aVar2 = gifSynthesisDataManager3.f;
                int i2 = aVar2.f15273a;
                if (i2 == 0) {
                    String str = aVar2.b;
                    if (!(str == null || (r862 = this.D) == null || (gifSynthesisDataManager4 = r862.H) == null)) {
                        Intrinsics.checkNotNull(gifSynthesisDataManager4);
                        gifSynthesisDataManager4.a().H(str, gifSynthesisDataManager4.f.c);
                    }
                } else if (i2 == 1) {
                    List<fue> list = aVar2.d;
                    r86 r864 = this.D;
                    if (!(r864 == null || (gifSynthesisDataManager5 = r864.H) == null || (a3 = gifSynthesisDataManager5.a()) == null)) {
                        a3.I(list);
                    }
                } else if (i2 == 2) {
                    String str2 = aVar2.f;
                    List<GifSynthesisDataManager.b> list2 = aVar2.e;
                    r86 r865 = this.D;
                    if (!(r865 == null || (gifSynthesisDataManager6 = r865.H) == null || (a4 = gifSynthesisDataManager6.a()) == null)) {
                        a4.J(str2, list2);
                    }
                }
            }
            gifSynthesisDataManager3.a().d = false;
        }
        ThumbnailRecyclerView thumbnailRecyclerView = this.E;
        if (thumbnailRecyclerView != null) {
            PhotoMenuThumbAdapter photoMenuThumbAdapter2 = this.F;
            if (photoMenuThumbAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoMenuThumbAdapter");
                photoMenuThumbAdapter2 = null;
            }
            new ItemTouchHelper(new ItemTouchHelperCallback(photoMenuThumbAdapter2, null)).attachToRecyclerView(thumbnailRecyclerView);
            thumbnailRecyclerView.addOnScrollListener(this.S);
            PhotoMenuThumbAdapter photoMenuThumbAdapter3 = this.F;
            if (photoMenuThumbAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoMenuThumbAdapter");
                photoMenuThumbAdapter3 = null;
            }
            thumbnailRecyclerView.setAdapter(photoMenuThumbAdapter3);
            PhotoMenuThumbAdapter photoMenuThumbAdapter4 = this.F;
            if (photoMenuThumbAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoMenuThumbAdapter");
            } else {
                photoMenuThumbAdapter = photoMenuThumbAdapter4;
            }
            photoMenuThumbAdapter.getClass();
            a aVar3 = this.R;
            Intrinsics.checkNotNullParameter(aVar3, "listener");
            photoMenuThumbAdapter.g = new WeakReference<>(aVar3);
        }
        r86 r866 = this.D;
        q8h q8h = this.d;
        if (!(r866 == null || (gifSynthesisDataManager2 = r866.H) == null || (a2 = gifSynthesisDataManager2.a()) == null)) {
            ((MutableLiveData) a2.C().f15280a.getValue()).removeObservers(q8h.r0());
            ((MutableLiveData) a2.C().b.getValue()).removeObservers(q8h.r0());
            a2.b.removeObservers(q8h.r0());
            a2.c.removeObservers(q8h.r0());
        }
        r86 r867 = this.D;
        if (r867 != null && (gifSynthesisDataManager = r867.H) != null) {
            ((MutableLiveData) gifSynthesisDataManager.a().C().f15280a.getValue()).observe(q8h.r0(), new e(new f29(this)));
            ((MutableLiveData) gifSynthesisDataManager.a().C().b.getValue()).observe(q8h.r0(), new e(new g29(this)));
            gifSynthesisDataManager.a().b.observe(q8h.r0(), new e(new h29(this, gifSynthesisDataManager)));
            gifSynthesisDataManager.a().c.observe(q8h.r0(), new e(new i29(this)));
        }
    }

    public final void z0() {
        FragmentManager supportFragmentManager = this.d.r0().getSupportFragmentManager();
        Bundle createBundle = new SelectInputData(0, true, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, "from_gif_synthesis", null, false, 0, 0, false, false, 133169141, null).createBundle();
        createBundle.putString("request_key", "request_key_to_selection_panel");
        ArrayList arrayList = this.C;
        ArrayList<String> arrayList2 = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((dxf) it.next()).f3468a);
        }
        createBundle.putStringArrayList("open_to_selection_panel_current_photo_list", arrayList2);
        PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
        if (panelDialog != null) {
            panelDialog.R1("request_key_to_selection_panel", new FragmentResultListener() { // from class: com.oplus.aiunit.vision.c29
                @Override // androidx.fragment.app.FragmentResultListener
                public final void onFragmentResult(String str, Bundle bundle) {
                    GifSynthesisDataManager gifSynthesisDataManager;
                    GifPhotoAddEditorUIController gifPhotoAddEditorUIController = GifPhotoAddEditorUIController.this;
                    Intrinsics.checkNotNullParameter(gifPhotoAddEditorUIController, "this$0");
                    Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    if (bundle != null) {
                        r86 r86 = gifPhotoAddEditorUIController.D;
                        if (r86 != null && (gifSynthesisDataManager = r86.H) != null) {
                            Intrinsics.checkNotNull(gifSynthesisDataManager);
                            GifSynthesisAddPhotoViewModel a2 = gifSynthesisDataManager.a();
                            int i = gifSynthesisDataManager.f.f15273a;
                            j29 j29 = new j29(gifSynthesisDataManager);
                            k29 k29 = new k29(gifSynthesisDataManager);
                            String string = a2.getContext().getResources().getString(com.oplus.gallery.basebiz.R$string.common_msg_loading);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            Intrinsics.checkNotNullParameter(string, "loadingStr");
                            Intrinsics.checkNotNullParameter(bundle, "bundle");
                            Intrinsics.checkNotNullParameter(j29, "updateBitmapFromPaths");
                            Intrinsics.checkNotNullParameter(k29, "updateBitmapFromOlive");
                            if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) != 0) {
                                String[] stringArray = bundle.getStringArray("result_data_list");
                                if (stringArray == null) {
                                    stringArray = new String[0];
                                }
                                int i2 = bundle.getInt("result_error_photo_count");
                                cm7.a(a2, new dw4("decodeAllSelectionPhoto", tfj.b(Dispatchers.INSTANCE)), true, string, new c(a2, stringArray, i, k29, j29, null), new t29(a2, i2), new u29(i2, a2));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    gifPhotoAddEditorUIController.getClass();
                }
            });
        }
    }

    /* compiled from: GifPhotoAddEditorUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a implements PhotoMenuThumbAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ GifPhotoAddEditorUIController f15268a;

        public a(GifPhotoAddEditorUIController gifPhotoAddEditorUIController) {
            this.f15268a = gifPhotoAddEditorUIController;
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter.a
        public final void c(dxf dxf) {
            GifSynthesisDataManager gifSynthesisDataManager;
            GifSynthesisViewModel b;
            boolean z;
            String str;
            Intrinsics.checkNotNullParameter(dxf, "currentSelectedItem");
            r86 r86 = this.f15268a.D;
            if (r86 != null && (gifSynthesisDataManager = r86.H) != null && (b = gifSynthesisDataManager.b()) != null) {
                if (dxf.f3468a.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    fue b2 = fue.b(dxf.f3468a);
                    Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
                    Intrinsics.checkNotNullParameter(b2, "path");
                    if (b.e) {
                        b.c0(false, true);
                    }
                    qlc i = fwb.i(b2, false, false);
                    if (i == null) {
                        kg8.o("GifSynthesisViewModel", "[updatePreviewResDataFromPath] mediaItem is null!", null);
                    } else {
                        cm7.b(b, new dw4("updatePreviewResDataFromPath", tfj.b(Dispatchers.INSTANCE)), new o(b, i, null), new g69(b, b2), h69.INSTANCE);
                    }
                } else {
                    long j = dxf.c;
                    if (j >= 0) {
                        if (b.e) {
                            b.c0(false, true);
                        }
                        GifSynthesisDataManager.a aVar = b.q;
                        if (aVar != null) {
                            str = aVar.f;
                        } else {
                            str = null;
                        }
                        qlc i2 = fwb.i(fue.b(str), false, false);
                        if (i2 == null) {
                            kg8.o("GifSynthesisViewModel", "[updatePreviewResDataFromPath] mediaItem is null!", null);
                        } else {
                            cm7.b(b, new dw4("updatePreviewResDataFromPath", tfj.b(Dispatchers.INSTANCE)), new p(b, i2, j, null), new i69(b, j), j69.INSTANCE);
                        }
                    }
                }
            }
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter.a
        public final void d(boolean z) {
            this.f15268a.H = z;
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter.a
        public final void e(boolean z) {
            this.f15268a.G = z;
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter.a
        public final void f(dxf dxf) {
            Intrinsics.checkNotNullParameter(dxf, "deleteItem");
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter.a
        public final void a() {
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter.a
        public final void b() {
        }
    }
}
