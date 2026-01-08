package com.oplus.gallery.videoeditorpage.video.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.meicam.sdk.NvsLiveWindow;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.bg6;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bv1;
import com.oplus.aiunit.vision.cb6;
import com.oplus.aiunit.vision.cg6;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.ckb;
import com.oplus.aiunit.vision.cz0;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.ddm;
import com.oplus.aiunit.vision.dh6;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.e6b;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.ee7;
import com.oplus.aiunit.vision.ena;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.f4j;
import com.oplus.aiunit.vision.f64;
import com.oplus.aiunit.vision.fe7;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.geb;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.ho6;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.is6;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.job;
import com.oplus.aiunit.vision.jy0;
import com.oplus.aiunit.vision.k50;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ku6;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.lge;
import com.oplus.aiunit.vision.lpa;
import com.oplus.aiunit.vision.lv1;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.n7h;
import com.oplus.aiunit.vision.nkl;
import com.oplus.aiunit.vision.nw6;
import com.oplus.aiunit.vision.ocb;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.ogl;
import com.oplus.aiunit.vision.ohb;
import com.oplus.aiunit.vision.ojm;
import com.oplus.aiunit.vision.ow6;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.p87;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.pnj;
import com.oplus.aiunit.vision.pq6;
import com.oplus.aiunit.vision.pw6;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qu2;
import com.oplus.aiunit.vision.ra6;
import com.oplus.aiunit.vision.rsh;
import com.oplus.aiunit.vision.s3o;
import com.oplus.aiunit.vision.sbj;
import com.oplus.aiunit.vision.sdn;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.tdn;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgn;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.udn;
import com.oplus.aiunit.vision.v3n;
import com.oplus.aiunit.vision.vbj;
import com.oplus.aiunit.vision.vdn;
import com.oplus.aiunit.vision.w0m;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wa6;
import com.oplus.aiunit.vision.xdn;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yn3;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.ypc;
import com.oplus.aiunit.vision.yxi;
import com.oplus.aiunit.vision.z51;
import com.oplus.aiunit.vision.zr6;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.multiprocess.TransBitmapBinder;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.standard_lib.scheduler.JobServiceIdPool;
import com.oplus.gallery.videoeditorpage.R$array;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.WaveformDataCacheManager;
import com.oplus.gallery.videoeditorpage.common.broadcast.SDCardBroadcastReceiver;
import com.oplus.gallery.videoeditorpage.common.ui.SuitableSizeG2TextView;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.resource.manager.filter.FilterManager;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper;
import com.oplus.gallery.videoeditorpage.video.business.menu.b;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.output.task.SaveType;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.business.preview.ui.PlayAndPauseButton;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.video.invoker.InvokerManager;
import com.oplus.gallery.videoeditorpage.widget.EditorPipEditRectView;
import com.oplus.gallery.videoeditorpage.widget.PlaySeekBar;
import com.support.appcompat.R$style;
import com.support.dialog.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

@w6j
/* loaded from: classes11.dex */
public class EditorActivity extends BaseActivity implements EditorControlView.a, ena, jge.a, zr6, View.OnClickListener, is6.a, is6.b, ypc.a {
    public static final /* synthetic */ int p0 = 0;
    public ch6 A;
    public p87 B;
    public jge E;
    public EditorControlView F;
    public FrameLayout G;
    public EditorPreviewView H;
    public ViewGroup P;
    public LinearLayout Q;
    public ImageView R;
    public ImageView S;
    public PlayAndPauseButton T;
    public SuitableSizeG2TextView U;
    public PlaySeekBar V;
    public lpa W;
    public String Y;
    public String Z;
    public SDCardBroadcastReceiver a0;
    public fe7 d0;
    public cb6 e0;
    public boolean f0;
    public pnj g0;
    public InvokerManager h0;
    public String[] i0;
    public pw6 j0;
    public yxi k0;
    public sdn l0;
    public boolean C = false;
    public boolean D = false;
    public long O = -1;
    public ITransitionBoundsProvider X = null;
    public boolean b0 = false;
    public AudioFocusRequest c0 = null;
    public boolean m0 = true;
    public final a n0 = new a();
    public int o0 = Integer.MAX_VALUE;

    /* loaded from: classes11.dex */
    public class a implements BaseActivity.b {
        public a() {
        }

        @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity.b
        public final void q(@NonNull BaseActivity.InteractionType interactionType) {
            pw6 pw6 = EditorActivity.this.j0;
            if (pw6 != null) {
                pw6.getClass();
                Intrinsics.checkNotNullParameter(interactionType, "type");
                nw6 nw6 = pw6.b;
                if (nw6 != null && interactionType == BaseActivity.InteractionType.TOUCH) {
                    nw6.c.a();
                }
            }
        }
    }

