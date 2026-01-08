package com.oplus.gallery.framework.abilities.hardware.audio;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IAudioVolumeController.kt */
/* loaded from: classes9.dex */
public interface IAudioVolumeController {

    /* compiled from: IAudioVolumeController.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/audio/IAudioVolumeController$AudioMode;", "", "(Ljava/lang/String;I)V", "AUDIO_MODE_INVALID", "AUDIO_MODE_BLUETOOTH", "AUDIO_MODE_WIRED_HEADSET", "AUDIO_MODE_SPEAKER", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class AudioMode extends Enum<AudioMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AudioMode[] $VALUES;
        public static final AudioMode AUDIO_MODE_INVALID = new AudioMode("AUDIO_MODE_INVALID", 0);
        public static final AudioMode AUDIO_MODE_BLUETOOTH = new AudioMode("AUDIO_MODE_BLUETOOTH", 1);
        public static final AudioMode AUDIO_MODE_WIRED_HEADSET = new AudioMode("AUDIO_MODE_WIRED_HEADSET", 2);
        public static final AudioMode AUDIO_MODE_SPEAKER = new AudioMode("AUDIO_MODE_SPEAKER", 3);

        private static final /* synthetic */ AudioMode[] $values() {
            return new AudioMode[]{AUDIO_MODE_INVALID, AUDIO_MODE_BLUETOOTH, AUDIO_MODE_WIRED_HEADSET, AUDIO_MODE_SPEAKER};
        }

        static {
            AudioMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AudioMode(String str, int i) {
        }

        public static EnumEntries<AudioMode> getEntries() {
            return $ENTRIES;
        }

        public static AudioMode valueOf(String str) {
            return (AudioMode) Enum.valueOf(AudioMode.class, str);
        }

        public static AudioMode[] values() {
            return (AudioMode[]) $VALUES.clone();
        }
    }

    /* compiled from: IAudioVolumeController.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/audio/IAudioVolumeController$AudioState;", "", "(Ljava/lang/String;I)V", "AUDIO_STATE_MUTE", "AUDIO_STATE_NORMAL", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class AudioState extends Enum<AudioState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AudioState[] $VALUES;
        public static final AudioState AUDIO_STATE_MUTE = new AudioState("AUDIO_STATE_MUTE", 0);
        public static final AudioState AUDIO_STATE_NORMAL = new AudioState("AUDIO_STATE_NORMAL", 1);

        private static final /* synthetic */ AudioState[] $values() {
            return new AudioState[]{AUDIO_STATE_MUTE, AUDIO_STATE_NORMAL};
        }

        static {
            AudioState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AudioState(String str, int i) {
        }

        public static EnumEntries<AudioState> getEntries() {
            return $ENTRIES;
        }

        public static AudioState valueOf(String str) {
            return (AudioState) Enum.valueOf(AudioState.class, str);
        }

        public static AudioState[] values() {
            return (AudioState[]) $VALUES.clone();
        }
    }

    /* compiled from: IAudioVolumeController.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/audio/IAudioVolumeController$RingerState;", "", "", "ringerMode", "I", "getRingerMode", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "NORMAL", "VIBRATE", "SILENT", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes9.dex */
    public static final class RingerState extends Enum<RingerState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RingerState[] $VALUES;
        private static final String TAG = "RingerState";
        private final int ringerMode;
        public static final RingerState NORMAL = new RingerState("NORMAL", 0, 2);
        public static final RingerState VIBRATE = new RingerState("VIBRATE", 1, 1);
        public static final RingerState SILENT = new RingerState("SILENT", 2, 0);
        public static final a Companion = new a();

        /* compiled from: IAudioVolumeController.kt */
        /* loaded from: classes9.dex */
        public static final class a {
        }

        private static final /* synthetic */ RingerState[] $values() {
            return new RingerState[]{NORMAL, VIBRATE, SILENT};
        }

        static {
            RingerState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RingerState(String str, int i, int i2) {
            this.ringerMode = i2;
        }

        public static EnumEntries<RingerState> getEntries() {
            return $ENTRIES;
        }

        public static RingerState valueOf(String str) {
            return (RingerState) Enum.valueOf(RingerState.class, str);
        }

        public static RingerState[] values() {
            return (RingerState[]) $VALUES.clone();
        }

        public final int getRingerMode() {
            return this.ringerMode;
        }
    }

    /* compiled from: IAudioVolumeController.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a();

        void b();

        void c(AudioState audioState, AudioMode audioMode);

        void d(AudioMode audioMode);

        void e();
    }

    void a();

    void b();

    AudioState c();

    void d(boolean z);

    void e(a aVar);

    void f();

    void g();

    void h(a aVar);

    void i();

    int j();

    void k();
}
