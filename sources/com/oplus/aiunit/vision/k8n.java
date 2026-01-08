package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.vision.w2d;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: UrlUriLoader.java */
/* loaded from: classes5.dex */
public final class k8n<Data> implements w2d<Uri, Data> {
    public static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList(ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS)));

    /* renamed from: a  reason: collision with root package name */
    public final w2d<b79, Data> f6226a;

    /* compiled from: UrlUriLoader.java */
    /* loaded from: classes5.dex */
    public static class a implements x2d<Uri, InputStream> {
        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Uri, InputStream> d(pcd pcd) {
            return new k8n(pcd.b(b79.class, InputStream.class));
        }
    }

    public k8n(w2d<b79, Data> w2d) {
        this.f6226a = w2d;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a a(@NonNull Uri uri, int i, int i2, @NonNull uie uie) {
        return this.f6226a.a(new b79(uri.toString()), i, i2, uie);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final boolean b(@NonNull Uri uri) {
        return b.contains(uri.getScheme());
    }
}
