package com.oplus.aiunit.vision;

import android.net.Uri;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickerItemInfo.kt */
/* loaded from: classes11.dex */
public final class o7h extends rqk {
    public boolean l;
    public int m;
    public long n;
    public float p;
    public int q;
    public final String o = "";
    public String r = "";

    /* compiled from: PickerItemInfo.kt */
    @SourceDebugExtension({"SMAP\nPickerItemInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerItemInfo.kt\ncom/oplus/gallery/videoeditorpage/video/business/picker/data/PickerItemInfo$Companion\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,132:1\n29#2:133\n*S KotlinDebug\n*F\n+ 1 PickerItemInfo.kt\ncom/oplus/gallery/videoeditorpage/video/business/picker/data/PickerItemInfo$Companion\n*L\n108#1:133\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a {
        public static o7h a(qlc qlc) {
            int i;
            i0d i0d;
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            if (qlc.G() == 3) {
                i = 0;
            } else {
                i = 1;
            }
            Size h = qxi.h(qlc.K(), qlc.R(), qlc.y());
            long a2 = dh6.b().a(qlc.w());
            String uri = qlc.e().toString();
            Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
            boolean r = vlc.r(qlc);
            if (r) {
                String w = qlc.w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                Intrinsics.checkNotNullParameter(w, "filePath");
                npd b = new xod(new tv7(w)).b();
                if (!(b == null || (i0d = b.h) == null)) {
                    String b2 = xpc.b(Uri.parse(uri), i0d.b, i0d.c);
                    uri = b2;
                    a2 = dh6.b().a(b2);
                }
                if (a2 == 0) {
                    a2 = ((long) qlc.s()) * ((long) 1000);
                }
            }
            o7h o7h = new o7h();
            o7h.b = uri;
            o7h.f9582a = uri;
            o7h.c = qlc.w();
            o7h.d = i;
            o7h.g = h.getWidth();
            o7h.h = h.getHeight();
            o7h.f = a2;
            o7h.k = vlc.d(qlc);
            o7h.l = r;
            o7h.i = qlc.x();
            o7h.q = qlc.K();
            o7h.r = qlc.H();
            vlc.A(qlc);
            return o7h;
        }
    }

    @Override // com.oplus.aiunit.vision.rqk
    public final String toString() {
        StringBuilder sb = new StringBuilder("PickerItemInfo{mediaType:");
        sb.append(this.d);
        sb.append(", mediaHdrType:");
        sb.append(this.k);
        sb.append(", duration:");
        sb.append(this.f);
        sb.append(", path:");
        sb.append(this.b);
        sb.append(", width:");
        sb.append(this.g);
        sb.append(", height:");
        sb.append(this.h);
        sb.append(", srcFilePath:");
        return q15.a(sb, this.f9582a, '}');
    }
}
