package com.oplus.gallery.standard_lib.codec.player.adapter;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.ParcelFileDescriptor;
import android.view.Surface;
import android.view.SurfaceView;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.ut7;
import com.oplus.aiunit.vision.yce;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter;
import java.io.FileDescriptor;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.LongRange;

/* compiled from: PlatformPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class b implements PlayerAdapter, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnBufferingUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final MediaPlayer f15549a;
    public PlayerAdapter.b b;
    public boolean c;

    /* compiled from: PlatformPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AVPlayer.f $videoDescriptor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AVPlayer.f fVar) {
            super(0);
            this.$videoDescriptor = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setDataSourceForMix] offset:" + ((AVPlayer.f.a) this.$videoDescriptor).b + ", length:" + ((AVPlayer.f.a) this.$videoDescriptor).c;
        }
    }

    /* compiled from: PlatformPlayerWrapper.kt */
    /* renamed from: com.oplus.gallery.standard_lib.codec.player.adapter.b$b  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C1018b extends Lambda implements Function0 {
        public static final C1018b INSTANCE = new C1018b();

        public C1018b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            throw new IllegalArgumentException("Invalid resource, ParcelFileDescriptor is null");
        }
    }

    /* compiled from: PlatformPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;
        final /* synthetic */ AVPlayer.e $videoSource;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AVPlayer.e eVar, Throwable th) {
            super(0);
            this.$videoSource = eVar;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[setDataSource] videoSourceDescriptor ");
            sb.append(this.$videoSource.g);
            sb.append(" err: ");
            return hb5.b(this.$it, sb);
        }
    }

    public b() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f15549a = mediaPlayer;
        mediaPlayer.setOnPreparedListener(this);
        mediaPlayer.setOnErrorListener(this);
        mediaPlayer.setOnCompletionListener(this);
        mediaPlayer.setOnSeekCompleteListener(this);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void a(long j, AVController.SeekType seekType) {
        MediaPlayer mediaPlayer = this.f15549a;
        if (seekType == AVController.SeekType.DISABLE_PREVIEW) {
            kg8.F("PlatformPlayerWrapper", "seekTo, mediaPlayer ignores the disable preview behavior at the end");
            return;
        }
        try {
            mediaPlayer.seekTo(j, 3);
        } catch (Exception e) {
            mq1.b("seekTo with SEEK_CLOSEST_SYNC error ", e, "PlatformPlayerWrapper", null);
            mediaPlayer.seekTo(j, 3);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final float b() {
        return 1.0f;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void c() {
        MediaPlayer mediaPlayer = this.f15549a;
        mediaPlayer.setSurface(null);
        mediaPlayer.setDisplay(null);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void d(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        c();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void e(AVPlayer aVPlayer) {
        Intrinsics.checkNotNullParameter(aVPlayer, "listener");
        this.b = aVPlayer;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final float g() {
        return 0.0f;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final long getCurrentPosition() {
        return (long) this.f15549a.getCurrentPosition();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final long getDuration() {
        return (long) this.f15549a.getDuration();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final int getVideoHeight() {
        return this.f15549a.getVideoHeight();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final int getVideoWidth() {
        return this.f15549a.getVideoWidth();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void h(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.f15549a.setSurface(surface);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void i(AVPlayer.e eVar) {
        Object obj;
        Object obj2;
        Boolean bool;
        Intrinsics.checkNotNullParameter(eVar, "videoSource");
        try {
            Result.Companion companion = Result.Companion;
            AVPlayer.f fVar = eVar.g;
            boolean areEqual = Intrinsics.areEqual(fVar, AVPlayer.f.b.f15538a);
            MediaPlayer mediaPlayer = this.f15549a;
            boolean z = false;
            String str = eVar.c;
            if (areEqual) {
                if (str.length() == 0) {
                    z = true;
                }
                if (!z) {
                    mediaPlayer.setDataSource(str);
                    obj2 = Unit.INSTANCE;
                } else {
                    throw new IllegalArgumentException("invalid path is empty string");
                }
            } else if (fVar instanceof AVPlayer.f.a) {
                yce.a aVar = new yce.a();
                aVar.c = Boolean.TRUE;
                aVar.b = 0;
                aVar.d = eVar.b;
                aVar.a(str);
                yce yce = new yce(aVar);
                AVPlayer.f fVar2 = eVar.g;
                ut7 j = ut7.j();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                ParcelFileDescriptor b = j.b(context, yce);
                if (b != null) {
                    if (b.getFileDescriptor() != null && b.getFileDescriptor().valid() && ((AVPlayer.f.a) fVar2).c > 0) {
                        kg8.i("PlatformPlayerWrapper", new a(fVar2), 2);
                        mediaPlayer.setDataSource(b.getFileDescriptor(), ((AVPlayer.f.a) fVar2).b, ((AVPlayer.f.a) fVar2).c);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(b, null);
                        obj2 = Unit.INSTANCE;
                    }
                    StringBuilder sb = new StringBuilder("Invalid resource, fileDescriptor = ");
                    sb.append(b.getFileDescriptor());
                    sb.append(" , isFileDescriptorValid = ");
                    FileDescriptor fileDescriptor = b.getFileDescriptor();
                    if (fileDescriptor != null) {
                        bool = Boolean.valueOf(fileDescriptor.valid());
                    } else {
                        bool = null;
                    }
                    sb.append(bool);
                    sb.append(", length = ");
                    sb.append(((AVPlayer.f.a) fVar2).c);
                    sb.append('}');
                    throw new IllegalArgumentException(sb.toString());
                }
                obj2 = C1018b.INSTANCE;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            obj = Result.m99constructorimpl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.u("PlatformPlayerWrapper", null, new c(eVar, r4), 2);
        }
        this.c = Result.m106isSuccessimpl(obj);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final boolean isPlaying() {
        return this.f15549a.isPlaying();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final boolean isValid() {
        return this.c;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void j(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Surface surface = surfaceView.getHolder().getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        h(surface);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void k(long j) {
        this.f15549a.prepareAsync();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void l(LongRange longRange) {
        this.f15549a.start();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final PlayerAdapter.PlayerVendor m() {
        return PlayerAdapter.PlayerVendor.SYSTEM;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void n(float f, float f2) {
        this.f15549a.setVolume(f, f2);
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        PlayerAdapter.b bVar = this.b;
        if (bVar != null) {
            bVar.m(this);
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        PlayerAdapter.b bVar = this.b;
        if (bVar != null) {
            bVar.f(this);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        PlayerAdapter.b bVar = this.b;
        if (bVar == null) {
            return true;
        }
        bVar.k(this, i, i2, "null");
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        PlayerAdapter.b bVar = this.b;
        if (bVar != null) {
            bVar.j(this);
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        PlayerAdapter.b bVar = this.b;
        if (bVar != null) {
            bVar.n(this);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void pause() {
        this.f15549a.pause();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void release() {
        this.f15549a.release();
        this.b = null;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void reset() {
        this.f15549a.reset();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void setLooping(boolean z) {
        this.f15549a.setLooping(z);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void setVideoEffects(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "effectKeys");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void stop() {
        this.f15549a.stop();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void f() {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void enableMiniView(boolean z) {
    }
}
