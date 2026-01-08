package com.oplus.gallery.videoeditorpage.video;

import android.app.Activity;
import android.net.Uri;
import android.os.FileObserver;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.Toast;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ku8;
import com.oplus.aiunit.vision.mu8;
import com.oplus.aiunit.vision.rdn;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wnc;
import com.oplus.aiunit.vision.ypc;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity;
import com.oplus.gallery.videoeditorpage.memories.util.VideoStorageHelper;
import java.lang.ref.WeakReference;

@w6j
/* loaded from: classes11.dex */
public class VideoEditorSendActivity extends VideoBaseActivity {
    public static final /* synthetic */ int n0 = 0;
    public mu8 Q;
    public h6i R;
    public tt7 S;
    public Toast T;
    public c U;
    public String V;
    public String W;
    public String X;
    public long Y;
    public String Z;
    public String a0;
    public long b0;
    public long c0 = 0;
    public long d0 = 0;
    public long e0 = 0;
    public long f0 = 0;
    public int g0 = 0;
    public int h0 = 30;
    public boolean i0 = false;
    public boolean j0 = false;
    public boolean k0 = false;
    public Uri l0 = null;
    public final a m0 = new a();

    /* loaded from: classes11.dex */
    public class b extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEvent(View view, int i) {
            if (i != 32) {
                super.sendAccessibilityEvent(view, i);
            }
        }
    }

    /* loaded from: classes11.dex */
    public class c extends Handler {
        public c() {
            super(Looper.myLooper());
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            VideoEditorSendActivity videoEditorSendActivity = VideoEditorSendActivity.this;
            if (i == 1) {
                h6i h6i = videoEditorSendActivity.R;
                if (h6i != null && h6i.f()) {
                    videoEditorSendActivity.R.b();
                }
                videoEditorSendActivity.t0();
                videoEditorSendActivity.finish();
            } else if (i == 2) {
                videoEditorSendActivity.finish();
            }
        }
    }

    /* loaded from: classes11.dex */
    public static final class d extends FileObserver {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<Activity> f15700a;
        public final String b;

        public d(Activity activity, String str, String str2) {
            super(new tt7(str).b, 512);
            this.f15700a = new WeakReference<>(activity);
            this.b = str2;
        }

        @Override // android.os.FileObserver
        public final void onEvent(int i, String str) {
            if (i == 512) {
                Activity activity = this.f15700a.get();
                if (activity == null) {
                    kg8.I("VideoEditorSendActivity", "SlowMotionFileObserver  activity destroyed, stop watching");
                    stopWatching();
                } else if (TextUtils.equals(this.b, str)) {
                    activity.finish();
                }
            }
        }
    }

    public static void q0(VideoEditorSendActivity videoEditorSendActivity, String str) {
        if (videoEditorSendActivity.T == null) {
            videoEditorSendActivity.T = Toast.makeText(videoEditorSendActivity.getApplicationContext(), "", 0);
        }
        videoEditorSendActivity.T.setText(str);
        videoEditorSendActivity.T.show();
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity
    public final void j0() {
        ypc.c().d(this);
        this.Q = new mu8(this, this.m0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: com.meicam.sdk.NvsStreamingContext */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r11v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v46 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x030a, code lost:
        if (r4 != null) goto L_0x037d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0278  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0401  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x0404  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x0484  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x053d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0080 A[Catch: Exception -> 0x007b, all -> 0x0079, TRY_LEAVE, TryCatch #5 {Exception -> 0x007b, blocks: (B:11:0x0065, B:13:0x006b, B:15:0x0071, B:24:0x0080), top: B:210:0x0065 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c9  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k0() {
        /*
        // Method dump skipped, instructions count: 1350
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity.k0():void");
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (!TextUtils.isEmpty(this.a0)) {
            String replace = ("SLOW_" + this.Z).replace(".mp4", ".videoedit");
            kg8.I("VideoEditorSendActivity", "onDestroy() mVideoFileName not empty, delete temp file:" + replace);
            VideoStorageHelper.c(this, VideoStorageHelper.VideoType.VIDEO_EDITOR, replace);
        }
        mu8 mu8 = this.Q;
        if (mu8 != null) {
            mu8.s(!this.B);
        }
        h6i h6i = this.R;
        if (h6i != null) {
            Window e = h6i.e();
            if (e != null) {
                e.clearFlags(128);
            }
            if (this.R.f()) {
                this.R.b();
            }
        }
        c cVar = this.U;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
        }
        ypc.c().e(this);
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity
    public final void p0() {
        h6i h6i = this.R;
        if (h6i != null && h6i.f()) {
            r0();
        }
        finish();
    }

    public final void r0() {
        tt7 tt7;
        try {
            if (!TextUtils.isEmpty(this.a0)) {
                tt7 = new tt7(this.S, this.a0);
            } else {
                tt7 = null;
            }
            kg8.d("VideoEditorSendActivity", "cancelSaveVideo, mediaFile = " + tt7);
            if (tt7 != null && tt7.e()) {
                kg8.d("VideoEditorSendActivity", "cancelSaveVideo, delete file.");
                if (this.l0 != null && getContentResolver().delete(this.l0, null, null) <= 0) {
                    kg8.I("VideoEditorSendActivity", "cancelSaveVideo, delete file failed. mMediaUri = " + this.l0);
                }
            }
            this.S = null;
            this.a0 = null;
        } catch (Exception e) {
            kg8.K("VideoEditorSendActivity", "cancelSaveVideo, Exception:", e);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:110:0x0362  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x043b  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0480  */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x0503  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x053e  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0551  */
    /* JADX WARNING: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s0() {
        /*
        // Method dump skipped, instructions count: 1379
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity.s0():void");
    }

    public final void t0() {
        kg8.d("VideoEditorSendActivity", "startShareActivity()");
        if (TextUtils.isEmpty(this.a0)) {
            kg8.I("VideoEditorSendActivity", "startShareActivity mVideoFileName is null");
            return;
        }
        tt7 tt7 = new tt7(this.S, this.a0);
        if (!tt7.e()) {
            kg8.n("VideoEditorSendActivity", "startShareActivity failed. the file does not exists, mediaFile = " + tt7);
            return;
        }
        Uri n = wnc.n(getApplicationContext(), tt7);
        if (n == null) {
            n = GalleryFileProvider.fromFile(getApplicationContext(), tt7);
        }
        if (n == null) {
            kg8.n("VideoEditorSendActivity", "startShareActivity failed. fileUri is null, mediaFile = " + tt7);
            return;
        }
        rdn.i(this, n);
        this.S = null;
        this.a0 = null;
    }

    /* loaded from: classes11.dex */
    public class a implements ku8 {

        /* renamed from: com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public class C1031a implements MediaStoreScannerHelper.d {
            public C1031a() {
            }

            @Override // com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.d
            public final void b() {
                a aVar = a.this;
                VideoEditorSendActivity.this.U.removeMessages(1);
                VideoEditorSendActivity.this.U.sendEmptyMessage(1);
            }
        }

        public a() {
        }

        @Override // com.oplus.aiunit.vision.ku8
        public final void a(int i) {
            h6i h6i = VideoEditorSendActivity.this.R;
            if (h6i != null) {
                h6i.o(i);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:28:0x00a2  */
        /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
        @Override // com.oplus.aiunit.vision.ku8
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(int r8) {
            /*
                r7 = this;
                r0 = 3
                com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity r1 = com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity.this
                if (r8 == r0) goto L_0x004b
                r7 = 4
                if (r8 == r7) goto L_0x0040
                r7 = 5
                if (r8 == r7) goto L_0x000d
                goto L_0x00c6
            L_0x000d:
                com.oplus.aiunit.vision.h6i r7 = r1.R
                boolean r7 = r7.f()
                if (r7 == 0) goto L_0x001a
                com.oplus.aiunit.vision.h6i r7 = r1.R
                r7.b()
            L_0x001a:
                int r7 = com.oplus.gallery.videoeditorpage.R$string.videoeditor_video_editor_disk_space_not_enough
                com.oplus.gallery.videoeditorpage.memories.util.VideoStorageHelper$VideoType r8 = com.oplus.gallery.videoeditorpage.memories.util.VideoStorageHelper.VideoType.VIDEO_EDITOR
                com.oplus.aiunit.vision.oj5 r0 = com.oplus.aiunit.vision.oj5.i
                java.lang.String r0 = r0.f()
                com.oplus.aiunit.vision.tt7 r7 = com.oplus.gallery.videoeditorpage.memories.util.VideoStorageHelper.b(r1, r8, r0, r7)
                if (r7 == 0) goto L_0x0035
                int r7 = com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_cancel_compile_space_not_enough
                java.lang.String r7 = r1.getString(r7)
                com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity.q0(r1, r7)
                goto L_0x00c6
            L_0x0035:
                int r7 = com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_cancel_compile_error
                java.lang.String r7 = r1.getString(r7)
                com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity.q0(r1, r7)
                goto L_0x00c6
            L_0x0040:
                int r7 = com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_cancel_compile_cancel
                java.lang.String r7 = r1.getString(r7)
                com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity.q0(r1, r7)
                goto L_0x00c6
            L_0x004b:
                java.lang.String r8 = r1.a0
                boolean r8 = android.text.TextUtils.isEmpty(r8)
                r0 = 0
                java.lang.String r2 = "VideoEditorSendActivity"
                if (r8 == 0) goto L_0x005c
                java.lang.String r8 = "updateSavedFile mVideoFileName is empty!"
                com.oplus.aiunit.vision.kg8.K(r2, r8, r0)
                goto L_0x009f
            L_0x005c:
                com.oplus.aiunit.vision.tt7 r8 = new com.oplus.aiunit.vision.tt7
                com.oplus.aiunit.vision.tt7 r3 = r1.S
                java.lang.String r4 = r1.a0
                r8.<init>(r3, r4)
                boolean r3 = r8.e()
                if (r3 != 0) goto L_0x007d
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "updateSavedFile failed. the file does not exists, mediaFile = "
                r3.<init>(r4)
                r3.append(r8)
                java.lang.String r8 = r3.toString()
                com.oplus.aiunit.vision.kg8.o(r2, r8, r0)
                goto L_0x009f
            L_0x007d:
                android.content.Context r3 = r1.getApplicationContext()
                java.lang.String r4 = r8.f()
                r5 = -1
                android.net.Uri r3 = com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.f(r3, r4, r5)
                r1.l0 = r3
                if (r3 == 0) goto L_0x009a
                android.content.Context r0 = r1.getApplicationContext()
                android.net.Uri r2 = r1.l0
                com.oplus.aiunit.vision.rdn.j(r0, r2, r8)
                r8 = 1
                goto L_0x00a0
            L_0x009a:
                java.lang.String r8 = "updateSavedFile failed"
                com.oplus.aiunit.vision.kg8.o(r2, r8, r0)
            L_0x009f:
                r8 = 0
            L_0x00a0:
                if (r8 == 0) goto L_0x00c6
                android.content.Context r8 = r1.getApplicationContext()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                com.oplus.aiunit.vision.tt7 r2 = r1.S
                r0.append(r2)
                java.lang.String r2 = "/"
                r0.append(r2)
                java.lang.String r1 = r1.a0
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity$a$a r1 = new com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity$a$a
                r1.<init>()
                com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.g(r8, r0, r1)
            L_0x00c6:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity.a.b(int):void");
        }

        @Override // com.oplus.aiunit.vision.ku8
        public final void e(int i, String str) {
            kg8.n("VideoEditorSendActivity", "onEngineException errCode = " + i + ", msg = " + str);
        }

        @Override // com.oplus.aiunit.vision.ku8
        public final void c() {
        }

        @Override // com.oplus.aiunit.vision.ku8
        public final void d() {
        }

        @Override // com.oplus.aiunit.vision.ku8
        public final void f(int i) {
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity
    public final void n0() {
    }
}