    public static void i0(EditorActivity editorActivity) {
        ee6 g = editorActivity.g();
        if (g == null) {
            long B = editorActivity.A.B();
            if (B >= editorActivity.A.t().getDuration() - 110000) {
                B = 0;
            }
            editorActivity.A.m0(B, editorActivity.B.b());
            return;
        }
        g.o0();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean X(Context context) {
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(@NonNull AppUiResponder.b bVar) {
        is6 is6;
        super.a(bVar);
        if (bVar.g.b()) {
            r0();
        }
        EditorControlView editorControlView = this.F;
        if (!(editorControlView == null || (is6 = editorControlView.d) == null)) {
            kg8.b("EditorStateManager", 3, "[onAppUiConfigChange] config is changed");
            b bVar2 = is6.f5618a;
            if (bVar2 != null) {
                bVar2.a(bVar);
            }
            ee6 d = is6.d();
            if (!(d == is6.f5618a || d == null)) {
                d.a(bVar);
            }
        }
        pnj pnj = this.g0;
        if (pnj != null) {
            pnj.a(bVar);
        }
        lpa lpa = this.W;
        if (lpa != null) {
            lpa.u(bVar);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        Resources resources = getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.uiMode = this.g;
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        if (this.o0 != Integer.MAX_VALUE) {
            getDelegate().setLocalNightMode(this.o0);
        }
        n7h.f7473a.getClass();
        n7h.b().clear();
        n7h.c = 0;
        super.finish();
        if (!this.D) {
            overridePendingTransition(R$anim.business_lib_close_slide_enter_no_alpha, R$anim.business_lib_close_slide_exit_no_alpha);
        }
    }

    @Override // com.oplus.aiunit.vision.zr6
    public final ee6 g() {
        EditorControlView editorControlView = this.F;
        if (editorControlView != null) {
            return editorControlView.getEditorStateManager().d();
        }
        kg8.b("EditorActivity_TAG", 3, "getCurrentEditorState, mControlBar is null");
        return null;
    }

    @Override // com.oplus.aiunit.vision.ypc.a
    public final boolean isActive() {
        return getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
    }

    public final void j0() {
        Job job;
        ch6 ch6 = this.A;
        if (ch6 != null) {
            ch6.n0();
        }
        ee6 g = g();
        boolean z = false;
        if (g != null) {
            g.M(false);
        }
        is6 is6 = this.F.d;
        b bVar = is6.f5618a;
        if (is6.d() != null) {
            is6.d().w0();
        }
        pq6 pq6 = new pq6(this, this.F);
        EditorCoverHelper editorCoverHelper = EditorCoverHelper.f15729a;
        ch6 ch62 = this.A;
        ra6 ra6 = new Function2(pq6) { // from class: com.oplus.aiunit.vision.ra6
            public final /* synthetic */ pq6 b;

            {
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Bitmap bitmap = (Bitmap) obj2;
                int i = EditorActivity.p0;
                EditorActivity editorActivity = EditorActivity.this;
                editorActivity.getClass();
                if (((Boolean) obj).booleanValue()) {
                    editorActivity.runOnUiThread(new zn6(editorActivity, this.b, bitmap, 1));
                }
                return Unit.INSTANCE;
            }
        };
        editorCoverHelper.getClass();
        Intrinsics.checkNotNullParameter(this, "context");
        Intrinsics.checkNotNullParameter(ch62, "editorEngine");
        Intrinsics.checkNotNullParameter(ra6, "invoke");
        if (EditorCoverHelper.c == null) {
            EditorCoverHelper.CoverMode coverMode = ch62.t().getCoverMode();
            Intrinsics.checkNotNullExpressionValue(coverMode, "getCoverMode(...)");
            Long coverTimestamp = ch62.t().getCoverTimestamp();
            Intrinsics.checkNotNullExpressionValue(coverTimestamp, "getCoverTimestamp(...)");
            EditorCoverHelper.c(this, ch62, coverMode, coverTimestamp.longValue(), ch62.t().getCoverFilePath(), true, new bg6(ra6));
            return;
        }
        cg6 cg6 = new cg6(ra6);
        Job job2 = EditorCoverHelper.b;
        if (job2 != null && job2.isActive()) {
            z = true;
        }
        if (z && (job = EditorCoverHelper.b) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        EditorCoverHelper.d = new WeakReference<>(this);
        EditorCoverHelper.e = new WeakReference<>(ch62);
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        EditorCoverHelper.b = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getIO(), null, new com.oplus.gallery.videoeditorpage.video.business.cover.a(ch62, cg6, null), 2, null);
    }

    public final ojm k0() {
        pnj pnj = this.g0;
        lv1 lv1 = null;
        if (pnj == null) {
            return null;
        }
        pnj.getClass();
        Intrinsics.checkNotNullParameter(ojm.class, "className");
        HashMap<Class<? extends lv1>, lv1> hashMap = pnj.e;
        if (hashMap.containsKey(ojm.class)) {
            lv1 = hashMap.get(ojm.class);
        }
        return (ojm) lv1;
    }

    public final void l0() {
        boolean z;
        Button button;
        COUIButton cOUIButton;
        Button button2;
        ojm k0 = k0();
        boolean z2 = false;
        if (k0 != null) {
            z = k0.o();
        } else {
            z = false;
        }
        if ((!this.E.d.isEmpty()) || z) {
            v0();
            if (this.C) {
                if (this.d0 == null) {
                    fe7 fe7 = new fe7(this);
                    this.d0 = fe7;
                    fe7.b = new wa6(this);
                }
                fe7 fe72 = this.d0;
                AlertDialog alertDialog = fe72.c;
                if (alertDialog == null) {
                    int i = R$style.Theme_COUI_Dark_Yellow;
                    int i2 = com.support.dialog.R$style.COUIAlertDialog_BottomWarning;
                    Context context = fe72.f4095a;
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, i, i2);
                    cOUIAlertDialogBuilder.mo84setTitle(R$string.videoeditor_editor_text_abandon_current_modify);
                    cOUIAlertDialogBuilder.setPositiveButton(R$string.videoeditor_editor_text_abandon_amend, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.de7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            fe7 fe73 = fe7.this;
                            Intrinsics.checkNotNullParameter(fe73, "this$0");
                            he7 he7 = fe73.b;
                            if (he7 != null) {
                                EditorActivity editorActivity = ((wa6) he7).f11616a;
                                if (!editorActivity.C) {
                                    ee6 g = editorActivity.g();
                                    if (g != null) {
                                        g.M(true);
                                    }
                                    AlertDialog alertDialog2 = editorActivity.d0.c;
                                    if (alertDialog2 != null) {
                                        alertDialog2.dismiss();
                                    }
                                }
                                editorActivity.finish();
                                editorActivity.x0(0);
                            }
                        }
                    });
                    cOUIAlertDialogBuilder.setNegativeButton(R$string.videoeditor_cancel, (DialogInterface.OnClickListener) new yn3(fe72, 1));
                    AlertDialog show = cOUIAlertDialogBuilder.show();
                    fe72.c = show;
                    COUIButton cOUIButton2 = null;
                    if (show != null) {
                        button = show.getButton(-1);
                    } else {
                        button = null;
                    }
                    if (button instanceof COUIButton) {
                        cOUIButton = (COUIButton) button;
                    } else {
                        cOUIButton = null;
                    }
                    AlertDialog alertDialog2 = fe72.c;
                    if (alertDialog2 != null) {
                        button2 = alertDialog2.getButton(-2);
                    } else {
                        button2 = null;
                    }
                    if (button2 instanceof COUIButton) {
                        cOUIButton2 = (COUIButton) button2;
                    }
                    if (cOUIButton != null) {
                        cOUIButton.setTextColor(ContextCompat.getColor(context, R$color.color_FF6C61));
                    }
                    if (cOUIButton2 != null) {
                        cOUIButton2.setTextColor(e0m.a(context));
                    }
                    AlertDialog alertDialog3 = fe72.c;
                    if (alertDialog3 != null) {
                        int i3 = com.support.appcompat.R$color.coui_textview_title_text_color;
                        View findViewById = alertDialog3.findViewById(R$id.rootView);
                        if (findViewById != null) {
                            findViewById.setBackgroundColor(ContextCompat.getColor(alertDialog3.getContext(), i3));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!alertDialog.isShowing()) {
                    z2 = true;
                }
                if (z2) {
                    kg8.c("ExitConfirmDialog", 3, ee7.INSTANCE);
                    AlertDialog alertDialog4 = fe72.c;
                    if (alertDialog4 != null) {
                        alertDialog4.show();
                        return;
                    }
                    return;
                }
                return;
            }
            finish();
            x0(0);
            return;
        }
        finish();
        x0(0);
    }

    @Override // com.oplus.aiunit.vision.zr6
    public final void m(boolean z) {
        ee6 g = g();
        if (g != null) {
            g.f3646a.getClass();
            FrameLayout frameLayout = this.G;
            if (frameLayout == null || frameLayout.getVisibility() != 0) {
                this.F.a(g, z, false);
                return;
            }
            cb6 cb6 = this.e0;
            if (cb6 != null) {
                cb6.a(this, true);
            }
        }
    }

    public final void m0(boolean z, @Nullable sbj sbj) {
        ee6 g = g();
        if ((sbj instanceof ddm) && g != null) {
            g.x0(z, sbj);
        }
        if (this.A != null) {
            y0();
            this.A.f0();
            this.A.h();
        }
    }

    @Override // com.oplus.aiunit.vision.zr6
    public final void n() {
        boolean z;
        ee6 g = g();
        if (g != null) {
            z = g.u0();
        } else {
            z = false;
        }
        w0(false, false, z, false, false, false);
    }

    public final void n0(f4j f4j, Size size) {
        Uri uri;
        if (f4j == null || (uri = f4j.b) == null || !this.C) {
            finish();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("invoker", this.Y);
        if (this.D) {
            setResult(-1, intent);
            new a7l.a((Object) this, new Bundle(), new pkh("router://main/view_gallery_activity"), (Integer) null, (Bundle) null, false, false, true, (Function1<? super Intent, Unit>) new ho6(uri, 1)).a();
            overridePendingTransition(R$anim.business_lib_open_slide_enter_no_alpha, R$anim.business_lib_open_slide_exit_no_alpha);
            finish();
            return;
        }
        Bitmap bitmap = f4j.c;
        if (bitmap != null) {
            p7b.h(intent, new TransBitmapBinder(bitmap));
        }
        intent.setData(uri);
        ITransitionBoundsProvider iTransitionBoundsProvider = this.X;
        if (iTransitionBoundsProvider == null) {
            kg8.l("EditorActivity_TAG", 3, "[trySetTransitionInfoForResult] positionProvider is null", null);
        } else {
            qlc g = fwb.g(uri);
            if (g == null) {
                kg8.l("EditorActivity_TAG", 3, "[trySetTransitionInfoForResult] mediaItem is null", null);
            } else {
                AppUiResponder.b k = k();
                Rect exitBounds = iTransitionBoundsProvider.getExitBounds(size, new Size(k.f14055a.f14056a.intValue(), k.b.f14056a.intValue()));
                intent.putExtra("is_cancel_from_edit", false);
                intent.putExtra("media-item-rect", exitBounds);
                intent.putExtra("media-item-path", g.b.toString());
            }
        }
        setResult(-1, intent);
        finish();
    }

    public final void o0(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        this.R.setEnabled(z);
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.S.setEnabled(z2);
        ojm k0 = k0();
        if (k0 != null) {
            if (i <= 0) {
                z3 = false;
            }
            k0.k = z3;
            k0.r();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        StringBuilder a2 = bl2.a("onActivityResult. requestCode = ", i, ", resultCode = ", i2, ", data = ");
        a2.append(intent);
        kg8.b("EditorActivity_TAG", 3, a2.toString());
        if (this.h0.n(i, i2, intent) || i2 != -1) {
            return;
        }
        if (i != 600) {
            ee6 g = g();
            if (g != null) {
                g.f0(i, i2, intent);
                return;
            }
            return;
        }
        n7h.f7473a.getClass();
        if (n7h.b().isEmpty()) {
            kg8.l("EditorActivity_TAG", 3, "onActivityResult,REQUEST_CODE_EXTRACT_REPLACE ,picker list is empty", null);
            return;
        }
        ee6 g2 = g();
        if (g2 instanceof com.oplus.gallery.videoeditorpage.video.business.trim.a) {
            n7h.b();
            g2.getClass();
            this.A.O(true);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onBackPressed() {
        boolean z;
        FrameLayout frameLayout = this.G;
        if (frameLayout == null || frameLayout.getVisibility() != 0) {
            ee6 v0 = v0();
            if (v0 == null || v0.c0()) {
                l0();
                return;
            }
            if (cz0.k || cz0.l) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                is6 editorStateManager = this.F.getEditorStateManager();
                StringBuilder sb = new StringBuilder("onBackPressed, mEditorStateStack = ");
                Stack<ee6> stack = editorStateManager.b;
                sb.append(stack);
                kg8.e("EditorStateManager", sb.toString(), null);
                if (!stack.isEmpty()) {
                    ee6 d = editorStateManager.d();
                    if (d == null) {
                        kg8.K("EditorStateManager", "onBackPressed topState is null, mEditorStateStack = " + stack, null);
                    } else if (!d.g0()) {
                        d.R();
                        stack.pop();
                        if (!stack.isEmpty()) {
                            stack.peek().q0(false);
                        }
                    } else {
                        d.c0();
                    }
                }
            } else {
                kg8.b("EditorActivity_TAG", 5, "[onBackPressed] is not calling because AnimatorProcessor anim is Running,it may cause ConcurrentModificationException");
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z;
        boolean z2;
        String str;
        int id = view.getId();
        ITimeline iTimeline = null;
        String str2 = "";
        boolean z3 = false;
        if (id == com.oplus.gallery.videoeditorpage.R$id.undo_view) {
            StringBuilder sb = new StringBuilder("onClick undo_view. mOperationSaveHelper is null? ");
            if (this.E != null) {
                z3 = true;
            }
            al2.b(sb, z3, "EditorActivity_TAG", 3);
            jge jge = this.E;
            if (jge != null && (!jge.d.isEmpty())) {
                jge jge2 = this.E;
                Stack<sbj> stack = jge2.d;
                if (stack.isEmpty()) {
                    kg8.l("OperationSaveHelper", 3, "undo with stack empty", null);
                } else {
                    kg8.b("OperationSaveHelper", 3, "undo");
                    sbj pop = stack.pop();
                    OperationType operationType = pop.b;
                    Intrinsics.checkNotNullExpressionValue(operationType, "getOperationType(...)");
                    String b = jge2.b(operationType);
                    boolean z4 = pop instanceof ddm;
                    String str3 = pop.f9836a;
                    if (z4) {
                        ddm ddm = (ddm) pop;
                        if (!w0m.c()) {
                            kg8.l("OperationSaveHelper", 3, "saveRevertInfo not in main thread", null);
                        } else {
                            MeicamTimeline k = jge2.f5889a.k();
                            Stack<sbj> stack2 = jge2.e;
                            if (k != null) {
                                stack2.push(new ddm(k, ddm.b, str3));
                            }
                            jge.a aVar = jge2.b;
                            if (aVar != null) {
                                ((EditorActivity) aVar).o0(stack.size(), stack2.size());
                            }
                        }
                        ddm.c = jge2.c(true);
                    }
                    jge.a aVar2 = jge2.b;
                    if (aVar2 != null) {
                        ((EditorActivity) aVar2).m0(true, pop);
                    }
                    OperationType operationType2 = pop.b;
                    Intrinsics.checkNotNullExpressionValue(operationType2, "getOperationType(...)");
                    str2 = jge.a(operationType2, b, str3);
                }
                u0(str2);
                this.A.n0();
                EditorPreviewView editorPreviewView = this.H;
                if (editorPreviewView != null) {
                    editorPreviewView.e();
                }
            }
        } else if (id == com.oplus.gallery.videoeditorpage.R$id.revert_view) {
            StringBuilder sb2 = new StringBuilder("onClick revert_view. mOperationSaveHelper is null? ");
            if (this.E != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            al2.b(sb2, z2, "EditorActivity_TAG", 3);
            jge jge3 = this.E;
            if (jge3 != null && (!jge3.e.isEmpty())) {
                jge jge4 = this.E;
                Stack<sbj> stack3 = jge4.e;
                if (stack3.isEmpty()) {
                    kg8.l("OperationSaveHelper", 3, "redo with stack empty", null);
                } else {
                    kg8.b("OperationSaveHelper", 3, "redo");
                    sbj peek = stack3.peek();
                    OperationType operationType3 = peek.b;
                    Intrinsics.checkNotNullExpressionValue(operationType3, "getOperationType(...)");
                    lge lge = jge4.c;
                    lge.getClass();
                    Intrinsics.checkNotNullParameter(operationType3, "type");
                    Pair pair = (Pair) lge.f6757a.get(operationType3);
                    if (pair == null || (str = (String) pair.getSecond()) == null) {
                        kg8.l("OperationTipsConfig", 3, " getRedoTips. operationType is illegal", null);
                    } else {
                        str2 = str;
                    }
                    if (peek instanceof ddm) {
                        boolean c = w0m.c();
                        ch6 ch6 = jge4.f5889a;
                        if (!c) {
                            kg8.l("OperationSaveHelper", 3, "restoreRedoByTop not in main thread", null);
                        } else {
                            kg8.b("OperationSaveHelper", 3, "restoreRedoByTop start");
                            if (stack3.size() > 0) {
                                sbj pop2 = stack3.pop();
                                if (pop2 instanceof ddm) {
                                    ITimeline iTimeline2 = ((ddm) pop2).c;
                                    if (iTimeline2 == null) {
                                        kg8.b("OperationSaveHelper", 3, "restoreRedoByTop, oldTimeline is null!");
                                    } else {
                                        iTimeline = iTimeline2.clone();
                                    }
                                }
                            }
                            ch6.W(iTimeline, true);
                            jge.a aVar3 = jge4.b;
                            if (aVar3 != null) {
                                ((EditorActivity) aVar3).o0(jge4.d.size(), stack3.size());
                            }
                            kg8.b("OperationSaveHelper", 3, "restoreRedoByTop end");
                        }
                        ddm ddm2 = (ddm) peek;
                        ddm2.c = iTimeline;
                        jge4.e(ch6.t(), ddm2.b, false, ddm2.f9836a);
                    }
                    jge.a aVar4 = jge4.b;
                    if (aVar4 != null) {
                        ((EditorActivity) aVar4).m0(false, peek);
                    }
                    OperationType operationType4 = peek.b;
                    Intrinsics.checkNotNullExpressionValue(operationType4, "getOperationType(...)");
                    str2 = jge.a(operationType4, str2, peek.f9836a);
                }
                u0(str2);
                this.A.n0();
                EditorPreviewView editorPreviewView2 = this.H;
                if (editorPreviewView2 != null) {
                    editorPreviewView2.e();
                }
            }
        } else if (id == com.oplus.gallery.videoeditorpage.R$id.action_bar_back) {
            l0();
        } else if (id != com.oplus.gallery.videoeditorpage.R$id.action_bar_done) {
        } else {
            if (hel.c(String.valueOf(view.getId()))) {
                kg8.G(3, "EditorActivity_TAG", "onClick done. is already save, return");
                return;
            }
            ojm k0 = k0();
            if (k0 != null) {
                if (k0.j().getAlpha() == 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    kg8.G(3, "EditorActivity_TAG", "onClick done. can not done, return");
                    VideoEditorTrackerHelper.b("7", VideoEditorTrackerHelper.MenuLevelType.FIRST_LEVEL);
                }
            }
            int f = bq4.f("video_editor_olive_save_max_duration", 0);
            long j = ((long) ((f * 1000) + 100)) * 1000;
            ch6 ch62 = this.A;
            if (ch62 == null || ch62.k != SaveType.OLIVE || ch62.C() <= j) {
                cb6 cb6 = this.e0;
                if (cb6 != null) {
                    if (cb6.b.getVisibility() == 0) {
                        z3 = true;
                    }
                    if (z3) {
                        kg8.G(3, "EditorActivity_TAG", "onClick back. is panel show, return");
                        onBackPressed();
                        this.f0 = true;
                    }
                }
                j0();
            } else {
                kim.d(getResources().getString(R$string.videoeditor_unsupport_done_tip_v3, getResources().getQuantityString(R$plurals.common_second_count_short, f, Integer.valueOf(f))));
            }
            VideoEditorTrackerHelper.b("7", VideoEditorTrackerHelper.MenuLevelType.FIRST_LEVEL);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setTheme(e0m.c());
        lpa lpa = this.W;
        if (lpa != null) {
            lpa.onConfigurationChanged(configuration);
        }
        ArrayList arrayList = nkl.f7635a;
        synchronized (nkl.class) {
            nkl.f7635a.clear();
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0250, code lost:
        if (r4.equals("wallpaper") == false) goto L_0x03d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0269, code lost:
        if (r4.equals("gallery_wallpaper") == false) goto L_0x03d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x026d, code lost:
        r5 = new com.oplus.aiunit.vision.zdn(r3, r1, r2);
        r1 = r3.getIntent();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "getIntent(...)");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, com.oplus.backup.sdk.common.utils.Constants.MessagerConstants.INTENT_KEY);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x029f, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, "wallpaper") == false) goto L_0x0313;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x02a1, code lost:
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, "<this>");
        r2 = new com.oplus.aiunit.vision.rnn();
        r2.f9557a = com.oplus.aiunit.vision.p7b.b("finish_VideoWallPaperCut", false, r1);
        r2.b = com.oplus.aiunit.vision.p7b.e(r1, "video-trim-min-duration", 1000);
        r2.c = com.oplus.aiunit.vision.p7b.e(r1, "video-trim-max-duration", 6000);
        r2.d = com.oplus.aiunit.vision.p7b.d(Integer.MIN_VALUE, r1, "video-trim-target-max-width");
        r2.e = com.oplus.aiunit.vision.p7b.d(Integer.MIN_VALUE, r1, "video-trim-target-max-height");
        r2.f = com.oplus.aiunit.vision.p7b.d(Integer.MIN_VALUE, r1, "video-trim-target-max-side");
        r2.g = com.oplus.aiunit.vision.p7b.d(30, r1, "video-trim-target-max-frame-rate");
        r2.h = com.oplus.aiunit.vision.p7b.d(20, r1, "video-trim-target-max-bit-rate") * 1000000;
        r2.i = com.oplus.aiunit.vision.p7b.g(r1, "video-trim-target-container-format");
        r2.j = com.oplus.aiunit.vision.p7b.g(r1, "video-trim-target-codec-format");
        r2.k = com.oplus.aiunit.vision.p7b.b("video-trim-keep-hdr", true, r1);
        r2.l = com.oplus.aiunit.vision.p7b.d(Integer.MAX_VALUE, r1, "video-trim-max-support-bit");
        com.oplus.aiunit.vision.kg8.c("WallPaperParam", 3, new com.oplus.aiunit.vision.qnn(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0319, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, "gallery_wallpaper") == false) goto L_0x0390;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x031b, code lost:
        r1 = com.oplus.aiunit.vision.snn.b();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, "<this>");
        r2 = new com.oplus.aiunit.vision.rnn();
        r2.f9557a = r1.getBoolean("finish_VideoWallPaperCut", false);
        r2.b = r1.getLong("video-trim-min-duration", 1000);
        r2.c = r1.getLong("video-trim-max-duration", 6000);
        r2.d = r1.getInt("video-trim-target-max-width", Integer.MIN_VALUE);
        r2.e = r1.getInt("video-trim-target-max-height", Integer.MIN_VALUE);
        r2.f = r1.getInt("video-trim-target-max-side", Integer.MIN_VALUE);
        r2.g = r1.getInt("video-trim-target-max-frame-rate", 30);
        r2.h = r1.getInt("video-trim-target-max-bit-rate", 20) * 1000000;
        r2.i = r1.getString("video-trim-target-container-format");
        r2.j = r1.getString("video-trim-target-codec-format");
        r2.k = r1.getBoolean("video-trim-keep-hdr", true);
        r2.l = r1.getInt("video-trim-max-support-bit", Integer.MAX_VALUE);
        com.oplus.aiunit.vision.kg8.c("WallPaperParam", 3, new com.oplus.aiunit.vision.qnn(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0390, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0391, code lost:
        com.oplus.aiunit.vision.rnn.m = r2;
        r0 = r18;
        r4 = r5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0553  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0557  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0588  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x05b6  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x05c1  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0645  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x06b2  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0187  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0197  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01ff  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0420  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x044e  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0499  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x04ce  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x04d9  */
    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r19) {
        /*
        // Method dump skipped, instructions count: 1774
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.app.EditorActivity.onCreate(android.os.Bundle):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        kg8.b("EditorActivity_TAG", 3, "onDestroy");
        super.onDestroy();
        geb.b(JobServiceIdPool.VIDEO_EDITOR_KEEP_ALIVE_SERVICE.getJobId());
        HashMap hashMap = job.c.f5978a.f5975a;
        if (hashMap != null) {
            hashMap.clear();
        }
        VideoEditorTrackerHelper.f();
        dh6 b = dh6.b();
        synchronized (b) {
            int i = b.g;
            if (i > 0) {
                b.g = i - 1;
            } else {
                b.g = 0;
            }
        }
        kg8.b("CacheManager", 3, "[release]");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new qu2(null), 3, null);
        synchronized (WaveformDataCacheManager.a()) {
            WaveformDataCacheManager.a().clear();
            WaveformDataCacheManager.f15605a = 0;
            Unit unit = Unit.INSTANCE;
        }
        EditorCoverHelper.f15729a.getClass();
        Job job = EditorCoverHelper.b;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        w52.r(EditorCoverHelper.c);
        EditorCoverHelper.c = null;
        EditorCoverHelper.d = null;
        EditorCoverHelper.e = null;
        EditorCoverHelper.b = null;
        pnj pnj = this.g0;
        if (pnj != null) {
            pnj.c();
        }
        EditorControlView editorControlView = this.F;
        if (editorControlView != null) {
            editorControlView.getEditorStateManager().f = null;
            is6 editorStateManager = this.F.getEditorStateManager();
            b bVar = editorStateManager.f5618a;
            if (bVar != null) {
                bVar.R();
                editorStateManager.f5618a = null;
            }
            while (true) {
                Stack<ee6> stack = editorStateManager.b;
                if (stack.isEmpty()) {
                    break;
                }
                stack.pop().R();
            }
        }
        ch6 ch6 = this.A;
        if (ch6 != null) {
            ch6.c.remove(this);
            this.A.q0(hashCode());
            this.A.f(Boolean.TRUE);
            this.A.P();
            EditorPreviewView editorPreviewView = this.H;
            if (editorPreviewView != null) {
                this.A.R(editorPreviewView.getLiveWindow());
            }
        }
        SDCardBroadcastReceiver sDCardBroadcastReceiver = this.a0;
        if (sDCardBroadcastReceiver != null) {
            try {
                unregisterReceiver(sDCardBroadcastReceiver);
            } catch (Exception e) {
                kg8.b("EditorActivity_TAG", 3, "unRegisterBroadcast, e = " + e);
            }
        }
        tgn.e.a().h();
        dh6.c();
        pw6 pw6 = this.j0;
        if (pw6 != null) {
            nw6 nw6 = pw6.b;
            if (nw6 != null) {
                IBrightenSession iBrightenSession = nw6.e;
                if (iBrightenSession != null) {
                    iBrightenSession.K2(nw6.c(false));
                    iBrightenSession.close();
                }
                nw6.e = null;
                SurfaceHolder holder = nw6.f7803a.getHolder();
                if (holder != null) {
                    holder.removeCallback(nw6.d);
                }
                nw6.d("close_page", false);
            }
            pw6.b = null;
            this.j0 = null;
        }
        c0(this.n0);
        sdn sdn = this.l0;
        if (sdn != null) {
            pba pba = (pba) sdn.b.getValue();
            if (pba != null) {
                pba.close();
            }
            Job job2 = sdn.c;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            sdn.c = null;
        }
        cz0.c.clear();
        cz0.h.clear();
        cz0.i.clear();
        cz0.j.clear();
        cz0.f3051a.clear();
        cz0.b.clear();
        cz0.k = false;
        cz0.l = false;
        cz0.f = false;
        ConcurrentHashMap<Integer, List<jy0>> concurrentHashMap = cz0.n;
        Iterator it = new ArrayList(concurrentHashMap.keySet()).iterator();
        while (it.hasNext()) {
            List<jy0> list = concurrentHashMap.get((Integer) it.next());
            if (list != null) {
                Iterator<jy0> it2 = list.iterator();
                if (it2.hasNext()) {
                    Handler handler = cz0.o;
                    it2.next().getClass();
                    handler.removeCallbacks(null);
                    throw null;
                }
            }
        }
        concurrentHashMap.clear();
        HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap2 = cz0.f3051a;
        Intrinsics.checkNotNullParameter(this, "activity");
        cz0.a aVar = cz0.m;
        Intrinsics.checkNotNullParameter(aVar, "eventListener");
        this.o.remove(aVar);
        FilterManager.INSTANCE.clear();
        yxi yxi = this.k0;
        if (yxi != null) {
            for (bv1 bv1 : CollectionsKt.flatten(yxi.c.values())) {
                bv1.release();
            }
        }
        ocb ocb = ocb.f7983a;
        ocb.getClass();
        ((Handler) ocb.d.getValue()).removeCallbacksAndMessages("video_brightness_delay_time");
        ocb.getClass();
        ocb.a();
        ypc.c().e(this);
        fh2.b.c(this);
        ArrayList arrayList = nkl.f7635a;
        synchronized (nkl.class) {
            nkl.f7635a.clear();
        }
        nkl.a(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xmm.f12190a.getClass();
        xmm.h();
        ArrayList arrayList = nkl.f7635a;
        synchronized (nkl.class) {
            nkl.f7635a.clear();
        }
        nkl.a(this);
    }

    @ogl(threadType = 1)
    public void onLanguageChange(ckb ckb) {
        FilterManager.INSTANCE.refreshFilterCache();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        long currentTimeMillis = System.currentTimeMillis();
        this.g0.d();
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        AudioFocusRequest audioFocusRequest = this.c0;
        if (!(audioFocusRequest == null || audioManager == null)) {
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
        }
        is6 editorStateManager = this.F.getEditorStateManager();
        if (editorStateManager.d) {
            editorStateManager.d = false;
            ee6 d = editorStateManager.d();
            if (d != null) {
                d.n0(true);
            } else {
                b bVar = editorStateManager.f5618a;
                if (bVar != null) {
                    bVar.n0(true);
                }
            }
        }
        ch6 ch6 = this.A;
        if (ch6 != null) {
            ch6.n0();
        }
        d61.b(currentTimeMillis, new StringBuilder("onPause has stop engine: "), "EditorActivity_TAG", 3);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        kg8.b("EditorActivity_TAG", 3, "[onResume]");
        super.onResume();
        this.g0.e();
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        if (audioManager != null) {
            AudioFocusRequest build = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build()).build();
            this.c0 = build;
            audioManager.requestAudioFocus(build);
        }
        ch6 ch6 = this.A;
        if (ch6 != null) {
            ch6.U();
            this.A.X(Integer.valueOf(hashCode()));
            if (this.h0.t()) {
                BuildersKt.launch(y41.f12395a, tfj.e(Dispatchers.INSTANCE), CoroutineStart.DEFAULT, new ohb(this, 3));
            }
        }
        FrameLayout frameLayout = this.G;
        if (frameLayout == null || frameLayout.getVisibility() != 0) {
            is6 editorStateManager = this.F.getEditorStateManager();
            if (!editorStateManager.d) {
                editorStateManager.d = true;
                ee6 d = editorStateManager.d();
                if (d != null) {
                    d.q0(true);
                    return;
                }
                b bVar = editorStateManager.f5618a;
                if (bVar != null) {
                    bVar.q0(true);
                    return;
                }
                return;
            }
            return;
        }
        kg8.b("EditorActivity_TAG", 3, "onResume mFbEditorBottom visible");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        ITimeline iTimeline;
        if (g() == null || g().S() == null) {
            iTimeline = this.A.t();
        } else {
            iTimeline = g().S();
        }
        jge jge = this.E;
        if (!(jge == null || iTimeline == null)) {
            String str = this.Z;
            Intrinsics.checkNotNullParameter(bundle, "outState");
            Intrinsics.checkNotNullParameter(iTimeline, "toSaveTimeline");
            Intrinsics.checkNotNullParameter(str, "activityCreateTime");
            ITimeline iTimeline2 = jge.f;
            if (iTimeline2 != null) {
                vbj vbj = new vbj(iTimeline, iTimeline2, jge.d, jge.e, tgn.e.a().f());
                Intrinsics.checkNotNullParameter(bundle, "outState");
                Intrinsics.checkNotNullParameter(vbj, "saveInstanceInfo");
                Intrinsics.checkNotNullParameter(str, "activityCreateTime");
                bundle.putString("timelineData", str);
                e6b b = e6b.b();
                b.f3562a.put(eq.a(str, "timelineOperateInfo"), vbj);
            }
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        kg8.b("EditorActivity_TAG", 3, "[onStart]");
        super.onStart();
        geb.b(JobServiceIdPool.VIDEO_EDITOR_KEEP_ALIVE_SERVICE.getJobId());
        this.g0.f();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        kg8.b("EditorActivity_TAG", 3, "onStop");
        geb.a(JobServiceIdPool.VIDEO_EDITOR_KEEP_ALIVE_SERVICE.getJobId(), 15000);
        this.g0.g();
    }

    @Override // com.oplus.aiunit.vision.ena
    public final void onStreamingEngineStateChanged(int i) {
        if (i != 0) {
            if (i == 3) {
                q0(2);
            }
        } else if (this.f0) {
            this.f0 = false;
            runOnUiThread(new s3o(this, 13));
        }
        BuildersKt.launch(y41.f12395a, Dispatchers.getMain(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.ua6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                int i2 = EditorActivity.p0;
                EditorActivity editorActivity = EditorActivity.this;
                Window window = editorActivity.getWindow();
                if (editorActivity.A.J()) {
                    window.addFlags(128);
                    editorActivity.s0(true);
                    return null;
                }
                window.clearFlags(128);
                editorActivity.s0(false);
                return null;
            }
        });
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        u4c.a("onWindowFocusChanged hasFocus: ", z, "EditorActivity_TAG", 3);
        if (z) {
            getWindow().getDecorView().setSystemUiVisibility(5888);
            this.f13991a.f14016a.b.d(2);
        }
    }

    public final void p0() {
        long j;
        ee6 g;
        boolean z;
        ch6 ch6 = this.A;
        if (ch6 != null) {
            long B = ch6.B();
            p87 p87 = this.B;
            d6a d6a = p87.b;
            if (d6a != null) {
                if (p87.c == VideoClipPlaybackMode.SINGLE_VIDEO_CLIP) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    d6a = null;
                }
                if (d6a != null) {
                    j = d6a.getInPoint();
                    long b = this.B.b();
                    g = g();
                    if ((g != null && g.f3646a.Y() && B < j) || B > j + b) {
                        kg8.c("EditorActivity_TAG", 3, new Function0(j) { // from class: com.oplus.aiunit.vision.qa6

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ long f8886a;

                            {
                                this.f8886a = r1;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i = EditorActivity.p0;
                                return "refreshTextTimeAndPlayProgress, seek to startPosition:" + this.f8886a;
                            }
                        });
                        this.F.b(j, true);
                    }
                    z0(this.B.a(), b);
                }
            }
            j = 0;
            long b = this.B.b();
            g = g();
            if (g != null) {
                kg8.c("EditorActivity_TAG", 3, new Function0(j) { // from class: com.oplus.aiunit.vision.qa6

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ long f8886a;

                    {
                        this.f8886a = r1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i = EditorActivity.p0;
                        return "refreshTextTimeAndPlayProgress, seek to startPosition:" + this.f8886a;
                    }
                });
                this.F.b(j, true);
                z0(this.B.a(), b);
            }
            kg8.c("EditorActivity_TAG", 3, new Function0(j) { // from class: com.oplus.aiunit.vision.qa6

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ long f8886a;

                {
                    this.f8886a = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i = EditorActivity.p0;
                    return "refreshTextTimeAndPlayProgress, seek to startPosition:" + this.f8886a;
                }
            });
            this.F.b(j, true);
            z0(this.B.a(), b);
        }
    }

    public final void q0(int i) {
        nw6 nw6;
        if (i == 1 || i == 3) {
            PlayAndPauseButton playAndPauseButton = this.T;
            playAndPauseButton.setImageResource(R$drawable.editor_play_button);
            playAndPauseButton.f15773a = 1;
        } else if (i == 2 || i == 0) {
            PlayAndPauseButton playAndPauseButton2 = this.T;
            playAndPauseButton2.setImageResource(R$drawable.editor_pause_button);
            playAndPauseButton2.f15773a = 0;
        }
        pw6 pw6 = this.j0;
        if (pw6 != null && (nw6 = pw6.b) != null) {
            if (i != 0) {
                if (i == 1) {
                    nw6.e("play_pause");
                    return;
                } else if (i != 2) {
                    if (i == 3) {
                        nw6.e("play_finish");
                        return;
                    }
                    return;
                }
            }
            nw6.d("play_start", true);
        }
    }

    @Override // com.oplus.aiunit.vision.zr6
    public final void r(ee6 ee6, ee6 ee62) {
        boolean z;
        boolean z2;
        if (ee6 != null) {
            if (!this.m0) {
                if (ee6.X() == PageLevelEnum.PAGE_LEVEL_SECOND) {
                    z = true;
                } else {
                    z = false;
                }
                boolean u0 = ee6.u0();
                boolean e0 = ee6.e0();
                if (ee62 == null || !ee62.e0()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                w0(true, z, u0, e0, z2, ee6 instanceof ku6);
            }
            this.m0 = false;
            yxi yxi = this.k0;
            if (yxi != null) {
                Intrinsics.checkNotNullParameter(ee6, "currentState");
                List<bv1<? extends Item>> list = yxi.c.get(ee6.getClass());
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ((bv1) it.next()).release();
                    }
                }
            }
        }
    }

    public final void r0() {
        int i;
        if (ogj.k(this)) {
            i = 4;
        } else {
            i = 1;
        }
        setRequestedOrientation(i);
        kg8.b("EditorActivity_TAG", 3, "[setScreenOrientation] orientation: " + i);
    }

    public final void s0(boolean z) {
        f v5;
        int i = 0;
        if (bq4.d("feature_is_system_support_120_fps_playback", false, false)) {
            float fps = (float) this.A.t().getFps();
            if (fps < 110.0f) {
                kg8.b("EditorActivity_TAG", 5, "[setWindowRefreshRateIfNeed] no need for refreshRate setting for fps: " + fps);
            } else if (isDestroyed() || isFinishing() || isRestricted()) {
                kg8.G(3, "EditorActivity_TAG", "[setWindowRefreshRateIfNeed] no need to set refreshRate, because current activity is destroyed or restricted. Screen touch idle refresh rate should recover to DEFAULT now. Otherwise, ask OPPO DisplayFramework Team for what happened.");
            } else {
                Window window = getWindow();
                if (window == null) {
                    kg8.G(3, "EditorActivity_TAG", "[setWindowRefreshRateIfNeed] no need to set refreshRate, because no window in activity. Screen touch idle refresh rate should recover to DEFAULT now. Otherwise, ask OPPO DisplayFramework Team for what happened.");
                    return;
                }
                sdn sdn = this.l0;
                if (z) {
                    i = 120;
                }
                sdn.getClass();
                Intrinsics.checkNotNullParameter(window, "window");
                pba pba = (pba) sdn.b.getValue();
                if (pba == null || (v5 = pba.v5()) == null) {
                    kg8.s("VideoEditorRefreshRateUpdater", 3, null, vdn.INSTANCE, 4);
                } else if (!v5.k(i)) {
                    kg8.H("VideoEditorRefreshRateUpdater", 3, new udn(i));
                } else if (v5.r(window, i) && sdn.d != i) {
                    Job job = sdn.c;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    sdn.c = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new tdn(window, v5, sdn, i, null), 3, null);
                }
            }
        }
    }

    public final void t0(ipa ipa) {
        spa videoTrack;
        EditorPreviewView editorPreviewView = this.H;
        if (editorPreviewView == null) {
            return;
        }
        if (ipa != null) {
            ipa.M();
            MeicamTimeline t = editorPreviewView.q.t();
            if (t == null) {
                kg8.o("EditorPreviewView", "showPipRectByVideoClip, timeline is null", null);
                return;
            }
            int trackIndex = ipa.getTrackIndex();
            if (trackIndex >= 0 && (videoTrack = t.getVideoTrack(trackIndex)) != null) {
                int i6 = videoTrack.i6(ipa);
                int i = i6;
                for (int i2 = 0; i2 < i6; i2++) {
                    ipa ipa2 = (ipa) videoTrack.O3(i2);
                    if (ipa2 != null) {
                        ipa2.M();
                    } else {
                        i--;
                    }
                }
                editorPreviewView.v = z51.b(trackIndex, "_", i);
                editorPreviewView.r = ipa;
                editorPreviewView.f.e(((float) editorPreviewView.f.getLiveWindowHeight()) / ((float) t.getHeight()), editorPreviewView.j, ipa);
                if (ipa.e0() && !ipa.h()) {
                    editorPreviewView.a(ipa.s0(), ipa, false);
                }
                editorPreviewView.f.c(ipa);
                return;
            }
            return;
        }
        EditorPipEditRectView editorPipEditRectView = editorPreviewView.f;
        if (editorPipEditRectView != null) {
            editorPipEditRectView.B = null;
            editorPipEditRectView.l = null;
            editorPipEditRectView.w = null;
            editorPipEditRectView.invalidate();
        }
        editorPreviewView.r = null;
        editorPreviewView.v = null;
    }

    public final void u0(String str) {
        if (TextUtils.isEmpty(str)) {
            kg8.G(3, "EditorActivity_TAG", "showUndoRevertToast, message is empty, return");
            return;
        }
        int i = R$layout.videoeditor_layout_custom_toast_tag;
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.tag_toast_top_margin);
        Context context = zt4.f13129a;
        Triple triple = new Triple(49, 0, Integer.valueOf(dimensionPixelOffset));
        try {
            View inflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(i, (ViewGroup) null);
            if (inflate instanceof TextView) {
                ((TextView) inflate).setText(str);
            }
            kim.a().post(new k50(context, inflate, triple));
        } catch (Exception e) {
            mq1.b("showBottomToast, e=", e, "ToastUtil", null);
        }
    }

    public final ee6 v0() {
        ee6 g;
        if (this.F.getEditorStateManager() == null || (g = g()) == null) {
            return null;
        }
        if (g instanceof com.oplus.gallery.videoeditorpage.video.business.trim.a) {
            g.w0();
        }
        ch6 ch6 = g.f;
        if (ch6 != null) {
            ch6.n0();
        }
        return g;
    }

    public final void w0(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        ImageView imageView = this.R;
        if (!(imageView == null || this.S == null)) {
            if (z3) {
                if (imageView.getVisibility() != 0) {
                    this.R.setVisibility(0);
                    this.S.setVisibility(0);
                    HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap = cz0.f3051a;
                    cz0.c(this.R, false, false);
                    cz0.c(this.S, false, false);
                }
            } else if (imageView.getVisibility() == 0) {
                HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap2 = cz0.f3051a;
                cz0.d(this.R, true, false);
                cz0.d(this.S, true, false);
                if (z5) {
                    this.R.setVisibility(8);
                    this.S.setVisibility(8);
                } else {
                    cz0.a(new f64(this, 1));
                }
            }
        }
        ojm k0 = k0();
        if (k0 == null) {
            kg8.l("EditorActivity_TAG", 3, "[switchAnimation] topActionbarSection is null", null);
            return;
        }
        Lazy lazy = v3n.f11090a;
        kw6.t(k());
        RectF b = v3n.b(!z, z6);
        if (!z) {
            RelativeLayout h = k0.h();
            if (h != null && h.getVisibility() != 0 && this.H.getHeight() != 0) {
                ((rsh) this.H.getAnimController()).e(true);
                ((rsh) this.H.getAnimController()).g(b, true);
                k0.p(false);
            }
        } else if (this.H.getHeight() != 0 && z2) {
            if (!z4 && !z5) {
                k0.p(true);
                cz0.a(new Function0(b) { // from class: com.oplus.aiunit.vision.sa6
                    public final /* synthetic */ RectF b;

                    {
                        this.b = r2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        ((rsh) EditorActivity.this.H.getAnimController()).g(this.b, true);
                        return null;
                    }
                });
            } else if (!z4) {
                ((rsh) this.H.getAnimController()).g(b, true);
            } else {
                k0.p(true);
            }
        }
    }

    public final void x0(int i) {
        String str;
        SaveType saveType = this.A.k;
        VideoEditorTrackerHelper videoEditorTrackerHelper = VideoEditorTrackerHelper.f15689a;
        Intrinsics.checkNotNullParameter(saveType, "saveType");
        String str2 = "1";
        if (saveType == SaveType.OLIVE) {
            str = str2;
        } else {
            str = "0";
        }
        if (!this.D) {
            str2 = "0";
        }
        Intrinsics.checkNotNullParameter(str, "saveType");
        Intrinsics.checkNotNullParameter(str2, "editFrom");
        xdn xdn = new xdn(i, str, str2);
        VideoEditorTrackerHelper.f15689a.getClass();
        ynm.c(kom.b, "2006011020", "2006011", null, false, xdn, 12);
    }

    public final void y0() {
        boolean z;
        boolean z2;
        if (bq4.b("feature_is_support_auto_hdr_vision_brighten") || bq4.b("feature_is_support_auto_dolby_brighten")) {
            kg8.G(3, "EditorActivity_TAG", "[updateBrightness],system auto brighten,forbid osdk distributed edr paramter ");
            return;
        }
        NvsLiveWindow A = this.A.A();
        tgn.a aVar = tgn.e;
        int c = aVar.a().c();
        int i = 4;
        if ((c & 4) == 4) {
            z = true;
        } else if ((c | 1) == 1 || (c | 32) == 32 || (c | 128) == 128) {
            z = true;
        } else {
            z = true;
        }
        if (z) {
            i = 2;
        } else if (!z) {
            i = 1;
        }
        if (this.j0 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean j = aVar.a().j();
        if (A == null) {
            return;
        }
        if (j || z2) {
            pw6 pw6 = this.j0;
            if (pw6 == null) {
                this.j0 = new pw6(A, i);
                return;
            }
            nw6 nw6 = pw6.b;
            if (nw6 != null) {
                kg8.c("EditorVideoBrighten", 3, new ow6(i, nw6));
                IBrightenSession iBrightenSession = nw6.e;
                if (iBrightenSession != null) {
                    iBrightenSession.K2(nw6.c(false));
                }
                nw6.b = i;
                IBrightenSession iBrightenSession2 = nw6.e;
                if (iBrightenSession2 != null) {
                    iBrightenSession2.K2(nw6.c(true));
                }
            }
        }
    }

    public final void z0(long j, long j2) {
        PlaySeekBar playSeekBar;
        String str;
        boolean z;
        boolean z2;
        long j3;
        long j4 = j / 1000;
        long j5 = j2 / 1000;
        if (this.U != null) {
            if (this.i0 == null) {
                this.i0 = getResources().getStringArray(R$array.picture_thumbnail_seek_bar_time_text_format);
            }
            String[] strArr = this.i0;
            uam.k kVar = uam.f10726a;
            if (strArr == null || strArr.length != 2) {
                kg8.n("TimeUtils", "formatVideoDuration timeTextFormat is null  or (timeTextFormat.length != 2");
                str = null;
            } else {
                long round = (long) Math.round(((float) j5) / 1000.0f);
                if (50 + j4 >= j5) {
                    z = true;
                } else {
                    z = false;
                }
                if (j4 <= j5) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z || !z2) {
                    j3 = Math.floorDiv(j4, 1000);
                } else {
                    j3 = round;
                }
                int[] A = uam.A(j3);
                int[] A2 = uam.A(round);
                if (A2[0] > 0) {
                    str = String.format(strArr[1], Integer.valueOf(A[0]), Integer.valueOf(A[1]), Integer.valueOf(A[2]), Integer.valueOf(A2[0]), Integer.valueOf(A2[1]), Integer.valueOf(A2[2]));
                } else {
                    str = String.format(strArr[0], Integer.valueOf(A[1]), Integer.valueOf(A[2]), Integer.valueOf(A2[1]), Integer.valueOf(A2[2]));
                }
            }
            if (!TextUtils.isEmpty(str)) {
                int indexOf = str.indexOf("/");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), 0, indexOf, 33);
                this.U.setText(spannableStringBuilder);
            }
        }
        if (g() != null && g().f3646a.Y() && (playSeekBar = this.V) != null) {
            if (((long) playSeekBar.getMaxProgress()) != j5) {
                this.V.setMaxProgress((int) j5);
            }
            this.V.setProgress((int) j4);
        }
    }

    @Override // com.oplus.aiunit.vision.ena
    public final void C() {
    }
}
