package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.a;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferRewinder.java */
/* loaded from: classes5.dex */
public final class yh2 implements com.bumptech.glide.load.data.a<ByteBuffer> {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f12556a;

    /* compiled from: ByteBufferRewinder.java */
    /* loaded from: classes5.dex */
    public static class a implements a.AbstractC0057a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.a.AbstractC0057a
        @NonNull
        public final Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        /* Return type fixed from 'com.bumptech.glide.load.data.a' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.bumptech.glide.load.data.a.AbstractC0057a
        @NonNull
        public final com.bumptech.glide.load.data.a<ByteBuffer> b(ByteBuffer byteBuffer) {
            return new yh2(byteBuffer);
        }
    }

    public yh2(ByteBuffer byteBuffer) {
        this.f12556a = byteBuffer;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.bumptech.glide.load.data.a
    @NonNull
    public final ByteBuffer c() {
        ByteBuffer byteBuffer = this.f12556a;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.a
    public final void b() {
    }
}
