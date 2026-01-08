package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.s9n;
import com.oplus.anim.parser.moshi.JsonReader;
import com.oplus.anim.parser.moshi.a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;

/* compiled from: EffectiveCompositionFactory.java */
/* loaded from: classes7.dex */
public final class sz6 {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f10151a = new HashMap();
    public static final HashSet b = new HashSet();
    public static final byte[] c = {80, 75, 3, 4};

    public static ez6<ky6> a(@Nullable String str, Callable<dz6<ky6>> callable) {
        ky6 ky6;
        if (str == null) {
            ky6 = null;
        } else {
            ky6 = kz6.b.f6555a.get(str);
        }
        if (ky6 != null) {
            return new ez6<>(new Callable() { // from class: com.oplus.aiunit.vision.pz6
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new dz6(ky6.this);
                }
            }, false);
        }
        HashMap hashMap = f10151a;
        if (str != null && hashMap.containsKey(str)) {
            return (ez6) hashMap.get(str);
        }
        ez6<ky6> ez6 = new ez6<>(callable, false);
        if (str != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ez6.b(new bz6(str, atomicBoolean) { // from class: com.oplus.aiunit.vision.qz6

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f9219a;
                public final /* synthetic */ AtomicBoolean b;

                {
                    this.f9219a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.bz6
                public final void onResult(Object obj) {
                    ky6 ky62 = (ky6) obj;
                    HashMap hashMap2 = sz6.f10151a;
                    hashMap2.remove(this.f9219a);
                    this.b.set(true);
                    if (hashMap2.size() == 0) {
                        sz6.h(true);
                    }
                }
            });
            ez6.a(new bz6(str, atomicBoolean) { // from class: com.oplus.aiunit.vision.rz6

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f9700a;
                public final /* synthetic */ AtomicBoolean b;

                {
                    this.f9700a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.bz6
                public final void onResult(Object obj) {
                    Throwable th = (Throwable) obj;
                    HashMap hashMap2 = sz6.f10151a;
                    hashMap2.remove(this.f9700a);
                    this.b.set(true);
                    if (hashMap2.size() == 0) {
                        sz6.h(true);
                    }
                }
            });
            if (!atomicBoolean.get()) {
                hashMap.put(str, ez6);
                if (hashMap.size() == 1) {
                    h(false);
                }
            }
        }
        return ez6;
    }

    @WorkerThread
    public static dz6<ky6> b(Context context, String str, @Nullable String str2) {
        try {
            if (!s9n.f(str, ".zip") && !s9n.f(str, ".lottie")) {
                return c(context.getAssets().open(str), str2);
            }
            return f(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new dz6<>(e);
        }
    }

    @WorkerThread
    public static dz6<ky6> c(InputStream inputStream, @Nullable String str) {
        try {
            BufferedSource buffer = Okio.buffer(Okio.source(inputStream));
            String[] strArr = JsonReader.e;
            return d(new a(buffer), str, true);
        } finally {
            s9n.b(inputStream);
        }
    }

    public static dz6 d(a aVar, @Nullable String str, boolean z) {
        try {
            try {
                ky6 a2 = tz6.a(aVar);
                if (str != null) {
                    kz6.b.f6555a.put(str, a2);
                }
                dz6 dz6 = new dz6(a2);
                if (z) {
                    s9n.b(aVar);
                }
                return dz6;
            } catch (Exception e) {
                dz6 dz62 = new dz6(e);
                if (z) {
                    s9n.b(aVar);
                }
                return dz62;
            }
        } catch (Throwable th) {
            if (z) {
                s9n.b(aVar);
            }
            throw th;
        }
    }

    @WorkerThread
    public static dz6<ky6> e(Context context, @RawRes int i, @Nullable String str) {
        Boolean bool;
        try {
            BufferedSource buffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i)));
            try {
                try {
                    BufferedSource peek = buffer.peek();
                    byte[] bArr = c;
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
                    l0c.f6569a.getClass();
                    bool = Boolean.FALSE;
                }
            } catch (NoSuchMethodError unused2) {
                bool = Boolean.FALSE;
            }
            if (bool.booleanValue()) {
                return f(context, new ZipInputStream(buffer.inputStream()), str);
            }
            return c(buffer.inputStream(), str);
        } catch (Resources.NotFoundException e) {
            return new dz6<>(e);
        }
    }

    @WorkerThread
    public static dz6<ky6> f(@Nullable Context context, ZipInputStream zipInputStream, @Nullable String str) {
        try {
            return g(context, zipInputStream, str);
        } finally {
            s9n.b(zipInputStream);
        }
    }

    @WorkerThread
    public static dz6<ky6> g(Context context, ZipInputStream zipInputStream, @Nullable String str) {
        vz6 vz6;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            ky6 ky6 = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    BufferedSource buffer = Okio.buffer(Okio.source(zipInputStream));
                    String[] strArr = JsonReader.e;
                    ky6 = (ky6) d(new a(buffer), null, false).f3483a;
                } else {
                    if (!name.contains(".png") && !name.contains(".webp") && !name.contains(".jpg") && !name.contains(".jpeg")) {
                        if (!name.contains(".ttf") && !name.contains(".otf")) {
                            zipInputStream.closeEntry();
                        }
                        String[] split = name.split("/");
                        String str2 = split[split.length - 1];
                        String str3 = str2.split("\\.")[0];
                        File file = new File(context.getCacheDir(), str2);
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int read = zipInputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream2.write(bArr, 0, read);
                        }
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        Typeface createFromFile = Typeface.createFromFile(file);
                        if (!file.delete()) {
                            l0c.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                        }
                        hashMap2.put(str3, createFromFile);
                        fileOutputStream.close();
                    }
                    String[] split2 = name.split("/");
                    hashMap.put(split2[split2.length - 1], BitmapFactory.decodeStream(zipInputStream));
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (ky6 == null) {
                return new dz6<>(new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                String str4 = (String) entry.getKey();
                Iterator<vz6> it = ky6.d.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        vz6 = null;
                        break;
                    }
                    vz6 = it.next();
                    if (vz6.c.equals(str4)) {
                        break;
                    }
                }
                if (vz6 != null) {
                    Bitmap bitmap = (Bitmap) entry.getValue();
                    s9n.a aVar = s9n.f9815a;
                    int width = bitmap.getWidth();
                    int i = vz6.f11496a;
                    int i2 = vz6.b;
                    if (!(width == i && bitmap.getHeight() == i2)) {
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                        bitmap.recycle();
                        bitmap = createScaledBitmap;
                    }
                    vz6.d = bitmap;
                }
            }
            for (Map.Entry entry2 : hashMap2.entrySet()) {
                boolean z = false;
                for (h48 h48 : ky6.e.values()) {
                    if (h48.f4911a.equals(entry2.getKey())) {
                        h48.d = (Typeface) entry2.getValue();
                        z = true;
                    }
                }
                if (!z) {
                    l0c.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (hashMap.isEmpty()) {
                for (Map.Entry<String, vz6> entry3 : ky6.d.entrySet()) {
                    vz6 value = entry3.getValue();
                    if (value == null) {
                        return null;
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    String str5 = value.c;
                    if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                        try {
                            byte[] decode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                            value.d = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
                        } catch (IllegalArgumentException e) {
                            l0c.c("data URL did not have correct base64 format.", e);
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, vz6> entry4 : ky6.d.entrySet()) {
                if (entry4.getValue().d == null) {
                    return new dz6<>(new IllegalStateException("There is no image for " + entry4.getValue().c));
                }
            }
            if (str != null) {
                kz6.b.f6555a.put(str, ky6);
            }
            return new dz6<>(ky6);
        } catch (IOException e2) {
            return new dz6<>(e2);
        }
    }

    public static void h(boolean z) {
        ArrayList arrayList = new ArrayList(b);
        for (int i = 0; i < arrayList.size(); i++) {
            ((fz6) arrayList.get(i)).a();
        }
    }

    public static String i(@RawRes int i, Context context) {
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
