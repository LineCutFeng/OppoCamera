package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.framework.abilities.hardware.audio.a;
import com.oplus.gallery.framework.abilities.hardware.audio.b;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class bd1 implements b.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f2315a;

    public /* synthetic */ bd1(a aVar) {
        this.f2315a = aVar;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.b.a
    public final void a(Intent intent) {
        String str;
        boolean z;
        IAudioVolumeController.AudioMode audioMode;
        a aVar = this.f2315a;
        aVar.getClass();
        String action = intent.getAction();
        if ("android.media.RINGER_MODE_CHANGED".equals(action)) {
            aVar.n(p7b.d(2, intent, "android.media.EXTRA_RINGER_MODE"));
            return;
        }
        IAudioVolumeController.AudioMode audioMode2 = IAudioVolumeController.AudioMode.AUDIO_MODE_INVALID;
        boolean equals = "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED".equals(action);
        CopyOnWriteArraySet<IAudioVolumeController.a> copyOnWriteArraySet = aVar.e;
        String str2 = "UNKNOWN";
        if (equals) {
            int profileConnectionState = BluetoothAdapter.getDefaultAdapter().getProfileConnectionState(2);
            if (profileConnectionState == 1 || profileConnectionState == 2 || profileConnectionState == 3 || profileConnectionState == 0) {
                if (profileConnectionState == 0) {
                    str2 = "DISCONNECTED";
                } else if (profileConnectionState == 1) {
                    str2 = "CONNECTING";
                } else if (profileConnectionState == 2) {
                    str2 = "CONNECTED";
                } else if (profileConnectionState == 3) {
                    str2 = "DISCONNECTING";
                }
                kg8.F("AudioVolumeControllerImpl", "[getAudioModeWhenBluetoothA2dp] android.bluetooth.a2dp.profile.action.CONNkECTION_STATE_CHANGED: ".concat(str2));
                if (profileConnectionState == 1 || profileConnectionState == 2) {
                    audioMode = IAudioVolumeController.AudioMode.AUDIO_MODE_BLUETOOTH;
                } else {
                    audioMode = IAudioVolumeController.AudioMode.AUDIO_MODE_SPEAKER;
                }
                audioMode2 = audioMode;
            }
            aVar.m();
            copyOnWriteArraySet.forEach(new Consumer(audioMode2) { // from class: com.oplus.aiunit.vision.fd1
                public final /* synthetic */ IAudioVolumeController.AudioMode b;

                {
                    this.b = r2;
                }

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    IAudioVolumeController.a aVar2 = (IAudioVolumeController.a) obj;
                    IAudioVolumeController.AudioState audioState = a.this.i;
                    IAudioVolumeController.AudioMode audioMode3 = this.b;
                    aVar2.c(audioState, audioMode3);
                    aVar2.d(audioMode3);
                }
            });
        }
        if ("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(action)) {
            int profileConnectionState2 = BluetoothAdapter.getDefaultAdapter().getProfileConnectionState(1);
            if (profileConnectionState2 == 1 || profileConnectionState2 == 2 || profileConnectionState2 == 3 || profileConnectionState2 == 0) {
                if (profileConnectionState2 == 0) {
                    str2 = "DISCONNECTED";
                } else if (profileConnectionState2 == 1) {
                    str2 = "CONNECTING";
                } else if (profileConnectionState2 == 2) {
                    str2 = "CONNECTED";
                } else if (profileConnectionState2 == 3) {
                    str2 = "DISCONNECTING";
                }
                kg8.F("AudioVolumeControllerImpl", "[getAudiModeFromBluetoothHeadset] android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED: ".concat(str2));
                if (profileConnectionState2 == 1 || profileConnectionState2 == 2) {
                    audioMode = IAudioVolumeController.AudioMode.AUDIO_MODE_BLUETOOTH;
                } else {
                    audioMode = IAudioVolumeController.AudioMode.AUDIO_MODE_SPEAKER;
                }
                audioMode2 = audioMode;
            }
        } else if ("android.media.AUDIO_BECOMING_NOISY".equals(action)) {
            kg8.F("AudioVolumeControllerImpl", "[updateState] android.media.AUDIO_BECOMING_NOISY");
            aVar.i = IAudioVolumeController.AudioState.AUDIO_STATE_MUTE;
            audioMode2 = IAudioVolumeController.AudioMode.AUDIO_MODE_SPEAKER;
        } else if ("android.intent.action.HEADSET_PLUG".equals(action)) {
            int d = p7b.d(-1, intent, "state");
            if (d != -1) {
                audioMode2 = IAudioVolumeController.AudioMode.AUDIO_MODE_WIRED_HEADSET;
                if (d == 0) {
                    AudioDeviceInfo[] devices = aVar.d.getDevices(2);
                    if (aVar.l(8, devices) || aVar.l(7, devices)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        audioMode2 = IAudioVolumeController.AudioMode.AUDIO_MODE_BLUETOOTH;
                    } else {
                        audioMode2 = IAudioVolumeController.AudioMode.AUDIO_MODE_SPEAKER;
                    }
                }
            }
            Locale locale = Locale.ENGLISH;
            Object[] objArr = new Object[1];
            if (d == 1) {
                str = "_IN";
            } else if (d == 0) {
                str = "_OUT";
            } else {
                str = "_UNKNOWN";
            }
            objArr[0] = str;
            kg8.F("AudioVolumeControllerImpl", String.format(locale, "[getAudioModeFromAudioManagerHeadsetPlug] android.intent.action.HEADSET_PLUG(%s)", objArr));
        } else if ("android.media.VOLUME_CHANGED_ACTION".equals(action) && p7b.d(-1, intent, "android.media.EXTRA_VOLUME_STREAM_TYPE") == 3) {
            int d2 = p7b.d(-1, intent, "android.media.EXTRA_VOLUME_STREAM_VALUE");
            IAudioVolumeController.AudioState audioState = aVar.i;
            IAudioVolumeController.AudioState audioState2 = IAudioVolumeController.AudioState.AUDIO_STATE_MUTE;
            if (audioState == audioState2 && d2 != 0) {
                copyOnWriteArraySet.forEach(new dd1());
            } else if (audioState == IAudioVolumeController.AudioState.AUDIO_STATE_NORMAL && d2 == 0) {
                copyOnWriteArraySet.forEach(new ed1());
            }
            if (d2 != 0) {
                audioState2 = IAudioVolumeController.AudioState.AUDIO_STATE_NORMAL;
            }
            aVar.i = audioState2;
            kg8.F("AudioVolumeControllerImpl", String.format(Locale.ENGLISH, "[updateState] android.media.VOLUME_CHANGED_ACTION: vol(%d)", Integer.valueOf(d2)));
        }
        aVar.m();
        copyOnWriteArraySet.forEach(new Consumer(audioMode2) { // from class: com.oplus.aiunit.vision.fd1
            public final /* synthetic */ IAudioVolumeController.AudioMode b;

            {
                this.b = r2;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                IAudioVolumeController.a aVar2 = (IAudioVolumeController.a) obj;
                IAudioVolumeController.AudioState audioState = a.this.i;
                IAudioVolumeController.AudioMode audioMode3 = this.b;
                aVar2.c(audioState, audioMode3);
                aVar2.d(audioMode3);
            }
        });
    }
}
