package com.oplus.aiunit.vision;

import android.net.Uri;
import android.util.Size;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.videoedit.EditVideoData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TimelineGenerator.kt */
@SourceDebugExtension({"SMAP\nTimelineGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineGenerator.kt\ncom/oplus/gallery/videoeditorpage/video/app/TimelineGenerator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,131:1\n1#2:132\n1855#3,2:133\n*S KotlinDebug\n*F\n+ 1 TimelineGenerator.kt\ncom/oplus/gallery/videoeditorpage/video/app/TimelineGenerator\n*L\n120#1:133,2\n*E\n"})
/* loaded from: classes11.dex */
public final class ubm {
    public static o7h a(EditVideoData editVideoData) {
        qlc qlc;
        i0d i0d;
        a86.f1826a.getClass();
        Intrinsics.checkNotNullParameter(editVideoData, "editVideoData");
        String uriPath = editVideoData.getUriPath();
        long a2 = dh6.b().a(uriPath);
        MediaObject f = j45.f(Uri.parse(uriPath));
        String str = null;
        if (f instanceof qlc) {
            qlc = (qlc) f;
        } else {
            qlc = null;
        }
        if (qlc == null) {
            o7h o7h = new o7h();
            o7h.f9582a = uriPath;
            o7h.b = uriPath;
            o7h.d = editVideoData.getMediaType();
            o7h.f = a2;
            o7h.g = editVideoData.getWidth();
            o7h.h = editVideoData.getHeight();
            o7h.k = editVideoData.getMediaHdrType();
            o7h.i = editVideoData.getFileSize();
            o7h.j = editVideoData.getCodecType();
            o7h.q = editVideoData.getRotation();
            o7h.r = editVideoData.getMimeType();
            return o7h;
        }
        Size h = qxi.h(qlc.K(), qlc.R(), qlc.y());
        boolean r = vlc.r(qlc);
        if (r) {
            String w = qlc.w();
            Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
            Intrinsics.checkNotNullParameter(w, "filePath");
            npd b = new xod(new tv7(w)).b();
            if (!(b == null || (i0d = b.h) == null)) {
                uriPath = xpc.b(Uri.parse(uriPath), i0d.b, i0d.c);
                a2 = dh6.b().a(uriPath);
            }
            if (a2 == 0) {
                a2 = ((long) qlc.s()) * ((long) 1000);
            }
        }
        o7h o7h2 = new o7h();
        o7h2.l = r;
        o7h2.n = qlc.q();
        o7h2.f9582a = uriPath;
        o7h2.b = uriPath;
        o7h2.c = qlc.w();
        o7h2.d = editVideoData.getMediaType();
        o7h2.f = a2;
        o7h2.g = h.getWidth();
        o7h2.h = h.getHeight();
        o7h2.k = editVideoData.getMediaHdrType();
        o7h2.i = qlc.x();
        lxb A = vlc.A(qlc);
        if (A != null) {
            str = A.F;
        }
        o7h2.j = str;
        o7h2.q = qlc.K();
        o7h2.r = qlc.H();
        return o7h2;
    }
}
