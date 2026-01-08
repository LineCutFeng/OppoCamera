package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.bumptech.glide.load.data.a;
import com.oplus.aiunit.vision.iji;
import com.oplus.aiunit.vision.k61;
import java.io.InputStream;

/* compiled from: InputStreamRewinder.java */
/* loaded from: classes5.dex */
public final class c implements a<InputStream> {

    /* renamed from: a  reason: collision with root package name */
    public final iji f1256a;

    /* compiled from: InputStreamRewinder.java */
    /* loaded from: classes5.dex */
    public static final class a implements a.AbstractC0057a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        public final k61 f1257a;

        public a(k61 k61) {
            this.f1257a = k61;
        }

        @Override // com.bumptech.glide.load.data.a.AbstractC0057a
        @NonNull
        public final Class<InputStream> a() {
            return InputStream.class;
        }

        /* Return type fixed from 'com.bumptech.glide.load.data.a' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.bumptech.glide.load.data.a.AbstractC0057a
        @NonNull
        public final a<InputStream> b(InputStream inputStream) {
            return new c(inputStream, this.f1257a);
        }
    }

    public c(InputStream inputStream, k61 k61) {
        iji iji = new iji(inputStream, k61);
        this.f1256a = iji;
        iji.mark(BmLocated.ALIGN_LEFT_TOP);
    }

    @Override // com.bumptech.glide.load.data.a
    public final void b() {
        this.f1256a.release();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.bumptech.glide.load.data.a
    @NonNull
    public final InputStream c() {
        iji iji = this.f1256a;
        iji.reset();
        return iji;
    }
}
