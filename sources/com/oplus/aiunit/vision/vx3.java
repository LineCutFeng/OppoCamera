package com.oplus.aiunit.vision;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.MediaFormat;
import com.oplus.aiunit.vision.ehm;
import com.oplus.gallery.cobox.afx.AudioFrameBuffer;
import com.oplus.tblplayer.misc.IMediaFormat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CoBoxAudioSinkManager.kt */
/* loaded from: classes8.dex */
public final class vx3 extends b16 implements xc1 {
    public final String b = "audiorendering";
    public wc1 c;
    public int d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vx3(ly3 ly3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "context");
    }

    @Override // com.oplus.aiunit.vision.xc1
    public final void C(AudioFrameBuffer audioFrameBuffer) {
        Intrinsics.checkNotNullParameter(audioFrameBuffer, "audioFrameBuffer");
        wc1 wc1 = this.c;
        if (wc1 != null) {
            Intrinsics.checkNotNullParameter(audioFrameBuffer, "audioFrameBuffer");
            wc1.b.add(audioFrameBuffer);
        }
    }

    @Override // com.oplus.aiunit.vision.xc1
    public final void N(int i, int i2) {
        if (this.d != i) {
            this.d = i;
            wc1 wc1 = this.c;
            if (wc1 != null) {
                wc1.b();
                wc1 wc12 = this.c;
                if (wc12 != null) {
                    wc12.b();
                    wc12.f11637a.release();
                }
            }
            MediaFormat mediaFormat = new MediaFormat();
            mediaFormat.setInteger(IMediaFormat.KEY_SAMPLE_RATE, i);
            mediaFormat.setInteger(IMediaFormat.KEY_CHANNEL_MASK, i2);
            Intrinsics.checkNotNullParameter(mediaFormat, "mediaFormat");
            int integer = mediaFormat.getInteger(IMediaFormat.KEY_SAMPLE_RATE, 44100);
            int integer2 = mediaFormat.getInteger(IMediaFormat.KEY_CHANNEL_MASK, 12);
            int minBufferSize = AudioTrack.getMinBufferSize(integer, integer2, 2);
            AudioAttributes build = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
            AudioTrack build2 = new AudioTrack.Builder().setAudioAttributes(build).setAudioFormat(new AudioFormat.Builder().setSampleRate(integer).setChannelMask(integer2).setEncoding(2).build()).setBufferSizeInBytes(minBufferSize).setOffloadedPlayback(false).setTransferMode(1).setEncapsulationMode(1).build();
            Intrinsics.checkNotNullExpressionValue(build2, "build(...)");
            wc1 wc13 = new wc1(build2);
            this.c = wc13;
            wc13.a();
        }
    }

    @Override // com.oplus.aiunit.vision.b16
    public final void U0() {
        wc1 wc1 = this.c;
        if (wc1 != null) {
            wc1.b();
            wc1.f11637a.release();
        }
    }

    @Override // com.oplus.aiunit.vision.xc1
    public final boolean a0() {
        wc1 wc1 = this.c;
        if (wc1 == null || wc1.b.size() >= 2) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.xc1
    public final void c0() {
        wc1 wc1 = this.c;
        if (wc1 != null) {
            wc1.b();
        }
        wc1 wc12 = this.c;
        if (wc12 != null) {
            wc12.a();
        }
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.xc1
    public final ehm getPosition() {
        int i = this.d;
        ehm.b bVar = ehm.b.f3695a;
        if (i <= 0) {
            return bVar;
        }
        wc1 wc1 = this.c;
        if (wc1 == null || !wc1.c.get()) {
            return bVar;
        }
        AudioTrack audioTrack = wc1.f11637a;
        if (audioTrack.getState() != 1) {
            return bVar;
        }
        AudioTimestamp audioTimestamp = wc1.e;
        boolean timestamp = audioTrack.getTimestamp(audioTimestamp);
        rbh rbh = wc1.f;
        if (timestamp) {
            ghm a2 = hhm.a((audioTimestamp.framePosition * ((long) 1000)) / ((long) i));
            if (Intrinsics.areEqual(wc1.g, bVar)) {
                rbh.e();
                rbh.c();
            }
            if (a2.compareTo(wc1.g) > 0) {
                wc1.g = a2;
                rbh.d(a2);
            }
        }
        return rbh.a();
    }
}
