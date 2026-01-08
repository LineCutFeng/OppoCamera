package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import android.util.Size;
import java.io.FileInputStream;
import kotlin.Result;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GainmapDecodeHelper.kt */
/* loaded from: classes10.dex */
public final class ti8 extends Lambda implements Function0<Size> {
    final /* synthetic */ String $filePath;

    /* compiled from: GainmapDecodeHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $filePath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$filePath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q62.a(que.b, this.$filePath, new StringBuilder("decodeGainmapSize. No gainmap. skip. path="));
        }
    }

    /* compiled from: GainmapDecodeHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $filePath;
        final /* synthetic */ BitmapFactory.Options $options;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BitmapFactory.Options options, String str) {
            super(0);
            this.$options = options;
            this.$filePath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("decodeGainmapSize. decode gainmap size failed. ");
            sb.append(this.$options.outWidth);
            sb.append('x');
            sb.append(this.$options.outHeight);
            sb.append(", path=");
            return q62.a(que.b, this.$filePath, sb);
        }
    }

    /* compiled from: GainmapDecodeHelper.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "decodeGainmapSize. Failed.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ti8(String str) {
        super(0);
        this.$filePath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Size invoke() {
        String str = this.$filePath;
        try {
            Result.Companion companion = Result.Companion;
            Intrinsics.checkNotNullParameter(str, "filePath");
            long longValue = ((Number) qi8.b("findGainmapOffset#" + que.b.a(str), new ui8(str))).longValue();
            if (longValue <= 0) {
                kg8.H("GainmapDecodeHelper", 3, new a(str));
                return null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            FileInputStream fileInputStream = new FileInputStream(str);
            fileInputStream.skip(longValue);
            BitmapFactory.decodeStream(fileInputStream, null, options);
            CloseableKt.closeFinally(fileInputStream, null);
            if (options.outWidth > 0 && options.outHeight > 0) {
                return new Size(options.outWidth, options.outHeight);
            }
            kg8.s("GainmapDecodeHelper", 3, null, new b(options, str), 4);
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.m("GainmapDecodeHelper", 3, c2, c.INSTANCE);
            }
            return null;
        }
    }
}
