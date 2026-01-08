package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.p38;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.wj4;
import com.oplus.gallery.cobox.systemdependencies.playback.FrameType;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenderTarget.kt */
/* loaded from: classes8.dex */
public final class zri extends nn4<zri> {
    public static final a w = new a();
    public float b;
    public float c;
    public float d;
    public float e;
    public wj4 h;
    public asi i;
    public asi j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean p;
    public boolean q;
    public y9c r;
    public boolean u;
    public p38 f = p38.a.a(1.0f, 1.0f, 1.0f);
    public tii g = tii.b.a();
    public float n = 1.0f;
    public float o = 1.0f;
    public final ipm s = new ipm();
    public final Bundle t = new Bundle();
    public final a v = w;

    /* compiled from: RenderTarget.kt */
    @SourceDebugExtension({"SMAP\nRenderTarget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderTarget.kt\ncom/oplus/gallery/cobox/components/RenderTarget$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,170:1\n1#2:171\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements co4<zri> {
        public static boolean a(zri zri) {
            Intrinsics.checkNotNullParameter(zri, "<this>");
            if (zri.p && zri.k) {
                FrameType.a aVar = FrameType.Companion;
                FrameType b = b(zri);
                aVar.getClass();
                if (FrameType.a.a(b)) {
                    return true;
                }
            }
            return false;
        }

        public static FrameType b(zri zri) {
            Intrinsics.checkNotNullParameter(zri, "<this>");
            int i = zri.t.getInt("frame_type");
            FrameType.Companion.getClass();
            FrameType frameType = FrameType.IMAGE;
            if (i == frameType.ordinal()) {
                return frameType;
            }
            FrameType frameType2 = FrameType.VIDEO;
            if (i == frameType2.ordinal()) {
                return frameType2;
            }
            return frameType;
        }
    }

    public zri() {
        int i = p38.d;
        LinkedList linkedList = tii.d;
        Lazy<wj4> lazy = wj4.d;
        wj4 b = wj4.g.b();
        float f = ((float) 0) / 255.0f;
        b.Y0(f, f, f, f);
        this.h = b;
    }

    @Override // com.oplus.aiunit.vision.nn4
    public final co4<zri> a() {
        return this.v;
    }
}
