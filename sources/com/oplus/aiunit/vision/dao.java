package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.tblplayer.misc.MediaInfo;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvUtils.kt */
/* loaded from: classes10.dex */
public final class dao {

    /* compiled from: YuvUtils.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[getOriginalYuvFormat] get getYuvFormat fail, "));
        }
    }

    @JvmStatic
    public static final int a(FileInputStream fileInputStream) {
        Intrinsics.checkNotNullParameter(fileInputStream, "inputStream");
        ww9 ww9 = new ww9();
        ww9.a();
        long currentTimeMillis = System.currentTimeMillis();
        int e = ww9.e(fileInputStream);
        if (bi8.e0()) {
            xn.c(currentTimeMillis, be8.a("isYuvFormat inputStream result = ", e, " ,  cost time = "), "YuvUtils", null);
        }
        ww9.c();
        return e;
    }

    @JvmStatic
    public static final int b(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "filePath");
        int i = 0;
        try {
            Result.Companion companion = Result.Companion;
            FileInputStream fileInputStream = new FileInputStream(str);
            i = a(fileInputStream);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileInputStream, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.P("YuvUtils", null, new a(r4), 2);
        }
        return i;
    }

    @JvmStatic
    public static final t9o c(zw9 zw9) {
        Integer num;
        int i;
        if (zw9 == null) {
            kg8.o("YuvUtils", "getYuvData decodedFrame is null", null);
            return null;
        }
        if (bi8.e0()) {
            StringBuilder sb = new StringBuilder("getYuvData,d ecodedFrame.m_buffer_id = ");
            sb.append(zw9.a());
            sb.append(", decodedFrame.m_yuvdata.length = ");
            if (zw9.e() == null) {
                i = 0;
            } else {
                byte[] e = zw9.e();
                if (e != null) {
                    i = e.length;
                } else {
                    num = null;
                    sb.append(num);
                    sb.append(", decodedFrame.m_frame_width = ");
                    sb.append(zw9.d());
                    sb.append(", decodedFrame.m_frame_height = ");
                    sb.append(zw9.c());
                    kg8.e("YuvUtils", sb.toString(), null);
                }
            }
            num = Integer.valueOf(i);
            sb.append(num);
            sb.append(", decodedFrame.m_frame_width = ");
            sb.append(zw9.d());
            sb.append(", decodedFrame.m_frame_height = ");
            sb.append(zw9.c());
            kg8.e("YuvUtils", sb.toString(), null);
        }
        t9o t9o = new t9o(zw9);
        t9o.h = new Function1<ColorSpace, ColorSpace>(mk4.f7211a) { // from class: com.oplus.aiunit.vision.dao.b
            public final ColorSpace invoke(ColorSpace colorSpace) {
                Intrinsics.checkNotNullParameter(colorSpace, "p0");
                mk4 mk4 = mk4.f7211a;
                Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
                String name = colorSpace.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                boolean z = mk4.e;
                ColorSpace colorSpace2 = mk4.b;
                if (z) {
                    if (!mk4.f) {
                        return mk4.c;
                    }
                    if (!Intrinsics.areEqual(name, MediaInfo.RENDERER_TYPE_UNKNOWN)) {
                        return colorSpace;
                    }
                }
                return colorSpace2;
            }
        };
        return t9o;
    }

    @JvmStatic
    public static final int d(FileDescriptor fileDescriptor) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fileDescriptor");
        if (!ps7.i()) {
            return 0;
        }
        ww9 ww9 = new ww9();
        ww9.a();
        long currentTimeMillis = System.currentTimeMillis();
        int d = ww9.d(fileDescriptor);
        ww9.c();
        if (bi8.e0()) {
            xn.c(currentTimeMillis, be8.a("isYuvFormat fileDescriptor result = ", d, ", cost time = "), "YuvUtils", null);
        }
        return d;
    }
}
