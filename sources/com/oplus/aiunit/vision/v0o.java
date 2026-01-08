package com.oplus.aiunit.vision;

import android.graphics.Typeface;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

/* compiled from: WatermarkTypefaceGenerator.java */
/* loaded from: classes11.dex */
public final class v0o {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f11063a;
    public static Typeface b = null;
    public static Typeface c = null;
    public static Typeface d = null;
    public static Typeface e = null;
    public static Typeface f = null;
    public static Typeface g = null;
    public static final HashMap<String, Typeface> h = new HashMap<>();
    public static boolean i;

    static {
        List<String> asList = Arrays.asList("en", "zh");
        f11063a = asList;
        i = asList.contains(Locale.getDefault().getLanguage());
    }

    public static Typeface a(String str, int i2, int i3, boolean z) {
        StringBuilder sb;
        Typeface build;
        if (z) {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(i3);
        }
        String sb2 = sb.toString();
        HashMap<String, Typeface> hashMap = h;
        Typeface typeface = hashMap.get(sb2);
        if (typeface != null) {
            m0c.f("TypefaceGenerator", new Supplier(sb2, z) { // from class: com.oplus.aiunit.vision.t0o

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f10170a;
                public final /* synthetic */ boolean b;

                {
                    this.f10170a = r1;
                    this.b = r2;
                }

                @Override // java.util.function.Supplier
                public final Object get() {
                    return "getAiMasterFontTypeFace-aiMaster, return exist typeface, key: " + this.f10170a + ", isTTC: " + this.b;
                }
            });
            return typeface;
        }
        try {
            if (z) {
                build = new Typeface.Builder(str).setTtcIndex(i2).build();
            } else {
                Typeface.Builder builder = new Typeface.Builder(str);
                build = builder.setFontVariationSettings("'wght' " + i3).build();
            }
            typeface = build;
            hashMap.put(sb2, typeface);
            m0c.f("TypefaceGenerator", new Supplier(sb2, z) { // from class: com.oplus.aiunit.vision.u0o

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f10609a;
                public final /* synthetic */ boolean b;

                {
                    this.f10609a = r1;
                    this.b = r2;
                }

                @Override // java.util.function.Supplier
                public final Object get() {
                    return "getAiMasterFontTypeFace-aiMaster, create typeface successful, key: " + this.f10609a + ", isTTC: " + this.b;
                }
            });
        } catch (Exception unused) {
            m0c.c("TypefaceGenerator", "getAiMasterFontTypeFace-aiMaster, create typeface fail");
        }
        return typeface;
    }

    public static Typeface b(boolean z) {
        Typeface typeface = c;
        if (typeface != null) {
            return typeface;
        }
        c = Typeface.DEFAULT;
        try {
            Typeface.Builder builder = new Typeface.Builder("/system/fonts/SysSans-En-Regular.ttf");
            if (z) {
                builder.setFontVariationSettings("'wght' 400");
            } else {
                builder.setFontVariationSettings("'wght' 1000");
            }
            c = builder.build();
        } catch (Exception unused) {
            m0c.c("TypefaceGenerator", "getSansEnLightTypeface, create 1000 weight sans typeface fail");
        }
        return c;
    }

    public static Typeface c() {
        Typeface typeface = b;
        if (typeface != null) {
            return typeface;
        }
        b = Typeface.DEFAULT;
        try {
            Typeface.Builder builder = new Typeface.Builder("/system/fonts/SysSans-En-Regular.ttf");
            builder.setFontVariationSettings("'wght' 700");
            b = builder.build();
            m0c.f("TypefaceGenerator", new s0o());
        } catch (Exception unused) {
            m0c.c("TypefaceGenerator", "create LonelyPlanet,/system/fonts/SysSans-En-Regular.ttf typeface fail");
        }
        return b;
    }

    public static Typeface d() {
        if (e != null && !f()) {
            return e;
        }
        e = Typeface.DEFAULT_BOLD;
        try {
            if (i) {
                Typeface.Builder builder = new Typeface.Builder("/system/fonts/SysSans-En-Regular.ttf");
                builder.setFontVariationSettings("'wght' 850");
                e = builder.build();
            }
        } catch (Exception unused) {
            m0c.c("TypefaceGenerator", "getSansEnLightTypeface, create 850 weight sans typeface fail");
        }
        return e;
    }

    public static Typeface e() {
        if (g != null && !f()) {
            return g;
        }
        g = Typeface.DEFAULT;
        try {
            if (i) {
                Typeface.Builder builder = new Typeface.Builder("/system/fonts/SysSans-Hans-Regular.ttf");
                builder.setFontVariationSettings("'wght' 700");
                g = builder.build();
            }
        } catch (Exception unused) {
            m0c.c("TypefaceGenerator", "getSansEnLightTypeface, create 700 weight sans typeface fail");
        }
        return g;
    }

    public static boolean f() {
        boolean contains = f11063a.contains(Locale.getDefault().getLanguage());
        if (i == contains) {
            return false;
        }
        i = contains;
        return true;
    }
}
