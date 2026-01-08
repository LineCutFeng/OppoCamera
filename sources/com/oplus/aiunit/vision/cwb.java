package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LocalMediaCacheKey.kt */
@SourceDebugExtension({"SMAP\nLocalMediaCacheKey.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalMediaCacheKey.kt\ncom/oplus/gallery/framework/abilities/caching/key/LocalMediaCacheKey\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
/* loaded from: classes9.dex */
public final class cwb extends lu2 {

    /* renamed from: a  reason: collision with root package name */
    public final fue f3020a;
    public final long b;
    public final String c;
    public final sy4 d;
    public final String e;
    public final Long f;
    public final Integer g;
    public final String h;

    public cwb(dmh dmh, sy4 sy4) {
        Intrinsics.checkNotNullParameter(dmh, "resourceKey");
        Intrinsics.checkNotNullParameter(sy4, "cropParams");
        this.f3020a = (fue) dmh.f.getValue();
        this.b = dmh.c;
        this.d = sy4;
        String str = null;
        this.c = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = t0d.g(dmh.e) ? "video/dolby-vision" : str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocalMediaCacheKey(path=");
        sb.append(this.f3020a);
        sb.append(", dateModifiedInSec=");
        sb.append(this.b);
        sb.append(", mimeType=");
        sb.append(this.c);
        sb.append(", cropParams=");
        sb.append(this.d);
        sb.append(", codecType:");
        return q15.a(sb, this.h, ')');
    }

    public cwb(swb swb, sy4 sy4) {
        Intrinsics.checkNotNullParameter(swb, "resourceKey");
        Intrinsics.checkNotNullParameter(sy4, "cropParams");
        fue fue = swb.f10117a.b;
        if (fue != null) {
            this.f3020a = fue;
            this.b = swb.b();
            this.c = swb.f();
            this.d = sy4;
            String str = null;
            this.e = null;
            this.f = null;
            qwb qwb = swb.f10117a;
            this.g = Integer.valueOf(vlc.g(qwb));
            this.h = t0d.g(jkn.a(qwb)) ? "video/dolby-vision" : str;
            return;
        }
        throw new IllegalArgumentException("Path should not be null for cacheKey created by LocalMediaResourceKey.");
    }

    public cwb(qwb qwb, sy4 sy4) {
        Intrinsics.checkNotNullParameter(qwb, MapController.ITEM_LAYER_TAG);
        Intrinsics.checkNotNullParameter(sy4, "cropParams");
        fue fue = qwb.b;
        if (fue != null) {
            this.f3020a = fue;
            this.b = qwb.p();
            this.c = qwb.H();
            this.d = sy4;
            String str = null;
            this.e = null;
            this.f = null;
            this.g = Integer.valueOf(vlc.g(qwb));
            this.h = t0d.g(jkn.a(qwb)) ? "video/dolby-vision" : str;
            return;
        }
        throw new IllegalArgumentException("Path should not be null for cacheKey created by LocalMediaItem.");
    }

    public cwb(String str, long j, long j2, int i) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.b = j;
        this.e = str;
        this.f = Long.valueOf(j2);
        this.g = Integer.valueOf(i);
        this.c = null;
        this.d = j93.f5809a;
        this.f3020a = null;
        this.h = null;
    }

    public cwb(fue fue, long j, String str, sy4 sy4) {
        String a2;
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        Intrinsics.checkNotNullParameter(sy4, "cropParams");
        this.f3020a = fue;
        this.b = j;
        this.c = str;
        this.d = sy4;
        String str2 = null;
        this.e = null;
        this.f = null;
        this.g = null;
        MediaObject f = fue.f();
        qlc qlc = f instanceof qlc ? (qlc) f : null;
        if (!(qlc == null || (a2 = jkn.a(qlc)) == null || !t0d.g(a2))) {
            str2 = "video/dolby-vision";
        }
        this.h = str2;
    }
}
