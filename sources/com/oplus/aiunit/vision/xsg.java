package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.photoeditor.screennail.PreviewScreenNail;
import kotlin.jvm.JvmStatic;

/* compiled from: PhotoPreCheck.kt */
/* loaded from: classes10.dex */
public class xsg {
    public static final a c = new a();

    /* renamed from: a  reason: collision with root package name */
    public final wua f12252a = new wua();
    public b b;

    /* compiled from: PhotoPreCheck.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        @JvmStatic
        public static qlc a(Uri uri) {
            if (uri == null) {
                return null;
            }
            qlc g = fwb.g(uri);
            if (g != null) {
                return g;
            }
            kg8.K("PhotoPreDetect", "getMediaItem query local fail, start sync:" + uri, null);
            e01.f().c(new Uri[]{uri});
            return fwb.g(uri);
        }
    }

    /* compiled from: PhotoPreCheck.kt */
    /* loaded from: classes10.dex */
    public interface b {
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public final void c(PreviewScreenNail previewScreenNail) {
        if (previewScreenNail != null) {
            wua wua = this.f12252a;
            if (wua.c == 0 || wua.d == 0) {
                wua.c = previewScreenNail.getWidth();
                wua.d = previewScreenNail.getHeight();
            }
        }
    }

    public final void d(Uri uri) {
        if (uri == null) {
            kg8.o("PhotoPreDetect", "init uri is null.", null);
            return;
        }
        c.getClass();
        qlc a2 = a.a(uri);
        if (a2 == null) {
            kg8.o("PhotoPreDetect", "init mediaItem is null.", null);
            return;
        }
        String H = a2.H();
        wua wua = this.f12252a;
        wua.f = H;
        wua.c = a2.R();
        wua.d = a2.y();
        a2.w();
        wua.e = a2.x();
    }
}
