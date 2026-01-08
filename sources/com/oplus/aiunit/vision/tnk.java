package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.g8b;
import com.oplus.aiunit.vision.hs6;
import com.oplus.aiunit.vision.ljk;
import com.oplus.aiunit.vision.rco;
import com.oplus.tbl.exoplayer2.decoder.OutputBuffer;
import com.oplus.tbl.exoplayer2.ext.av1.Gav1Decoder;
import com.oplus.tbl.exoplayer2.video.VideoDecoderOutputBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOPredicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class tnk implements ListenerSet.Event, ljk.d, hs6.b, OutputBuffer.Owner, g8b.a, IOPredicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f10437a;

    public /* synthetic */ tnk(Object obj) {
        this.f10437a = obj;
    }

    @Override // com.oplus.aiunit.vision.ljk.d
    public final void a(boolean z, Bitmap bitmap, yyl yyl) {
        d4i d4i = (d4i) this.f10437a;
        Intrinsics.checkNotNullParameter(d4i, "this$0");
        if (z && yyl != null) {
            d4i.c.b.f = yyl;
        }
    }

    @Override // com.oplus.aiunit.vision.hs6.b
    public final void c() {
        hs6.b bVar = ((ym6) this.f10437a).q;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$39((SimpleBasePlayer.State) this.f10437a, (Player.Listener) obj);
    }

    @Override // com.oplus.aiunit.vision.g8b.a
    public final void onClick(int i) {
        z7b z7b = (z7b) this.f10437a;
        if (i == -2) {
            if (z7b != null) {
                z7b.onClickOnlyInstallNegativeButton();
            }
            ((rco.a) ceo.f2766a).c();
        } else if (i == -1) {
            if (z7b != null) {
                z7b.onClickOnlyInstallPositiveButton();
            }
            ((rco.a) ceo.f2766a).b();
        }
    }

    @Override // com.oplus.tbl.exoplayer2.decoder.OutputBuffer.Owner
    public final void releaseOutputBuffer(OutputBuffer outputBuffer) {
        ((Gav1Decoder) this.f10437a).releaseOutputBuffer((VideoDecoderOutputBuffer) outputBuffer);
    }

    @Override // org.apache.commons.io.function.IOPredicate
    public final boolean test(Object obj) {
        return IOPredicate.s(this.f10437a, obj);
    }
}
