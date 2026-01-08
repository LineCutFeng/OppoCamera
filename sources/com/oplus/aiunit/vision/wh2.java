package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: ByteBufferGifDecoder.java */
/* loaded from: classes5.dex */
public final class wh2 implements hxi<ByteBuffer, GifDrawable> {
    public static final a f = new a();
    public static final b g = new b();

    /* renamed from: a  reason: collision with root package name */
    public final Context f11693a;
    public final List<ImageHeaderParser> b;
    public final b c = g;
    public final a d;
    public final x09 e;

    /* compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static class a {
    }

    /* compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayDeque f11694a = new ArrayDeque(0);

        public b() {
            char[] cArr = l9n.f6675a;
        }
    }

    public wh2(Context context, ArrayList arrayList, u42 u42, k61 k61) {
        a aVar = f;
        this.f11693a = context.getApplicationContext();
        this.b = arrayList;
        this.d = aVar;
        this.e = new x09(u42, k61);
    }

    public static int d(s19 s19, int i, int i2) {
        int i3;
        int min = Math.min(s19.g / i2, s19.f / i);
        if (min == 0) {
            i3 = 0;
        } else {
            i3 = Integer.highestOneBit(min);
        }
        int max = Math.max(1, i3);
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            StringBuilder a2 = bl2.a("Downsampling GIF, sampleSize: ", max, ", target dimens: [", i, "x");
            a2.append(i2);
            a2.append("], actual dimens: [");
            a2.append(s19.f);
            a2.append("x");
            a2.append(s19.g);
            a2.append("]");
            Log.v("BufferGifDecoder", a2.toString());
        }
        return max;
    }

    @Override // com.oplus.aiunit.vision.hxi
    public final zwi<GifDrawable> a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull uie uie) {
        u19 u19;
        ByteBuffer byteBuffer2 = byteBuffer;
        b bVar = this.c;
        synchronized (bVar) {
            try {
                u19 = (u19) bVar.f11694a.poll();
                if (u19 == null) {
                    u19 = new u19();
                }
                u19.b = null;
                Arrays.fill(u19.f10612a, (byte) 0);
                u19.c = new s19();
                u19.d = 0;
                ByteBuffer asReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
                u19.b = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                u19.b.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            j19 c = c(byteBuffer2, i, i2, u19, uie);
            b bVar2 = this.c;
            synchronized (bVar2) {
                try {
                    u19.b = null;
                    u19.c = null;
                    bVar2.f11694a.offer(u19);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return c;
        } catch (Throwable th3) {
            b bVar3 = this.c;
            synchronized (bVar3) {
                try {
                    u19.b = null;
                    u19.c = null;
                    bVar3.f11694a.offer(u19);
                    throw th3;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final boolean b(@NonNull ByteBuffer byteBuffer, @NonNull uie uie) {
        ByteBuffer byteBuffer2 = byteBuffer;
        if (((Boolean) uie.c(z19.b)).booleanValue() || com.bumptech.glide.load.a.c(this.b, byteBuffer2) != ImageHeaderParser.ImageType.GIF) {
            return false;
        }
        return true;
    }

    @Nullable
    public final j19 c(ByteBuffer byteBuffer, int i, int i2, u19 u19, uie uie) {
        Bitmap.Config config;
        int i3 = wzb.b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            s19 b2 = u19.b();
            if (b2.c > 0 && b2.b == 0) {
                if (uie.c(z19.f12803a) == DecodeFormat.PREFER_RGB_565) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                int d = d(b2, i, i2);
                a aVar = this.d;
                x09 x09 = this.e;
                aVar.getClass();
                w6l w6l = new w6l(x09, b2, byteBuffer, d);
                w6l.h(config);
                w6l.d();
                Bitmap b3 = w6l.b();
                if (b3 == null) {
                    return null;
                }
                j19 j19 = new j19(new GifDrawable(new GifDrawable.a(new com.bumptech.glide.load.resource.gif.a(com.bumptech.glide.a.a(this.f11693a), w6l, i, i2, m5n.b, b3))));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + wzb.a(elapsedRealtimeNanos));
                }
                return j19;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + wzb.a(elapsedRealtimeNanos));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + wzb.a(elapsedRealtimeNanos));
            }
        }
    }
}
