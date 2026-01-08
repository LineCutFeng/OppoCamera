package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MapMediaItem.kt */
/* loaded from: classes8.dex */
public final class r7c {
    public static final String[] g = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "media_type", "tagflags", "orientation", "latitude", "longitude"};

    /* renamed from: a  reason: collision with root package name */
    public int f9309a = -1;
    public int b;
    public int c;
    public double d;
    public double e;
    public fue f;

    /* compiled from: MapMediaItem.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static r7c a(qwb qwb) {
            Intrinsics.checkNotNullParameter(qwb, "localMediaItem");
            r7c r7c = new r7c();
            if (qwb instanceof co7) {
                qwb l0 = ((co7) qwb).l0();
                if (l0 != null) {
                    r7c.f9309a = l0.z();
                    r7c.b = l0.w;
                    r7c.c = l0.q;
                    r7c.d = l0.Y;
                    r7c.e = l0.Z;
                }
            } else {
                r7c.f9309a = qwb.f;
                r7c.b = qwb.w;
                r7c.c = qwb.q;
                r7c.d = qwb.Y;
                r7c.e = qwb.Z;
            }
            fue fue = qwb.b;
            Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
            r7c.f = fue;
            return r7c;
        }
    }
}
