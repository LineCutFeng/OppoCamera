package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameProviderManager.kt */
/* loaded from: classes8.dex */
public final class ib8 {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f5416a;
    public final qyc b;
    public final MediaType c;
    public final ContentType d;
    public final hb8 e;

    public ib8(Uri uri, qyc qyc, MediaType mediaType, ContentType contentType, hb8 hb8) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(hb8, "outputSpec");
        this.f5416a = uri;
        this.b = qyc;
        this.c = mediaType;
        this.d = contentType;
        this.e = hb8;
    }

    public final Uri a() {
        return this.f5416a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ib8)) {
            return false;
        }
        ib8 ib8 = (ib8) obj;
        if (Intrinsics.areEqual(this.f5416a, ib8.f5416a) && Intrinsics.areEqual(this.b, ib8.b) && this.c == ib8.c && this.d == ib8.d && Intrinsics.areEqual(this.e, ib8.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        return this.e.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f5416a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "FrameProviderParams(uri=" + this.f5416a + ", metadata=" + this.b + ", mediaType=" + this.c + ", contentType=" + this.d + ", outputSpec=" + this.e + ")";
    }
}
