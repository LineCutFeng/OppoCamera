package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.w2d;
import java.io.InputStream;
import java.net.URL;

/* compiled from: UrlLoader.java */
/* loaded from: classes5.dex */
public final class j8n implements w2d<URL, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    public final w2d<b79, InputStream> f5805a;

    /* compiled from: UrlLoader.java */
    /* loaded from: classes5.dex */
    public static class a implements x2d<URL, InputStream> {
        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<URL, InputStream> d(pcd pcd) {
            return new j8n(pcd.b(b79.class, InputStream.class));
        }
    }

    public j8n(w2d<b79, InputStream> w2d) {
        this.f5805a = w2d;
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.w2d$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a<InputStream> a(@NonNull URL url, int i, int i2, @NonNull uie uie) {
        return this.f5805a.a(new b79(url), i, i2, uie);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final /* bridge */ /* synthetic */ boolean b(@NonNull URL url) {
        return true;
    }
}
