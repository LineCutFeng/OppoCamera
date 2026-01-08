package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.oplus.aiunit.vision.q9n;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;

/* compiled from: LottieCompositionFactory.java */
/* loaded from: classes.dex */
public final class a1c {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f1750a = new HashMap();
    public static final byte[] b = {80, 75, 3, 4};

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: classes.dex */
    public class a implements j1c<y0c> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f1751a;

        public a(String str) {
            this.f1751a = str;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.j1c
        public final void onResult(y0c y0c) {
            a1c.f1750a.remove(this.f1751a);
        }
    }

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: classes.dex */
    public class b implements j1c<Throwable> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f1752a;

        public b(String str) {
            this.f1752a = str;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.j1c
        public final void onResult(Throwable th) {
            a1c.f1750a.remove(this.f1752a);
        }
    }

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: classes.dex */
    public class c implements Callable<n1c<y0c>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ y0c f1753a;

        public c(y0c y0c) {
            this.f1753a = y0c;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final n1c<y0c> call() {
            return new n1c<>(this.f1753a);
        }
    }

    public static p1c<y0c> a(@Nullable String str, Callable<n1c<y0c>> callable) {
        y0c y0c;
        if (str == null) {
            y0c = null;
        } else {
            y0c = z0c.b.f12789a.get(str);
        }
        if (y0c != null) {
            return new p1c<>(new c(y0c), false);
        }
        HashMap hashMap = f1750a;
        if (str != null && hashMap.containsKey(str)) {
            return (p1c) hashMap.get(str);
        }
        p1c<y0c> p1c = new p1c<>(callable, false);
        if (str != null) {
            a aVar = new a(str);
            synchronized (p1c) {
                if (!(p1c.d == null || p1c.d.f7408a == null)) {
                    aVar.onResult(p1c.d.f7408a);
                }
                p1c.f8311a.add(aVar);
            }
            b bVar = new b(str);
            synchronized (p1c) {
                if (!(p1c.d == null || p1c.d.b == null)) {
                    bVar.onResult(p1c.d.b);
                }
                p1c.b.add(bVar);
            }
            hashMap.put(str, p1c);
        }
        return p1c;
    }

    @WorkerThread
    public static n1c<y0c> b(Context context, String str, @Nullable String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return c(context.getAssets().open(str), str2);
            }
            return f(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new n1c<>(e);
        }
    }

    @WorkerThread
    public static n1c<y0c> c(InputStream inputStream, @Nullable String str) {
        try {
            BufferedSource buffer = Okio.buffer(Okio.source(inputStream));
            String[] strArr = JsonReader.e;
            return d(new com.airbnb.lottie.parser.moshi.a(buffer), str, true);
        } finally {
            q9n.b(inputStream);
        }
    }

    public static n1c d(com.airbnb.lottie.parser.moshi.a aVar, @Nullable String str, boolean z) {
        try {
            try {
                y0c a2 = f1c.a(aVar);
                if (str != null) {
                    z0c.b.f12789a.put(str, a2);
                }
                n1c n1c = new n1c(a2);
                if (z) {
                    q9n.b(aVar);
                }
                return n1c;
            } catch (Exception e) {
                n1c n1c2 = new n1c(e);
                if (z) {
                    q9n.b(aVar);
                }
                return n1c2;
            }
        } catch (Throwable th) {
            if (z) {
                q9n.b(aVar);
            }
            throw th;
        }
    }

    @WorkerThread
    public static n1c<y0c> e(Context context, @RawRes int i, @Nullable String str) {
        Boolean bool;
        try {
            BufferedSource buffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i)));
            try {
                BufferedSource peek = buffer.peek();
                byte[] bArr = b;
                int length = bArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        peek.close();
                        bool = Boolean.TRUE;
                        break;
                    }
                    if (peek.readByte() != bArr[i2]) {
                        bool = Boolean.FALSE;
                        break;
                    }
                    i2++;
                }
            } catch (Exception unused) {
                p0c.f8300a.getClass();
                bool = Boolean.FALSE;
            }
            if (bool.booleanValue()) {
                return f(new ZipInputStream(buffer.inputStream()), str);
            }
            return c(buffer.inputStream(), str);
        } catch (Resources.NotFoundException e) {
            return new n1c<>(e);
        }
    }

    @WorkerThread
    public static n1c<y0c> f(ZipInputStream zipInputStream, @Nullable String str) {
        try {
            return g(zipInputStream, str);
        } finally {
            q9n.b(zipInputStream);
        }
    }

    @WorkerThread
    public static n1c<y0c> g(ZipInputStream zipInputStream, @Nullable String str) {
        i1c i1c;
        HashMap hashMap = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            y0c y0c = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    BufferedSource buffer = Okio.buffer(Okio.source(zipInputStream));
                    String[] strArr = JsonReader.e;
                    y0c = (y0c) d(new com.airbnb.lottie.parser.moshi.a(buffer), null, false).f7408a;
                } else {
                    if (!name.contains(".png") && !name.contains(".webp")) {
                        zipInputStream.closeEntry();
                    }
                    String[] split = name.split("/");
                    hashMap.put(split[split.length - 1], BitmapFactory.decodeStream(zipInputStream));
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (y0c == null) {
                return new n1c<>(new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                Iterator<i1c> it = y0c.d.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i1c = null;
                        break;
                    }
                    i1c = it.next();
                    if (i1c.c.equals(str2)) {
                        break;
                    }
                }
                if (i1c != null) {
                    Bitmap bitmap = (Bitmap) entry.getValue();
                    q9n.a aVar = q9n.f8881a;
                    int width = bitmap.getWidth();
                    int i = i1c.f5319a;
                    int i2 = i1c.b;
                    if (!(width == i && bitmap.getHeight() == i2)) {
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                        bitmap.recycle();
                        bitmap = createScaledBitmap;
                    }
                    i1c.d = bitmap;
                }
            }
            for (Map.Entry<String, i1c> entry2 : y0c.d.entrySet()) {
                if (entry2.getValue().d == null) {
                    return new n1c<>(new IllegalStateException("There is no image for " + entry2.getValue().c));
                }
            }
            if (str != null) {
                z0c.b.f12789a.put(str, y0c);
            }
            return new n1c<>(y0c);
        } catch (IOException e) {
            return new n1c<>(e);
        }
    }

    public static String h(@RawRes int i, Context context) {
        boolean z;
        String str;
        StringBuilder sb = new StringBuilder("rawRes");
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "_night_";
        } else {
            str = "_day_";
        }
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }
}
