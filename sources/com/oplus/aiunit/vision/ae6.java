package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.memories.ui.BottomActionBar;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.ArrayList;

/* compiled from: EditorBaseState.java */
/* loaded from: classes11.dex */
public abstract class ae6 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1891a;
    public final ControlBarView b;
    public final kpa c;
    public final te6 d;
    public er4 e;
    public er4 f;
    public er4 g;
    public td6 h;
    public boolean i;
    public b j;
    public final String k;
    public int l;
    public boolean m;

    /* compiled from: EditorBaseState.java */
    /* loaded from: classes11.dex */
    public class a implements DialogInterface.OnCancelListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
            ae6.this.u();
        }
    }

    /* compiled from: EditorBaseState.java */
    /* loaded from: classes11.dex */
    public class b extends Handler {
        public b() {
            super(Looper.myLooper());
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            boolean z;
            int i = message.what;
            if (i == 11) {
                boolean z2 = true;
                ae6.this.m = true;
                if (NetworkMonitor.d() || !NetworkMonitor.d) {
                    ae6.this.k();
                    ae6.this.l();
                }
                int i2 = message.arg1;
                if (i2 == 2 || i2 == 4) {
                    if (NetworkMonitor.b()) {
                        kg8.e("EditorBaseState", "[handleMessage] MSG_RETRY_REQUEST, From wifi to mobile.", null);
                        if (vid.c() || !ae6.this.j()) {
                            ae6.this.B();
                        } else {
                            ae6 ae6 = ae6.this;
                            synchronized (ae6) {
                                kg8.e("EditorBaseState", "showContinueDownloadOnMobileDialog", null);
                                Context context = ae6.f1891a;
                                if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
                                    er4 er4 = ae6.e;
                                    if (er4 == null) {
                                        int y = ae6.y();
                                        int x = ae6.x();
                                        if (!(y == 0 || x == 0)) {
                                            ae6.f(y, x);
                                        }
                                    } else if (!er4.f()) {
                                        ae6.e.k();
                                    }
                                }
                            }
                        }
                        z = false;
                    } else {
                        kg8.e("EditorBaseState", "[handleMessage] MSG_RETRY_REQUEST, From wifi to no network.", null);
                        z = true;
                    }
                } else if (i2 != 8) {
                    if (i2 == 16 || i2 == 32) {
                        if (i2 == 16) {
                            kg8.e("EditorBaseState", "[handleMessage] MSG_RETRY_REQUEST, From mobile to no network.", null);
                        } else {
                            kg8.e("EditorBaseState", "[handleMessage] MSG_RETRY_REQUEST, From default to no network.", null);
                        }
                        z = true;
                    }
                    z = false;
                } else if (NetworkMonitor.d()) {
                    kg8.e("EditorBaseState", "[handleMessage] MSG_RETRY_REQUEST, From mobile to wifi.", null);
                    ae6.this.B();
                    z = false;
                } else {
                    kg8.e("EditorBaseState", "[handleMessage] MSG_RETRY_REQUEST, From mobile to no network.", null);
                    z = true;
                }
                if (NetworkMonitor.d || !ae6.this.j()) {
                    z2 = z;
                } else {
                    if (nt.c()) {
                        ae6 ae62 = ae6.this;
                        ae62.getClass();
                        kg8.e("EditorBaseState", "networkErrorToast", null);
                        kim.g(ae62.m());
                        kg8.e("EditorBaseState", "NetworkChangeHandler isRunningForeground, networkErrorToast", null);
                    }
                    ae6.this.v();
                }
                if (z2) {
                    com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().a();
                    com.oplus.gallery.videoeditorpage.memories.resource.manager.b.v().a();
                    com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().c();
                    com.oplus.gallery.videoeditorpage.memories.resource.manager.b.v().c();
                    com.oplus.gallery.videoeditorpage.memories.resource.manager.a t = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t();
                    synchronized (t) {
                        t.e.clear();
                    }
                    com.oplus.gallery.videoeditorpage.memories.resource.manager.b v = com.oplus.gallery.videoeditorpage.memories.resource.manager.b.v();
                    synchronized (v) {
                        v.e.clear();
                    }
                    te6 te6 = ae6.this.d;
                    if (te6 == null) {
                        kg8.o("EditorBaseState", "controller is null!", null);
                        return;
                    }
                    BaseRecyclerAdapter baseRecyclerAdapter = te6.f;
                    if (baseRecyclerAdapter == null) {
                        kg8.o("EditorBaseState", "adapter is null!", null);
                        return;
                    }
                    kg8.e("EditorBaseState", "NetworkChangeHandler notifyDataSetChanged", null);
                    baseRecyclerAdapter.notifyDataSetChanged();
                }
            } else if (i == 10) {
                kg8.e("EditorBaseState", "[handleMessage] MSG_DOWNLOAD_FAIL", null);
                ae6 ae63 = ae6.this;
                if (!ae63.m && !ae63.j.hasMessages(11) && nt.c()) {
                    kim.g(ae6.this.i());
                }
            } else if (i == 12) {
                kg8.e("EditorBaseState", "[handleMessage] MSG_REQUEST_LIST", null);
                ae6.this.r();
            }
        }
    }

    public ae6() {
        throw null;
    }

    public ae6(String str, Context context, ControlBarView controlBarView, int i) {
        boolean z = false;
        this.i = false;
        this.l = 0;
        this.m = false;
        this.k = str;
        this.f1891a = context;
        this.b = controlBarView;
        kpa engineManager = controlBarView.getEngineManager();
        this.c = engineManager;
        ((mu8) engineManager).r3(Color.valueOf(context.getColor(R$color.videoeditor_video_editor_background_color_edit)));
        controlBarView.getZoomWindowManager();
        this.d = g();
        if ((i & 2) == 2 ? true : z) {
            this.j = new b();
            this.h = new td6(this);
            kg8.e("EditorBaseState", "addNetStateListener typeName = ".concat(str), null);
            NetworkMonitor.a(this.h);
        }
    }

    public static boolean d() {
        bja bja = (bja) ((GalleryApplication) zt4.f13129a).a(bja.class);
        if (bja == null) {
            return false;
        }
        Boolean A1 = bja.A1("authorize_request_server_update_and_download");
        yfa.b(bja);
        if (A1 != null) {
            return !A1.booleanValue();
        }
        kg8.K("EditorBaseState", "checkIfNeedShowPrivacyDialog, isPrivacyAuthorized == null,return.", null);
        return false;
    }

    public int A() {
        return 0;
    }

    public void B() {
        kg8.d("EditorBaseState", "retryRequestSource");
    }

    public final void C(boolean z) {
        BottomActionBar bottomActionBar = this.d.q;
        if (bottomActionBar == null) {
            bottomActionBar = null;
        }
        kg8.e("EditorBaseState", "setActionDoneEnable enable = " + z + ", bottomActionBar = " + bottomActionBar, null);
        if (bottomActionBar != null) {
            bottomActionBar.setActionDoneEnable(z);
        }
    }

    public void D(boolean z, boolean z2) {
        String str;
        ObjectAnimator objectAnimator;
        te6 te6 = this.d;
        te6.o = z;
        te6.p = z2;
        int i = R$id.videoeditor_ui_framework;
        ViewGroup viewGroup = te6.i;
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(i);
        te6.e = viewGroup2;
        lw6 lw6 = te6.l;
        LayoutInflater layoutInflater = te6.b;
        if (viewGroup2 == null) {
            BaseActivity baseActivity = te6.w;
            te6.e = (ViewGroup) layoutInflater.inflate(te6.C(baseActivity.k()), (ViewGroup) null);
            lw6.c(baseActivity);
            ViewGroup viewGroup3 = (ViewGroup) te6.e.findViewById(R$id.editor_btn_play_and_time);
            te6.m = viewGroup3;
            if (viewGroup3 != null) {
                viewGroup3.setOnClickListener(te6);
            }
            ImageView imageView = (ImageView) te6.e.findViewById(R$id.editor_btn_play);
            te6.r = (ImageView) te6.e.findViewById(R$id.video_music_on_off);
            te6.s = (TextView) te6.e.findViewById(R$id.video_duration);
            te6.t = (TextView) te6.e.findViewById(R$id.video_current_position);
            te6.n = (ImageView) te6.e.findViewById(R$id.editor_btn_play_and_time_bg_border_shape);
        }
        if (te6.e.getParent() == null) {
            viewGroup.addView(te6.e);
        }
        if (te6.o) {
            ViewGroup viewGroup4 = te6.m;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(4);
            }
            ImageView imageView2 = te6.n;
            if (imageView2 != null) {
                imageView2.setVisibility(4);
            }
        }
        te6.e.setVisibility(0);
        viewGroup.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        te6.j = (ViewGroup) te6.e.findViewById(R$id.title_bar_container);
        int b2 = te6.b();
        Context context = te6.d;
        if (b2 != 0) {
            te6.j.setVisibility(0);
            BottomActionBar bottomActionBar = (BottomActionBar) layoutInflater.inflate(te6.b(), te6.e, false);
            te6.q = bottomActionBar;
            bottomActionBar.setIsDrawTips(false);
            if (te6.g() != 0) {
                te6.q.setTitle(context.getString(te6.g()));
            }
            BottomActionBar bottomActionBar2 = te6.q;
            TextView textView = (TextView) bottomActionBar2.findViewById(R$id.editor_id_action_cancel);
            TextView textView2 = (TextView) bottomActionBar2.findViewById(R$id.editor_id_action_done);
            TextView textView3 = (TextView) bottomActionBar2.findViewById(R$id.editor_id_text_action_cancel);
            TextView textView4 = (TextView) bottomActionBar2.findViewById(R$id.editor_id_text_action_done);
            TextView textView5 = (TextView) bottomActionBar2.findViewById(R$id.editor_id_title);
            if (textView != null) {
                textView.setOnClickListener(te6);
            }
            if (textView2 != null) {
                textView2.setOnClickListener(te6);
            }
            if (textView3 != null) {
                textView3.setOnClickListener(te6);
            }
            if (textView4 != null) {
                textView4.setOnClickListener(te6);
            }
            if (textView5 != null) {
                textView5.setOnClickListener(te6);
            }
            arrayList.add(od6.a(te6.q, 300, true));
            te6.j.addView(te6.q);
        } else {
            te6.j.setVisibility(8);
        }
        te6.k = (ViewGroup) te6.e.findViewById(R$id.toolbar_container);
        ViewGroup viewGroup5 = (ViewGroup) te6.e.findViewById(R$id.toolbar_common_container);
        if (te6.d() != 0) {
            te6.k.setVisibility(0);
            View inflate = layoutInflater.inflate(te6.d(), te6.k, true);
            arrayList.add(od6.a(inflate, 300, true));
            if (te6.p) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.videoeditor_menu_animation_translate_x);
                if (inflate == null) {
                    objectAnimator = null;
                } else {
                    objectAnimator = ObjectAnimator.ofFloat(inflate, "translationX", (float) dimensionPixelSize, (float) 0);
                    objectAnimator.setDuration((long) 300);
                }
                arrayList.add(objectAnimator);
            }
        } else {
            te6.k.setVisibility(8);
        }
        od6.b(arrayList, 300, te6.f10311a);
        te6.p();
        lw6.d(te6, null);
        long Y0 = ((mu8) this.c).Y0();
        TextView textView6 = te6.s;
        if (textView6 != null) {
            if (Y0 < 1000) {
                Y0 = 1000;
            }
            textView6.setText(rdn.b(Y0, context));
        }
        TextView textView7 = te6.t;
        if (textView7 != null) {
            mu8 mu8 = (mu8) te6.c;
            long a2 = mu8.f7335a.a();
            long Y02 = mu8.Y0();
            if (context == null) {
                str = null;
            } else {
                long j = a2 / 1000;
                long j2 = j / 3600;
                long j3 = (j % 3600) / 60;
                long j4 = j % 60;
                if (Y02 < TextUtil.ONE_HOUR) {
                    if (a2 == 0) {
                        str = String.format(context.getString(R$string.videoeditor_video_editor_details_ms), 0, 0);
                    } else if (j2 > 0) {
                        str = String.format(context.getString(R$string.videoeditor_video_editor_details_hms), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4));
                    } else {
                        str = String.format(context.getString(R$string.videoeditor_video_editor_details_ms), Long.valueOf(j3), Long.valueOf(j4));
                    }
                } else if (a2 == 0) {
                    str = String.format(context.getString(R$string.videoeditor_video_editor_details_hms), 0, 0, 0);
                } else if (j2 > 0) {
                    str = String.format(context.getString(R$string.videoeditor_video_editor_details_hms), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4));
                } else {
                    str = String.format(context.getString(R$string.videoeditor_video_editor_details_hms), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4));
                }
            }
            textView7.setText(str);
        }
    }

    public final synchronized void E() {
        kg8.e("EditorBaseState", "showRequestUseNetworkDialog", null);
        Context context = this.f1891a;
        if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
            int A = A();
            int z = z();
            if (!(A == 0 || z == 0)) {
                er4.a aVar = new er4.a(this.f1891a);
                aVar.f8573a.setPositiveButton(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_allow, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vd6
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        ae6 ae6 = ae6.this;
                        ae6.getClass();
                        vid.h(true);
                        dialogInterface.dismiss();
                        ae6.n();
                    }
                });
                aVar.f8573a.setNegativeButton(com.oplus.gallery.basebiz.R$string.base_statement_refuse, (DialogInterface.OnClickListener) new ofd(this, 3));
                aVar.g(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.xd6
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        ae6 ae6 = ae6.this;
                        ae6.getClass();
                        dialogInterface.dismiss();
                        ae6.t();
                    }
                });
                aVar.i(A);
                aVar.l(z);
                er4 k = aVar.a();
                k.k();
                this.g = k;
            }
        }
    }

    public final synchronized void F() {
        Context context = this.f1891a;
        if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
            kg8.e("EditorBaseState", "showRequestDownloadOnMobileDialog", null);
            er4 er4 = this.f;
            if (er4 == null) {
                er4.a aVar = new er4.a(this.f1891a);
                aVar.f8573a.setPositiveButton(R$string.videoeditor_video_editor_download_continue, (DialogInterface.OnClickListener) new dkj(this, 1));
                aVar.f8573a.setNegativeButton(R$string.videoeditor_component_download_cancel, (DialogInterface.OnClickListener) new ekj(this, 1));
                aVar.g(new a());
                aVar.i(R$string.videoeditor_video_editor_download_message);
                er4 k = aVar.a();
                k.k();
                this.f = k;
                Button l = k.l(-1);
                if (l != null) {
                    l.setTextColor(this.f1891a.getResources().getColor(com.oplus.gallery.videoeditorpage.R$color.videoeditor_delete_alert_dialog_button_warning_color, null));
                }
            } else if (!er4.f()) {
                this.f.k();
            }
        }
    }

    public void b() {
        te6 te6 = this.d;
        if (te6.v != null) {
            kg8.d("EditorBaseUIController", "unRegisterDownloadReceiver");
            LocalBroadcastManager.getInstance(te6.d).unregisterReceiver(te6.v);
            te6.v = null;
        }
        if (this.h != null) {
            zr2.e(new StringBuilder("removeNetStateListener typeName = "), this.k, "EditorBaseState", null);
            NetworkMonitor.f(this.h);
            this.h = null;
        }
    }

    public final void c() {
        kg8.e("EditorBaseState", "checkDownloadFailType", null);
        this.m = false;
        Message obtain = Message.obtain();
        obtain.what = 10;
        this.j.removeMessages(10);
        this.j.sendMessageDelayed(obtain, 1200);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ae6)) {
            return false;
        }
        String str = this.k;
        if (TextUtils.isEmpty(str) || !str.equals(((ae6) obj).k)) {
            return false;
        }
        return true;
    }

    public final void f(int i, int i2) {
        if (this.e == null && i != 0 && i2 != 0) {
            kg8.e("EditorBaseState", "createContinueDownloadOnMobileDialog", null);
            Context context = this.f1891a;
            er4.a aVar = new er4.a(context);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setMessage(i2);
            cOUIAlertDialogBuilder.setPositiveButton(R$string.videoeditor_video_editor_download_continue, (DialogInterface.OnClickListener) new xx5(this, 1));
            cOUIAlertDialogBuilder.setNegativeButton(R$string.videoeditor_component_download_cancel, (DialogInterface.OnClickListener) new azk(this, 4));
            aVar.g(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.yd6
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ae6 ae6 = ae6.this;
                    ae6.getClass();
                    dialogInterface.dismiss();
                    ae6.u();
                    te6 te6 = ae6.d;
                    if (te6 == null) {
                        kg8.n("EditorBaseState", "controller is null!");
                        return;
                    }
                    BaseRecyclerAdapter baseRecyclerAdapter = te6.f;
                    if (baseRecyclerAdapter == null) {
                        kg8.n("EditorBaseState", "adapter is null!");
                    } else {
                        baseRecyclerAdapter.notifyDataSetChanged();
                    }
                }
            });
            aVar.i(i);
            er4 k = aVar.a();
            k.k();
            this.e = k;
            Button l = k.l(-1);
            if (l != null) {
                l.setTextColor(context.getResources().getColor(com.oplus.gallery.videoeditorpage.R$color.videoeditor_delete_alert_dialog_button_warning_color, null));
            }
        }
    }

    public abstract te6 g();

    public final int hashCode() {
        String str = this.k;
        if (!TextUtils.isEmpty(str)) {
            return str.hashCode();
        }
        return 0;
    }

    public int i() {
        return 0;
    }

    public boolean j() {
        return false;
    }

    public final boolean k() {
        kg8.d("EditorBaseState", "hideContinueDownloadOnMobileDialog");
        er4 er4 = this.e;
        if (er4 == null || !er4.f()) {
            return false;
        }
        this.e.a();
        return true;
    }

    public final boolean l() {
        kg8.d("EditorBaseState", "hideRequestDownloadOnMobileDialog");
        er4 er4 = this.f;
        if (er4 == null || !er4.f()) {
            return false;
        }
        this.f.a();
        return true;
    }

    public int m() {
        return 0;
    }

    public void n() {
        kg8.d("EditorBaseState", "onAllowOpenNetwork");
    }

    public void o() {
        kg8.d("EditorBaseState", "onAllowUseMobileData");
    }

    public void p(@NonNull AppUiResponder.b bVar) {
        this.d.n(bVar);
    }

    public void q() {
        kg8.e("EditorBaseState", "onBackPressed", null);
        ControlBarView controlBarView = this.b;
        controlBarView.a(controlBarView.b);
    }

    public void r() {
        kg8.d("EditorBaseState", "onChangeToNetwork");
    }

    public final void s() {
        te6 te6 = this.d;
        ViewGroup viewGroup = te6.e;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            te6.i.removeView(te6.e);
        }
        if (te6.v != null) {
            kg8.d("EditorBaseUIController", "unRegisterDownloadReceiver");
            LocalBroadcastManager.getInstance(te6.d).unregisterReceiver(te6.v);
            te6.v = null;
        }
        zr2.e(new StringBuilder("onDestroy: "), this.k, "EditorBaseState", null);
        td6 td6 = this.h;
        if (td6 != null) {
            NetworkMonitor.f(td6);
            this.h = null;
        }
    }

    public void t() {
        kg8.d("EditorBaseState", "onDisallowOpenNetwork");
    }

    public void u() {
        kg8.d("EditorBaseState", "onDisallowUseMobileData");
    }

    public void v() {
        kg8.d("EditorBaseState", "onNetworkError");
    }

    public void w(int i, String[] strArr, int[] iArr) {
        kg8.d("EditorBaseState", "onRequestPermissionsResult");
    }

    public int x() {
        return 0;
    }

    public int y() {
        return 0;
    }

    public int z() {
        return 0;
    }

    public void h() {
    }

    public void e(View view) {
    }
}
