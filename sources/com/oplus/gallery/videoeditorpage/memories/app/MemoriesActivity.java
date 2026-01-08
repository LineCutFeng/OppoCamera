package com.oplus.gallery.videoeditorpage.memories.app;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.ae6;
import com.oplus.aiunit.vision.bf8;
import com.oplus.aiunit.vision.buc;
import com.oplus.aiunit.vision.d31;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.ku8;
import com.oplus.aiunit.vision.mo6;
import com.oplus.aiunit.vision.msc;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.mu8;
import com.oplus.aiunit.vision.muc;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.osc;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.r6o;
import com.oplus.aiunit.vision.rdn;
import com.oplus.aiunit.vision.ro6;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.uzl;
import com.oplus.aiunit.vision.vve;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wnc;
import com.oplus.aiunit.vision.x4i;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yn6;
import com.oplus.aiunit.vision.ypc;
import com.oplus.aiunit.vision.zya;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.ui.UILog;
import com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity;
import com.oplus.gallery.videoeditorpage.memories.engine.GalleryEditorVideoView;
import com.oplus.gallery.videoeditorpage.memories.engine.meicam.MeicamVideoView;
import com.oplus.gallery.videoeditorpage.memories.resource.manager.a;
import com.oplus.gallery.videoeditorpage.memories.resource.manager.b;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;
import com.oplus.gallery.videoeditorpage.memories.util.VideoStorageHelper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@w6j
/* loaded from: classes11.dex */
public class MemoriesActivity extends VideoBaseActivity implements View.OnClickListener, ControlBarView.a {
    public static final /* synthetic */ int s0 = 0;
    public GalleryEditorVideoView R;
    public mu8 S;
    public muc T;
    public MemoriesView U;
    public View V;
    public View W;
    public ControlBarView X;
    public ImageView Y;
    public ImageView Z;
    public ImageView a0;
    public ImageButton b0;
    public TextView c0;
    public TextView d0;
    public COUISeekBar e0;
    public er4 g0;
    public mtb h0;
    public mtb i0;
    public final Object Q = new Object();
    public boolean f0 = false;
    public boolean j0 = false;
    public boolean k0 = false;
    public boolean l0 = true;
    public boolean m0 = false;
    public int n0 = 0;
    public final int o0 = ViewCompat.MEASURED_STATE_MASK;
    public final a p0 = new a();
    public final b q0 = new b(Looper.getMainLooper());
    public final c r0 = new c();

