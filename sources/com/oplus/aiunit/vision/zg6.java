package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.y27;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.brandconfig.ProductBrand;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateMenuAdapter;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateInteractiveView;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateIntroductionBuilder;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateStateView;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateView;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import com.oplus.gallery.photoeditor.widget.ThickSizeView;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.function.Consumer;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* compiled from: EditorEliminateUIController.java */
/* loaded from: classes10.dex */
public final class zg6 extends pe6 implements v17 {
    public View F;
    public AIEliminateEffectView G;
    public u17.a H;
    public int O;
    public int P;
    public COUISeekBar Q;
    public EliminateStateView R;
    public u17.a S;
    public u17.a T;
    public PointF W;
    public COUIToolTips X;
    public View Y;
    public EliminateMenuAdapter Z;
    public ArrayList a0;
    public EliminateInteractiveView b0;
    public AnimatorSet c0;
    public ImageButton d0;
    public View e0;
    public final a A = new a();
    public final b B = new b();
    public EliminateType U = EliminateType.AI;
    public boolean V = true;
    public AlertDialog f0 = null;
    public volatile gub<cue> g0 = null;
    public long h0 = 0;
    public final boolean D = bq4.d("feature_is_support_ai_eliminate", false, false);
    public final boolean E = bq4.d("is_support_passers_eliminate", false, false);
    public final boolean C = bq4.b("is_region_cn");

