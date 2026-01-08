package com.oplus.aiunit.vision;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxAudioSinkManager.kt */
/* loaded from: classes8.dex */
public final class wc1 {

    /* renamed from: a  reason: collision with root package name */
    public final AudioTrack f11637a;
    public Thread d;
    public final rbh f;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AudioTimestamp e = new AudioTimestamp();
    public ghm g = hhm.a(0);

    /* compiled from: CoBoxAudioSinkManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Exception $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Exception exc) {
            super(0);
            this.$e = exc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lda.b("Error in write thread: ", this.$e.getMessage());
        }
    }

    public wc1(AudioTrack audioTrack) {
        Intrinsics.checkNotNullParameter(audioTrack, "audioTrack");
        this.f11637a = audioTrack;
        rbh rbh = new rbh();
        this.f = rbh;
        rbh.d(hhm.a(0));
        rbh.b();
    }

    public final void a() {
        AtomicBoolean atomicBoolean = this.c;
        if (!atomicBoolean.get()) {
            this.f.d(hhm.a(0));
            atomicBoolean.set(true);
            this.f11637a.play();
            Thread thread = new Thread(new sye(this, 3));
            thread.setName("AudioSink-WriteThread");
            thread.start();
            this.d = thread;
        }
    }

    public final void b() {
        this.c.set(false);
        AudioTrack audioTrack = this.f11637a;
        if (audioTrack.getState() == 1) {
            audioTrack.stop();
        }
        Thread thread = this.d;
        if (thread != null) {
            thread.join(1000);
        }
        this.b.clear();
    }
}
