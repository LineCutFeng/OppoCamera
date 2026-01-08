package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import com.oplus.compat.utils.util.UnSupportedApiVersionException;
import com.oplus.media.OplusHeifConverter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: OplusHeifConverterNative.java */
/* loaded from: classes7.dex */
public final class ghe {

    /* renamed from: a  reason: collision with root package name */
    public static final Method f4586a;
    public static final Method b;
    public static final Method c;
    public static final Constructor<?> d;

    /* compiled from: OplusHeifConverterNative.java */
    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final byte[] f4587a;
        public final int b;
        public final int c;
        public final long d;
        public final ColorSpace e;
        public final OplusHeifConverter.HeifDecodedFrame f;

        @RequiresApi(api = 26)
        public a(OplusHeifConverter.HeifDecodedFrame heifDecodedFrame) {
            this.f = heifDecodedFrame;
            try {
                Class<?> cls = heifDecodedFrame.getClass();
                Field declaredField = cls.getDeclaredField("m_frame_width");
                declaredField.setAccessible(true);
                this.b = declaredField.getInt(heifDecodedFrame);
                Field declaredField2 = cls.getDeclaredField("m_frame_height");
                declaredField2.setAccessible(true);
                this.c = declaredField2.getInt(heifDecodedFrame);
                Field declaredField3 = cls.getDeclaredField("m_yuvdata");
                declaredField3.setAccessible(true);
                this.f4587a = (byte[]) declaredField3.get(heifDecodedFrame);
                Field declaredField4 = cls.getDeclaredField("m_buffer_id");
                declaredField4.setAccessible(true);
                this.d = declaredField4.getLong(heifDecodedFrame);
                Field declaredField5 = cls.getDeclaredField("m_buffer_id_sub");
                declaredField5.setAccessible(true);
                declaredField5.getLong(heifDecodedFrame);
                Field declaredField6 = cls.getDeclaredField("m_ColorSpace");
                declaredField6.setAccessible(true);
                this.e = (ColorSpace) declaredField6.get(heifDecodedFrame);
                Field declaredField7 = cls.getDeclaredField("m_recycled");
                declaredField7.setAccessible(true);
                declaredField7.getBoolean(heifDecodedFrame);
            } catch (Throwable th) {
                Log.e("OplusHeifConverter", "HeifDecodedFrameNative " + th);
            }
        }

        public static Object a(byte[] bArr, int i, int i2, long j) {
            try {
                return ghe.d.newInstance(bArr, Integer.valueOf(i), Integer.valueOf(i2), Long.valueOf(j));
            } catch (Throwable th) {
                throw new UnSupportedApiVersionException(th);
            }
        }
    }

    static {
        try {
            Class<?> cls = Class.forName("com.oplus.media.OplusHeifConverter$HeifDecodedFrame");
            f4586a = cls.getMethod("render", Surface.class, Boolean.TYPE);
            b = cls.getMethod("isRecycled", new Class[0]);
            c = cls.getMethod("recycle", new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            d = cls.getConstructor(byte[].class, cls2, cls2, Long.TYPE);
        } catch (Throwable th) {
            Log.e("OplusHeifConverter", "getClassAndMethod" + th);
        }
    }
}
