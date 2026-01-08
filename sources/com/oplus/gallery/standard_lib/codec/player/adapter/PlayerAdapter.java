package com.oplus.gallery.standard_lib.codec.player.adapter;

import android.view.Surface;
import android.view.SurfaceView;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.LongRange;

/* compiled from: PlayerAdapter.kt */
/* loaded from: classes10.dex */
public interface PlayerAdapter {

    /* compiled from: PlayerAdapter.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/player/adapter/PlayerAdapter$PlayerVendor;", "", "(Ljava/lang/String;I)V", "SYSTEM", "TBL", "MEDIA3", "EMPTY", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class PlayerVendor extends Enum<PlayerVendor> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PlayerVendor[] $VALUES;
        public static final PlayerVendor SYSTEM = new PlayerVendor("SYSTEM", 0);
        public static final PlayerVendor TBL = new PlayerVendor("TBL", 1);
        public static final PlayerVendor MEDIA3 = new PlayerVendor("MEDIA3", 2);
        public static final PlayerVendor EMPTY = new PlayerVendor("EMPTY", 3);

        private static final /* synthetic */ PlayerVendor[] $values() {
            return new PlayerVendor[]{SYSTEM, TBL, MEDIA3, EMPTY};
        }

        static {
            PlayerVendor[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PlayerVendor(String str, int i) {
        }

        public static EnumEntries<PlayerVendor> getEntries() {
            return $ENTRIES;
        }

        public static PlayerVendor valueOf(String str) {
            return (PlayerVendor) Enum.valueOf(PlayerVendor.class, str);
        }

        public static PlayerVendor[] values() {
            return (PlayerVendor[]) $VALUES.clone();
        }
    }

    /* compiled from: PlayerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    /* compiled from: PlayerAdapter.kt */
    /* loaded from: classes10.dex */
    public interface b {
        void e(PlayerAdapter playerAdapter, int i, int i2, String str);

        void f(PlayerAdapter playerAdapter);

        void j(PlayerAdapter playerAdapter);

        void k(PlayerAdapter playerAdapter, int i, int i2, String str);

        void m(PlayerAdapter playerAdapter);

        void n(PlayerAdapter playerAdapter);
    }

    void a(long j, AVController.SeekType seekType);

    float b();

    void c();

    void d(SurfaceView surfaceView);

    void e(AVPlayer aVPlayer);

    void enableMiniView(boolean z);

    void f();

    float g();

    long getCurrentPosition();

    long getDuration();

    int getVideoHeight();

    int getVideoWidth();

    void h(Surface surface);

    void i(AVPlayer.e eVar);

    boolean isPlaying();

    boolean isValid();

    void j(SurfaceView surfaceView);

    void k(long j);

    void l(LongRange longRange);

    PlayerVendor m();

    void n(float f, float f2);

    void pause();

    void release();

    void reset();

    void setLooping(boolean z);

    void setVideoEffects(List<String> list);

    void stop();
}
