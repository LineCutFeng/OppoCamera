package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x1d;
import java.io.InputStream;
import java.util.ArrayDeque;

/* compiled from: HttpGlideUrlLoader.java */
/* loaded from: classes5.dex */
public final class e1a implements w2d<b79, InputStream> {
    public static final sie<Integer> b = sie.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final x1d<b79, b79> f3505a;

    /* compiled from: HttpGlideUrlLoader.java */
    /* loaded from: classes5.dex */
    public static class a implements x2d<b79, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        public final x1d<b79, b79> f3506a = new x1d<>();

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<b79, InputStream> d(pcd pcd) {
            return new e1a(this.f3506a);
        }
    }

    public e1a(@Nullable x1d<b79, b79> x1d) {
        this.f3505a = x1d;
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.w2d$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a<InputStream> a(@NonNull b79 b79, int i, int i2, @NonNull uie uie) {
        b79 b792 = b79;
        x1d<b79, b79> x1d = this.f3505a;
        if (x1d != null) {
            x1d.a a2 = x1d.a.a(b792);
            w1d w1d = x1d.f11934a;
            Object a3 = w1d.a(a2);
            ArrayDeque arrayDeque = x1d.a.d;
            synchronized (arrayDeque) {
                arrayDeque.offer(a2);
            }
            b79 b793 = (b79) a3;
            if (b793 == null) {
                w1d.d(x1d.a.a(b792), b792);
            } else {
                b792 = b793;
            }
        }
        return new w2d.a<>(b792, new m1a(b792, ((Integer) uie.c(b)).intValue()));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final /* bridge */ /* synthetic */ boolean b(@NonNull b79 b79) {
        return true;
    }
}
