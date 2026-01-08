package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.mtb;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import com.oplus.gallery.videoeditorpage.memories.ui.BottomActionBar;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorBaseUIController.java */
/* loaded from: classes11.dex */
public abstract class te6 implements View.OnClickListener, BaseRecyclerAdapter.a, h9a {
    public static final PathInterpolator y = new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f);
    public final LayoutInflater b;
    public final kpa c;
    public final Context d;
    public ViewGroup e;
    public BaseRecyclerAdapter f;
    public final ae6 g;
    public c h;
    public final ViewGroup i;
    public ViewGroup j;
    public ViewGroup k;
    public ViewGroup m;
    public ImageView n;
    public boolean o;
    public boolean p;
    public BottomActionBar q;
    public ImageView r;
    public TextView s;
    public TextView t;
    public b u;
    public a v;
    public final BaseActivity w;
    public pd6 x;

    /* renamed from: a  reason: collision with root package name */
    public final q2i f10311a = new q2i(this, 4);
    public final lw6 l = new lw6();

    /* compiled from: EditorBaseUIController.java */
    /* loaded from: classes11.dex */
    public class a extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ te6 f10312a;

        public a(ml6 ml6) {
            this.f10312a = ml6;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            this.f10312a.o(intent);
        }
    }

    /* compiled from: EditorBaseUIController.java */
    /* loaded from: classes11.dex */
    public interface b {
    }

    /* compiled from: EditorBaseUIController.java */
    /* loaded from: classes11.dex */
    public interface c<T> {
        void a(View view, int i, T t);
    }

    public te6(Context context, ControlBarView controlBarView, ae6 ae6, int i) {
        boolean z;
        IntentFilter c2;
        this.d = context;
        if (context instanceof BaseActivity) {
            this.w = (BaseActivity) context;
        }
        this.i = controlBarView;
        this.g = ae6;
        this.c = ae6.c;
        this.b = (LayoutInflater) context.getSystemService("layout_inflater");
        if ((i & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.v == null && (c2 = c()) != null) {
            kg8.e("EditorBaseUIController", "registerDownloadReceiver", null);
            this.v = new a((ml6) this);
            LocalBroadcastManager.getInstance(context).registerReceiver(this.v, c2);
        }
    }

    public static ArrayList a(ViewGroup viewGroup) {
        int childCount;
        if (viewGroup == null || (childCount = viewGroup.getChildCount()) == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            arrayList.add(new mg1(childAt, od6.a(childAt, 50, false)));
        }
        return arrayList;
    }

    public static int[] f(int i, Context context) {
        TypedArray obtainTypedArray = context.getResources().obtainTypedArray(i);
        int length = obtainTypedArray.length();
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = obtainTypedArray.getResourceId(i2, 0);
        }
        obtainTypedArray.recycle();
        return iArr;
    }

    public static void q(View view, float f, List list, List list2) {
        if (list != null && list.size() >= 4 && list2 != null && list2.size() >= 4) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < 4; i++) {
                int intValue = ((Integer) list.get(i)).intValue();
                arrayList.add(Integer.valueOf((int) ((((float) (((Integer) list2.get(i)).intValue() - intValue)) * f) + ((float) intValue))));
            }
            view.setPadding(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue());
        }
    }

    public abstract int b();

    public IntentFilter c() {
        return null;
    }

    public abstract int d();

    @Override // com.oplus.aiunit.vision.h9a
    @NonNull
    public final ViewGroup e() {
        return this.i;
    }

    public abstract int g();

    public void h(boolean z) {
        j(true);
        this.g.i = false;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public void i(View view, int i, Object obj) {
        c cVar = this.h;
        if (cVar != null) {
            cVar.a(view, i, obj);
        }
    }

    public abstract void j(boolean z);

    public final void k() {
        ViewGroup viewGroup = this.m;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ImageView imageView = this.r;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public boolean l(AppUiResponder.b bVar) {
        return kw6.t(bVar);
    }

    public final void m() {
        BaseRecyclerAdapter baseRecyclerAdapter = this.f;
        if (baseRecyclerAdapter != null) {
            baseRecyclerAdapter.notifyDataSetChanged();
        }
    }

    public final void n(AppUiResponder.b bVar) {
        pd6 pd6 = this.x;
        if (pd6 != null) {
            Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
            pd6.f8441a = bVar;
            pd6.b = false;
        } else {
            this.x = new pd6(bVar, false);
        }
        pd6 pd62 = this.x;
        lw6 lw6 = this.l;
        lw6.getClass();
        Intrinsics.checkNotNullParameter(pd62, "config");
        lw6.a(pd62);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (e8k.g()) {
            kg8.K("EditorBaseUIController", "onClick() isFastDoubleClick v = " + view, null);
            return;
        }
        b bVar = this.u;
        if (bVar != null) {
            ControlBarView controlBarView = (ControlBarView) bVar;
            if (!e8k.g()) {
                int id = view.getId();
                if (id == R$id.editor_id_action_cancel) {
                    kg8.e("ControlBarView", "onBottomTitleClick editor_id_action_cancel", null);
                    ControlBarView.a aVar = controlBarView.c;
                    if (aVar != null) {
                        aVar.onCancelClick(view);
                    }
                } else if (id == R$id.editor_id_action_done) {
                    kg8.e("ControlBarView", "onBottomTitleClick editor_id_action_done", null);
                    ControlBarView.a aVar2 = controlBarView.c;
                    if (aVar2 != null) {
                        MemoriesActivity memoriesActivity = (MemoriesActivity) aVar2;
                        StringBuilder sb = new StringBuilder("onDoneClick curTitle = ");
                        sb.append(memoriesActivity.S.f7335a.c.f);
                        sb.append(", baseTitle = ");
                        zr2.e(sb, muc.p.h, "MemoriesActivity", null);
                        muc.p.h = memoriesActivity.S.f7335a.c.f;
                        boolean z = !muc.h();
                        kg8.c("MemoriesActivity", 3, new Function0(z) { // from class: com.oplus.aiunit.vision.ksc

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ boolean f6452a;

                            {
                                this.f6452a = r1;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i = MemoriesActivity.s0;
                                return "onDoneClick isChange = " + this.f6452a;
                            }
                        });
                        if (z) {
                            muc muc = memoriesActivity.T;
                            rsc rsc = new rsc(memoriesActivity);
                            if (muc.j == null) {
                                kg8.G(3, "MemoriesManager", "updateMemoriesData sWorker = null");
                                return;
                            }
                            if (!memoriesActivity.isFinishing() && !memoriesActivity.isDestroyed()) {
                                mtb mtb = memoriesActivity.i0;
                                if (mtb == null) {
                                    mtb.a aVar3 = new mtb.a((Context) memoriesActivity, false);
                                    aVar3.k(R$string.videoeditor_editor_cancel_compiling);
                                    aVar3.e(false);
                                    mtb mtb2 = new mtb(aVar3, aVar3.e);
                                    mtb2.k();
                                    memoriesActivity.i0 = mtb2;
                                } else if (!mtb.f()) {
                                    memoriesActivity.i0.k();
                                }
                                if (memoriesActivity.i0 != null) {
                                    COUIThemeOverlay.getInstance().applyThemeOverlays(memoriesActivity.i0.d());
                                }
                            }
                            muc.j.post(new ubb(3, muc, rsc));
                            return;
                        }
                        memoriesActivity.r0(true);
                        xin.a();
                    }
                } else if (id == R$id.editor_id_text_action_cancel) {
                    kg8.e("ControlBarView", "onBottomTitleClick editor_id_text_action_cancel", null);
                    ae6 ae6 = controlBarView.f15645a;
                    if (ae6 != null) {
                        ae6.b();
                    }
                    if (!controlBarView.b()) {
                        controlBarView.a(controlBarView.b);
                    }
                } else if (id == R$id.editor_id_text_action_done) {
                    kg8.e("ControlBarView", "onBottomTitleClick editor_id_text_action_done", null);
                    ae6 ae62 = controlBarView.f15645a;
                    if (ae62 != null) {
                        ae62.h();
                    }
                    if (!controlBarView.b()) {
                        controlBarView.a(controlBarView.b);
                    }
                } else if (id == R$id.editor_img_action_left) {
                    kg8.e("ControlBarView", "onBottomTitleClick editor_img_action_left", null);
                    ae6 ae63 = controlBarView.f15645a;
                    if (ae63 != null) {
                        ae63.e(view);
                    }
                } else if (id == R$id.editor_img_action_right) {
                    kg8.e("ControlBarView", "onBottomTitleClick editor_img_action_right", null);
                    ae6 ae64 = controlBarView.f15645a;
                    if (ae64 != null) {
                        ae64.e(view);
                    }
                } else if (id == R$id.editor_id_title) {
                    kg8.e("ControlBarView", "onBottomTitleClick editor_id_title", null);
                    ae6 ae65 = controlBarView.f15645a;
                    if (ae65 != null) {
                        ae65.e(view);
                    }
                } else if (id == R$id.video_music_on_off) {
                    kg8.e("ControlBarView", "onBottomTitleClick video_music_on_off", null);
                    ae6 ae66 = controlBarView.f15645a;
                    if (ae66 != null) {
                        ae66.e(view);
                    }
                } else if (id == R$id.editor_btn_play_and_time) {
                    kg8.e("ControlBarView", "onBottomTitleClick editor_btn_play_and_time", null);
                    ae6 ae67 = controlBarView.f15645a;
                    if (ae67 != null) {
                        ae67.e(view);
                    }
                }
            }
        }
    }

    public void p() {
        n(this.w.k());
    }

    public void o(Intent intent) {
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, Object obj) {
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void J(View view, int i, Object obj) {
    }
}
