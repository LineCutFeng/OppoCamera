package com.oplus.gallery.standard_lib.codec.player.adapter;

import android.view.Surface;
import android.view.SurfaceView;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* compiled from: EmptyPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class a implements PlayerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public static final a f15548a = new a();

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final float b() {
        return 1.0f;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void d(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void e(AVPlayer aVPlayer) {
        Intrinsics.checkNotNullParameter(aVPlayer, "listener");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final float g() {
        return 0.0f;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final long getCurrentPosition() {
        return 0;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final long getDuration() {
        return 0;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final int getVideoHeight() {
        return 0;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final int getVideoWidth() {
        return 0;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void h(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void i(AVPlayer.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "videoSource");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final boolean isPlaying() {
        return false;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final boolean isValid() {
        return false;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void j(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final PlayerAdapter.PlayerVendor m() {
        return PlayerAdapter.PlayerVendor.EMPTY;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void setVideoEffects(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "effectKeys");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void c() {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void f() {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void pause() {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void release() {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void reset() {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void stop() {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void enableMiniView(boolean z) {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void k(long j) {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void l(LongRange longRange) {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void setLooping(boolean z) {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void a(long j, AVController.SeekType seekType) {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void n(float f, float f2) {
    }
}
