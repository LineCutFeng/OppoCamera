package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.CloudMediaProvider;
import android.view.Choreographer;
import android.view.Surface;
import com.oplus.aiunit.vision.em8;
import com.oplus.channel.client.utils.Constants;
import com.oplus.tblplayer.IMediaPlayer;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GalleryPickerSurfaceController.kt */
@SourceDebugExtension({"SMAP\nGalleryPickerSurfaceController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryPickerSurfaceController.kt\ncom/oplus/gallery/openabilitypage/photopicker/GalleryPickerSurfaceController\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,416:1\n29#2:417\n*S KotlinDebug\n*F\n+ 1 GalleryPickerSurfaceController.kt\ncom/oplus/gallery/openabilitypage/photopicker/GalleryPickerSurfaceController\n*L\n231#1:417\n*E\n"})
/* loaded from: classes9.dex */
public final class em8 extends CloudMediaProvider.CloudMediaSurfaceController {
    public static final /* synthetic */ int m = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f3754a;
    public boolean c;
    public boolean d;
    public final CloudMediaProvider.CloudMediaSurfaceStateChangedCallback e;
    public final Handler f;
    public IMediaPlayer g;
    public Choreographer i;
    public boolean j;
    public final String b = "com.coloros.gallery3d.photopicker";
    public int h = -1;
    public final dm8 k = new dm8(this);
    public final cm8 l = new cm8(this);

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $config;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bundle bundle) {
            super(0);
            this.$config = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onConfigChange] Config changed. Updated config params: " + this.$config;
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDestroy] Surface controller destroyed.";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $surfaceId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$surfaceId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onMediaPause] surfaceId: " + this.$surfaceId;
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $surfaceId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$surfaceId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onMediaPlay] surfaceId: " + this.$surfaceId;
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $surfaceId;
        final /* synthetic */ long $timestampMillis;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, long j) {
            super(0);
            this.$surfaceId = i;
            this.$timestampMillis = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onMediaSeekTo] Media seekTo: " + this.$surfaceId + ". Timestamp: " + this.$timestampMillis;
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[OnInfoListener] First frame is ready.";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlayerCreate] created.";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlayerRelease] released.";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $format;
        final /* synthetic */ int $height;
        final /* synthetic */ int $surfaceId;
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i, int i2, int i3, int i4) {
            super(0);
            this.$surfaceId = i;
            this.$format = i2;
            this.$width = i3;
            this.$height = i4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSurfaceChanged]: " + this.$surfaceId + ". Format: " + this.$format + ". Width: " + this.$width + ". Height: " + this.$height;
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ em8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(em8 em8) {
            super(0);
            this.this$0 = em8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSurfaceCreated] currentSurfaceId: " + this.this$0.h;
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ String $mediaId;
        final /* synthetic */ Uri $mediaUri;
        final /* synthetic */ Surface $surface;
        final /* synthetic */ int $surfaceId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i, Surface surface, String str, Uri uri) {
            super(0);
            this.$surfaceId = i;
            this.$surface = surface;
            this.$mediaId = str;
            this.$mediaUri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSurfaceCreated]: surfaceId " + this.$surfaceId + ", surface: " + this.$surface + ", mediaId: " + this.$mediaId + ", mediaUri: " + this.$mediaUri;
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ IllegalStateException $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(IllegalStateException illegalStateException) {
            super(0);
            this.$e = illegalStateException;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSurfaceCreated]: Error preparing player with surface: " + this.$e.getMessage();
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ IOException $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(IOException iOException) {
            super(0);
            this.$e = iOException;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSurfaceCreated]: Error in surface creation: " + this.$e.getMessage();
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ int $surfaceId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i) {
            super(0);
            this.$surfaceId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSurfaceDestroyed] surfaceId: " + this.$surfaceId;
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateProgress] startProgressUpdater called";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateProgress] startProgressUpdater";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateProgress] stopProgressUpdater";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateAudioMuteStatus] Couldn't find AudioManager while trying to set volume";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ IMediaPlayer $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(IMediaPlayer iMediaPlayer) {
            super(0);
            this.$it = iMediaPlayer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateProgress] currentPosition : " + this.$it.getCurrentPosition() + ", duration: " + this.$it.getDuration();
        }
    }

    public em8(Context context, boolean z, boolean z2, CloudMediaProvider.CloudMediaSurfaceStateChangedCallback cloudMediaSurfaceStateChangedCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("com.coloros.gallery3d.photopicker", "authority");
        Intrinsics.checkNotNullParameter(cloudMediaSurfaceStateChangedCallback, Constants.METHOD_CALLBACK);
        this.f3754a = context;
        this.c = z;
        this.d = z2;
        this.e = cloudMediaSurfaceStateChangedCallback;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f = handler;
        kg8.c("GalleryPickerSurfaceController", 3, bm8.INSTANCE);
        handler.post(new h31(this, 4));
    }

    public static Bundle a(long j2, long j3) {
        Bundle bundle = new Bundle();
        bundle.putLong("duration", j2);
        bundle.putLong("current_position", j3);
        return bundle;
    }

    public final void b() {
        kg8.c("GalleryPickerSurfaceController", 3, o.INSTANCE);
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer != null) {
            boolean z = false;
            if (iMediaPlayer != null && iMediaPlayer.isPlaying()) {
                z = true;
            }
            if (z) {
                this.f.post(new j31(this, 3));
            }
        }
    }

    public final void c() {
        this.f.post(new tri(this, 4));
    }

    public final void d() {
        if (this.d) {
            IMediaPlayer iMediaPlayer = this.g;
            if (iMediaPlayer != null) {
                iMediaPlayer.setVolume(0.0f);
                return;
            }
            return;
        }
        AudioManager audioManager = (AudioManager) this.f3754a.getSystemService(AudioManager.class);
        if (audioManager == null) {
            kg8.s("GalleryPickerSurfaceController", 3, null, r.INSTANCE, 4);
            return;
        }
        IMediaPlayer iMediaPlayer2 = this.g;
        if (iMediaPlayer2 != null) {
            iMediaPlayer2.setVolume((float) audioManager.getStreamVolume(3));
        }
    }

    public final void e() {
        IMediaPlayer iMediaPlayer;
        IMediaPlayer iMediaPlayer2 = this.g;
        if (iMediaPlayer2 != null) {
            boolean z = true;
            if (!iMediaPlayer2.isPlaying()) {
                z = false;
            }
            if (z && (iMediaPlayer = this.g) != null) {
                this.e.setPlaybackState(this.h, 100, a(iMediaPlayer.getDuration(), iMediaPlayer.getCurrentPosition()));
                kg8.c("GalleryPickerSurfaceController", 3, new s(iMediaPlayer));
            }
        }
    }

    public final void onConfigChange(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "config");
        this.f.post(new Runnable(bundle.getBoolean("android.provider.extra.LOOPING_PLAYBACK_ENABLED", this.c), bundle.getBoolean("android.provider.extra.SURFACE_CONTROLLER_AUDIO_MUTE_ENABLED", this.d)) { // from class: com.oplus.aiunit.vision.xl8
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                em8 em8 = em8.this;
                Intrinsics.checkNotNullParameter(em8, "this$0");
                boolean z = em8.c;
                boolean z2 = this.b;
                if (z != z2) {
                    em8.c = z2;
                    IMediaPlayer iMediaPlayer = em8.g;
                    if (iMediaPlayer != null) {
                        iMediaPlayer.setLooping(z2);
                    }
                }
                boolean z3 = em8.d;
                boolean z4 = this.c;
                if (z3 != z4) {
                    em8.d = z4;
                    em8.d();
                }
            }
        });
        kg8.c("GalleryPickerSurfaceController", 3, new a(bundle));
    }

    public final void onDestroy() {
        kg8.c("GalleryPickerSurfaceController", 3, b.INSTANCE);
        onPlayerRelease();
    }

    public final void onMediaPause(int i2) {
        this.f.post(new Runnable(i2) { // from class: com.oplus.aiunit.vision.ul8
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:5:0x0011, code lost:
                if (r0.isPlaying() == true) goto L_0x0015;
             */
            @Override // java.lang.Runnable
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void run() {
                /*
                    r3 = this;
                    java.lang.String r0 = "this$0"
                    com.oplus.aiunit.vision.em8 r1 = com.oplus.aiunit.vision.em8.this
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    com.oplus.tblplayer.IMediaPlayer r0 = r1.g
                    if (r0 == 0) goto L_0x0014
                    boolean r0 = r0.isPlaying()
                    r2 = 1
                    if (r0 != r2) goto L_0x0014
                    goto L_0x0015
                L_0x0014:
                    r2 = 0
                L_0x0015:
                    if (r2 == 0) goto L_0x002b
                    com.oplus.tblplayer.IMediaPlayer r0 = r1.g
                    if (r0 == 0) goto L_0x001e
                    r0.pause()
                L_0x001e:
                    com.oplus.aiunit.vision.em8$c r0 = new com.oplus.aiunit.vision.em8$c
                    int r3 = r3.b
                    r0.<init>(r3)
                    java.lang.String r3 = "GalleryPickerSurfaceController"
                    r1 = 3
                    com.oplus.aiunit.vision.kg8.c(r3, r1, r0)
                L_0x002b:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ul8.run():void");
            }
        });
    }

    public final void onMediaPlay(int i2) {
        this.f.post(new Runnable(i2) { // from class: com.oplus.aiunit.vision.tl8
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                em8 em8 = em8.this;
                Intrinsics.checkNotNullParameter(em8, "this$0");
                IMediaPlayer iMediaPlayer = em8.g;
                if (iMediaPlayer != null) {
                    iMediaPlayer.start();
                }
                kg8.c("GalleryPickerSurfaceController", 3, new em8.d(this.b));
            }
        });
    }

    public final void onMediaSeekTo(int i2, long j2) {
        this.f.post(new yl8(this, j2, i2));
    }

    public final void onPlayerCreate() {
        this.f.post(new lzj(this, 5));
    }

    public final void onPlayerRelease() {
        this.f.post(new yd8(this, 2));
    }

    public final void onSurfaceChanged(int i2, int i3, int i4, int i5) {
        kg8.c("GalleryPickerSurfaceController", 3, new i(i2, i3, i4, i5));
    }

    public final void onSurfaceCreated(int i2, Surface surface, String str) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(str, "mediaId");
        this.f.post(new Runnable(i2, str, surface) { // from class: com.oplus.aiunit.vision.wl8
            public final /* synthetic */ int b;
            public final /* synthetic */ String c;
            public final /* synthetic */ Surface d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                IMediaPlayer iMediaPlayer;
                boolean z;
                IMediaPlayer iMediaPlayer2;
                int i3 = this.b;
                em8 em8 = em8.this;
                Intrinsics.checkNotNullParameter(em8, "this$0");
                String str2 = this.c;
                Intrinsics.checkNotNullParameter(str2, "$mediaId");
                Surface surface2 = this.d;
                Intrinsics.checkNotNullParameter(surface2, "$surface");
                try {
                    boolean z2 = true;
                    if (em8.h != -1) {
                        kg8.c("GalleryPickerSurfaceController", 3, new em8.j(em8));
                        em8.c();
                        IMediaPlayer iMediaPlayer3 = em8.g;
                        if (iMediaPlayer3 == null || !iMediaPlayer3.isPlaying()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z && (iMediaPlayer2 = em8.g) != null) {
                            iMediaPlayer2.stop();
                        }
                        IMediaPlayer iMediaPlayer4 = em8.g;
                        if (iMediaPlayer4 != null) {
                            iMediaPlayer4.clearVideoSurface();
                        }
                        IMediaPlayer iMediaPlayer5 = em8.g;
                        if (iMediaPlayer5 != null) {
                            iMediaPlayer5.reset();
                        }
                    }
                    IMediaPlayer iMediaPlayer6 = em8.g;
                    if (iMediaPlayer6 == null || !iMediaPlayer6.isPlaying()) {
                        z2 = false;
                    }
                    if (z2 && (iMediaPlayer = em8.g) != null) {
                        iMediaPlayer.pause();
                    }
                    em8.h = i3;
                    Uri build = Uri.parse(UriUtils.CONTENT_PREFIX + em8.b + "/media").buildUpon().appendPath(str2).build();
                    IMediaPlayer iMediaPlayer7 = em8.g;
                    if (iMediaPlayer7 != null) {
                        iMediaPlayer7.setDataSource(build);
                    }
                    IMediaPlayer iMediaPlayer8 = em8.g;
                    if (iMediaPlayer8 != null) {
                        iMediaPlayer8.setSurface(surface2);
                    }
                    IMediaPlayer iMediaPlayer9 = em8.g;
                    if (iMediaPlayer9 != null) {
                        iMediaPlayer9.prepareAsync();
                    }
                    kg8.c("GalleryPickerSurfaceController", 3, new em8.k(i3, surface2, str2, build));
                } catch (IOException e2) {
                    kg8.s("GalleryPickerSurfaceController", 3, null, new em8.m(e2), 4);
                    em8.e.setPlaybackState(em8.h, 6, (Bundle) null);
                } catch (IllegalStateException e3) {
                    kg8.s("GalleryPickerSurfaceController", 3, null, new em8.l(e3), 4);
                }
            }
        });
    }

    public final void onSurfaceDestroyed(int i2) {
        this.f.post(new Runnable(i2) { // from class: com.oplus.aiunit.vision.vl8
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:7:0x001e, code lost:
                if (r0.isPlaying() == true) goto L_0x0022;
             */
            @Override // java.lang.Runnable
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void run() {
                /*
                    r3 = this;
                    java.lang.String r0 = "this$0"
                    com.oplus.aiunit.vision.em8 r1 = com.oplus.aiunit.vision.em8.this
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    r1.c()
                    int r0 = r1.h
                    int r3 = r3.b
                    if (r0 == r3) goto L_0x0012
                    goto L_0x0047
                L_0x0012:
                    r1.b()
                    com.oplus.tblplayer.IMediaPlayer r0 = r1.g
                    if (r0 == 0) goto L_0x0021
                    boolean r0 = r0.isPlaying()
                    r2 = 1
                    if (r0 != r2) goto L_0x0021
                    goto L_0x0022
                L_0x0021:
                    r2 = 0
                L_0x0022:
                    if (r2 == 0) goto L_0x002b
                    com.oplus.tblplayer.IMediaPlayer r0 = r1.g
                    if (r0 == 0) goto L_0x002b
                    r0.stop()
                L_0x002b:
                    com.oplus.tblplayer.IMediaPlayer r0 = r1.g
                    if (r0 == 0) goto L_0x0032
                    r0.clearVideoSurface()
                L_0x0032:
                    com.oplus.tblplayer.IMediaPlayer r0 = r1.g
                    if (r0 == 0) goto L_0x0039
                    r0.reset()
                L_0x0039:
                    r0 = -1
                    r1.h = r0
                    com.oplus.aiunit.vision.em8$n r0 = new com.oplus.aiunit.vision.em8$n
                    r0.<init>(r3)
                    java.lang.String r3 = "GalleryPickerSurfaceController"
                    r1 = 3
                    com.oplus.aiunit.vision.kg8.c(r3, r1, r0)
                L_0x0047:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vl8.run():void");
            }
        });
    }
}
