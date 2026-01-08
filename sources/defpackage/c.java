package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import com.oplus.aiunit.vision.a2a;
import com.oplus.aiunit.vision.a7a;
import com.oplus.aiunit.vision.b1d;
import com.oplus.aiunit.vision.e53;
import com.oplus.aiunit.vision.fl;
import com.oplus.aiunit.vision.o5a;
import com.oplus.aiunit.vision.oqc;
import com.oplus.aiunit.vision.r9g;
import com.oplus.aiunit.vision.z1a;
import com.oplus.gallery.standard_lib.codec.videoframe.DecoderType;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CodecAbilityImpl.kt */
/* renamed from: c  reason: default package */
/* loaded from: classes4.dex */
public final class c extends fl implements a7a {
    public final Context b;
    public final c c = this;
    public final DecoderType d = DecoderType.HARD;

    public c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.a7a
    public final void P1(e53 e53, r9g.a aVar) {
        o5a o5a;
        Intrinsics.checkNotNullParameter(e53, "captureOptions");
        Intrinsics.checkNotNullParameter(aVar, "onCaptured");
        Context context = this.b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(e53, "captureOptions");
        DecoderType decoderType = this.d;
        Intrinsics.checkNotNullParameter(decoderType, "decoderType");
        boolean areEqual = Intrinsics.areEqual(e53.c, "video/dolby-vision");
        Handler handler = e53.d;
        Uri uri = e53.b;
        if (areEqual) {
            o5a = new oqc(context, uri, handler, decoderType);
        } else {
            o5a = new b1d(context, uri, handler);
        }
        try {
            o5a.m8(e53.f3545a, aVar);
            Unit unit = Unit.INSTANCE;
            th = null;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
