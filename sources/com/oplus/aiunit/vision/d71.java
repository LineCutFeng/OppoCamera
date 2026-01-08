package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.cobox.assets.LivePhotoAsset;
import com.oplus.gallery.cobox.assets.c;
import com.oplus.gallery.cobox.assets.e;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetFactory.kt */
/* loaded from: classes8.dex */
public final class d71 implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final u24 f3138a;

    /* compiled from: AssetFactory.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3139a;

        static {
            int[] iArr = new int[MediaType.values().length];
            try {
                iArr[MediaType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaType.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaType.LIVE_PHOTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaType.AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MediaType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f3139a = iArr;
        }
    }

    /* compiled from: AssetFactory.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ qyc $metadata;
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qyc qyc, Uri uri) {
            super(0);
            this.$metadata = qyc;
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            qyc qyc = this.$metadata;
            Uri uri = this.$uri;
            return "[buildAsset] Not supported media(mediaType=" + qyc + ".mediaType) of " + uri;
        }
    }

    public d71(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3138a = new u24(context);
    }

    public static MediaType c(qyc qyc) {
        MediaType mediaType;
        Object a2 = qyc.a("media-type");
        if (a2 instanceof MediaType) {
            mediaType = (MediaType) a2;
        } else {
            mediaType = null;
        }
        if (mediaType == null) {
            return MediaType.UNKNOWN;
        }
        return mediaType;
    }

    public final zhc a(Uri uri, Uri uri2, com.oplus.gallery.cobox.systemdependencies.asset.a aVar) {
        zhc zhc;
        u24 u24 = this.f3138a;
        if (uri2 == null || Intrinsics.areEqual(uri, uri2)) {
            qyc g5 = u24.g5(uri, aVar);
            int i = a.f3139a[c(g5).ordinal()];
            if (i == 1) {
                zhc = new e(uri, g5, aVar);
            } else if (i == 2) {
                zhc = new c(uri, g5, aVar);
            } else if (i == 3) {
                zhc = new LivePhotoAsset(uri, uri, g5, aVar);
            } else if (i == 4 || i == 5) {
                zhc = null;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            if (zhc == null) {
                u24.P6(g5);
                cj.g("AssetFactory", null, new b(g5, uri));
            }
            return zhc;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        qyc g52 = u24.g5(uri, aVar);
        if (c(g52) == MediaType.IMAGE || c(g52) == MediaType.LIVE_PHOTO) {
            linkedHashMap.putAll(lzc.c(g52));
            linkedHashMap.put("media-type", MediaType.LIVE_PHOTO);
            qyc g53 = u24.g5(uri2, aVar);
            if (c(g53) == MediaType.VIDEO) {
                linkedHashMap.put("has-video", Boolean.TRUE);
                linkedHashMap.put("live-video", g53);
                return new LivePhotoAsset(uri2, uri, lzc.b(linkedHashMap), aVar);
            }
            u24.P6(g53);
            throw new IllegalStateException("[livePhotoAsset], content[" + uri2 + "] isn`t video");
        }
        u24.P6(g52);
        throw new IllegalStateException("[livePhotoAsset], cover[" + uri + "] isn`t image, mediaType=" + c(g52));
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f3138a.close();
    }
}
