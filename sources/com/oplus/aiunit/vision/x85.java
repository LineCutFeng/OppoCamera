package com.oplus.aiunit.vision;

import android.os.SystemClock;
import com.oplus.gallery.framework.editingability.codec.CodecType;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DecoderAllocator.kt */
/* loaded from: classes9.dex */
public final class x85<T> extends wm1<T> {
    public final aq0 b;
    public final Function2<CodecType, r64, T> c;
    public final Function2<T, Boolean, Unit> d;
    public final String e = "Codec#DecoderAllocator";

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.gallery.framework.editingability.codec.CodecType, ? super com.oplus.aiunit.vision.r64, ? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super T, ? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public x85(aq0 aq0, Function2<? super CodecType, ? super r64, ? extends T> function2, Function2<? super T, ? super Boolean, Unit> function22) {
        Intrinsics.checkNotNullParameter(aq0, "allocatingStrategy");
        Intrinsics.checkNotNullParameter(function2, PluginConfig.XML_ATTR_CREATOR);
        Intrinsics.checkNotNullParameter(function22, "recycler");
        this.b = aq0;
        this.c = function2;
        this.d = function22;
    }

    @Override // com.oplus.aiunit.vision.g3a
    public final void a(T t) {
        this.d.invoke(t, Boolean.FALSE);
        c();
    }

    @Override // com.oplus.aiunit.vision.g3a
    public final T b(r64 r64) {
        String str;
        aq0 aq0;
        boolean z;
        Intrinsics.checkNotNullParameter(r64, "codecInfo");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            int i = ((SystemClock.elapsedRealtime() - elapsedRealtime) > 3000 ? 1 : ((SystemClock.elapsedRealtime() - elapsedRealtime) == 3000 ? 0 : -1));
            str = r64.b;
            aq0 = this.b;
            if (i >= 0 || !aq0.b(str)) {
                break;
            }
            d();
        }
        if (!aq0.b(str)) {
            Lazy lazy = aq0.d;
            boolean z2 = false;
            if (r64.f9294a) {
                CodecType codecType = CodecType.HARDWARE;
                Intrinsics.checkNotNullParameter(str, "mimeType");
                Intrinsics.checkNotNullParameter(codecType, "type");
                if (codecType != CodecType.SOFTWARE && (!t0d.j(str) ? ((b74) lazy.getValue()).c >= ((b74) aq0.g.getValue()).c : aq0.a().c >= ((b74) aq0.f.getValue()).c)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    z2 = true;
                }
            }
            Function2<CodecType, r64, T> function2 = this.c;
            if (z2) {
                if (t0d.j(str)) {
                    aq0.a().c++;
                } else {
                    ((b74) lazy.getValue()).c++;
                }
                return function2.invoke(CodecType.HARDWARE, r64);
            }
            if (t0d.j(str)) {
                ((b74) aq0.c.getValue()).c++;
            } else {
                ((b74) aq0.e.getValue()).c++;
            }
            return function2.invoke(CodecType.SOFTWARE, r64);
        }
        throw new IOException("Allocate failed by decoder use up!");
    }

    @Override // com.oplus.aiunit.vision.wm1
    public final String e() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.g3a
    public final void release(T t) {
        this.d.invoke(t, Boolean.TRUE);
        c();
    }
}
