package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.oplus.aiunit.vision.dsd;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.EraserType;
import com.oplusos.vfxsdk.doodleengine.util.PaintInstance;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: TrackEngine.kt */
/* loaded from: classes4.dex */
public final class gmm {
    public int A;
    public int B;
    public int C;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;

    /* renamed from: a  reason: collision with root package name */
    public final String f4658a;
    public boolean b;
    public SharedPreferences c;
    public SharedPreferences.Editor d;
    public Context e;
    public long f;
    public JSONObject g;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public boolean D = true;
    public final HashMap h = new HashMap();
    public long i = System.currentTimeMillis();

    /* compiled from: TrackEngine.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4659a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[Paint.Type.values().length];
            try {
                iArr[Paint.Type.PENCIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Paint.Type.PEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Paint.Type.BALLPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Paint.Type.MARK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f4659a = iArr;
            int[] iArr2 = new int[PaintView.LassoOperation.values().length];
            try {
                iArr2[PaintView.LassoOperation.Copy.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PaintView.LassoOperation.Cut.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PaintView.LassoOperation.Paste.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PaintView.LassoOperation.Delete.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PaintView.LassoOperation.Save.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            b = iArr2;
            int[] iArr3 = new int[EraserType.values().length];
            try {
                iArr3[EraserType.PointEraser.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EraserType.LineEraser.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EraserType.ClearEraser.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            c = iArr3;
            int[] iArr4 = new int[PaintInstance.ShapeType.values().length];
            try {
                iArr4[PaintInstance.ShapeType.LINE_SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[PaintInstance.ShapeType.CIRCLE_SHAPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[PaintInstance.ShapeType.TRIANGLE_SHAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[PaintInstance.ShapeType.RECTANGLE_SHAPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[PaintInstance.ShapeType.HEART_SHAPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[PaintInstance.ShapeType.STAR_SHAPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[PaintInstance.ShapeType.CURVE_SHAPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused19) {
            }
            d = iArr4;
        }
    }

    public gmm() {
        Intrinsics.checkNotNullParameter("VERSION_5.0.18", "version");
        this.f4658a = "";
        this.f4658a = "VERSION_5.0.18";
    }

    public final void a(EraserType eraserType) {
        Intrinsics.checkNotNullParameter(eraserType, "type");
        int i = a.c[eraserType.ordinal()];
        if (i == 1) {
            this.E++;
        } else if (i == 2) {
            this.F++;
        } else if (i == 3) {
            this.G++;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0489, code lost:
        if (r9.equals(r5) == false) goto L_0x048b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x04b1, code lost:
        if (r9.equals(r5) == false) goto L_0x04b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0505, code lost:
        if (r9.equals(r10) == false) goto L_0x0507;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0531, code lost:
        if (r9.equals(r10) == false) goto L_0x0533;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0561, code lost:
        if (r9.equals(r3) == false) goto L_0x0563;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0303, code lost:
        if (r9.equals(r3) == false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x030b, code lost:
        if (r9.equals("pencil_selected_count") == false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0313, code lost:
        if (r9.equals("ballpen_selected_count") == false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x031b, code lost:
        if (r9.equals(r4) == false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0323, code lost:
        if (r9.equals(r5) == false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x032a, code lost:
        if (r9.equals(r6) == false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0331, code lost:
        if (r9.equals("lasso_copy_count") == false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0338, code lost:
        if (r9.equals("mark_selected_count") == false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x033f, code lost:
        if (r9.equals("overlay_count") == false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0346, code lost:
        if (r9.equals(r7) == false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0349, code lost:
        r30 = r10;
        r10 = r25;
        r18 = r4;
        r4 = r19;
        r19 = r28;
        r28 = r7;
        r7 = r18;
        r20 = r5;
        r5 = r22;
        r22 = r8;
        r32 = r6;
        r6 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0401, code lost:
        if (r9.equals(r7) == false) goto L_0x0403;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x041d, code lost:
        if (r9.equals(r7) == false) goto L_0x041f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x043d, code lost:
        if (r9.equals(r4) == false) goto L_0x043f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0461, code lost:
        if (r9.equals(r6) != false) goto L_0x0463;
     */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0622  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x0637  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x06a6  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x06c5  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x06cb  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x0725  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0729  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x07d9  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x07e6  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x080d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x029a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
        // Method dump skipped, instructions count: 2164
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gmm.b():void");
    }

    public final void c(int i, String str) {
        SharedPreferences sharedPreferences = this.c;
        Intrinsics.checkNotNull(sharedPreferences);
        if (sharedPreferences.contains(str)) {
            SharedPreferences sharedPreferences2 = this.c;
            Intrinsics.checkNotNull(sharedPreferences2);
            i += sharedPreferences2.getInt(str, 0);
        }
        if (i <= 0) {
            return;
        }
        if (this.b) {
            HashMap hashMap = this.h;
            if (hashMap != null) {
                String str2 = (String) hashMap.put(str, String.valueOf(i));
            }
            Log.d("PAINT:TrackEngine", "key: " + str + ", mapValue： " + i);
            return;
        }
        SharedPreferences.Editor editor = this.d;
        if (editor != null) {
            editor.putInt(str, i);
        }
    }

    public final void d(HashMap hashMap) {
        Context context = this.e;
        Intrinsics.checkNotNull(context);
        dsd dsd = new dsd(new dsd.a());
        cqe cqe = yhe.f12559a;
        yhe.a(context, dsd, m01.a(context));
        if (hashMap != null) {
            Context context2 = this.e;
            Intrinsics.checkNotNull(context2);
            hashMap.put("programid", context2.getPackageName());
        }
        Context context3 = this.e;
        Intrinsics.checkNotNull(context3);
        yhe.b(context3, "30384", IndexProtocol.CONFIG_DISPLAY, "22013", hashMap);
    }
}
