package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.pictureeditorpage.R$layout;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterListView;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.support.snackbar.R$dimen;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorAiFilterUIController.kt */
@SourceDebugExtension({"SMAP\nEditorAiFilterUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorAiFilterUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/aifilter/EditorAiFilterUIController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,378:1\n1855#2,2:379\n*S KotlinDebug\n*F\n+ 1 EditorAiFilterUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/aifilter/EditorAiFilterUIController\n*L\n170#1:379,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ub6 extends pe6 {
    public i2a A;
    public n2a B;
    public AiFilterListView C;
    public AiFilterMenuAdapter D;
    public COUISnackBar E;
    public boolean F;
    public er4 G;
    public View H;
    public final xkf O = new xkf(this, 1);

    /* compiled from: EditorAiFilterUIController.kt */
    /* loaded from: classes10.dex */
    public final class a implements AiFilterMenuAdapter.a {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter.a
        public final void b() {
            int i;
            BaseActivity r0;
            ub6 ub6 = ub6.this;
            AiFilterMenuAdapter aiFilterMenuAdapter = ub6.D;
            AiFilterMenuAdapter aiFilterMenuAdapter2 = null;
            if (aiFilterMenuAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                aiFilterMenuAdapter = null;
            }
            int itemCount = (aiFilterMenuAdapter.getItemCount() - 1) - 1;
            AiFilterMenuAdapter aiFilterMenuAdapter3 = ub6.D;
            if (aiFilterMenuAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
            } else {
                aiFilterMenuAdapter2 = aiFilterMenuAdapter3;
            }
            int i2 = 0;
            for (T t : aiFilterMenuAdapter2.c) {
                if (t != null) {
                    if (t.getViewId() > 0) {
                        break;
                    } else if (t.getViewId() < -1) {
                        i2++;
                    }
                }
            }
            int i3 = itemCount - i2;
            Context context = ub6.c;
            if (i3 < 50) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Bundle createBundle = new SelectInputData(0, false, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, "from_picture_editor", null, false, 0, 0, false, false, 133169137, null).createBundle();
                createBundle.putString("request_key", "editorAiFilter.requestKey");
                PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
                if (panelDialog != null) {
                    panelDialog.R1("editorAiFilter.requestKey", new qb6(ub6, 0));
                }
            } else if (!ub6.F) {
                q8h q8h = ub6.d;
                if (q8h == null || (r0 = q8h.r0()) == null) {
                    i = 0;
                } else {
                    i = r0.G(true);
                }
                COUISnackBar make = COUISnackBar.make(ub6.k, context.getString(R$string.picture3d_ai_filter_snack_bar_text), 2000, context.getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_margin_bottom) + i);
                ub6.E = make;
                if (make != null) {
                    make.setOnAction(R$string.picture3d_ai_filter_snack_bar_button, new tb6(ub6, 0));
                    make.show();
                    ub6.F = true;
                    make.setOnStatusChangeListener(new vb6(ub6));
                }
            }
        }
    }

    /* compiled from: EditorAiFilterUIController.kt */
    /* loaded from: classes10.dex */
    public final class b implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void H(View view, int i, sl6 sl6) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void J(View view, int i, sl6 sl6) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            sl6 sl62 = sl6;
            Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
            i2a i2a = ub6.this.A;
            if (i2a != null) {
                i2a.a(sl62.getViewId(), i);
            }
        }
    }

    /* compiled from: EditorAiFilterUIController.kt */
    /* loaded from: classes10.dex */
    public final class c implements AiFilterMenuAdapter.b {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter.b
        public final void a(int i, int i2, boolean z, CharSequence charSequence) {
            boolean z2;
            ub6 ub6 = ub6.this;
            er4 er4 = ub6.G;
            if (er4 == null || !er4.f()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                Context context = ub6.c;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                er4.a aVar = new er4.a(context);
                int i3 = com.oplus.gallery.basebiz.R$string.common_cancel;
                mrk mrk = new mrk(1);
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                cOUIAlertDialogBuilder.setNegativeButton(i3, (DialogInterface.OnClickListener) mrk);
                cOUIAlertDialogBuilder.setNeutralButton(R$string.picture3d_delete, (DialogInterface.OnClickListener) new rb6(ub6, i, i2, z, charSequence));
                aVar.g(new sb6());
                aVar.j(context.getString(com.oplus.gallery.basebiz.R$string.base_delete_selected_album_title, charSequence));
                er4 k = aVar.a();
                k.k();
                ub6.G = k;
            }
        }
    }

    /* compiled from: EditorAiFilterUIController.kt */
    /* loaded from: classes10.dex */
    public final class d implements AiFilterMenuAdapter.c {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter.c
        public final void a(boolean z) {
            boolean z2;
            er4 er4;
            ub6 ub6 = ub6.this;
            if (z) {
                View view = ub6.H;
                if (view != null) {
                    view.setOnTouchListener(ub6.O);
                }
            } else {
                er4 er42 = ub6.G;
                if (er42 != null) {
                    z2 = er42.f();
                } else {
                    z2 = false;
                }
                if (z2 && (er4 = ub6.G) != null) {
                    er4.b();
                }
                View view2 = ub6.H;
                if (view2 != null) {
                    view2.setOnTouchListener(null);
                }
            }
            boolean z3 = !z;
            EditorBottomActionBar editorBottomActionBar = ub6.k;
            if (editorBottomActionBar != null) {
                editorBottomActionBar.setDoneTextEnable(z3);
            }
            ub6.y0(z3);
            EditorBottomActionBar editorBottomActionBar2 = ub6.k;
            if (editorBottomActionBar2 != null) {
                editorBottomActionBar2.setCancelTextEnable(z3);
            }
            EditorBottomActionBar editorBottomActionBar3 = ub6.k;
            if (editorBottomActionBar3 != null) {
                editorBottomActionBar3.setCancelTextClickable(z3);
            }
        }
    }

    /* compiled from: EditorAiFilterUIController.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<AiFilterMenuAdapter, Unit> {
        final /* synthetic */ ub6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ub6 ub6) {
            super(1);
            this.this$0 = ub6;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AiFilterMenuAdapter aiFilterMenuAdapter) {
            invoke(aiFilterMenuAdapter);
            return Unit.INSTANCE;
        }

        public final void invoke(AiFilterMenuAdapter aiFilterMenuAdapter) {
            Intrinsics.checkNotNullParameter(aiFilterMenuAdapter, "$this$init");
            ub6 ub6 = this.this$0;
            aiFilterMenuAdapter.f = new b();
            aiFilterMenuAdapter.l = false;
            aiFilterMenuAdapter.r = new a();
            aiFilterMenuAdapter.s = new c();
            aiFilterMenuAdapter.t = new d();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ub6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
        this.b = CollectionsKt.listOf(Integer.valueOf(R$id.filter_horizontal_list));
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        COUISnackBar cOUISnackBar;
        super.G();
        pe6.k0(this.H);
        AiFilterMenuAdapter aiFilterMenuAdapter = null;
        this.g.setOnTouchListener(null);
        AiFilterMenuAdapter aiFilterMenuAdapter2 = this.D;
        if (aiFilterMenuAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
        } else {
            aiFilterMenuAdapter = aiFilterMenuAdapter2;
        }
        e eVar = e.INSTANCE;
        aiFilterMenuAdapter.getClass();
        Intrinsics.checkNotNullParameter(eVar, TrackHelper.KEY_ACTION_NAME);
        aiFilterMenuAdapter.v.removeObserver(aiFilterMenuAdapter.w);
        eVar.invoke((e) aiFilterMenuAdapter);
        if (this.F && (cOUISnackBar = this.E) != null) {
            cOUISnackBar.dismiss();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_editor_text_ai_filter;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_ai_filter_toolbar_landscape;
        }
        return R$layout.picture3d_editor_ai_filter_toolbar;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        AiFilterListView aiFilterListView = this.C;
        AiFilterMenuAdapter aiFilterMenuAdapter = null;
        if (aiFilterListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            aiFilterListView = null;
        }
        AiFilterMenuAdapter aiFilterMenuAdapter2 = this.D;
        if (aiFilterMenuAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
        } else {
            aiFilterMenuAdapter = aiFilterMenuAdapter2;
        }
        aiFilterListView.scrollToPosition(aiFilterMenuAdapter.F());
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        SimpleItemAnimator simpleItemAnimator;
        View findViewById = this.g.findViewById(R$id.filter_horizontal_list);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        AiFilterListView aiFilterListView = (AiFilterListView) findViewById;
        this.C = aiFilterListView;
        AiFilterMenuAdapter aiFilterMenuAdapter = null;
        if (aiFilterListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            aiFilterListView = null;
        }
        this.o = aiFilterListView;
        AiFilterListView aiFilterListView2 = this.C;
        if (aiFilterListView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            aiFilterListView2 = null;
        }
        RecyclerView.ItemAnimator itemAnimator = aiFilterListView2.getItemAnimator();
        if (itemAnimator instanceof SimpleItemAnimator) {
            simpleItemAnimator = (SimpleItemAnimator) itemAnimator;
        } else {
            simpleItemAnimator = null;
        }
        if (simpleItemAnimator != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        sl6 sl6 = new sl6(-1, true, true, false, R$drawable.picture3d_editor_ic_ai_filter_menu_add, null, 0, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16777184, null);
        Context context = this.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        AiFilterMenuAdapter aiFilterMenuAdapter2 = new AiFilterMenuAdapter(context, sl6, new ArrayList());
        this.D = aiFilterMenuAdapter2;
        f fVar = new f(this);
        Intrinsics.checkNotNullParameter(fVar, TrackHelper.KEY_ACTION_NAME);
        aiFilterMenuAdapter2.v.observeForever(aiFilterMenuAdapter2.w);
        fVar.invoke((f) aiFilterMenuAdapter2);
        AiFilterListView aiFilterListView3 = this.C;
        if (aiFilterListView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            aiFilterListView3 = null;
        }
        AiFilterMenuAdapter aiFilterMenuAdapter3 = this.D;
        if (aiFilterMenuAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
        } else {
            aiFilterMenuAdapter = aiFilterMenuAdapter3;
        }
        aiFilterListView3.setAdapter(aiFilterMenuAdapter);
        View view = new View(context);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.H = view;
        x(view, false, false);
    }

    /* compiled from: EditorAiFilterUIController.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<AiFilterMenuAdapter, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(1);
        }

        public final void invoke(AiFilterMenuAdapter aiFilterMenuAdapter) {
            Intrinsics.checkNotNullParameter(aiFilterMenuAdapter, "$this$release");
            aiFilterMenuAdapter.r = null;
            aiFilterMenuAdapter.s = null;
            aiFilterMenuAdapter.t = null;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AiFilterMenuAdapter aiFilterMenuAdapter) {
            invoke(aiFilterMenuAdapter);
            return Unit.INSTANCE;
        }
    }
}
