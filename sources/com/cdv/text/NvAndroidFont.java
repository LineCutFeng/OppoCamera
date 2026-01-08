package com.cdv.text;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.LruCache;
import com.cdv.utils.NvAndroidEncryptStringUtil;
import com.oplus.aiunit.vision.jnd;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes5.dex */
public class NvAndroidFont {
    private static final String TAG = "NvAndroidFont";
    private static final boolean m_verbose = false;
    private static final boolean m_forceUseOldTypeFrace = forceUseOldTypeFrace();
    private static final Object m_typefaceMutex = new Object();
    private static final LruCache<String, Typeface> m_typefaceCache = new LruCache<>(16);
    private static final ReentrantReadWriteLock m_typefaceLock = new ReentrantReadWriteLock();

    public static TextPaint createTextPaint(Typeface typeface, float f, boolean z, int i, boolean z2, float f2, boolean z3) {
        float f3;
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setHinting(0);
            textPaint.setTypeface(typeface);
            textPaint.setTextSize(f);
            if (!z) {
                textPaint.setElegantTextHeight(true);
            }
            if (i > 500 && !typeface.isBold()) {
                textPaint.setFakeBoldText(true);
            }
            if (z2 && !typeface.isItalic()) {
                textPaint.setTextSkewX(-0.25f);
            }
            if ((!z3 || f2 == 0.0f) && (z3 || f2 == 100.0f)) {
                f3 = 0.0f;
            } else if (z3) {
                f3 = f2 / f;
            } else {
                f3 = (f2 - 100.0f) / 100.0f;
            }
            if (f3 != 0.0f) {
                textPaint.setLetterSpacing(f3);
            }
            return textPaint;
        } catch (Exception e) {
            jnd.a(e, new StringBuilder(""), TAG);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0017 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0018 A[Catch: Exception -> 0x000a, TryCatch #0 {Exception -> 0x000a, blocks: (B:4:0x0003, B:10:0x000d, B:13:0x0018, B:16:0x001d), top: B:20:0x0003 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Typeface createTypeface(java.lang.String r2, int r3, boolean r4) {
        /*
            r0 = 0
            if (r2 == 0) goto L_0x000c
            boolean r1 = r2.isEmpty()     // Catch: Exception -> 0x000a
            if (r1 == 0) goto L_0x000d
            goto L_0x000c
        L_0x000a:
            r2 = move-exception
            goto L_0x0022
        L_0x000c:
            r2 = r0
        L_0x000d:
            int r1 = getTypefaceStyle(r3, r4)     // Catch: Exception -> 0x000a
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r1)     // Catch: Exception -> 0x000a
            if (r2 != 0) goto L_0x0018
            return r0
        L_0x0018:
            boolean r1 = com.cdv.text.NvAndroidFont.m_forceUseOldTypeFrace     // Catch: Exception -> 0x000a
            if (r1 == 0) goto L_0x001d
            return r2
        L_0x001d:
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r3, r4)     // Catch: Exception -> 0x000a
            return r2
        L_0x0022:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = ""
            r3.<init>(r4)
            java.lang.String r4 = "NvAndroidFont"
            com.oplus.aiunit.vision.jnd.a(r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.text.NvAndroidFont.createTypeface(java.lang.String, int, boolean):android.graphics.Typeface");
    }

    public static Typeface createTypefaceFromFile(Context context, String str, boolean z, int i, boolean z2) {
        Typeface create;
        Typeface typeface;
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = m_typefaceLock;
            reentrantReadWriteLock.readLock().lock();
            LruCache<String, Typeface> lruCache = m_typefaceCache;
            Typeface typeface2 = lruCache.get(str);
            reentrantReadWriteLock.readLock().unlock();
            if (typeface2 == null) {
                if (str.startsWith(StoryBoardUtils.ASSETS_PATH_HEAD)) {
                    typeface = Typeface.createFromAsset(context.getAssets(), str.substring(8));
                } else {
                    typeface = Typeface.createFromFile(str);
                }
                typeface2 = typeface;
                if (typeface2 != null) {
                    reentrantReadWriteLock.writeLock().lock();
                    lruCache.put(str, typeface2);
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            if (!z) {
                return typeface2;
            }
            if (!m_forceUseOldTypeFrace) {
                return Typeface.create(typeface2, i, z2);
            }
            int typefaceStyle = getTypefaceStyle(i, z2);
            synchronized (m_typefaceMutex) {
                create = Typeface.create(typeface2, typefaceStyle);
            }
            return create;
        } catch (Exception e) {
            jnd.a(e, new StringBuilder(""), TAG);
            return null;
        }
    }

    private static boolean forceUseOldTypeFrace() {
        String str = Build.MANUFACTURER;
        if (NvAndroidEncryptStringUtil.equals(str.toUpperCase(), NvAndroidEncryptStringUtil.OPLUS_ENCODE)) {
            String str2 = Build.MODEL;
            if (!str2.equals("IN2010") && !str2.equals("A5010") && !str2.equals("A6000")) {
                return false;
            }
            return true;
        } else if (!NvAndroidEncryptStringUtil.equals(str.toUpperCase(), NvAndroidEncryptStringUtil.OP_ENCODE)) {
            return false;
        } else {
            String str3 = Build.MODEL;
            if (!str3.equals("PBCM30") && !str3.equals("PCGM00") && !str3.equals("A92s")) {
                return false;
            }
            return true;
        }
    }

    public static int getTypefaceStyle(int i, boolean z) {
        int i2;
        if (i > 500) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (z) {
            return i2 | 2;
        }
        return i2;
    }

    public static float measureCharWidth(TextPaint textPaint, char c) {
        try {
            return textPaint.measureText(new char[]{c}, 0, 1);
        } catch (Exception unused) {
            return 0.0f;
        }
    }
}
