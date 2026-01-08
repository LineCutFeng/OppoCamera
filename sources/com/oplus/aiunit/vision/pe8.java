package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import androidx.graphics.opengl.QuadTextureRenderer;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import com.oplus.gallery.photoeditor.gl.texure.AnimationGradientTexture;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GLES20Canvas.java */
/* loaded from: classes10.dex */
public class pe8 implements GLCanvas {
    public static final float[] S = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f};
    public static final float[] T = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    public int D;
    public int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public int K;
    public final ArrayList<kja> L;
    public final int N;
    public final c[] P;
    public final int Q;
    public final int R;
    public int b;
    public int c;
    public final c[] g;
    public final c[] h;
    public final c[] i;
    public final c[] j;
    public final c[] k;
    public final c[] l;
    public final RectF s;
    public final float[] t;

    /* renamed from: a  reason: collision with root package name */
    public final float[] f8465a = new float[16];
    public int d = 0;
    public boolean e = true;
    public float[] f = new float[128];
    public final a3b m = new a3b();
    public final a3b n = new a3b();
    public final float[] o = new float[32];
    public final float[] p = new float[4];
    public final RectF q = new RectF();
    public final RectF r = new RectF();
    public final int[] u = new int[1];
    public final float[] v = new float[4];
    public final qe8 w = new qe8();
    public final int[] x = new int[1];
    public float[] y = new float[8];
    public float[] z = new float[32];
    public final a3b A = new a3b();
    public int B = 0;
    public int C = 0;
    public final LinkedList M = new LinkedList();
    public final FloatBuffer O = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asFloatBuffer().put(T);

    /* compiled from: GLES20Canvas.java */
    /* loaded from: classes10.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8466a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f8466a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8466a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8466a[Bitmap.Config.RGBA_F16.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8466a[Bitmap.Config.RGBA_1010102.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: GLES20Canvas.java */
    /* loaded from: classes10.dex */
    public static class b extends c {
        @Override // com.oplus.aiunit.vision.pe8.c
        public final void a(int i) {
            this.f8467a = GLES20.glGetAttribLocation(i, this.b);
            pe8.q();
        }
    }

    /* compiled from: GLES20Canvas.java */
    /* loaded from: classes10.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        public int f8467a;
        public final String b;

        public c(String str) {
            this.b = str;
        }

        public abstract void a(int i);
    }

    /* compiled from: GLES20Canvas.java */
    /* loaded from: classes10.dex */
    public static class d extends c {
        @Override // com.oplus.aiunit.vision.pe8.c
        public final void a(int i) {
            this.f8467a = GLES20.glGetUniformLocation(i, this.b);
            pe8.q();
        }
    }

    public pe8() {
        c[] cVarArr = {new b(QuadTextureRenderer.aPosition), new d("uMatrix"), new d("uColor")};
        this.g = cVarArr;
        c[] cVarArr2 = {new b(QuadTextureRenderer.aPosition), new d("uMatrix"), new d("uTextureMatrix"), new d("uTextureSampler"), new d("uAlpha"), new d("uCoverColor"), new d("uChangeColor")};
        this.h = cVarArr2;
        c[] cVarArr3 = {new b(QuadTextureRenderer.aPosition), new d("uMatrix"), new d("uTextureMatrix"), new d("uTextureSampler"), new d("uAlpha")};
        this.i = cVarArr3;
        c[] cVarArr4 = {new b(QuadTextureRenderer.aPosition), new d("uMatrix"), new b("aTextureCoordinate"), new d("uTextureSampler"), new d("uAlpha")};
        this.j = cVarArr4;
        c[] cVarArr5 = {new b(QuadTextureRenderer.aPosition), new d("uMatrix"), new d("uTextureMatrix"), new d("uTextureSampler"), new d("uAlpha"), new d("inputImageTexture2")};
        c[] cVarArr6 = {new b(QuadTextureRenderer.aPosition), new d("uMatrix"), new d("uTextureMatrix"), new d("uAlpha"), new d("uForegroundType"), new d("uForegroundStartColor"), new d("uForegroundEndColor"), new d("uForegroundPosition"), new d("uBackgroundType"), new d("uBackgroundStartColor"), new d("uBackgroundEndColor"), new d("uBackgroundPosition"), new d("uColorChangeProgress")};
        this.k = cVarArr6;
        c[] cVarArr7 = {new b(QuadTextureRenderer.aPosition), new d("uMatrix"), new d("uTextureMatrix"), new d("uTextureSampler"), new d("uAlpha"), new d("uCoverColor"), new d("uPoints")};
        this.l = cVarArr7;
        RectF rectF = new RectF();
        this.s = rectF;
        float[] fArr = new float[16];
        this.t = fArr;
        ArrayList<kja> arrayList = new ArrayList<>();
        this.L = arrayList;
        c[] cVarArr8 = {new b(QuadTextureRenderer.aPosition), new b("aTextureCoordinate"), new d("uMatrix"), new d("uTextureDest"), new d("uTextureSrc")};
        this.P = cVarArr8;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(this.f, this.d);
        rectF.set(0.0f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE);
        this.y[this.B] = 1.0f;
        arrayList.add(null);
        float[] fArr2 = S;
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer.put(fArr2, 0, 20).position(0);
        this.J = d0(asFloatBuffer);
        int Q = Q(35633, "uniform mat4 uMatrix;\nattribute vec2 aPosition;\nvoid main() {\n  vec4 pos = vec4(aPosition, 0.0, 1.0);\n  gl_Position = uMatrix * pos;\n}\n");
        int Q2 = Q(35633, "uniform mat4 uMatrix;\nuniform mat4 uTextureMatrix;\nattribute vec2 aPosition;\nvarying vec2 vTextureCoord;\nvoid main() {\n  vec4 pos = vec4(aPosition, 0.0, 1.0);\n  gl_Position = uMatrix * pos;\n  vTextureCoord = (uTextureMatrix * pos).xy;\n}\n");
        int Q3 = Q(35633, "uniform mat4 uMatrix;\nattribute vec2 aPosition;\nattribute vec2 aTextureCoordinate;\nvarying vec2 vTextureCoord;\nvoid main() {\n  vec4 pos = vec4(aPosition, 0.0, 1.0);\n  gl_Position = uMatrix * pos;\n  vTextureCoord = aTextureCoordinate;\n}\n");
        int Q4 = Q(35632, "precision mediump float;\nuniform vec4 uColor;\nvoid main() {\n  gl_FragColor = uColor;\n}\n");
        int Q5 = Q(35632, "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform float uAlpha;\nuniform int uChangeColor;\nuniform sampler2D uTextureSampler;\nuniform vec4 uCoverColor;\nvoid main() {\n  gl_FragColor = texture2D(uTextureSampler, vTextureCoord);\n  gl_FragColor *= uAlpha;\n  vec4 coverColor = uCoverColor;\n  if (uChangeColor == 1) {\n    gl_FragColor = coverColor * gl_FragColor.a;\n  } else {\n        if (coverColor.a > 0.0) {\n            gl_FragColor.rgb = (gl_FragColor.rgb * (1.0 - coverColor.a) + coverColor.rgb)*(coverColor.a + gl_FragColor.a * (1.0 - coverColor.a));\n        }\n  }}\n");
        int Q6 = Q(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform float uAlpha;\nuniform samplerExternalOES uTextureSampler;\nvoid main() {\n  gl_FragColor = texture2D(uTextureSampler, vTextureCoord);\n  gl_FragColor *= uAlpha;\n}\n");
        int Q7 = Q(35632, "#extension GL_OES_EGL_image_external : require\nvarying mediump vec2 vTextureCoord;\nuniform mediump float uAlpha; \nuniform samplerExternalOES uTextureSampler;\nuniform sampler2D inputImageTexture2;\n \n void main()\n {\n     highp vec4 textureColor = texture2D(uTextureSampler, vTextureCoord);\n     \n     if(textureColor.b < 0.0) { textureColor.b = 0.0; } \n     if(textureColor.b > 1.0) { textureColor.b = 1.0; } \n     highp float blueColor = textureColor.b * 63.0;\n     \n     highp vec2 quad1;\n     quad1.y = floor(floor(blueColor) / 8.0);\n     quad1.x = floor(blueColor) - (quad1.y * 8.0);\n     \n     highp vec2 quad2;\n     quad2.y = floor(ceil(blueColor) / 8.0);\n     quad2.x = ceil(blueColor) - (quad2.y * 8.0);\n     \n     if(textureColor.r < 0.0) { textureColor.r = 0.0; } \n     if(textureColor.r > 1.0) { textureColor.r = 1.0; } \n     if(textureColor.g < 0.0) { textureColor.g = 0.0; } \n     if(textureColor.g > 1.0) { textureColor.g = 1.0; } \n     \n     highp vec2 texPos1;\n     texPos1.x = (quad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPos1.y = (quad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n     \n     highp vec2 texPos2;\n     texPos2.x = (quad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPos2.y = (quad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n     \n     lowp vec4 newColor1 = texture2D(inputImageTexture2, texPos1);\n     lowp vec4 newColor2 = texture2D(inputImageTexture2, texPos2);\n     \n     lowp vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n     gl_FragColor = mix(textureColor, vec4(newColor.rgb, textureColor.w), 1.0);\n  gl_FragColor *= uAlpha;\n }");
        int Q8 = Q(35633, "\nprecision highp float;\n\nattribute vec2 aPosition;\nuniform mat4 uMatrix;\nuniform mat4 uTextureMatrix;\nuniform vec4 uForegroundPosition;\nuniform vec4 uBackgroundPosition;\n\nvarying vec2 vTextureCoord;\nvarying float vForegroundVectorSize;\nvarying float vBackgroundVectorSize;\n\nfloat calculateVectorSize(vec4 position) {\n    float dx = position.z - position.x;\n    float dy = position.w - position.y;\n    return sqrt(dx * dx + dy * dy);\n}\n\nvoid main() {\n    vec4 pos = vec4(aPosition, 0.0, 1.0);\n    gl_Position = uMatrix * pos;\n    vTextureCoord = (uTextureMatrix * pos).xy;\n    vForegroundVectorSize = calculateVectorSize(uForegroundPosition);\n    vBackgroundVectorSize = calculateVectorSize(uBackgroundPosition);\n}\n");
        int Q9 = Q(35632, "\nprecision highp float;\n\nuniform float uAlpha; \nuniform int uForegroundType;\nuniform vec4 uForegroundStartColor;\nuniform vec4 uForegroundEndColor;\nuniform vec4 uForegroundPosition;\n\nuniform int uBackgroundType;\nuniform vec4 uBackgroundStartColor;\nuniform vec4 uBackgroundEndColor;\nuniform vec4 uBackgroundPosition;\n\nuniform float uColorChangeProgress;\n\nvarying vec2 vTextureCoord;\nvarying float vForegroundVectorSize;\nvarying float vBackgroundVectorSize;\n\nvec4 linearGradient(vec4 position, float vectorSize, vec4 startColor, vec4 endColor) {\n    float disF = (vTextureCoord.x - position.x) * (position.z -position.x) + (vTextureCoord.y - position.y) * (position.w -position.y);\n    return mix(startColor, endColor, min(vectorSize, disF / vectorSize) / vectorSize);\n}\n\nvec4 circularGradient(vec4 position, float vectorSize, vec4 startColor, vec4 endColor) {\n    float difX = vTextureCoord.x - position.x;\n    float difY = vTextureCoord.y - position.y;\n    float disF = sqrt(difX * difX + difY * difY);\n    return mix(startColor, endColor, min(vectorSize, disF) / vectorSize);\n}\n\nvec4 chooseType(int type, vec4 position, float vectorSize, vec4 startColor, vec4 endColor){\n    if (type == 1) {\n        return linearGradient(position, vectorSize, startColor, endColor);\n    } else if (type == 2) {\n        return circularGradient(position, vectorSize, startColor, endColor);\n    } else {\n        return startColor;\n    }\n}\n\nvoid main() {\n    vec4 foregroundColor = chooseType(uForegroundType, uForegroundPosition, vForegroundVectorSize, uForegroundStartColor, uForegroundEndColor);\n    vec4 backgroundColor = chooseType(uBackgroundType, uBackgroundPosition, vBackgroundVectorSize, uBackgroundStartColor, uBackgroundEndColor);\n    \n    gl_FragColor = mix(backgroundColor, foregroundColor, uColorChangeProgress);\n    gl_FragColor *= uAlpha ;\n}\n");
        int Q10 = Q(35632, "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform float uAlpha;\nuniform sampler2D uTextureSampler;\nuniform vec4 uCoverColor;\nuniform mat4 uPoints;\n\nfloat multiply(vec2 p0,vec2 p1,vec2 p2){\n return ((p1.x - p0.x) * (p2.y - p0.y) - (p2.x - p0.x) * (p1.y - p0.y));\n}\n\nbool isContain() {\n    vec2 p0 = vec2(vTextureCoord.x, vTextureCoord.y);\n    vec2 pLT = vec2(uPoints[0][0], uPoints[0][1]);\n    vec2 pLB = vec2(uPoints[1][0], uPoints[1][1]);\n    vec2 pRB = vec2(uPoints[2][0], uPoints[2][1]);\n    vec2 pRT = vec2(uPoints[3][0], uPoints[3][1]);\n    float bT = multiply(pLT, p0, pLB);\n    float bL = multiply(pLB, p0, pRB);\n    float bR = multiply(pRB, p0, pRT);\n    float bB = multiply(pRT, p0, pLT);\n    return ((bT<0.0) && (bL<0.0) && (bR<0.0) && (bB<0.0)) || ((bT>0.0) && (bL>0.0) && (bR>0.0) && (bB>0.0));\n}\n\nvoid main() {\n  gl_FragColor = texture2D(uTextureSampler , vTextureCoord);\n  vec4 coverColor = uCoverColor;\n  if (!isContain()) {\n       gl_FragColor = coverColor ;\n  }\n  gl_FragColor *= uAlpha;\n}\n");
        this.F = p(Q, Q4, cVarArr);
        this.G = p(Q2, Q5, cVarArr2);
        this.H = p(Q2, Q6, cVarArr3);
        this.I = p(Q3, Q5, cVarArr4);
        p(Q2, Q7, cVarArr5);
        this.Q = p(Q8, Q9, cVarArr6);
        this.R = p(Q2, Q10, cVarArr7);
        GLES20.glBlendFunc(1, 771);
        GLES20.glEnable(3089);
        q();
        int Q11 = Q(35633, "precision highp float;\nattribute vec3  aPosition;\nattribute vec2  aTextureCoordinate;\nuniform   mat4  uMatrix;\nvarying   vec2  vTextureCoord;\nvoid main(void) {\n    gl_Position   = uMatrix * vec4(aPosition, 1.0);\n    vTextureCoord = aTextureCoordinate;\n}\n");
        this.N = p(Q11, Q(35632, "precision highp float;\nuniform   sampler2D uTextureDest;\nuniform   sampler2D uTextureSrc;\nvarying   vec2      vTextureCoord;\nvoid main(void) {\n    vec2 transformedCoord = vec2(vTextureCoord.x, 1.0 - vTextureCoord.y);\n    vec4 textureColorDest = texture2D(uTextureDest, transformedCoord);\n    vec4 textureColorSrc  = texture2D(uTextureSrc, transformedCoord);\n    gl_FragColor = textureColorSrc.rgba + (1.0 - textureColorSrc.a) * textureColorDest.rgba;\n}\n"), cVarArr8);
        p(Q11, Q(35632, "precision highp float;\nuniform   sampler2D uTextureDest;\nuniform   sampler2D uTextureSrc;\nvarying   vec2      vTextureCoord;\nconst float THRESHOLD = 0.01;\nvec4 reverseColor(vec4 destColor, vec4 srcColor) { \n    float newA = destColor.a;\n    float newR = destColor.r;\n    float newG = destColor.g;\n    float newB = destColor.b;\n    if ((abs(destColor.r - srcColor.r) < THRESHOLD)            && (abs(destColor.g - srcColor.g) < THRESHOLD)            && (abs(destColor.b - srcColor.b) < THRESHOLD)) { \n        newA = 0.0;\n        newR = 0.0;\n        newG = 0.0;\n        newB = 0.0;\n    } \n    return vec4(newR, newG, newB, newA);\n}\nvoid main(void) {\n    vec4 textureColorDest = texture2D(uTextureDest, vTextureCoord);\n    vec4 textureColorSrc  = texture2D(uTextureSrc, vTextureCoord);\n    vec4 outputColor = reverseColor(textureColorDest, textureColorSrc);\n    gl_FragColor = outputColor;\n}\n"), cVarArr8);
    }

    public static void J(boolean z) {
        if (z) {
            GLES20.glEnable(3042);
        } else {
            GLES20.glDisable(3042);
        }
        q();
    }

    public static int M(int i, int i2) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        q();
        int i3 = iArr[0];
        if (i3 != 0) {
            c0(i3, i, i2);
        } else {
            kg8.I("GLES20Canvas", "genTexture, invalid Texture!");
        }
        return i3;
    }

    public static int Q(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        q();
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            kg8.o("GLES20Canvas", "Could not compile shader: ", null);
            kg8.o("GLES20Canvas", GLES20.glGetShaderInfoLog(glCreateShader), null);
            GLES20.glDeleteShader(glCreateShader);
        }
        q();
        return glCreateShader;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap a0(int r18, int r19, int r20) {
        /*
            r0 = r19
            r4 = r20
            java.lang.Integer r1 = java.lang.Integer.valueOf(r18)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r19)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r2 = "textureToBitmap, texId: %d, width: %d, height: %d"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            java.lang.String r8 = "GLES20Canvas"
            r9 = 3
            com.oplus.aiunit.vision.kg8.b(r8, r9, r1)
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r10 = android.graphics.Bitmap.createBitmap(r0, r4, r1)
            int r1 = r0 * r4
            int r1 = r1 * 4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "readTexture: allocateSize = "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            com.oplus.aiunit.vision.kg8.b(r8, r9, r2)
            java.nio.ByteBuffer r11 = java.nio.ByteBuffer.allocate(r1)
            r12 = 3089(0xc11, float:4.329E-42)
            boolean r13 = android.opengl.GLES20.glIsEnabled(r12)
            r14 = 1
            int[] r15 = new int[r14]
            r16 = 0
            r7 = 36160(0x8d40, float:5.0671E-41)
            r6 = 0
            if (r13 == 0) goto L_0x0056
            android.opengl.GLES20.glDisable(r12)     // Catch: Exception -> 0x009f, all -> 0x00a2
            q()     // Catch: Exception -> 0x009f, all -> 0x00a2
        L_0x0056:
            android.opengl.GLES20.glGenFramebuffers(r14, r15, r6)     // Catch: Exception -> 0x009f, all -> 0x00a2
            q()     // Catch: Exception -> 0x009f, all -> 0x00a2
            r1 = r15[r6]     // Catch: Exception -> 0x009f, all -> 0x00a2
            android.opengl.GLES20.glBindFramebuffer(r7, r1)     // Catch: Exception -> 0x009f, all -> 0x00a2
            q()     // Catch: Exception -> 0x009f, all -> 0x00a2
            r1 = 36064(0x8ce0, float:5.0536E-41)
            r2 = 3553(0xde1, float:4.979E-42)
            r3 = r18
            android.opengl.GLES20.glFramebufferTexture2D(r7, r1, r2, r3, r6)     // Catch: Exception -> 0x009f, all -> 0x00a2
            q()     // Catch: Exception -> 0x009f, all -> 0x00a2
            r()     // Catch: Exception -> 0x009f, all -> 0x00a2
            r1 = 0
            r2 = 0
            r5 = 6408(0x1908, float:8.98E-42)
            r17 = 5121(0x1401, float:7.176E-42)
            r3 = r19
            r4 = r20
            r9 = r6
            r6 = r17
            r12 = r7
            r7 = r11
            android.opengl.GLES20.glReadPixels(r1, r2, r3, r4, r5, r6, r7)     // Catch: Exception -> 0x00bc, all -> 0x009d
            android.opengl.GLES20.glBindFramebuffer(r12, r9)
            q()
            android.opengl.GLES20.glDeleteFramebuffers(r14, r15, r9)
            q()
            if (r13 == 0) goto L_0x00d4
            r1 = 3089(0xc11, float:4.329E-42)
            android.opengl.GLES20.glEnable(r1)
            q()
            goto L_0x00d4
        L_0x009d:
            r0 = move-exception
            goto L_0x00a5
        L_0x009f:
            r9 = r6
            r12 = r7
            goto L_0x00bc
        L_0x00a2:
            r0 = move-exception
            r9 = r6
            r12 = r7
        L_0x00a5:
            android.opengl.GLES20.glBindFramebuffer(r12, r9)
            q()
            android.opengl.GLES20.glDeleteFramebuffers(r14, r15, r9)
            q()
            if (r13 == 0) goto L_0x00bb
            r1 = 3089(0xc11, float:4.329E-42)
            android.opengl.GLES20.glEnable(r1)
            q()
        L_0x00bb:
            throw r0
        L_0x00bc:
            android.opengl.GLES20.glBindFramebuffer(r12, r9)
            q()
            android.opengl.GLES20.glDeleteFramebuffers(r14, r15, r9)
            q()
            if (r13 == 0) goto L_0x00d2
            r1 = 3089(0xc11, float:4.329E-42)
            android.opengl.GLES20.glEnable(r1)
            q()
        L_0x00d2:
            r11 = r16
        L_0x00d4:
            if (r11 == 0) goto L_0x00da
            r10.copyPixelsFromBuffer(r11)
            goto L_0x00e2
        L_0x00da:
            java.lang.String r1 = "textureToBitmap, load bitmap failed!"
            r0 = 3
            com.oplus.aiunit.vision.kg8.G(r0, r8, r1)
            r10 = r16
        L_0x00e2:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pe8.a0(int, int, int):android.graphics.Bitmap");
    }

    public static void c0(int i, int i2, int i3) {
        GLES20.glBindTexture(3553, i);
        q();
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        GLES20.glTexImage2D(3553, 0, 6408, i2, i3, 0, 6408, 5121, null);
        GLES20.glBindTexture(3553, 0);
        q();
    }

    public static void q() {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Throwable th = new Throwable();
            kg8.o("GLES20Canvas", "GL error: " + GLU.gluErrorString(glGetError), th);
        }
    }

    public static int r() {
        String str;
        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (glCheckFramebufferStatus != 36053) {
            if (glCheckFramebufferStatus == 0) {
                str = "GL_ERROR_OCCURS";
            } else if (glCheckFramebufferStatus == 36057) {
                str = "GL_FRAMEBUFFER_INCOMPLETE_DIMENSIONS";
            } else if (glCheckFramebufferStatus != 36061) {
                switch (glCheckFramebufferStatus) {
                    case 36054:
                        str = "GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT";
                        break;
                    case 36055:
                        str = "GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT";
                        break;
                    default:
                        str = "";
                        break;
                }
            } else {
                str = "GL_FRAMEBUFFER_UNSUPPORTED";
            }
            kg8.o("GLES20Canvas", "[checkFramebufferStatus]", new RuntimeException(p15.a(glCheckFramebufferStatus, zm7.b(str, EventType.EventAssociationExtra.JOINT))));
        }
        return glCheckFramebufferStatus;
    }

    public static void s(Bitmap bitmap) {
        int i = a.f8466a[bitmap.getConfig().ordinal()];
        if (i == 1) {
            GLES20.glPixelStorei(3317, 1);
        } else if (i == 2) {
            GLES20.glPixelStorei(3317, 2);
        } else if (i != 3) {
            GLES20.glPixelStorei(3317, 4);
        } else {
            GLES20.glPixelStorei(3317, 8);
        }
    }

    public static void v(RectF rectF, RectF rectF2, j4a j4a) {
        double height = (double) j4a.getHeight();
        double j = (double) j4a.j();
        double f = (double) j4a.f();
        rectF.left = (float) (((double) rectF.left) / j);
        float f2 = (float) (((double) rectF.right) / j);
        rectF.right = f2;
        rectF.top = (float) (((double) rectF.top) / f);
        rectF.bottom = (float) (((double) rectF.bottom) / f);
        double width = ((double) j4a.getWidth()) / j;
        if (((double) f2) > width) {
            rectF2.right = (float) ((((width - ((double) rectF.left)) * ((double) rectF2.width())) / ((double) rectF.width())) + ((double) rectF2.left));
            rectF.right = (float) width;
        }
        double d2 = height / f;
        if (((double) rectF.bottom) > d2) {
            rectF2.bottom = (float) ((((d2 - ((double) rectF.top)) * ((double) rectF2.height())) / ((double) rectF.height())) + ((double) rectF2.top));
            rectF.bottom = (float) d2;
        }
    }

    public static void w(int i, int i2, int i3, int i4) {
        kg8.d("GLES20Canvas", String.format("copyTexture, srcId: %d, destId: %d, width: %d, height: %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)));
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        int[] iArr = new int[1];
        if (glIsEnabled) {
            try {
                GLES20.glDisable(3089);
                q();
            } finally {
                GLES20.glBindFramebuffer(36160, 0);
                q();
                GLES20.glBindTexture(3553, 0);
                q();
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                q();
                if (glIsEnabled) {
                    GLES20.glEnable(3089);
                    q();
                }
            }
        }
        GLES20.glGenFramebuffers(1, iArr, 0);
        q();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        q();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        q();
        r();
        GLES20.glBindTexture(3553, i2);
        q();
        GLES20.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, i3, i4);
    }

    public static void x(j4a j4a, RectF rectF) {
        int i;
        int width = j4a.getWidth();
        int height = j4a.getHeight();
        if (j4a.a()) {
            width--;
            height--;
            i = 1;
        } else {
            i = 0;
        }
        float f = (float) i;
        rectF.set(f, f, (float) width, (float) height);
    }

    public final void A(RectF rectF, RectF rectF2, j4a j4a) {
        if (rectF2.width() > 0.0f && rectF2.height() > 0.0f) {
            RectF rectF3 = this.q;
            rectF3.set(rectF);
            RectF rectF4 = this.r;
            rectF4.set(rectF2);
            Z(rectF3);
            AnimationGradientTexture animationGradientTexture = (AnimationGradientTexture) j4a;
            GLES20.glUseProgram(this.Q);
            animationGradientTexture.getClass();
            Intrinsics.checkNotNullParameter(this, "canvas");
            q();
            c[] cVarArr = this.k;
            GLES20.glUniformMatrix4fv(cVarArr[2].f8467a, 1, false, this.t, 0);
            Intrinsics.checkNotNullParameter(cVarArr, "params");
            if (animationGradientTexture.t) {
                GLES20.glUniform1f(cVarArr[3].f8467a, ((float) 1) - ((((float) ((animationGradientTexture.p.g >> 24) & 255)) / 255.0f) * animationGradientTexture.s));
                AnimationGradientTexture.a aVar = animationGradientTexture.p;
                GLES20.glUniform1i(cVarArr[4].f8467a, aVar.f15130a.getTag());
                float[] q = AnimationGradientTexture.q(aVar.f);
                GLES20.glUniform4f(cVarArr[5].f8467a, q[0], q[1], q[2], q[3]);
                float[] q2 = AnimationGradientTexture.q(aVar.g);
                GLES20.glUniform4f(cVarArr[6].f8467a, q2[0], q2[1], q2[2], q2[3]);
                GLES20.glUniform4f(cVarArr[7].f8467a, aVar.b, aVar.c, aVar.d, aVar.e);
            } else {
                AnimationGradientTexture.a aVar2 = animationGradientTexture.p;
                GLES20.glUniform1i(cVarArr[4].f8467a, aVar2.f15130a.getTag());
                float[] q3 = AnimationGradientTexture.q(aVar2.f);
                GLES20.glUniform4f(cVarArr[5].f8467a, q3[0], q3[1], q3[2], q3[3]);
                float[] q4 = AnimationGradientTexture.q(aVar2.g);
                GLES20.glUniform4f(cVarArr[6].f8467a, q4[0], q4[1], q4[2], q4[3]);
                GLES20.glUniform4f(cVarArr[7].f8467a, aVar2.b, aVar2.c, aVar2.d, aVar2.e);
                AnimationGradientTexture.a aVar3 = animationGradientTexture.q;
                if (aVar3 == null) {
                    aVar3 = animationGradientTexture.p;
                }
                GLES20.glUniform1i(cVarArr[8].f8467a, aVar3.f15130a.getTag());
                float[] q5 = AnimationGradientTexture.q(aVar3.f);
                GLES20.glUniform4f(cVarArr[9].f8467a, q5[0], q5[1], q5[2], q5[3]);
                float[] q6 = AnimationGradientTexture.q(aVar3.g);
                GLES20.glUniform4f(cVarArr[10].f8467a, q6[0], q6[1], q6[2], q6[3]);
                GLES20.glUniform4f(cVarArr[11].f8467a, aVar3.b, aVar3.c, aVar3.d, aVar3.e);
                GLES20.glUniform1f(cVarArr[3].f8467a, 1.0f);
                GLES20.glUniform1f(cVarArr[12].f8467a, animationGradientTexture.r);
            }
            X(cVarArr, 0);
            q();
            z(cVarArr, 5, 4, rectF4.left, rectF4.top, rectF4.width(), rectF4.height());
        }
    }

    public final void B(float f, float f2, float f3, float f4, nf8 nf8) {
        y(3, 4, 2, f, f2, f3 - f, f4 - f2, nf8.b, nf8.f7576a);
    }

    public final void C(cyi cyi, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.I;
        c[] cVarArr = this.j;
        S(cyi, i7, cVarArr);
        GLES20.glBindBuffer(34963, i5);
        q();
        GLES20.glBindBuffer(34962, i3);
        q();
        int i8 = cVarArr[0].f8467a;
        GLES20.glVertexAttribPointer(i8, 2, 5126, false, 8, 0);
        q();
        GLES20.glBindBuffer(34962, i4);
        q();
        int i9 = cVarArr[2].f8467a;
        GLES20.glVertexAttribPointer(i9, 2, 5126, false, 8, 0);
        q();
        GLES20.glBindBuffer(34962, 0);
        q();
        GLES20.glEnableVertexAttribArray(i8);
        q();
        GLES20.glEnableVertexAttribArray(i9);
        q();
        W(this.j, (float) i, (float) i2, 1.0f, 1.0f);
        GLES20.glDrawElements(5, i6, 5121, 0);
        q();
        GLES20.glDisableVertexAttribArray(i8);
        q();
        GLES20.glDisableVertexAttribArray(i9);
        q();
        GLES20.glBindBuffer(34963, 0);
        q();
    }

    public final void D(q52 q52, int i, float f, int i2, int i3, int i4, int i5) {
        RectF rectF = this.q;
        x(q52, rectF);
        RectF rectF2 = this.r;
        rectF2.set((float) i2, (float) i3, (float) (i2 + i4), (float) (i3 + i5));
        E(q52, i, f, rectF, rectF2);
    }

    public final void E(q52 q52, int i, float f, RectF rectF, RectF rectF2) {
        if (rectF2.width() > 0.0f && rectF2.height() > 0.0f) {
            l(1);
            float N = N();
            float min = Math.min(1.0f, Math.max(0.0f, f));
            U((1.0f - min) * N);
            d(rectF, rectF2, q52);
            U(min * N);
            L(rectF2.left, rectF2.top, rectF2.width(), rectF2.height(), i);
            j();
        }
    }

    public final void F(rm4 rm4, j4a j4a, int i, int i2) {
        int i3;
        int i4;
        boolean z;
        if (rm4 == null) {
            kg8.K("GLES20Canvas", "drawMultiTexture, destTexture is null", null);
            return;
        }
        c[] cVarArr = this.P;
        if (j4a != null) {
            i4 = j4a.getId();
            i3 = cVarArr[4].f8467a;
        } else {
            kg8.e("GLES20Canvas", "srcTexture is null!", null);
            i3 = -1;
            i4 = 0;
        }
        GLES20.glUseProgram(this.N);
        if (!rm4.v || N() < 0.95f) {
            z = true;
        } else {
            z = false;
        }
        J(z);
        q();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, rm4.getId());
        GLES20.glUniform1i(cVarArr[3].f8467a, 0);
        q();
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, i4);
        GLES20.glUniform1i(i3, 1);
        q();
        int i5 = cVarArr[2].f8467a;
        float f = (float) 0;
        Matrix.translateM(this.o, 0, this.f, this.d, f, f, 0.0f);
        float[] fArr = this.o;
        Matrix.scaleM(fArr, 0, (float) i, (float) i2, 1.0f);
        float[] fArr2 = this.o;
        Matrix.multiplyMM(fArr2, 16, this.f8465a, 0, fArr2, 0);
        GLES20.glUniformMatrix4fv(i5, 1, false, fArr, 16);
        q();
        q();
        FloatBuffer floatBuffer = this.O;
        floatBuffer.position(0);
        GLES20.glVertexAttribPointer(cVarArr[0].f8467a, 2, 5126, false, 8, (Buffer) this.O);
        GLES20.glEnableVertexAttribArray(cVarArr[0].f8467a);
        q();
        floatBuffer.position(8);
        GLES20.glVertexAttribPointer(cVarArr[1].f8467a, 2, 5126, false, 8, (Buffer) this.O);
        GLES20.glEnableVertexAttribArray(cVarArr[1].f8467a);
        q();
        GLES20.glDrawArrays(5, 0, 4);
        q();
        GLES20.glDisableVertexAttribArray(cVarArr[0].f8467a);
        GLES20.glDisableVertexAttribArray(cVarArr[1].f8467a);
    }

    public final void G(float f, float f2, float f3, float f4, nf8 nf8) {
        y(2, 6, 4, f, f2, f3, f4, nf8.b, nf8.f7576a);
    }

    public final void H(rm4 rm4, float[] fArr, int i, int i2, int i3, int i4) {
        if (i3 > 0 && i4 > 0) {
            RectF rectF = this.r;
            rectF.set((float) i, (float) i2, (float) (i + i3), (float) (i2 + i4));
            float[] O = O(0);
            int i5 = this.R;
            c[] cVarArr = this.l;
            S(rm4, i5, cVarArr);
            X(cVarArr, 0);
            RectF rectF2 = this.q;
            rectF2.set(0.0f, 0.0f, 1.0f, 1.0f);
            Z(rectF2);
            GLES20.glUniformMatrix4fv(cVarArr[2].f8467a, 1, false, this.t, 0);
            if (rm4.getTarget() == 3553) {
                GLES20.glUniform4fv(cVarArr[5].f8467a, 1, O, 0);
            }
            GLES20.glUniformMatrix4fv(cVarArr[6].f8467a, 1, false, fArr, 0);
            q();
            z(cVarArr, 5, 4, rectF.left, rectF.top, rectF.width(), rectF.height());
        }
    }

    public final void I(RectF rectF, RectF rectF2, j4a j4a) {
        int i;
        c[] cVarArr;
        Z(rectF);
        kg8.l("GLES20Canvas", 3, "<drawTextureRectWithCoverColor> start real draw!!!", null);
        float[] O = O(0);
        q();
        if (j4a.getTarget() == 3553) {
            cVarArr = this.h;
            i = this.G;
        } else {
            cVarArr = this.i;
            i = this.H;
        }
        S(j4a, i, cVarArr);
        q();
        X(cVarArr, 0);
        q();
        GLES20.glUniformMatrix4fv(cVarArr[2].f8467a, 1, false, this.t, 0);
        q();
        if (j4a.getTarget() == 3553) {
            GLES20.glUniform4fv(cVarArr[5].f8467a, 1, O, 0);
            q();
        }
        q();
        j4a.e();
        z(cVarArr, 5, 4, rectF2.left, rectF2.top, rectF2.width(), rectF2.height());
        q();
        j4a.e();
    }

    public final void K() {
        q();
        GLES20.glBindFramebuffer(36160, 0);
        q();
        GLES20.glBindTexture(3553, 0);
        q();
        GLES20.glDeleteFramebuffers(1, this.x, 0);
        q();
        GLES20.glViewport(0, 0, this.b, this.c);
        q();
        u(0, 0, this.b, this.c);
        q();
        Matrix.setIdentityM(this.f, this.d);
        q();
        Matrix.orthoM(this.f8465a, 0, 0.0f, (float) this.b, 0.0f, (float) this.c, -1.0f, 1.0f);
        q();
        Matrix.translateM(this.f, this.d, 0.0f, (float) this.c, 0.0f);
        q();
        Matrix.scaleM(this.f, this.d, 1.0f, -1.0f, 1.0f);
        q();
    }

    public final void L(float f, float f2, float f3, float f4, int i) {
        y(5, 0, 4, f, f2, f3, f4, i, 0.0f);
    }

    public final float N() {
        return this.y[this.B];
    }

    public final float[] O(int i) {
        float N = N() * (((float) ((i >>> 24) & 255)) / 255.0f);
        float[] fArr = this.p;
        fArr[0] = (((float) ((i >>> 16) & 255)) / 255.0f) * N;
        fArr[1] = (((float) ((i >>> 8) & 255)) / 255.0f) * N;
        fArr[2] = (((float) (i & 255)) / 255.0f) * N;
        fArr[3] = N;
        return fArr;
    }

    public final int P() {
        int[] iArr = this.u;
        GLES20.glGetIntegerv(3379, iArr, 0);
        return iArr[0];
    }

    public final void R(float[] fArr) {
        float[] fArr2 = this.o;
        float[] fArr3 = this.f;
        int i = this.d;
        Matrix.multiplyMM(fArr2, 0, fArr3, i, fArr, 0);
        System.arraycopy(fArr2, 0, fArr3, i, 16);
    }

    public final void S(j4a j4a, int i, c[] cVarArr) {
        boolean z;
        q();
        GLES20.glUseProgram(i);
        q();
        if (!j4a.isOpaque() || N() < 0.95f) {
            z = true;
        } else {
            z = false;
        }
        J(z);
        GLES20.glActiveTexture(33984);
        q();
        j4a.b(this);
        GLES20.glBindTexture(j4a.getTarget(), j4a.getId());
        q();
        GLES20.glUniform1i(cVarArr[3].f8467a, 0);
        q();
        GLES20.glUniform1f(cVarArr[4].f8467a, N());
        q();
    }

    public final void T() {
        Matrix.orthoM(this.f8465a, 0, 0.0f, (float) this.D, 0.0f, (float) this.E, -1.0f, 1.0f);
    }

    public final void U(float f) {
        this.y[this.B] = f;
    }

    public final void V(int i) {
        if (this.K != i) {
            this.K = i;
            GLES20.glClearColor(((float) ((i >> 16) & 255)) / 255.0f, ((float) ((i >> 8) & 255)) / 255.0f, ((float) ((i >> 0) & 255)) / 255.0f, ((float) ((i >> 24) & 255)) / 255.0f);
        }
    }

    public final void W(c[] cVarArr, float f, float f2, float f3, float f4) {
        Matrix.translateM(this.o, 0, this.f, this.d, f, f2, 0.0f);
        float[] fArr = this.o;
        Matrix.scaleM(fArr, 0, f3, f4, 1.0f);
        float[] fArr2 = this.o;
        Matrix.multiplyMM(fArr2, 16, this.f8465a, 0, fArr2, 0);
        GLES20.glUniformMatrix4fv(cVarArr[1].f8467a, 1, false, fArr, 16);
        q();
    }

    public final void X(c[] cVarArr, int i) {
        GLES20.glBindBuffer(34962, this.J);
        q();
        GLES20.glVertexAttribPointer(cVarArr[0].f8467a, 2, 5126, false, 8, i * 8);
        q();
        GLES20.glBindBuffer(34962, 0);
        q();
    }

    public final void Y(int i, int i2) {
        this.D = i;
        this.E = i2;
        GLES20.glViewport(0, 0, i, i2);
        q();
        Matrix.setIdentityM(this.f, this.d);
        float f = (float) i2;
        Matrix.orthoM(this.f8465a, 0, 0.0f, (float) i, 0.0f, f, -1.0f, 1.0f);
        ArrayList<kja> arrayList = this.L;
        if (arrayList.get(arrayList.size() - 1) == null) {
            this.b = i;
            this.c = i2;
            Matrix.translateM(this.f, this.d, 0.0f, f, 0.0f);
            Matrix.scaleM(this.f, this.d, 1.0f, -1.0f, 1.0f);
        }
    }

    public final void Z(RectF rectF) {
        float width = rectF.width();
        float[] fArr = this.t;
        fArr[0] = width;
        fArr[5] = rectF.height();
        fArr[12] = rectF.left;
        fArr[13] = rectF.top;
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void a(j4a j4a, int i, int i2, Bitmap bitmap, int i3, int i4) {
        int target = j4a.getTarget();
        GLES20.glBindTexture(target, j4a.getId());
        q();
        s(bitmap);
        GLUtils.texSubImage2D(target, 0, i, i2, bitmap, i3, i4);
        GLES20.glPixelStorei(3317, 4);
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void b(int i) {
        synchronized (this.n) {
            this.n.a(i);
        }
    }

    public final void b0(float f) {
        float max = Math.max(f, 1.0f);
        Matrix.orthoM(this.f8465a, 0, 0.0f, (float) this.D, 0.0f, (float) this.E, -max, max);
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void c(j4a j4a, int i, int i2, int i3, int i4) {
        if (i3 > 0 && i4 > 0) {
            RectF rectF = this.q;
            x(j4a, rectF);
            RectF rectF2 = this.r;
            rectF2.set((float) i, (float) i2, (float) (i + i3), (float) (i2 + i4));
            v(rectF, rectF2, j4a);
            I(rectF, rectF2, j4a);
        }
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void d(RectF rectF, RectF rectF2, j4a j4a) {
        if (rectF2.width() > 0.0f && rectF2.height() > 0.0f) {
            RectF rectF3 = this.q;
            rectF3.set(rectF);
            RectF rectF4 = this.r;
            rectF4.set(rectF2);
            v(rectF3, rectF4, j4a);
            I(rectF3, rectF4, j4a);
        }
    }

    public final int d0(FloatBuffer floatBuffer) {
        if (floatBuffer == null) {
            return 0;
        }
        this.w.getClass();
        int[] iArr = this.u;
        GLES20.glGenBuffers(1, iArr, 0);
        q();
        q();
        int i = iArr[0];
        GLES20.glBindBuffer(34962, i);
        q();
        GLES20.glBufferData(34962, floatBuffer.capacity() * 4, floatBuffer, 35048);
        q();
        GLES20.glBindBuffer(34962, 0);
        q();
        return i;
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void e(float f, float f2) {
        int i = this.d;
        float[] fArr = this.f;
        int i2 = i + 12;
        float f3 = fArr[i2];
        fArr[i2] = kk.a(fArr[i + 4], f2, fArr[i + 0] * f, f3);
        int i3 = i + 13;
        float f4 = fArr[i3];
        fArr[i3] = kk.a(fArr[i + 5], f2, fArr[i + 1] * f, f4);
        int i4 = i + 14;
        float f5 = fArr[i4];
        fArr[i4] = kk.a(fArr[i + 6], f2, fArr[i + 2] * f, f5);
        int i5 = i + 15;
        float f6 = fArr[i5];
        fArr[i5] = kk.a(fArr[i + 7], f2, fArr[i + 3] * f, f6);
    }

    public final int e0(ByteBuffer byteBuffer) {
        this.w.getClass();
        int[] iArr = this.u;
        GLES20.glGenBuffers(1, iArr, 0);
        q();
        q();
        int i = iArr[0];
        GLES20.glBindBuffer(34963, i);
        q();
        GLES20.glBufferData(34963, byteBuffer.capacity() * 1, byteBuffer, 35048);
        q();
        GLES20.glBindBuffer(34963, 0);
        q();
        return i;
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void f(int i) {
        synchronized (this.m) {
            if (i != 0) {
                this.m.a(i);
            }
        }
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final boolean g() {
        return this.e;
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final int getError() {
        return GLES20.glGetError();
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void h(j4a j4a) {
        int target = j4a.getTarget();
        q();
        GLES20.glBindTexture(target, j4a.getId());
        q();
        GLES20.glTexParameteri(target, 10242, 33071);
        GLES20.glTexParameteri(target, 10243, 33071);
        GLES20.glTexParameterf(target, 10241, 9729.0f);
        GLES20.glTexParameterf(target, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        q();
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void i(j4a j4a, Bitmap bitmap) {
        q();
        int target = j4a.getTarget();
        q();
        GLES20.glBindTexture(target, j4a.getId());
        q();
        s(bitmap);
        q();
        if (!h01.c() || bitmap.getConfig() != Bitmap.Config.RGBA_1010102) {
            GLUtils.texImage2D(target, 0, bitmap, 0);
            q();
        } else {
            GLES20.glTexImage2D(3553, 0, 32857, bitmap.getWidth(), bitmap.getHeight(), 0, 6408, 33640, a42.s(bitmap));
            q();
        }
        GLES20.glPixelStorei(3317, 4);
        q();
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void j() {
        boolean z;
        boolean z2;
        a3b a3b = this.A;
        int i = a3b.b - 1;
        a3b.b = i;
        int i2 = a3b.f1771a[i];
        boolean z3 = false;
        if ((i2 & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.B--;
        }
        if ((i2 & 2) == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.d -= 16;
        }
        if ((i2 & 4) == 4) {
            z3 = true;
        }
        if (z3) {
            int i3 = this.C - 4;
            this.C = i3;
            RectF rectF = this.s;
            float[] fArr = this.z;
            rectF.set(fArr[i3 + 0], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3]);
            u((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        }
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final boolean k(j4a j4a) {
        boolean h = j4a.h();
        if (h) {
            synchronized (this.m) {
                this.m.a(j4a.getId());
            }
        }
        return h;
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void l(int i) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if ((i & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float N = N();
            int i2 = this.B + 1;
            this.B = i2;
            float[] fArr = this.y;
            if (fArr.length <= i2) {
                this.y = Arrays.copyOf(fArr, fArr.length * 2);
            }
            this.y[this.B] = N;
        }
        if ((i & 2) == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            int i3 = this.d;
            int i4 = i3 + 16;
            this.d = i4;
            float[] fArr2 = this.f;
            if (fArr2.length <= i4) {
                this.f = Arrays.copyOf(fArr2, fArr2.length * 2);
            }
            float[] fArr3 = this.f;
            System.arraycopy(fArr3, i3, fArr3, this.d, 16);
        }
        if ((i & 4) == 4) {
            z3 = true;
        }
        if (z3) {
            int i5 = this.C;
            int i6 = i5 + 4;
            this.C = i6;
            float[] fArr4 = this.z;
            if (fArr4.length <= i6) {
                this.z = Arrays.copyOf(fArr4, fArr4.length * 2);
            }
            float[] fArr5 = this.z;
            System.arraycopy(fArr5, i5, fArr5, this.C, 4);
            RectF rectF = this.s;
            float[] fArr6 = this.z;
            rectF.set(fArr6[i5 + 0], fArr6[i5 + 1], fArr6[i5 + 2], fArr6[i5 + 3]);
        }
        this.A.a(i);
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void m(float f) {
        if (f != 0.0f) {
            float[] fArr = this.o;
            Matrix.setRotateM(fArr, 0, f, 0.0f, 0.0f, 1.0f);
            float[] fArr2 = this.f;
            int i = this.d;
            Matrix.multiplyMM(fArr, 16, fArr2, i, fArr, 0);
            System.arraycopy(fArr, 16, fArr2, i, 16);
        }
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final qe8 n() {
        return this.w;
    }

    @Override // com.oplus.gallery.foundation.opengl.renderer.GLCanvas
    public final void o(j4a j4a, int i, int i2) {
        int i3;
        int i4;
        int target = j4a.getTarget();
        GLES20.glBindTexture(target, j4a.getId());
        q();
        int j = j4a.j();
        int f = j4a.f();
        q();
        switch (i) {
            case 32857:
            case 34842:
            case 35907:
                i4 = 6408;
                i3 = i4;
                break;
            case 33321:
                i4 = 6403;
                i3 = i4;
                break;
            default:
                i3 = i;
                break;
        }
        GLES20.glTexImage2D(target, 0, i, j, f, 0, i3, i2, null);
        q();
    }

    public final int p(int i, int i2, c[] cVarArr) {
        int glCreateProgram = GLES20.glCreateProgram();
        q();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, i);
            q();
            GLES20.glAttachShader(glCreateProgram, i2);
            q();
            GLES20.glLinkProgram(glCreateProgram);
            q();
            int[] iArr = this.u;
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                kg8.o("GLES20Canvas", "Could not link program: ", null);
                kg8.o("GLES20Canvas", GLES20.glGetProgramInfoLog(glCreateProgram), null);
                GLES20.glDeleteProgram(glCreateProgram);
                glCreateProgram = 0;
            }
            for (c cVar : cVarArr) {
                cVar.a(glCreateProgram);
            }
            return glCreateProgram;
        }
        throw new RuntimeException("Cannot create GL program: " + GLES20.glGetError());
    }

    public final void t() {
        q();
        GLES20.glClear(16384);
        q();
    }

    public final boolean u(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        float[] fArr = this.f;
        int i9 = this.d;
        int i10 = i9 + 0;
        float f = (float) i;
        int i11 = i9 + 4;
        float f2 = (float) i2;
        int i12 = i9 + 12;
        float f3 = (fArr[i11] * f2) + (fArr[i10] * f) + fArr[i12];
        int i13 = i9 + 1;
        int i14 = i9 + 5;
        int i15 = i9 + 13;
        float f4 = (fArr[i14] * f2) + (fArr[i13] * f) + fArr[i15];
        int i16 = i9 + 3;
        float f5 = fArr[i16] * f;
        int i17 = i9 + 7;
        int i18 = i9 + 15;
        float f6 = (fArr[i17] * f2) + f5 + fArr[i18];
        float f7 = f3 / f6;
        float[] fArr2 = this.v;
        fArr2[0] = f7;
        float f8 = f4 / f6;
        fArr2[1] = f8;
        float f9 = (float) i3;
        float f10 = (float) i4;
        float f11 = (fArr[i11] * f10) + (fArr[i10] * f9) + fArr[i12];
        float f12 = (fArr[i14] * f10) + (fArr[i13] * f9) + fArr[i15];
        float f13 = (fArr[i17] * f10) + (fArr[i16] * f9) + fArr[i18];
        float f14 = f11 / f13;
        fArr2[2] = f14;
        float f15 = f12 / f13;
        fArr2[3] = f15;
        if (f7 > f14) {
            i6 = (int) f14;
            i5 = (int) f7;
        } else {
            i6 = (int) f7;
            i5 = (int) f14;
        }
        if (f8 > f15) {
            i8 = (int) f15;
            i7 = (int) f8;
        } else {
            i7 = (int) f15;
            i8 = (int) f8;
        }
        RectF rectF = this.s;
        float[] fArr3 = this.z;
        int i19 = this.C;
        rectF.set(fArr3[i19 + 0], fArr3[i19 + 1], fArr3[i19 + 2], fArr3[i19 + 3]);
        float f16 = (float) i6;
        float f17 = (float) i8;
        float f18 = (float) i5;
        float f19 = (float) i7;
        boolean intersect = rectF.intersect(f16, f17, f18, f19);
        rectF.set(f16, f17, f18, f19);
        if (rectF.isEmpty()) {
            GLES20.glScissor(0, 0, this.b, this.c);
        } else {
            GLES20.glScissor((int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height());
        }
        return intersect;
    }

    public final void y(int i, int i2, int i3, float f, float f2, float f3, float f4, int i4, float f5) {
        boolean z;
        GLES20.glUseProgram(this.F);
        q();
        if (f5 > 0.0f) {
            GLES20.glLineWidth(f5);
            q();
        }
        float[] O = O(i4);
        if (O[3] < 1.0f) {
            z = true;
        } else {
            z = false;
        }
        J(z);
        if (z) {
            GLES20.glBlendColor(O[0], O[1], O[2], O[3]);
            q();
        }
        c[] cVarArr = this.g;
        GLES20.glUniform4fv(cVarArr[2].f8467a, 1, O, 0);
        X(cVarArr, i2);
        q();
        z(this.g, i, i3, f, f2, f3, f4);
    }

    public final void z(c[] cVarArr, int i, int i2, float f, float f2, float f3, float f4) {
        W(cVarArr, f, f2, f3, f4);
        int i3 = cVarArr[0].f8467a;
        GLES20.glEnableVertexAttribArray(i3);
        q();
        GLES20.glDrawArrays(i, 0, i2);
        q();
        GLES20.glDisableVertexAttribArray(i3);
        q();
    }
}
