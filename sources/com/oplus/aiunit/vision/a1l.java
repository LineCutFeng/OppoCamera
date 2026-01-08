package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SongPlayer.kt */
@SourceDebugExtension({"SMAP\nSongPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SongPlayer.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/player/SongPlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,281:1\n1#2:282\n*E\n"})
/* loaded from: classes11.dex */
public final class a1l {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1754a;
    public boolean b;
    public AVController.c d;
    public final MediaPlayer e;
    public final AudioManager g;
    public AVController.PlaybackState c = AVController.PlaybackState.IDLE;
    public final Lazy f = LazyKt.lazy(new y0l(this));

    public a1l(FragmentActivity fragmentActivity) {
        AudioManager audioManager;
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        this.f1754a = fragmentActivity;
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.oplus.aiunit.vision.v0l
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                a1l a1l = a1l.this;
                Intrinsics.checkNotNullParameter(a1l, "this$0");
                kg8.l("SongPlayer", 3, "[onError], what = " + i + " , extra = " + i2, null);
                a1l.c = AVController.PlaybackState.ERROR;
                AVController.c cVar = a1l.d;
                if (cVar == null) {
                    return true;
                }
                cVar.a(AVController.a.f15530a, i, i2, "");
                return true;
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener(mediaPlayer) { // from class: com.oplus.aiunit.vision.w0l
            public final /* synthetic */ MediaPlayer b;

            {
                this.b = r2;
            }

            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                a1l a1l = a1l.this;
                Intrinsics.checkNotNullParameter(a1l, "this$0");
                MediaPlayer mediaPlayer3 = this.b;
                Intrinsics.checkNotNullParameter(mediaPlayer3, "$this_apply");
                AVController.PlaybackState playbackState = AVController.PlaybackState.COMPLETED;
                a1l.c = playbackState;
                AVController.c cVar = a1l.d;
                if (cVar != null) {
                    cVar.b(AVController.a.f15530a, playbackState);
                }
                mediaPlayer3.seekTo(0);
            }
        });
        this.e = mediaPlayer;
        Object systemService = fragmentActivity.getSystemService("audio");
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        } else {
            audioManager = null;
        }
        this.g = audioManager;
    }

    public final float a() {
        MediaPlayer mediaPlayer = this.e;
        float currentPosition = (float) ((long) mediaPlayer.getCurrentPosition());
        long j = 0;
        if (!(!b1l.f2186a.contains(this.c))) {
            long duration = (long) mediaPlayer.getDuration();
            if (duration != -1) {
                j = duration;
            }
        }
        return currentPosition / ((float) j);
    }

    public final boolean b() {
        kg8.l("SongPlayer", 3, "[isPlaying] state= " + this.c, null);
        if (this.c == AVController.PlaybackState.STARTED) {
            return true;
        }
        return false;
    }

    public final void c() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            kg8.b("SongPlayer", 3, "[pause] state= " + this.c);
            if (this.c == AVController.PlaybackState.STARTED) {
                this.e.pause();
                AVController.PlaybackState playbackState = AVController.PlaybackState.PAUSED;
                this.c = playbackState;
                AVController.c cVar = this.d;
                if (cVar != null) {
                    cVar.b(AVController.a.f15530a, playbackState);
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            v83.f("[pause] error= ", r4, "SongPlayer", 3, null);
        }
    }

    public final void d() {
        Object obj;
        Integer num;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            if (!this.b) {
                AudioManager audioManager = this.g;
                if (audioManager != null) {
                    Object value = this.f.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    num = Integer.valueOf(audioManager.requestAudioFocus((AudioFocusRequest) value));
                } else {
                    num = null;
                }
                if (num != null) {
                    z = true;
                    if (num.intValue() == 1) {
                        this.b = z;
                    }
                }
                z = false;
                this.b = z;
            }
            kg8.b("SongPlayer", 3, "[play], hasAudioFocus= " + this.b);
            if (this.b) {
                this.e.start();
                AVController.PlaybackState playbackState = AVController.PlaybackState.STARTED;
                this.c = playbackState;
                AVController.c cVar = this.d;
                if (cVar != null) {
                    cVar.b(AVController.a.f15530a, playbackState);
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            v83.f("[play], error = ", r7, "SongPlayer", 3, null);
        }
    }

    public final void e(long j) {
        Object obj;
        Integer num;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            if (!this.b) {
                AudioManager audioManager = this.g;
                if (audioManager != null) {
                    Object value = this.f.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    num = Integer.valueOf(audioManager.requestAudioFocus((AudioFocusRequest) value));
                } else {
                    num = null;
                }
                if (num != null) {
                    z = true;
                    if (num.intValue() == 1) {
                        this.b = z;
                    }
                }
                z = false;
                this.b = z;
            }
            kg8.b("SongPlayer", 3, "[playTo], hasAudioFocus= " + this.b);
            if (this.b) {
                MediaPlayer mediaPlayer = this.e;
                mediaPlayer.seekTo((int) j);
                mediaPlayer.start();
                AVController.PlaybackState playbackState = AVController.PlaybackState.STARTED;
                this.c = playbackState;
                AVController.c cVar = this.d;
                if (cVar != null) {
                    cVar.b(AVController.a.f15530a, playbackState);
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            v83.f("[playTo], error = ", r7, "SongPlayer", 3, null);
        }
    }

    public final void f() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            this.e.prepare();
            this.c = AVController.PlaybackState.PREPARED;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            this.c = AVController.PlaybackState.ERROR;
            v83.f("[prepare], error = ", r0, "SongPlayer", 3, null);
        }
    }

    public final void g() {
        this.d = null;
        this.e.release();
        this.c = AVController.PlaybackState.END;
        AudioManager audioManager = this.g;
        if (audioManager != null) {
            Object value = this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            audioManager.abandonAudioFocusRequest((AudioFocusRequest) value);
        }
    }
}