    /* loaded from: classes11.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00ac, code lost:
            if (r8.equals(r9) == false) goto L_0x00b0;
         */
        @Override // android.content.BroadcastReceiver
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onReceive(android.content.Context r8, android.content.Intent r9) {
            /*
                r7 = this;
                java.lang.String r8 = r9.getAction()
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                java.lang.String r0 = "onReceive, action = "
                r9.<init>(r0)
                r9.append(r8)
                java.lang.String r9 = r9.toString()
                java.lang.String r0 = "MemoriesActivity"
                r1 = 0
                com.oplus.aiunit.vision.kg8.e(r0, r9, r1)
                java.lang.String r9 = "android.intent.action.MEDIA_EJECT"
                boolean r9 = r9.equals(r8)
                if (r9 != 0) goto L_0x0030
                java.lang.String r9 = "android.intent.action.MEDIA_UNMOUNTED"
                boolean r9 = r9.equals(r8)
                if (r9 != 0) goto L_0x0030
                java.lang.String r9 = "android.intent.action.MEDIA_REMOVED"
                boolean r8 = r9.equals(r8)
                if (r8 == 0) goto L_0x00ba
            L_0x0030:
                com.oplus.gallery.addon.osense.CpuFrequencyManager$Action r8 = com.oplus.aiunit.vision.muc.k
                java.lang.String r8 = com.oplus.gallery.foundation.util.storage.OplusEnvironment.g()
                com.oplus.aiunit.vision.xtc r9 = com.oplus.aiunit.vision.muc.p
                java.util.ArrayList r9 = r9.m
                java.util.Iterator r9 = r9.iterator()
            L_0x003e:
                boolean r2 = r9.hasNext()
                r3 = 1
                java.lang.String r4 = "MemoriesManager"
                r5 = 0
                if (r2 == 0) goto L_0x006d
                java.lang.Object r2 = r9.next()
                com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo r2 = (com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo) r2
                java.lang.String r6 = r2.mPath
                boolean r6 = android.text.TextUtils.isEmpty(r6)
                if (r6 != 0) goto L_0x003e
                java.lang.String r6 = r2.mPath
                boolean r6 = r6.startsWith(r8)
                if (r6 != 0) goto L_0x003e
                java.lang.String r9 = "isMediaInSDCard, internalDir = "
                java.lang.String r6 = ", uri = "
                java.lang.StringBuilder r8 = com.oplus.aiunit.vision.yxh.a(r9, r8, r6)
                java.lang.String r9 = r2.mUri
                com.oplus.aiunit.vision.zr2.e(r8, r9, r4, r1)
                r8 = r3
                goto L_0x006e
            L_0x006d:
                r8 = r5
            L_0x006e:
                com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity r7 = com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity.this
                if (r8 == 0) goto L_0x007b
                java.lang.String r8 = "onReceive media in sdcard, exit."
                com.oplus.aiunit.vision.kg8.e(r0, r8, r1)
                r7.finish()
                return
            L_0x007b:
                com.oplus.aiunit.vision.muc r8 = r7.T
                com.oplus.aiunit.vision.h6i r9 = r8.i
                if (r9 == 0) goto L_0x00af
                boolean r9 = r9.f()
                if (r9 == 0) goto L_0x00af
                com.oplus.aiunit.vision.tt7 r9 = com.oplus.gallery.videoeditorpage.memories.util.VideoStorageHelper.f15692a
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r6 = "isSavingInSDCard, mCurSaveDir = "
                r2.<init>(r6)
                com.oplus.aiunit.vision.tt7 r6 = r8.f
                r2.append(r6)
                java.lang.String r6 = ", sSaveMemoriesDir = "
                r2.append(r6)
                r2.append(r9)
                java.lang.String r2 = r2.toString()
                com.oplus.aiunit.vision.kg8.e(r4, r2, r1)
                com.oplus.aiunit.vision.tt7 r8 = r8.f
                if (r8 == 0) goto L_0x00af
                boolean r8 = r8.equals(r9)
                if (r8 != 0) goto L_0x00af
                goto L_0x00b0
            L_0x00af:
                r3 = r5
            L_0x00b0:
                if (r3 == 0) goto L_0x00ba
                java.lang.String r8 = "onReceive saving video in sdcard, exit."
                com.oplus.aiunit.vision.kg8.e(r0, r8, r1)
                r7.finish()
            L_0x00ba:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity.a.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    /* loaded from: classes11.dex */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            MemoriesActivity memoriesActivity = MemoriesActivity.this;
            if (i != 26) {
                if (i != 100) {
                    boolean z = false;
                    switch (i) {
                        case 0:
                            kg8.e("MemoriesActivity", "MSG_START_LOADING", null);
                            int i2 = R$string.videoeditor_memories_dialog_loading;
                            int i3 = MemoriesActivity.s0;
                            if (memoriesActivity.isFinishing() || memoriesActivity.isDestroyed()) {
                                kg8.e("MemoriesActivity", "showLoadingDialog, activity is destroyed", null);
                                return;
                            }
                            mtb mtb = memoriesActivity.h0;
                            if (mtb == null) {
                                mtb.a aVar = new mtb.a((Context) memoriesActivity, false);
                                aVar.k(i2);
                                aVar.e(false);
                                mtb mtb2 = new mtb(aVar, aVar.e);
                                mtb2.k();
                                memoriesActivity.h0 = mtb2;
                                COUIThemeOverlay.getInstance().applyThemeOverlays(memoriesActivity.h0.d());
                                ogj.g(memoriesActivity.h0.e());
                                return;
                            } else if (!mtb.f()) {
                                memoriesActivity.h0.k();
                                return;
                            } else {
                                return;
                            }
                        case 1:
                            int i4 = MemoriesActivity.s0;
                            memoriesActivity.x0();
                            return;
                        case 2:
                            int i5 = MemoriesActivity.s0;
                            memoriesActivity.v0();
                            return;
                        case 3:
                            kg8.e("MemoriesActivity", "MSG_DATA_READY", null);
                            if (memoriesActivity.isFinishing() || memoriesActivity.isDestroyed()) {
                                kg8.K("MemoriesActivity", "MSG_DATA_READY is finishing or destroyed. isFinishing = " + memoriesActivity.isFinishing(), null);
                                return;
                            }
                            int i6 = MemoriesActivity.s0;
                            ((TextView) memoriesActivity.findViewById(R$id.top_bar_title)).setText(muc.p.h);
                            bf8 bf8 = new bf8(memoriesActivity, 8);
                            Handler handler = memoriesActivity.T.j;
                            if (handler != null) {
                                handler.post(bf8);
                                return;
                            }
                            return;
                        case 4:
                            int i7 = MemoriesActivity.s0;
                            memoriesActivity.getClass();
                            kg8.e("MemoriesActivity", "handleMsgLoadFinish.", null);
                            mtb mtb3 = memoriesActivity.h0;
                            if (mtb3 != null) {
                                mtb3.b();
                                memoriesActivity.h0 = null;
                            }
                            memoriesActivity.w0(false);
                            MemoriesView memoriesView = memoriesActivity.U;
                            if (memoriesView != null) {
                                memoriesView.setClickable(true);
                            }
                            long Y0 = memoriesActivity.S.Y0();
                            muc.o.g = Y0;
                            muc.p.g = Y0;
                            return;
                        case 5:
                            int i8 = MemoriesActivity.s0;
                            memoriesActivity.getClass();
                            kg8.e("MemoriesActivity", "handleMsgVideoReady.", null);
                            if (memoriesActivity.R.getVisibility() != 0) {
                                memoriesActivity.R.setVisibility(0);
                                if (memoriesActivity.U != null) {
                                    memoriesActivity.u0(false);
                                    memoriesActivity.getWindow().setBackgroundDrawable(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
                                }
                            }
                            mtb mtb4 = memoriesActivity.h0;
                            if (mtb4 != null) {
                                mtb4.b();
                                memoriesActivity.h0 = null;
                                return;
                            }
                            return;
                        case 6:
                            kg8.e("MemoriesActivity", "MSG_SEND_DATA", null);
                            muc muc = memoriesActivity.T;
                            if (muc != null) {
                                h6i h6i = muc.i;
                                if (h6i != null && h6i.f()) {
                                    z = true;
                                }
                                if (z) {
                                    memoriesActivity.T.a();
                                    muc muc2 = memoriesActivity.T;
                                    if (TextUtils.isEmpty(muc2.g)) {
                                        kg8.K("MemoriesManager", "startShareActivity mVideoFileName is null", null);
                                        return;
                                    }
                                    tt7 tt7 = new tt7(muc2.f, muc2.g);
                                    if (!tt7.e()) {
                                        kg8.o("MemoriesManager", "startShareActivity failed. the file does not exists, mediaFile = " + tt7, null);
                                        return;
                                    }
                                    Context context = muc2.b;
                                    Uri n = wnc.n(context, tt7);
                                    if (n == null) {
                                        n = GalleryFileProvider.fromFile(context, tt7);
                                    }
                                    if (n == null) {
                                        kg8.o("MemoriesManager", "startShareActivity failed. fileUri is null, mediaFile = " + tt7, null);
                                        return;
                                    }
                                    rdn.i(context, n);
                                    muc2.f = null;
                                    muc2.g = null;
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            switch (i) {
                                case 8:
                                    Object obj = message.obj;
                                    if (obj instanceof Intent) {
                                        Intent intent = (Intent) obj;
                                        int i9 = MemoriesActivity.s0;
                                        memoriesActivity.getClass();
                                        if (intent != null) {
                                            String stringExtra = intent.getStringExtra("key_memories_current_cover");
                                            MediaInfo mediaInfo = muc.p.l;
                                            MediaInfo f = muc.f(stringExtra);
                                            kg8.e("MemoriesActivity", "takeCoverResult coverUri = " + stringExtra + ", curCover = " + mediaInfo + ", newCover = " + f, null);
                                            if (f != null) {
                                                if (mediaInfo != null) {
                                                    MediaInfo f2 = muc.f(mediaInfo.mPath);
                                                    if (f.equals(f2)) {
                                                        kg8.e("MemoriesActivity", "takeCoverResult cover not change. oldCover = " + f2, null);
                                                        return;
                                                    }
                                                    if (f2 != null) {
                                                        f2.mIsCover = false;
                                                    }
                                                    kg8.e("MemoriesActivity", "takeCoverResult oldCover = " + f2, null);
                                                }
                                                if (memoriesActivity.S.c(f)) {
                                                    f.mInVideo = true;
                                                    f.mIsCover = true;
                                                    kg8.e("MemoriesActivity", "takeCoverResult newCover = " + f, null);
                                                    muc.p.l = f;
                                                    memoriesActivity.X.setActionDoneEnable(muc.h() ^ true);
                                                    return;
                                                }
                                            }
                                        }
                                        kim.g(R$string.videoeditor_memories_toast_change_cover_failed);
                                        return;
                                    }
                                    return;
                                case 9:
                                    MemoriesView memoriesView2 = memoriesActivity.U;
                                    if (memoriesView2 != null && memoriesView2.c()) {
                                        ControlBarView controlBarView = memoriesActivity.X;
                                        mu8 mu8 = memoriesActivity.S;
                                        kg8.e("ControlBarView", "enterEditor mCurrentState = " + controlBarView.f15645a + ", mFirstEnterState = " + controlBarView.b, null);
                                        if (controlBarView.b == null) {
                                            controlBarView.d = mu8;
                                            controlBarView.b = new mo6(controlBarView.getContext(), controlBarView);
                                        }
                                        mo6 mo6 = controlBarView.b;
                                        ro6 ro6 = (ro6) mo6.d;
                                        ro6.Z = true;
                                        controlBarView.a(mo6);
                                        ro6.Z = false;
                                        memoriesActivity.a0.setEnabled(false);
                                        memoriesActivity.Y.setEnabled(false);
                                        memoriesActivity.Z.setEnabled(false);
                                        memoriesActivity.u0(true);
                                        memoriesActivity.t();
                                        memoriesActivity.U.a(MemoriesView.State.EDIT);
                                        memoriesActivity.X.setActionDoneEnable(false);
                                        memoriesActivity.x0();
                                        if (memoriesActivity.l0) {
                                            Handler handler2 = memoriesActivity.T.j;
                                            if (handler2 == null) {
                                                kg8.K("MemoriesManager", "loadOptimalThumbnail sWorker = null", null);
                                            } else {
                                                handler2.post(new d31(1));
                                            }
                                            memoriesActivity.l0 = false;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                case 10:
                                    int i10 = MemoriesActivity.s0;
                                    memoriesActivity.getClass();
                                    ArrayList arrayList = (ArrayList) message.obj;
                                    if (arrayList != null && !arrayList.isEmpty()) {
                                        MediaInfo mediaInfo2 = muc.p.l;
                                        MediaInfo mediaInfo3 = memoriesActivity.S.f7335a.c.i;
                                        if (mediaInfo3 != null && !mediaInfo3.equals(mediaInfo2)) {
                                            memoriesActivity.S.c(mediaInfo2);
                                        }
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            memoriesActivity.S.n((MediaInfo) it.next());
                                        }
                                        ArrayList<String> U0 = memoriesActivity.S.U0();
                                        if (U0 == null || U0.size() < 5) {
                                            kim.h(memoriesActivity.getResources().getString(R$string.videoeditor_memories_toast_less_than_min_photos, 5));
                                            memoriesActivity.finish();
                                            return;
                                        }
                                        memoriesActivity.X.setActionDoneEnable(!muc.h());
                                        ae6 currentEditor = memoriesActivity.X.getCurrentEditor();
                                        if (currentEditor instanceof yn6) {
                                            yn6 yn6 = (yn6) currentEditor;
                                            mu8 mu82 = (mu8) yn6.c;
                                            ArrayList<String> U02 = mu82.U0();
                                            if (U02 == null || U02.isEmpty()) {
                                                kg8.K("EditorPhotoState", "updateAdapterPhoto curVideoList is null or empty. curVideoList = " + U02, null);
                                            } else {
                                                kg8.e("EditorPhotoState", "updateAdapterPhoto curVideoList.size = " + U02.size(), null);
                                                mu82.m();
                                                BaseRecyclerAdapter baseRecyclerAdapter = yn6.d.f;
                                                if (baseRecyclerAdapter != null) {
                                                    baseRecyclerAdapter.O(yn6.J());
                                                    int max = Math.max(0, baseRecyclerAdapter.F());
                                                    kg8.e("EditorPhotoState", "updateAdapterPhoto, nextPos = " + max, null);
                                                    baseRecyclerAdapter.L(max);
                                                    mu82.e3(max);
                                                }
                                            }
                                        }
                                        memoriesActivity.S.reset();
                                        return;
                                    }
                                    return;
                                case 11:
                                    memoriesActivity.R.setBackground(null);
                                    return;
                                default:
                                    return;
                            }
                    }
                } else {
                    kg8.e("MemoriesActivity", "MSG_EXIT", null);
                    kim.g(R$string.videoeditor_memories_toast_loading_failed);
                    memoriesActivity.finish();
                }
            } else if (memoriesActivity.S != null && memoriesActivity.X.getCurrentEditor() != null) {
                if (message.arg1 == 2) {
                    mu8 mu83 = memoriesActivity.S;
                    mu83.f7335a.g(mu83.f7335a.a());
                }
                memoriesActivity.X.getCurrentEditor().getClass();
            }
        }
    }

    /* loaded from: classes11.dex */
    public class c implements ku8 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.ku8
        public final void a(int i) {
            h6i h6i;
            muc muc = MemoriesActivity.this.T;
            if (muc != null && (h6i = muc.i) != null) {
                if (i >= 100) {
                    h6i.o(100);
                } else if (h6i.m() < i) {
                    muc.i.o(i);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.ku8
        public final void b(int i) {
            sum.a("GalleryVideoEngineListener.onExportStatusChange state = ", i, "MemoriesActivity", null);
            if (i == 3) {
                BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new osc(this));
            } else if (i == 4 || i == 5) {
                muc muc = MemoriesActivity.this.T;
                if (muc != null) {
                    Handler handler = muc.j;
                    if (handler == null) {
                        kg8.I("MemoriesManager", "onCanceExportVideo sWorker = null");
                    } else {
                        handler.post(new buc(muc, true));
                    }
                }
                CpuFrequencyManager.a(muc.k, 1);
            }
        }

        @Override // com.oplus.aiunit.vision.ku8
        public final void c() {
            MemoriesActivity.this.q0.sendEmptyMessage(1);
        }

        @Override // com.oplus.aiunit.vision.ku8
        public final void d() {
            kg8.e("MemoriesActivity", "GalleryVideoEngineListener.onFirstVideoFrameReady", null);
            MemoriesActivity memoriesActivity = MemoriesActivity.this;
            memoriesActivity.q0.sendEmptyMessage(1);
            memoriesActivity.q0.sendEmptyMessage(5);
        }

        @Override // com.oplus.aiunit.vision.ku8
        public final void e(int i, String str) {
            kg8.d("MemoriesActivity", "GalleryVideoEngineListener.onEngineException errCode = " + i + ", msg = " + str);
        }

        @Override // com.oplus.aiunit.vision.ku8
        public final void f(int i) {
            sum.a("GalleryVideoEngineListener.onPlayStatusChange status = ", i, "MemoriesActivity", null);
            if (i == 3) {
                synchronized (MemoriesActivity.this.Q) {
                    mu8 mu8 = MemoriesActivity.this.S;
                    if (mu8 != null) {
                        mu8.reset();
                    }
                }
            } else if (i == 1 || i == 2) {
                MemoriesActivity.this.q0.removeMessages(2);
                MemoriesActivity.this.q0.sendEmptyMessage(2);
            }
            MemoriesActivity.this.q0.sendEmptyMessage(1);
        }
    }

    /* loaded from: classes11.dex */
    public class d extends zya {
        public d(Activity activity) {
            super(activity);
        }

        @Override // com.oplus.aiunit.vision.zya, com.oplus.aiunit.vision.hma
        public final void o(WindowInsetsCompat windowInsetsCompat) {
            MemoriesActivity memoriesActivity = MemoriesActivity.this;
            SystemBarController.Impl impl = memoriesActivity.f13991a.f14016a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "setStatusBarColor");
            Window window = systemBarController.f14020a;
            if (window != null) {
                window.setStatusBarColor(0);
                window.setStatusBarContrastEnforced(false);
            }
            memoriesActivity.y(0);
            memoriesActivity.q(false);
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        boolean z;
        MemoriesView memoriesView = this.U;
        if (memoriesView != null) {
            int i = 0;
            memoriesView.b(i1(false));
            if (this.U.c()) {
                if (k().e.f14056a.intValue() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                MemoriesView memoriesView2 = this.U;
                int i2 = memoriesView2.k;
                BaseActivity baseActivity = memoriesView2.u;
                int F = baseActivity.F(true) + i2;
                if (!(memoriesView2.e.getPaddingStart() == F && memoriesView2.e.getPaddingEnd() == F)) {
                    memoriesView2.e.setPadding(F, 0, F, 0);
                }
                if (!z) {
                    i = baseActivity.B(true);
                }
                int i3 = memoriesView2.l + i;
                if (memoriesView2.e.getLayoutParams().height != i3) {
                    memoriesView2.e.getLayoutParams().height = i3;
                    memoriesView2.e.requestLayout();
                }
                this.U.d();
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        mu8 mu8;
        super.a(bVar);
        if (bVar.b()) {
            MemoriesView memoriesView = this.U;
            if (memoriesView != null) {
                if (memoriesView.c()) {
                    w0(this.j0);
                }
                MemoriesView memoriesView2 = this.U;
                ControlBarView controlBarView = memoriesView2.d;
                if (controlBarView != null) {
                    controlBarView.f = bVar;
                    if (controlBarView.getCurrentEditor() != null) {
                        controlBarView.getCurrentEditor().p(controlBarView.f);
                    }
                }
                memoriesView2.d();
            }
            if (bVar.e.b() && (mu8 = this.S) != null && !mu8.L1()) {
                this.S.m2();
                b bVar2 = this.q0;
                Message obtainMessage = bVar2.obtainMessage();
                obtainMessage.what = 26;
                obtainMessage.arg1 = 2;
                bVar2.removeMessages(26);
                bVar2.sendMessageDelayed(obtainMessage, 100);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.println("----------------------- Dump MemoriesActivity: -----------------------");
        int i = 0;
        while (i < strArr.length && (str2 = strArr[i]) != null && str2.length() > 0 && str2.charAt(0) == '-') {
            i++;
            if ("-memoriesinfo".equals(str2)) {
                if (muc.o != null) {
                    printWriter.println("Dump getBaseMemoriesInfo()");
                    muc.o.b(printWriter);
                }
                if (muc.p != null) {
                    printWriter.println("Dump getCurMemoriesInfo()");
                    muc.p.b(printWriter);
                }
            } else if ("-thememusicinfo".equals(str2)) {
                printWriter.println("Dump dumpThemeAndMusicList");
                muc.b(printWriter);
            } else if ("-engineinfo".equals(str2)) {
                printWriter.println("Dump dumpEngineInfo");
                mu8 mu8 = this.S;
                if (mu8 != null) {
                    mu8.Q(printWriter);
                }
            } else if ("-all".equals(str2)) {
                if (muc.o != null) {
                    printWriter.println("Dump getBaseMemoriesInfo()");
                    muc.o.b(printWriter);
                }
                if (muc.p != null) {
                    printWriter.println("Dump getCurMemoriesInfo()");
                    muc.p.b(printWriter);
                }
                printWriter.println("Dump dumpThemeAndMusicList");
                muc.b(printWriter);
                printWriter.println("Dump dumpEngineInfo");
                mu8 mu82 = this.S;
                if (mu82 != null) {
                    mu82.Q(printWriter);
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        MemoriesView memoriesView = this.U;
        if (memoriesView != null) {
            memoriesView.setBackground(null);
            this.U.setVisibility(8);
        }
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        overridePendingTransition(0, 0);
        kg8.e("MemoriesActivity", "finish", null);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new d(this);
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity
    public final void j0() {
        kg8.e("MemoriesActivity", "loadMain start", null);
        ypc.c().d(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_EJECT");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.addDataScheme(BusinessConstants.AI_RECALL_RESOURCE_FILE);
        nf2.f7573a.getClass();
        nf2.h(this, this.p0, intentFilter);
        this.S = new mu8(this, this.r0);
        setContentView(R$layout.videoeditor_memories_editor_main);
        this.T = new muc(this, this.q0, this.S);
        BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.nsc
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                int i = MemoriesActivity.s0;
                MemoriesActivity memoriesActivity = MemoriesActivity.this;
                String d2 = m51.d(memoriesActivity.getApplicationContext());
                String e = rdn.e(memoriesActivity.getApplicationContext(), "version_name", "none");
                kg8.d("MemoriesActivity", "[isNeedRefreshBuiltin]  " + d2 + " : " + e);
                if (!TextUtils.equals(e, d2)) {
                    boolean p = a.t().p(true);
                    boolean p2 = b.v().p(true);
                    kg8.d("MemoriesActivity", "doCheckResource : true");
                    if (!p || !p2) {
                        kg8.n("MemoriesActivity", "doCheckResource failed! musicStatus = " + p + ", themeStatus = " + p2);
                    } else {
                        String d3 = m51.d(memoriesActivity.getApplicationContext());
                        kg8.d("MemoriesActivity", "[updateVersionName] : $versionName");
                        rdn.h(memoriesActivity.getApplicationContext(), "version_name", d3);
                    }
                }
                kg8.d("MemoriesActivity", "doCheckResource. start download theme.");
                uzl.a(new vp1());
                return null;
            }
        });
        kg8.e("MemoriesActivity", "loadMain end", null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:63:0x01bc  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x028e  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0299  */
    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k0() {
        /*
        // Method dump skipped, instructions count: 793
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity.k0():void");
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity
    public final void l0() {
        kg8.e("MemoriesActivity", "onPauseCheck", null);
        this.q0.removeMessages(11);
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity
    public final void n0() {
        kg8.e("MemoriesActivity", "onResumeCheck", null);
        MeicamVideoView meicamVideoView = this.S.f7335a.p;
        if (meicamVideoView == null) {
            kg8.G(3, "MeicamVideoEngine", "repaintFrame mLiveWindow is null.");
        } else {
            meicamVideoView.repaintVideoFrame();
        }
        b bVar = this.q0;
        bVar.removeMessages(11);
        bVar.sendEmptyMessageDelayed(11, 1000);
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity
    public final void o0() {
        k3c.a(new StringBuilder("onStartCheck mStoped = "), this.k0, "MemoriesActivity", null);
        if (this.k0) {
            muc muc = this.T;
            Handler handler = muc.j;
            if (handler == null) {
                kg8.K("MemoriesManager", "checkPhoto sWorker = null", null);
            } else {
                handler.post(new x4i(muc, 8));
            }
            MeicamVideoView meicamVideoView = this.S.f7335a.p;
            if (meicamVideoView == null) {
                kg8.G(3, "MeicamVideoEngine", "repaintFrame mLiveWindow is null.");
            } else {
                meicamVideoView.repaintVideoFrame();
            }
        }
        this.k0 = false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Boolean bool;
        StringBuilder sb = new StringBuilder("onBackPressed isNormalState = ");
        MemoriesView memoriesView = this.U;
        if (memoriesView != null) {
            bool = Boolean.valueOf(memoriesView.c());
        } else {
            bool = null;
        }
        sb.append(bool);
        kg8.e("MemoriesActivity", sb.toString(), null);
        if (q0()) {
            t0();
        } else if (!r0(false)) {
            ControlBarView controlBarView = this.X;
            if (controlBarView != null) {
                mo6 mo6 = controlBarView.b;
                if (mo6 != null) {
                    mo6.s();
                }
                ae6 ae6 = controlBarView.f15645a;
                if (ae6 != null) {
                    ae6.s();
                }
            }
            a0();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.app.ControlBarView.a
    public void onCancelClick(View view) {
        kg8.e("MemoriesActivity", "onCancelClick", null);
        if (q0()) {
            t0();
        } else {
            r0(false);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x005e  */
    @Override // android.view.View.OnClickListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onClick(android.view.View r6) {
        /*
            r5 = this;
            boolean r0 = com.oplus.aiunit.vision.e8k.g()
            r1 = 0
            java.lang.String r2 = "MemoriesActivity"
            if (r0 == 0) goto L_0x000f
            java.lang.String r5 = "onClick() isFastDoubleClick"
            com.oplus.aiunit.vision.kg8.K(r2, r5, r1)
            return
        L_0x000f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "onClick getId = "
            r0.<init>(r3)
            int r3 = r6.getId()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.kg8.e(r2, r0, r1)
            int r6 = r6.getId()
            int r0 = com.oplus.gallery.videoeditorpage.R$id.top_bar_send
            r3 = 6
            com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity$b r4 = r5.q0
            if (r6 != r0) goto L_0x009d
            java.lang.String r6 = "onClick top_bar_send"
            com.oplus.aiunit.vision.kg8.e(r2, r6, r1)
            android.content.Context r6 = r5.getApplicationContext()
            com.oplus.gallery.framework.app.GalleryApplication r6 = (com.oplus.gallery.framework.app.GalleryApplication) r6
            java.lang.Class<com.oplus.aiunit.vision.h7a> r0 = com.oplus.aiunit.vision.h7a.class
            java.lang.AutoCloseable r6 = r6.a(r0)
            com.oplus.aiunit.vision.h7a r6 = (com.oplus.aiunit.vision.h7a) r6
            r0 = 0
            if (r6 == 0) goto L_0x0055
            java.lang.String r2 = "feature_is_support_user_custom_gallery_share"
            java.lang.Boolean r2 = r6.l6(r2, r0)
            com.oplus.aiunit.vision.yfa.b(r6)
            if (r2 == 0) goto L_0x0055
            boolean r6 = r2.booleanValue()
            goto L_0x0056
        L_0x0055:
            r6 = r0
        L_0x0056:
            if (r6 != 0) goto L_0x005e
            int r5 = com.oplus.gallery.basebiz.R$string.base_feature_is_disabled_tip
            com.oplus.aiunit.vision.kim.g(r5)
            return
        L_0x005e:
            com.oplus.aiunit.vision.muc r6 = r5.T
            com.oplus.aiunit.vision.h6i r6 = r6.i
            if (r6 == 0) goto L_0x006b
            boolean r6 = r6.f()
            if (r6 == 0) goto L_0x006b
            r0 = 1
        L_0x006b:
            if (r0 != 0) goto L_0x00b6
            r4.removeMessages(r3)
            com.oplus.aiunit.vision.mu8 r6 = r5.S
            boolean r6 = r6.L1()
            if (r6 == 0) goto L_0x007d
            com.oplus.aiunit.vision.mu8 r6 = r5.S
            r6.m2()
        L_0x007d:
            com.oplus.aiunit.vision.muc r5 = r5.T
            com.oplus.aiunit.vision.h6i r6 = r5.i
            if (r6 == 0) goto L_0x0091
            boolean r6 = r6.f()
            if (r6 == 0) goto L_0x0091
            java.lang.String r5 = "MemoriesManager"
            java.lang.String r6 = "createVideoFileForSend ProgressDialog.isShowing = true."
            com.oplus.aiunit.vision.kg8.K(r5, r6, r1)
            goto L_0x00b6
        L_0x0091:
            com.oplus.aiunit.vision.lu7 r6 = new com.oplus.aiunit.vision.lu7
            r0 = 7
            r6.<init>(r5, r0)
            android.os.Handler r5 = r5.c
            r5.post(r6)
            goto L_0x00b6
        L_0x009d:
            int r0 = com.oplus.gallery.videoeditorpage.R$id.top_bar_edit
            if (r6 != r0) goto L_0x00b6
            java.lang.String r6 = "onClick top_bar_edit"
            com.oplus.aiunit.vision.kg8.e(r2, r6, r1)
            com.oplus.aiunit.vision.mu8 r6 = r5.S
            r6.reset()
            r5.x0()
            r4.removeMessages(r3)
            r5 = 9
            r4.sendEmptyMessage(r5)
        L_0x00b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity.onClick(android.view.View):void");
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        boolean z;
        kg8.e("MemoriesActivity", "onDestroy", null);
        super.onDestroy();
        this.q0.removeCallbacksAndMessages(null);
        synchronized (this.Q) {
            mu8 mu8 = this.S;
            if (mu8 != null) {
                if (!this.B) {
                    z = true;
                } else {
                    z = false;
                }
                mu8.s(z);
            }
        }
        muc muc = this.T;
        if (muc != null) {
            muc.a();
            muc muc2 = this.T;
            boolean z2 = !this.B;
            HandlerThread handlerThread = muc2.d;
            if (handlerThread != null) {
                handlerThread.quitSafely();
                muc2.j = null;
            }
            if (z2) {
                muc.o.m.clear();
                muc.p.m.clear();
                muc.l.clear();
                ConcurrentHashMap concurrentHashMap = muc.m;
                for (Bitmap bitmap : concurrentHashMap.values()) {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                concurrentHashMap.clear();
            }
            VideoStorageHelper.c(muc2.b, VideoStorageHelper.VideoType.MEMORIES, null);
        }
        mtb mtb = this.h0;
        if (mtb != null) {
            mtb.b();
            this.h0 = null;
        }
        try {
            nf2 nf2 = nf2.f7573a;
            a aVar = this.p0;
            nf2.getClass();
            nf2.i(this, aVar);
        } catch (Exception e) {
            r6o.a("unRegisterSDCardBroadcast, e:", e, "MemoriesActivity", null);
        }
        ypc.c().e(this);
        uzl uzl = uzl.k;
        synchronized (uzl.class) {
            if (uzl.k != null) {
                kg8.d("ThemeAutoDownloadHelper", "release");
                uzl.k.b();
                uzl.k = null;
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        kg8.d("MemoriesActivity", "onKeyUp() keyCode = " + i);
        if (e8k.g()) {
            kg8.d("MemoriesActivity", "onKeyUp() isFastDoubleClick  return");
            return super.onKeyUp(i, keyEvent);
        }
        if (!(i == 79 || i == 85)) {
            if (i == 86) {
                if (this.S.L1()) {
                    this.S.m2();
                }
                return true;
            } else if (!(i == 126 || i == 127)) {
                return super.onKeyUp(i, keyEvent);
            }
        }
        if (this.S.L1()) {
            this.S.m2();
        } else {
            this.S.F2();
        }
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (this.X.getCurrentEditor() != null) {
            this.X.getCurrentEditor().w(i, strArr, iArr);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity
    public final void p0() {
        kg8.d("MemoriesActivity", "onStopCheck");
        synchronized (this.Q) {
            if (this.S.L1()) {
                this.S.m2();
            }
        }
        mtb mtb = this.h0;
        if (mtb != null && mtb.f()) {
            kg8.d("MemoriesActivity", "onStopCheck isShowing = true, finish activity.");
            finish();
        }
        this.k0 = true;
    }

    public final boolean q0() {
        MemoriesView memoriesView = this.U;
        if (memoriesView == null || memoriesView.c() || !this.X.b()) {
            return false;
        }
        boolean z = !muc.h();
        kg8.c("MemoriesActivity", 3, new Function0(z) { // from class: com.oplus.aiunit.vision.lsc

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f6898a;

            {
                this.f6898a = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = MemoriesActivity.s0;
                return "canShowCancelDialog isChange = " + this.f6898a;
            }
        });
        return z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0051 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0052  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean r0(boolean r9) {
        /*
            r8 = this;
            java.lang.String r0 = "onUpPressed done = "
            java.lang.String r1 = "MemoriesActivity"
            r2 = 0
            com.oplus.aiunit.vision.nl.f(r0, r9, r1, r2)
            com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView r0 = r8.U
            r3 = 0
            if (r0 == 0) goto L_0x00d2
            boolean r0 = r0.c()
            if (r0 != 0) goto L_0x00d2
            com.oplus.gallery.videoeditorpage.memories.app.ControlBarView r0 = r8.X
            com.oplus.aiunit.vision.ae6 r4 = r0.f15645a
            r5 = 1
            java.lang.String r6 = "ControlBarView"
            if (r4 != 0) goto L_0x0022
            java.lang.String r0 = "onBackPressed mCurrentState is null"
            com.oplus.aiunit.vision.kg8.K(r6, r0, r2)
            goto L_0x0047
        L_0x0022:
            boolean r4 = r0.b()
            if (r4 == 0) goto L_0x0049
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "onBackPressed hide mCurrentState = "
            r4.<init>(r7)
            com.oplus.aiunit.vision.ae6 r7 = r0.f15645a
            r4.append(r7)
            java.lang.String r7 = ", mFirstEnterState = "
            r4.append(r7)
            com.oplus.aiunit.vision.mo6 r7 = r0.b
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            com.oplus.aiunit.vision.kg8.e(r6, r4, r2)
            r0.f15645a = r2
        L_0x0047:
            r0 = r3
            goto L_0x004f
        L_0x0049:
            com.oplus.aiunit.vision.ae6 r0 = r0.f15645a
            r0.q()
            r0 = r5
        L_0x004f:
            if (r0 == 0) goto L_0x0052
            return r5
        L_0x0052:
            if (r9 != 0) goto L_0x00b0
            com.oplus.aiunit.vision.mu8 r9 = r8.S
            com.oplus.aiunit.vision.frc r9 = r9.f7335a
            com.oplus.aiunit.vision.pqc r9 = r9.c
            java.lang.String r9 = r9.f
            com.oplus.aiunit.vision.xtc r0 = com.oplus.aiunit.vision.muc.p
            r0.h = r9
            boolean r9 = com.oplus.aiunit.vision.muc.h()
            r9 = r9 ^ r5
            java.lang.String r0 = "onBackPressed isChange = "
            com.oplus.aiunit.vision.nl.f(r0, r9, r1, r2)
            java.lang.String r0 = "updateMemoriesData sWorker = null"
            java.lang.String r1 = "MemoriesManager"
            r2 = 6
            if (r9 == 0) goto L_0x009a
            com.oplus.aiunit.vision.xtc r9 = com.oplus.aiunit.vision.muc.o
            com.oplus.aiunit.vision.xtc r9 = r9.f()
            com.oplus.aiunit.vision.muc.p = r9
            com.oplus.aiunit.vision.mu8 r9 = r8.S
            r9.reset()
            r8.s0(r3)
            boolean r9 = r8.m0
            if (r9 == 0) goto L_0x00b0
            com.oplus.aiunit.vision.muc r9 = r8.T
            android.os.Handler r4 = r9.j
            if (r4 != 0) goto L_0x008f
            com.oplus.aiunit.vision.kg8.I(r1, r0)
            goto L_0x0097
        L_0x008f:
            com.oplus.aiunit.vision.to4 r0 = new com.oplus.aiunit.vision.to4
            r0.<init>(r9, r2)
            r4.post(r0)
        L_0x0097:
            r8.m0 = r3
            goto L_0x00b0
        L_0x009a:
            boolean r9 = com.oplus.aiunit.vision.muc.r
            if (r9 == 0) goto L_0x00b0
            com.oplus.aiunit.vision.muc r9 = r8.T
            android.os.Handler r4 = r9.j
            if (r4 != 0) goto L_0x00a8
            com.oplus.aiunit.vision.kg8.I(r1, r0)
            goto L_0x00b0
        L_0x00a8:
            com.oplus.aiunit.vision.to4 r0 = new com.oplus.aiunit.vision.to4
            r0.<init>(r9, r2)
            r4.post(r0)
        L_0x00b0:
            com.oplus.aiunit.vision.mu8 r9 = r8.S
            r9.reset()
            android.widget.ImageView r9 = r8.a0
            r9.setEnabled(r5)
            android.widget.ImageView r9 = r8.Y
            r9.setEnabled(r5)
            android.widget.ImageView r9 = r8.Z
            r9.setEnabled(r5)
            r8.u0(r3)
            r8.w0(r5)
            com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView r8 = r8.U
            com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView$State r9 = com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView.State.NORMAL
            r8.a(r9)
            return r5
        L_0x00d2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity.r0(boolean):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01b3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s0(boolean r17) {
        /*
        // Method dump skipped, instructions count: 659
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity.s0(boolean):void");
    }

    public final void t0() {
        if (isFinishing() || isDestroyed()) {
            kg8.e("MemoriesActivity", "showCancelDialog, activity is destroyed", null);
            return;
        }
        er4 er4 = this.g0;
        if (er4 == null || !er4.f()) {
            er4.a aVar = new er4.a(this);
            aVar.i(R$string.videoeditor_editor_text_abandon_current_modify);
            aVar.f8573a.setNeutralButton(R$string.videoeditor_editor_text_abandon_amend, (DialogInterface.OnClickListener) new vve(this, 3));
            aVar.n(R$string.videoeditor_cancel, new msc());
            er4 k = aVar.a();
            k.k();
            this.g0 = k;
        }
    }

    public final void u0(boolean z) {
        int i;
        if (z) {
            i = this.n0;
        } else {
            i = this.o0;
        }
        this.S.r3(Color.valueOf(i));
        this.U.setBackgroundColor(i);
    }

    public final void v0() {
        mu8 mu8 = this.S;
        if (mu8 != null && this.b0 != null && !this.f0) {
            if (mu8.L1()) {
                this.b0.setImageResource(R$drawable.videoeditor_ic_memory_seekbar_pause);
                this.b0.setContentDescription(getResources().getString(R$string.videoeditor_talkback_play));
                getWindow().addFlags(128);
                return;
            }
            this.b0.setImageResource(R$drawable.videoeditor_ic_memory_seekbar_play);
            this.b0.setContentDescription(getResources().getString(R$string.videoeditor_talkback_stop));
            getWindow().clearFlags(128);
        }
    }

    public final void w0(boolean z) {
        boolean z2;
        if (k().e.f14056a.intValue() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        ActivitySystemBarController activitySystemBarController = this.f13991a;
        if (z) {
            if (z2) {
                t();
            } else {
                J();
            }
            SystemBarController.Impl impl = activitySystemBarController.f14016a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "showNaviBar");
            Window window = systemBarController.f14020a;
            if (window != null) {
                UILog.b(systemBarController.c, "showNaviBar. ");
                WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
                if (insetsController != null) {
                    insetsController.show(WindowInsetsCompat.Type.navigationBars());
                    return;
                }
                return;
            }
            return;
        }
        t();
        activitySystemBarController.f14016a.a();
    }

    public final void x0() {
        if (isFinishing() || isDestroyed()) {
            kg8.e("MemoriesActivity", "updateTimeAndSeekBar is finishing or destroyed. isFinishing = " + isFinishing(), null);
            return;
        }
        long a2 = this.S.f7335a.a();
        long Y0 = this.S.Y0();
        TextView textView = this.c0;
        if (textView != null) {
            textView.setText(rdn.b(a2, this));
        }
        TextView textView2 = this.d0;
        if (textView2 != null) {
            textView2.setText(rdn.b(Y0, this));
        }
        COUISeekBar cOUISeekBar = this.e0;
        if (cOUISeekBar != null) {
            cOUISeekBar.setProgress((int) a2);
            this.e0.setMax((int) Y0);
        }
    }
}
