package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: EliminateMaskHelper.kt */
@SourceDebugExtension({"SMAP\nEliminateMaskHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateMaskHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/EliminateMaskHelperKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n1#2:211\n1864#3,3:212\n*S KotlinDebug\n*F\n+ 1 EliminateMaskHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/EliminateMaskHelperKt\n*L\n102#1:212,3\n*E\n"})
/* loaded from: classes10.dex */
public final class k17 {

    /* compiled from: EliminateMaskHelper.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6121a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6121a = iArr;
        }
    }

    public static final void a(Bitmap bitmap, u17 u17, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "source");
        Intrinsics.checkNotNullParameter(u17, "eliminatePath");
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(u17.c(bitmap.getWidth(), bitmap.getHeight()));
        paint.setColor(-1);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(false);
        paint.setDither(false);
        canvas.drawColor(0);
        Path b = b(bitmap.getWidth(), bitmap.getHeight(), u17.d);
        canvas.drawPath(b, paint);
        if (z) {
            paint.setStyle(Paint.Style.FILL);
            canvas.drawPath(b, paint);
        }
    }

    public static final Path b(int i, int i2, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "points");
        Path path = new Path();
        int i3 = 0;
        for (Object obj : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PointF pointF = (PointF) obj;
            float f = pointF.x * ((float) i);
            float f2 = pointF.y * ((float) i2);
            if (i3 == 0) {
                path.moveTo(f, f2);
            } else {
                path.lineTo(f, f2);
            }
            i3 = i4;
        }
        return path;
    }

    public static final int c(Bitmap bitmap) {
        int i;
        Intrinsics.checkNotNullParameter(bitmap, "mask");
        long currentTimeMillis = System.currentTimeMillis();
        byte[] t = a42.t(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            i = -1;
        } else {
            i = a.f6121a[config.ordinal()];
        }
        int i2 = 1;
        int i3 = 0;
        if (i != 1) {
            if (i != 2) {
                kg8.o("EliminateMaskHelper", "getMaskArea error config:" + bitmap.getConfig(), null);
                return 0;
            }
            i2 = 4;
        }
        int length = t.length - 1;
        if (i2 > 0) {
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, length, i2);
            if (progressionLastElement >= 0) {
                int i4 = 0;
                while (true) {
                    if (t[i3] != 0) {
                        i4++;
                    }
                    if (i3 == progressionLastElement) {
                        break;
                    }
                    i3 += i2;
                }
                i3 = i4;
            }
            StringBuilder sb = new StringBuilder("[getMaskArea] cost time:");
            kg8 kg8 = kg8.f6299a;
            wy5.a(currentTimeMillis, sb, "ms", "EliminateMaskHelper", null);
            return i3;
        }
        throw new IllegalArgumentException(ghc.a("Step must be positive, was: ", i2, FilenameUtils.EXTENSION_SEPARATOR));
    }

    public static final int[] d(byte[] bArr, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(bArr, "maskArray");
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            int[] iArr = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = 0;
            }
            for (byte b : bArr) {
                iArr[b] = iArr[b] + 1;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[parseMask] cost time:");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append("ms");
            kg8.e("EliminateMaskHelper", sb.toString(), null);
            obj = Result.m99constructorimpl(iArr);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            kg8.o("EliminateMaskHelper", "[parseMask] error", r9);
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            obj = new int[0];
        }
        return (int[]) obj;
    }
}