    /* compiled from: EditorEliminateUIController.java */
    /* loaded from: classes10.dex */
    public class a implements BaseRecyclerAdapter.a<sl6> {
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void H(View view, int i, sl6 sl6) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v15, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
        /* JADX WARN: Type inference failed for: r6v17, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
        /* JADX WARN: Type inference failed for: r6v19, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            int id = view.getId();
            if (id == R$id.picture3d_editor_id_eliminate_ai_circle_selection) {
                zg6 zg6 = zg6.this;
                zg6.U = EliminateType.AI;
                zg6.Q.setVisibility(8);
                zg6 zg62 = zg6.this;
                zg62.F.setStrokeSize(zg62.S);
                EliminateStateView eliminateStateView = zg6.this.R;
                if (eliminateStateView != null) {
                    eliminateStateView.d();
                }
            } else if (id == R$id.picture3d_editor_id_eliminate_smear) {
                zg6 zg63 = zg6.this;
                zg63.U = EliminateType.MANUAL;
                EliminateStateView eliminateStateView2 = zg63.R;
                if (eliminateStateView2 != null) {
                    eliminateStateView2.e();
                }
                zg6.this.Q.setVisibility(0);
                zg6 zg64 = zg6.this;
                zg64.F.setStrokeSize(zg64.H);
            } else if (id == R$id.picture3d_editor_id_eliminate_passers) {
                zg6 zg65 = zg6.this;
                zg65.U = EliminateType.PASSERBY;
                zg65.Q.setVisibility(8);
                zg6 zg66 = zg6.this;
                zg66.F.setStrokeSize(zg66.T);
            } else {
                kg8.o("EditorEliminateUIController", "error,item selected is invalid", null);
                return;
            }
            if (zg6.this.g0 != null) {
                zg6.this.g0.a();
            }
            zg6 zg67 = zg6.this;
            zg67.G.setType(zg67.U);
            zg6 zg68 = zg6.this;
            ug6 ug6 = (ug6) zg68.p;
            EliminateType eliminateType = zg68.U;
            ug6.getClass();
            Intrinsics.checkNotNullParameter(eliminateType, "eliminateType");
            y27 V = ug6.V();
            if (V != null) {
                Intrinsics.checkNotNullParameter(eliminateType, "value");
                if (V.F == eliminateType) {
                    kg8.e("EliminateSheet", "[currentEliminateType] field == value, unnecessary update field", null);
                } else {
                    V.F = eliminateType;
                    if (eliminateType == EliminateType.PASSERBY) {
                        y37.m = true;
                        y37.p = 0;
                        ((y27.b) V.E.getValue()).b();
                    } else {
                        y27.b bVar = (y27.b) V.E.getValue();
                        bVar.getClass();
                        kg8.i(bVar.c, new z27(bVar), 2);
                        Job job = bVar.b;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                            bVar.f12370a.a();
                            bVar.b = null;
                        }
                    }
                }
            }
            zg6 zg69 = zg6.this;
            if (!(zg69.U == EliminateType.PASSERBY || zg69.R == null)) {
                zg69.C0(false);
            }
            EliminateInteractiveView eliminateInteractiveView = zg6.this.b0;
            if (eliminateInteractiveView != null) {
                eliminateInteractiveView.a();
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void i(View view, int i, sl6 sl6) {
        }
    }

    /* compiled from: EditorEliminateUIController.java */
    /* loaded from: classes10.dex */
    public class b implements COUISeekBar.OnSeekBarChangeListener {
        public b() {
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
            zg6 zg6 = zg6.this;
            if (zg6.F != null && zg6.H != null && zg6.m != null) {
                int i2 = zg6.P;
                float max = (((float) ((zg6.O - i2) * i)) / ((float) zg6.Q.getMax())) + ((float) i2);
                u17.a aVar = zg6.H;
                aVar.b = (int) max;
                aVar.f10611a = i;
                zg6.F.setStrokeSize(aVar);
                zg6.m.setSize(max / 2.0f);
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
            zg6 zg6 = zg6.this;
            ThickSizeView thickSizeView = zg6.m;
            if (thickSizeView != null) {
                int progress = zg6.Q.getProgress();
                int i = zg6.P;
                thickSizeView.setSize(((((float) ((zg6.O - i) * progress)) / ((float) zg6.Q.getMax())) + ((float) i)) / 2.0f);
                zg6.m.getMainHandler().sendEmptyMessage(2);
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
            ThickSizeView thickSizeView = zg6.this.m;
            if (thickSizeView != null) {
                thickSizeView.w();
            }
        }
    }

    /* compiled from: EditorEliminateUIController.java */
    /* loaded from: classes10.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12986a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[EliminateState.values().length];
            b = iArr;
            try {
                iArr[EliminateState.LAYER_RECOGNIZE_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[EliminateState.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[EliminateState.ERROR_PROCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[EliminateState.FINAL_RESULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[EliminateState.LAYER_RECOGNIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[EliminateState.PRE_COMPLETE_RESULT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[EliminateState.TIMEOUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[EliminateState.ERROR_SERVICE_BUSY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[EliminateState.ERROR_CONTENT_NOT_SUPPORT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[EliminateState.ERROR_HIGH_TEMPERATURE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[EliminateState.ERROR_LOW_POWER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[EliminateState.ERROR_NETWORK_UNAVAILABLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[EliminateState.ERROR_LOW_MEMORY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[EliminateState.ERROR_POWER_SAVE_MODEL.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[EliminateState.ERROR_OVERLOAD.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[EliminateState.REFUSE_ELIMINATE_SELECT_INCOMPLETE_PERSON.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[EliminateState.WAIT_DETECT_INFO.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[EliminateState.COMPLETING_PROGRESS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                b[EliminateState.RESULT_SAVED.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                b[EliminateState.PATH_INVALID.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                b[EliminateState.ELIMINATE_BAN.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                b[EliminateState.ERROR_REACH_DAY_LIMIT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                b[EliminateState.LOCAL_TIMEOUT.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                b[EliminateState.CONTENT_DOUBTFUL.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[PasserbyState.values().length];
            f12986a = iArr2;
            try {
                iArr2[PasserbyState.DETECT_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f12986a[PasserbyState.DETECT_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f12986a[PasserbyState.ERROR_LOW_MEMORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f12986a[PasserbyState.ERROR_NETWORK_UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f12986a[PasserbyState.NOT_SUPPORT_IMAGE_SIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f12986a[PasserbyState.ERROR_HIGH_TEMPERATURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f12986a[PasserbyState.ERROR_UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f12986a[PasserbyState.CONTENT_SENSITIVE.ordinal()] = 8;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f12986a[PasserbyState.DETECT_CANCEL.ordinal()] = 9;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f12986a[PasserbyState.SHOW_LAYER.ordinal()] = 10;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f12986a[PasserbyState.HIDE_LAYER.ordinal()] = 11;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f12986a[PasserbyState.SHOW_TIPS.ordinal()] = 12;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f12986a[PasserbyState.HIDE_TIPS.ordinal()] = 13;
            } catch (NoSuchFieldError unused37) {
            }
        }
    }

    public zg6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.seekBar_layout), Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.eliminate_horizontal_list)});
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
    public static void A0(zg6 zg6, cue cue, boolean z) {
        qca detectEffect = zg6.G.getDetectEffect();
        switch (c.f12986a[cue.f2997a.ordinal()]) {
            case 2:
                zte zte = cue.b;
                if (zte == null) {
                    kg8.o("EditorEliminateUIController", "updatePasserbyDetectEffect layers is null!", null);
                    return;
                }
                List<vkb> list = zte.c;
                if (list.isEmpty()) {
                    zg6.F.k();
                    return;
                } else if (zte.f13133a) {
                    Bitmap bitmap = zte.b;
                    if (bitmap != null) {
                        zg6.G.setAllLayerMaskBitmap(bitmap);
                    }
                    zg6.G.setLayerInfo(list);
                    if (z) {
                        ArrayList arrayList = new ArrayList();
                        list.forEach(new Consumer(true, arrayList) { // from class: com.oplus.aiunit.vision.yg6

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ boolean f12547a;
                            public final /* synthetic */ ArrayList b;

                            {
                                this.f12547a = r1;
                                this.b = r2;
                            }

                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                vkb vkb = (vkb) obj;
                                if (vkb.g == this.f12547a) {
                                    this.b.add(Integer.valueOf(vkb.f11305a));
                                }
                            }
                        });
                        detectEffect.d(arrayList);
                        detectEffect.b();
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    list.forEach(new Consumer(false, arrayList2) { // from class: com.oplus.aiunit.vision.yg6

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ boolean f12547a;
                        public final /* synthetic */ ArrayList b;

                        {
                            this.f12547a = r1;
                            this.b = r2;
                        }

                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            vkb vkb = (vkb) obj;
                            if (vkb.g == this.f12547a) {
                                this.b.add(Integer.valueOf(vkb.f11305a));
                            }
                        }
                    });
                    detectEffect.a(arrayList2, true);
                    return;
                } else {
                    if (z) {
                        zg6.F.k();
                    }
                    zg6.G.setLayerInfo(list);
                    return;
                }
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                kg8.e("EditorEliminateUIController", "updatePasserbyDetectEffect fail, state:" + cue.f2997a, null);
                zg6.F.k();
                return;
            default:
                return;
        }
    }

    public static void z0(zg6 zg6, PasserbyState passerbyState) {
        zg6.getClass();
        switch (c.f12986a[passerbyState.ordinal()]) {
            case 3:
                kim.c(R$string.picture3d_editor_text_eliminate_unsupport_because_low_memory);
                return;
            case 4:
                kim.c(R$string.picture3d_editor_text_eliminate_passerby_recognize_network_error);
                return;
            case 5:
                kim.c(R$string.picture3d_editor_text_eliminate_passerby_recognize_image_ratio_error);
                return;
            case 6:
                kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_height_temperate);
                return;
            case 7:
                kim.c(R$string.picture3d_editor_text_eliminate_passerby_recognize_unknown_error);
                return;
            case 8:
                if (zg6.C) {
                    kim.c(R$string.picture3d_editor_text_eliminate_refuse_to_eliminate);
                    return;
                } else {
                    kim.c(R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea);
                    return;
                }
            default:
                return;
        }
    }

    public final void B0() {
        if (this.R == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.q.getDimensionPixelSize(R$dimen.picture3d_progress_capsule_width), -2);
            layoutParams.addRule(14);
            EliminateStateView eliminateStateView = new EliminateStateView(this.c);
            this.R = eliminateStateView;
            eliminateStateView.setVisibility(4);
            this.f.addView(this.R, layoutParams);
            this.R.setActionNextClickListener(new zj2(this, 2));
            this.R.setOnProgressFinishListener(new tx8(this, 2));
        }
    }

    public final void C0(boolean z) {
        kg8.d("EditorEliminateUIController", "[hidePasserbyTips]");
        COUIToolTips cOUIToolTips = this.X;
        if (cOUIToolTips == null) {
            return;
        }
        if (z) {
            cOUIToolTips.dismissImmediately();
        } else {
            cOUIToolTips.dismiss();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void D(boolean z) {
        AIEliminateEffectView aIEliminateEffectView;
        if (z && (aIEliminateEffectView = this.G) != null) {
            aIEliminateEffectView.M();
            COUIToolTips cOUIToolTips = this.X;
            ViewGroup viewGroup = this.f;
            if (cOUIToolTips != null) {
                cOUIToolTips.dismissImmediately();
                viewGroup.postDelayed(new tji(this, 8), 100);
            }
            if (this.R != null) {
                viewGroup.post(new bk3(this, 8));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
    public final void D0(v37 v37) {
        if (c.b[v37.f11082a.ordinal()] == 21) {
            long g = bq4.g("eliminate_banned_count", 0);
            if (this.f0 == null) {
                Context context = this.c;
                this.f0 = new COUIAlertDialogBuilder(context).mo84setTitle(R$string.picture3d_editor_text_eliminate_banned_use_dialog_title).setMessage((CharSequence) String.format(context.getString(R$string.picture3d_editor_text_eliminate_banned_use_dialog_content), uam.a(g))).setPositiveButton(com.oplus.gallery.basebiz.R$string.common_ok, (DialogInterface.OnClickListener) new wg6()).create();
            }
            this.f0.show();
            N0(true);
            F0(true);
            L0();
            if (this.U != EliminateType.PASSERBY) {
                this.F.k();
            }
            if (this.U == EliminateType.MANUAL) {
                M0(true);
            }
        }
    }

    public final void E0() {
        if (this.W != null && this.U == EliminateType.PASSERBY) {
            COUIToolTips cOUIToolTips = this.X;
            if (cOUIToolTips == null || !cOUIToolTips.isShowing()) {
                View view = this.Y;
                Context context = this.c;
                if (view == null) {
                    View view2 = new View(context);
                    x(view2, false, false);
                    this.Y = view2;
                    view2.setVisibility(4);
                }
                kg8.d("EditorEliminateUIController", "[showPasserbyTipsIfNeed], mPasserbyTips = " + this.X);
                RectF u = this.p.b.O.u();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Y.getLayoutParams();
                marginLayoutParams.width = 1;
                marginLayoutParams.height = 1;
                int height = (int) ((u.height() * this.W.y) + u.top);
                int width = (int) ((u.width() * this.W.x) + u.left);
                if (height >= 0 && width >= 0) {
                    ViewGroup viewGroup = this.f;
                    if (height <= viewGroup.getHeight() && width <= viewGroup.getWidth()) {
                        marginLayoutParams.topMargin = height;
                        marginLayoutParams.leftMargin = width;
                        this.Y.setLayoutParams(marginLayoutParams);
                        if (this.X == null) {
                            COUIToolTips cOUIToolTips2 = new COUIToolTips(context);
                            this.X = cOUIToolTips2;
                            cOUIToolTips2.setContent(context.getString(R$string.picture3d_editor_text_eliminate_passerby_tips));
                            this.X.setOnCloseIconClickListener(new p2i(this));
                        }
                        viewGroup.post(new on4(this, 5));
                        return;
                    }
                }
                kg8.d("EditorEliminateUIController", "[showPasserbyTipsIfNeed] passerby is hided, don't show tips");
                return;
            }
            kg8.d("EditorEliminateUIController", "[showPasserbyTipsIfNeed] unnecessary show tips because tips is showing");
        }
    }

    @Override // com.oplus.aiunit.vision.v17
    public final void F() {
        F0(false);
        EliminateStateView eliminateStateView = this.R;
        if (eliminateStateView != null) {
            eliminateStateView.d();
        }
        M0(false);
    }

    public final void F0(boolean z) {
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!z || this.o.getAlpha() != 1.0f) {
            ArrayList arrayList = new ArrayList();
            COUIEaseInterpolator cOUIEaseInterpolator = new COUIEaseInterpolator();
            arrayList.add(ld6.b(this.o, z, 200, cOUIEaseInterpolator, 0));
            arrayList.add(ld6.b(this.d0, z, 200, cOUIEaseInterpolator, 0));
            View view = this.e0;
            if (view != null) {
                arrayList.add(ld6.b(view, z, 200, cOUIEaseInterpolator, 0));
            }
            arrayList.add(ld6.b(this.l, z, 200, cOUIEaseInterpolator, 0));
            this.c0 = ld6.e(arrayList, null);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        AIEliminateEffectView aIEliminateEffectView = this.G;
        if (aIEliminateEffectView != null) {
            aIEliminateEffectView.e();
            aIEliminateEffectView.k();
            aIEliminateEffectView.u = null;
            aIEliminateEffectView.setEliminateListener(null);
            aIEliminateEffectView.t = null;
            aIEliminateEffectView.setDetectListener(null);
            aIEliminateEffectView.setEliminatePathListener(null);
            aIEliminateEffectView.i = null;
            this.G.post(new dnj(this, 5));
        }
        i0(this.R, false);
        i0(this.b0, false);
        View view = this.e0;
        if (view != null) {
            RelativeLayout relativeLayout = this.i;
            if (relativeLayout != null) {
                relativeLayout.removeView(view);
            }
            ControlledRelativeLayout controlledRelativeLayout = this.g;
            if (controlledRelativeLayout != null) {
                controlledRelativeLayout.removeView(this.e0);
            }
            this.e0 = null;
        }
        y27 V = ((ug6) this.p).V();
        if (V != null) {
            V.H = null;
        }
        C0(true);
        View view2 = this.Y;
        if (view2 != null) {
            i0(view2, false);
        }
        if (this.g0 != null) {
            this.g0.a();
        }
        super.G();
    }

    public final void G0(int i, List list) {
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((vkb) it.next()).f11305a));
            }
            this.G.getEliminateEffect().c(i, arrayList);
        }
    }

    public final void H0(v37 v37) {
        int i = c.b[v37.f11082a.ordinal()];
        if (i != 3) {
            switch (i) {
                case 7:
                    kim.c(R$string.picture3d_editor_text_error_because_network_is_bad);
                    return;
                case 8:
                    kim.c(R$string.picture3d_aiidphoto_dialog_service_busy_title);
                    return;
                case 9:
                    if (this.C) {
                        kim.c(R$string.picture3d_editor_text_eliminate_refuse_to_eliminate);
                        return;
                    } else {
                        kim.c(R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea);
                        return;
                    }
                case 10:
                    kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_height_temperate);
                    return;
                case 11:
                    kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_low_battery);
                    return;
                case 12:
                    kim.c(R$string.picture3d_editor_text_eliminate_toast_eliminate_fail_network);
                    return;
                case 13:
                    kim.c(R$string.picture3d_editor_text_eliminate_unsupport_because_low_memory);
                    return;
                case 14:
                    kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_power_save_model);
                    return;
                case 15:
                    kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_overload);
                    return;
                default:
                    switch (i) {
                        case 22:
                            kim.c(R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_reach_limit_for_the_day);
                            return;
                        case 23:
                            kim.c(R$string.picture3d_editor_text_eliminate_retry_because_eliminate_fail);
                            return;
                        case 24:
                            kim.g(R$string.picture3d_editor_text_eliminate_doubtful);
                            return;
                        default:
                            return;
                    }
            }
        } else {
            kim.c(R$string.picture3d_editor_text_eliminate_retry_because_eliminate_fail);
        }
    }

    @Override // com.oplus.aiunit.vision.v17
    public final void I() {
        F0(true);
        M0(true);
        L0();
    }

    public final void I0() {
        EliminateInteractiveView eliminateInteractiveView = this.b0;
        if (eliminateInteractiveView == null) {
            kg8.d("EditorEliminateUIController", "[updateEliminateInteractiveViewPosition] mInteractiveView is null");
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) eliminateInteractiveView.getLayoutParams();
        if (kw6.t(this.d.k())) {
            layoutParams.addRule(0, R$id.toolbar_container);
        } else {
            layoutParams.removeRule(0);
        }
        this.b0.setLayoutParams(layoutParams);
    }

    public final void J0() {
        int i;
        B0();
        boolean t = kw6.t(this.d.k());
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.R.getLayoutParams();
        Resources resources = this.q;
        if (t) {
            Rect rect = new Rect();
            this.k.getGlobalVisibleRect(rect);
            int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.picture3d_eliminate_state_layout_margin_bottom);
            i = rect.top - (this.R.getLayoutHeight() + dimensionPixelSize);
            layoutParams.removeRule(14);
            layoutParams.leftMargin = ((int) this.p.b.O.t().centerX()) - (layoutParams.width / 2);
            layoutParams.addRule(9);
        } else {
            Rect rect2 = new Rect();
            this.o.getGlobalVisibleRect(rect2);
            i = (rect2.top - this.R.getLayoutHeight()) - resources.getDimensionPixelSize(R$dimen.picture3d_eliminate_state_layout_margin_list_view);
            layoutParams.leftMargin = 0;
            layoutParams.addRule(14);
            layoutParams.removeRule(9);
        }
        layoutParams.topMargin = i;
        this.R.setLayoutParams(layoutParams);
        this.R.bringToFront();
    }

    public final void K0(cue cue) {
        switch (c.f12986a[cue.f2997a.ordinal()]) {
            case 2:
                J0();
                E0();
                N0(true);
                L0();
                long currentTimeMillis = System.currentTimeMillis() - this.h0;
                kg8.d("EditorEliminateUIController", "[updatePasserbyDetectViewState] from start to success cost time:" + currentTimeMillis + "ms");
                return;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                N0(true);
                return;
            case 9:
                EliminateStateView eliminateStateView = this.R;
                if (eliminateStateView != null) {
                    eliminateStateView.d();
                }
                N0(true);
                return;
            default:
                return;
        }
    }

    public final void L0() {
        boolean z;
        boolean z2;
        xte f;
        if (this.R == null) {
            kg8.K("EditorEliminateUIController", "[updatePasserbyStateView] can't update because eliminateStateView is null", null);
        } else if (this.U != EliminateType.PASSERBY) {
            kg8.e("EditorEliminateUIController", "[updatePasserbyStateView] current eliminateType isn't passerby", null);
        } else {
            ug6 ug6 = (ug6) this.p;
            y27 V = ug6.V();
            boolean z3 = true;
            if (V == null || (f = V.c0().f()) == null) {
                z = false;
            } else {
                z = !f.a().isEmpty();
            }
            if (z) {
                kg8.e("EditorEliminateUIController", "[updatePasserbyStateView] hasPasserby is true", null);
                this.R.g();
                this.R.p();
                return;
            }
            y27 V2 = ug6.V();
            if (V2 == null || V2.A != V2.c0().b()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                y27 V3 = ug6.V();
                if (V3 == null || V3.c0().f() == null) {
                    z3 = false;
                }
                if (z3) {
                    kg8.e("EditorEliminateUIController", "[updatePasserbyStateView] hasPasserby is false, isPasserbyDetectNode is true", null);
                    this.R.g();
                    this.R.r();
                    return;
                }
            }
            kg8.e("EditorEliminateUIController", "[updatePasserbyStateView] hasPasserby is false, isPasserbyDetectNode is false", null);
            this.R.d();
        }
    }

    public final void M0(boolean z) {
        EliminateStateView eliminateStateView;
        if ((!z || this.Q.getAlpha() != 1.0f) && this.U == EliminateType.MANUAL) {
            if (z && (eliminateStateView = this.R) != null) {
                eliminateStateView.e();
            }
            ld6.d(this.Q, z, 200, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
    public final void N0(boolean z) {
        boolean z2;
        this.V = z;
        this.F.setTouchable(z);
        zd6 zd6 = this.p;
        zd6.c.D = z;
        this.k.setDoneTextEnable(z);
        this.k.setRedoViewEnable(z);
        this.k.setUndoViewEnable(z);
        this.o.setEnabled(z);
        ug6 ug6 = (ug6) zd6;
        EditorCompareButton editorCompareButton = this.l;
        boolean z3 = false;
        if (z) {
            y27 V = ug6.V();
            if (V != null) {
                z2 = V.z();
            } else {
                z2 = false;
            }
            if (z2) {
                z3 = true;
            }
        }
        editorCompareButton.setVisible(z3);
        EliminateInteractiveView eliminateInteractiveView = this.b0;
        if (eliminateInteractiveView != null) {
            eliminateInteractiveView.setTipsButtonEnable(z);
        }
        this.Q.setEnabled(z);
        ColorStateList colorStateList = this.q.getColorStateList(R$color.picture3d_eliminate_seekbar_color_selector, null);
        this.Q.setProgressColor(colorStateList);
        this.Q.setThumbColor(colorStateList);
    }

    public final void O0(v37 v37) {
        int i = c.b[v37.f11082a.ordinal()];
        if (!(i == 2 || i == 3 || i == 22)) {
            switch (i) {
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    return;
            }
        }
        Q0();
    }

    public final void P0() {
        ViewParent viewParent;
        boolean t = kw6.t(this.d.k());
        View view = this.e0;
        if (view == null) {
            kg8.d("EditorEliminateUIController", "updateWatermarkViewRule error, mEliminateWatermarkLayout is null!");
            return;
        }
        ViewParent parent = view.getParent();
        if (t) {
            viewParent = this.i;
        } else {
            viewParent = this.g;
        }
        if (parent != viewParent && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(this.e0);
        } else if (parent == viewParent) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        if (t) {
            layoutParams.bottomMargin = this.q.getDimensionPixelSize(R$dimen.picture3d_eliminate_complete_tips_margin_bottom_landscape);
            layoutParams.addRule(12);
            this.e0.setLayoutParams(layoutParams);
            this.i.addView(this.e0);
            return;
        }
        layoutParams.addRule(12);
        this.e0.setLayoutParams(layoutParams);
        this.g.addView(this.e0);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        if (this.D) {
            return R$string.picture3d_editor_text_eliminate_aigc;
        }
        return R$string.picture3d_editor_text_eliminate;
    }

    public final void Q0() {
        boolean z;
        int i;
        if (this.e0 == null) {
            View inflate = LayoutInflater.from(this.c).inflate(R$layout.picture3d_editor_eliminate_watermark_view, this.f, false);
            this.e0 = inflate;
            TextView textView = (TextView) inflate.findViewById(R$id.editor_eliminate_watermark_tv);
            ImageView imageView = (ImageView) this.e0.findViewById(R$id.editor_eliminate_watermark_iv);
            int i2 = R$string.picture3d_editor_text_generic_ai_generation_hint_oppo;
            Resources resources = this.q;
            String string = resources.getString(i2);
            Intrinsics.checkNotNullParameter("product_brand", "configId");
            String i3 = bq4.i("product_brand", null);
            if (TextUtils.equals(i3, ProductBrand.ONEPLUS_BRAND.getBrand())) {
                if (this.C) {
                    i = R$string.picture3d_editor_text_generic_ai_generation_hint_oneplus;
                } else {
                    i = R$string.picture3d_editor_text_generic_ai_generation_hint_oneplus_new;
                }
                string = resources.getString(i);
                imageView.setImageResource(R$drawable.picture3d_generic_ai_generation_hint_ic);
            } else if (TextUtils.equals(i3, ProductBrand.REALME_BRAND.getBrand())) {
                string = resources.getString(R$string.picture3d_editor_text_generic_ai_generation_hint_realme_next);
                imageView.setImageResource(R$drawable.ic_generic_realme_ai_generation);
            } else {
                imageView.setImageResource(R$drawable.picture3d_generic_ai_generation_hint_ic);
            }
            textView.setText(Html.fromHtml(string, 0));
            this.e0.setVisibility(8);
            P0();
        }
        y27 V = ((ug6) this.p).V();
        if (V != null) {
            z = V.z();
        } else {
            z = false;
        }
        if (z) {
            this.e0.setVisibility(0);
        } else {
            this.e0.setVisibility(8);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        if (this.D) {
            return R$dimen.picture3d_ai_eliminate_container_bar_height;
        }
        return R$dimen.picture3d_bottom_container_bar_height;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        if (this.D) {
            return R$dimen.picture3d_editor_ai_eliminate_toolbar_width_landscape;
        }
        return R$dimen.picture3d_editor_eliminate_pen_toolbar_width_landscape;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_eliminate_pen_toolbar_landscape;
        }
        return R$layout.picture3d_editor_eliminate_pen_toolbar;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        if (!(!(this instanceof ig6)) || !this.V) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
    @Override // com.oplus.aiunit.vision.v17
    public final void Y(u17 u17) {
        zd6 zd6 = this.p;
        if (zd6 instanceof ug6) {
            this.F.setTouchable(false);
            ug6 ug6 = (ug6) zd6;
            ug6.getClass();
            Intrinsics.checkNotNullParameter(u17, "path");
            y27 V = ug6.V();
            if (V != null) {
                Intrinsics.checkNotNullParameter(u17, "path");
                s37 s37 = new s37(V, u17, false);
                if (bq4.g("eliminate_banned_count", 0) > System.currentTimeMillis()) {
                    EliminateState eliminateState = EliminateState.ELIMINATE_BAN;
                    V.k0(new v37(eliminateState, null, null, 510));
                    s37.invoke((s37) Boolean.FALSE, (Boolean) eliminateState);
                    kg8.i("EliminateSheet", d37.INSTANCE, 2);
                } else if (u17 == null || V.d0().e(u17, V.F)) {
                    V.m0(V.c0().b(), new f37(V), new g37(s37, V));
                } else {
                    kg8.i("EliminateSheet", new e37(u17, V), 2);
                    s37.invoke((s37) Boolean.FALSE, (Boolean) EliminateState.PATH_INVALID);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
        super.b0(baseActivity, i, pd6);
        EliminateStateView eliminateStateView = this.R;
        if (eliminateStateView != null && eliminateStateView.getVisibility() == 0) {
            g0(new v92(this, 7));
        }
        if (this.b0 != null) {
            g0(new h40(this, 1));
        }
        if (this.D) {
            P0();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.pe6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d0() {
        /*
            r0 = this;
            android.view.View r0 = r0.F
            if (r0 == 0) goto L_0x0007
            r0.c()
        L_0x0007:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zg6.d0():void");
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        int i;
        int i2 = R$dimen.picture3d_eliminate_size_small;
        Resources resources = this.q;
        this.P = resources.getDimensionPixelSize(i2);
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.picture3d_eliminate_size_medium);
        this.O = resources.getDimensionPixelSize(R$dimen.picture3d_eliminate_size_large);
        this.S = new u17.a(0, resources.getDimensionPixelSize(R$dimen.picture3d_ai_eliminate_stroke_size));
        this.T = new u17.a(0, resources.getDimensionPixelSize(R$dimen.picture3d_eliminate_min_select_passerby_radius));
        this.H = new u17.a(R$integer.picture3d_eliminate_default_progress, dimensionPixelSize);
        COUISeekBar cOUISeekBar = (COUISeekBar) this.g.findViewById(R$id.eliminate_pen_stroke_size_bar);
        this.Q = cOUISeekBar;
        boolean z = this.D;
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        cOUISeekBar.setVisibility(i);
        this.Q.setProgress(resources.getInteger(R$integer.picture3d_bubble_seekbar_default_progress));
        this.Q.setOnSeekBarChangeListener(this.B);
        Context context = this.c;
        if (z) {
            AIEliminateEffectView aIEliminateEffectView = new AIEliminateEffectView(context);
            this.G = aIEliminateEffectView;
            this.F = aIEliminateEffectView;
            aIEliminateEffectView.setStrokeSize(this.S);
        } else {
            EliminateView eliminateView = new EliminateView(context);
            this.F = eliminateView;
            eliminateView.setStrokeSize(this.H);
        }
        zd6 zd6 = this.p;
        cy8 cy8 = zd6.b.O;
        x(this.F, true, false);
        if (!(this.G == null || cy8 == null)) {
            Pair<Integer, Integer> a2 = z07.a((int) cy8.b(), (int) cy8.a());
            this.G.L(EliminateType.AI, a2.getFirst().intValue(), a2.getSecond().intValue());
            this.G.setLayerDetectEffectListener(new ukb() { // from class: com.oplus.aiunit.vision.xg6
                @Override // com.oplus.aiunit.vision.ukb
                public final void a() {
                    zg6 zg6 = zg6.this;
                    zg6.getClass();
                    kg8.d("EditorEliminateUIController", "onLayerDetectedAnimationEnd");
                    zg6.g0(new ef8(zg6, 6));
                }
            });
            this.G.setEliminateEffectListener(new bh6(this));
        }
        this.F.setEliminatePathListener(this);
        int i3 = this.P;
        int b2 = kk.b(this.O, i3, 2, i3);
        u17.a aVar = this.H;
        if (aVar.b == b2) {
            aVar.b = b2;
        }
        y();
        boolean z2 = this.E;
        if (z) {
            EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(R$id.eliminate_horizontal_list);
            this.o = editorLinearListView;
            editorLinearListView.setVisibility(0);
            this.o.setClipToPadding(false);
            this.o.setHorizontalFlingFriction(4.0f);
            this.o.setOverScrollEnable(false);
            ArrayList<sl6> o = kw6.o(context, R$array.picture3d_editor_array_eliminate_state_id_array, R$array.picture3d_editor_array_eliminate_state_icon_array, R$array.picture3d_editor_array_eliminate_state_text_array);
            this.a0 = o;
            if (!z2) {
                o.remove(o.size() - 1);
            }
            EliminateMenuAdapter eliminateMenuAdapter = new EliminateMenuAdapter(context, this.a0);
            this.Z = eliminateMenuAdapter;
            eliminateMenuAdapter.l = false;
            eliminateMenuAdapter.L(0);
            EliminateMenuAdapter eliminateMenuAdapter2 = this.Z;
            eliminateMenuAdapter2.f = this.A;
            this.o.setAdapter(eliminateMenuAdapter2);
            EliminateInteractiveView eliminateInteractiveView = new EliminateInteractiveView(context);
            this.b0 = eliminateInteractiveView;
            this.d0 = eliminateInteractiveView.getEliminateTipsButton();
            x(this.b0, false, true);
            this.b0.setOnTipsClickListener(new mwl(this, 1));
            I0();
            if ((z2 && bq4.d("first_using_passerby_eliminate_introduction", true, false)) || bq4.d("first_using_ai_eliminate_introduction", true, false)) {
                new EliminateIntroductionBuilder(context).show();
            }
            ld6.c(this.b0, true, AIProtocol.PROTOCOL_VERSION_AIGC_EXP, EventType.SCENE_MODE_LEARNING, vx0.c, null);
        }
        int i4 = R$string.picture3d_editor_text_eliminate_interactive_suggestion_use;
        EliminateInteractiveView eliminateInteractiveView2 = this.b0;
        if (eliminateInteractiveView2 != null) {
            eliminateInteractiveView2.b(i4);
        }
        ug6 ug6 = (ug6) zd6;
        vg6 vg6 = new g17() { // from class: com.oplus.aiunit.vision.vg6
            /* JADX WARN: Type inference failed for: r9v2, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
            /* JADX WARN: Type inference failed for: r9v3, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
            /* JADX WARN: Type inference failed for: r0v9, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
            /* JADX WARN: Type inference failed for: r1v16, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
            /* JADX WARNING: Code restructure failed: missing block: B:22:0x0067, code lost:
                if (r1 == null) goto L_0x0069;
             */
            /* JADX WARNING: Removed duplicated region for block: B:42:0x00e0  */
            @Override // com.oplus.aiunit.vision.g17
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void a(com.oplus.aiunit.vision.v37 r10) {
                /*
                // Method dump skipped, instructions count: 662
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vg6.a(com.oplus.aiunit.vision.v37):void");
            }
        };
        y27 V = ug6.V();
        if (V != null) {
            V.G = vg6;
        }
        if (z2) {
            o4b o4b = new o4b(this);
            y27 V2 = ug6.V();
            if (V2 != null) {
                V2.H = o4b;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void z(boolean z, boolean z2) {
        int i;
        super.z(z, z2);
        View view = this.e0;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }
}
