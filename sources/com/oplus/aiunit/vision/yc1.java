package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ehm;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: AudioTarget.kt */
/* loaded from: classes8.dex */
public final class yc1 extends nn4<yc1> {
    public static final a i = new a();
    public xam g;
    public int b = Configs.AudioSampleRate.SAMPLE_RATE_44100.getSampleRage();
    public int c = Configs.AudioBitDepth.BIT_DEPTH_16.getBitDepth();
    public int d = Configs.AudioChannelLayout.CHANNEL_LAYOUT_STEREO.getCount();
    public final ConcurrentLinkedQueue e = new ConcurrentLinkedQueue();
    public ehm f = ehm.b.f3695a;
    public final a h = i;

    /* compiled from: AudioTarget.kt */
    /* loaded from: classes8.dex */
    public static final class a implements co4<yc1> {
    }

    @Override // com.oplus.aiunit.vision.nn4
    public final co4<yc1> a() {
        return this.h;
    }
}
