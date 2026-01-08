package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShaderFrag.kt */
/* loaded from: classes12.dex */
public final class p4k {
    public static final p4k d;
    public static final p4k l;

    /* renamed from: a  reason: collision with root package name */
    public final String f8340a;
    public final int b;
    public final Integer c;
    public static final p4k e = new p4k(0, null, "layout (location = 0) in vec3 aPosition;");
    public static final p4k f = new p4k(0, null, "layout (location = 0) in vec2 aPosition;");
    public static final p4k g = new p4k(0, null, "layout (location = 1) in vec2 aTexCoord;");
    public static final p4k h = new p4k(0, null, "uniform mat4 uViewM;");
    public static final p4k i = new p4k(0, null, "uniform mat4 uModelM;");
    public static final p4k j = new p4k(0, null, "uniform mat4 uProjectionM;");
    public static final p4k k = new p4k(0, null, "out vec2 vTexCoord;");
    public static final p4k m = new p4k(0, null, "in vec2 vTexCoord;");
    public static final p4k n = new p4k(0, null, "out vec4 FragColor;");
    public static final p4k o = new p4k(0, null, "uniform mat3 uGamutTransform;");
    public static final p4k p = new p4k(0, null, "uniform int uSrcMode;");
    public static final p4k q = new p4k(0, null, "uniform int uDestMode;");
    public static final p4k r = new p4k(0, null, "uniform float uClamp;");
    public static final p4k s = new p4k(0, null, "uniform float uDestClamp;");
    public static final p4k t = new p4k(0, null, "struct TfParams {\n    float a, b, c, d, e, f, g;\n};");
    public static final p4k u = new p4k(0, null, "struct HlgTfParams {\n    float a, b, c;\n};");
    public static final p4k v = new p4k(0, null, "struct PqTfParams {\n    float M1, M2, C1, C2, C3;\n};");
    public static final p4k w = new p4k(0, null, "const TfParams srgb = TfParams(1.0f / 1.055f, 0.055f / 1.055f, 1.0f / 12.92f, 0.04045f, 0.0f, 0.0f, 2.4f);");
    public static final p4k x = new p4k(0, null, "const TfParams gamma_2_2 = TfParams(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.2f);");
    public static final p4k y = new p4k(0, null, "const TfParams bt709 = TfParams(1.0f / 1.099f, 0.099f / 1.099f, 1.0f / 4.5f, 0.081f, 0.0f, 0.0f, 1.0f / 0.45f);");
    public static final p4k z = new p4k(0, null, "const HlgTfParams hlg = HlgTfParams(0.17883277f, 0.28466892f, 0.55991073f);");
    public static final p4k A = new p4k(0, null, "const PqTfParams pq = PqTfParams((2610.0f / 4096.0f) / 4.0f, (2523.0f / 4096.0f) * 128.0f, (3424.0f / 4096.0f), (2413.0f / 4096.0f) * 32.0f, (2392.0f / 4096.0f) * 32.0f);");
    public static final p4k B = new p4k(0, null, "vec3 srgbEotf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * mix(srgb.c * color + srgb.f, pow(srgb.a * color + srgb.b, vec3(srgb.g)) + srgb.e, step(srgb.d, color));\n}");
    public static final p4k C = new p4k(0, null, "vec3 srgbOetf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * mix((color - srgb.f) / srgb.c, (pow(color - srgb.e, vec3(1.0f / srgb.g)) - srgb.b) / srgb.a, step(srgb.d * srgb.c, color));\n}");
    public static final p4k D = new p4k(0, null, "vec3 bt709Eotf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * mix(bt709.c * color + bt709.f, pow(bt709.a * color + bt709.b, vec3(bt709.g)) + bt709.e, step(bt709.d, color));\n}");
    public static final p4k E = new p4k(0, null, "vec3 bt709Oetf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * mix((color - bt709.f) / bt709.c, (pow(color - bt709.e, vec3(1.0f / bt709.g)) - bt709.b) / bt709.a, step(bt709.d * bt709.c, color));\n}");
    public static final p4k F = new p4k(0, null, "vec3 gamma2_2Eotf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * pow(color, vec3(gamma_2_2.g));\n}");
    public static final p4k G = new p4k(0, null, "vec3 gamma2_2Oetf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * pow(color, vec3(1.0f / gamma_2_2.g));\n}");
    public static final p4k H = new p4k(0, null, "vec3 hlgOotf(vec3 color) {\n    vec3 lumaPoint = vec3(0.2627f, 0.6780f, 0.0593f);\n    float luma = dot(lumaPoint, color.rgb);\n    color.rgb = color.rgb * pow(luma, 0.2f);\n\n    return color;\n}\n\nvec3 hlgEotf(vec3 color) {\n    return mix(pow(color, vec3(2.0f)) / 3.0f, (exp((color - hlg.c) / hlg.a) + hlg.b) / 12.0f, step(1.0f / 2.0f, color));\n}");
    public static final p4k I = new p4k(0, null, "vec3 hlgOotfInv(vec3 color) {\n    vec3 lumaPoint = vec3(0.2627f, 0.6780f, 0.0593f);\n    float luma = dot(lumaPoint, color.rgb);\n    color.rgb = color.rgb * pow(luma, -0.2f / 1.2f);\n\n    return color;\n}\n\nvec3 hlgOetf(vec3 color) {\n    return mix(sqrt(color * 3.0f), hlg.a * log(12.0 * color - hlg.b) + hlg.c, step(1.0f / 12.0f, color));\n}");
    public static final p4k J = new p4k(0, null, "vec3 pqEotf(vec3 color) {\n    vec3 tmp = pow(color, vec3(1.0f / pq.M2));\n    return pow(max(tmp - pq.C1, 0.0f) / (pq.C2 - pq.C3 * tmp), vec3(1.0f / pq.M1));\n}");
    public static final p4k K = new p4k(0, null, "vec3 pqOetf(vec3 color) {\n    vec3 tmp = pow(color, vec3(pq.M1));\n    return pow((pq.C1 + pq.C2 * tmp) / (1.0f + pq.C3 * tmp), vec3(pq.M2));\n}");
    public static final p4k L = new p4k(0, null, "void main() {");
    public static final p4k M = new p4k(0, null, "}");
    public static final p4k N = new p4k(0, null, "    gl_Position = uProjectionM * uViewM * uModelM * vec4(aPosition, 1.0f);");
    public static final p4k O = new p4k(0, null, "    gl_Position = uProjectionM * uViewM * uModelM * vec4(aPosition, 0.0f, 1.0f);");
    public static final p4k P = new p4k(0, null, "    vTexCoord = aTexCoord;");
    public static final p4k Q = new p4k(0, null, "    vec4 color = texture(uTex, vTexCoord);");
    public static final p4k R = new p4k(0, null, "    FragColor = color;");
    public static final p4k S = new p4k(0, null, "    if (uSrcMode == 1) {\n        color.rgb = hlgOotf(hlgEotf(color.rgb));\n    } else if (uSrcMode == 2) {\n        color.rgb = pqEotf(color.rgb);\n    } else if (uSrcMode == 3) {\n        color.rgb = srgbEotf(color.rgb);\n    } else if (uSrcMode == 4) {\n        color.rgb = bt709Eotf(color.rgb);\n    } else if (uSrcMode == 5) {\n        color.rgb = gamma2_2Eotf(color.rgb);\n    }");
    public static final p4k T = new p4k(0, null, "    color.rgb = clamp(color.rgb, 0.0, uClamp);");
    public static final p4k U = new p4k(0, null, "    color.rgb = uGamutTransform * color.rgb;");
    public static final p4k V = new p4k(0, null, "    color.rgb *= (uDestClamp / uClamp);\n;");
    public static final p4k W = new p4k(0, null, "    color.rgb = clamp(color.rgb, 0.0, uDestClamp);");
    public static final p4k X = new p4k(0, null, "    if (uDestMode == 1) {\n        color.rgb = hlgOetf(hlgOotfInv(color.rgb));\n    } else if (uDestMode == 2) {\n        color.rgb = pqOetf(color.rgb);\n    } else if (uDestMode == 3) {\n        color.rgb = srgbOetf(color.rgb);\n    } else if (uDestMode == 4) {\n        color.rgb = bt709Oetf(color.rgb);\n    } else if (uDestMode == 5) {\n        color.rgb = gamma2_2Oetf(color.rgb);\n    }");

    static {
        p4k p4k = new p4k(0, null, "#version 300 es\nprecision highp float;\nprecision highp int;");
        d = p4k;
        new p4k(1, Integer.valueOf(p4k.a()), "#version 300 es\n#extension GL_OES_EGL_image_external_essl3: require\nprecision highp float;\nprecision highp int;");
        new p4k(0, null, "uniform float uMixRatio;");
        new p4k(0, null, "out vec2 vOverlayTexCoord;");
        new p4k(0, null, "uniform mat4 uOverlayTexMat;");
        p4k p4k2 = new p4k(0, null, "uniform sampler2D uTex;");
        l = p4k2;
        new p4k(1, Integer.valueOf(p4k2.a()), "uniform samplerExternalOES uTex;");
        new p4k(0, null, "uniform sampler2D uGainmap;");
        new p4k(0, null, "uniform vec3 uLogRatioMin;");
        new p4k(0, null, "uniform vec3 uLogRatioMax;");
        new p4k(0, null, "uniform vec3 uGainmapGamma;");
        new p4k(0, null, "uniform vec3 uEpsilonSdr;");
        new p4k(0, null, "uniform vec3 uEpsilonHdr;");
        new p4k(0, null, "uniform float uLogDeviceHdrSdrRatio;");
        new p4k(0, null, "uniform float uLogDisplaySdrRatio;");
        new p4k(0, null, "uniform float uLogDisplayHdrRatio;");
        new p4k(0, null, "uniform int uSingleChannel;");
        new p4k(0, null, "uniform int uUseCombineUhdr;");
        new p4k(0, null, "in vec2 vOverlayTexCoord;");
        new p4k(0, null, "uniform sampler2D uOverlayTex;");
        new p4k(0, null, "uniform float uOverlayAlpha;");
        new p4k(0, null, "uniform int uUseOverlay;");
        new p4k(0, null, "uniform mat4 uPoint;");
        new p4k(0, null, "uniform int uUseReginClip;");
        new p4k(0, null, "vec4 combineUhdr(vec4 color) {\n    if(uUseCombineUhdr == 0){\n        return color;\n    }\n    vec4 gainColor = texture(uGainmap, vTexCoord);\n    if (uSingleChannel == 1) {\n        gainColor = vec4(gainColor.rrr, 1.0f);\n    }\n\n    color.rgb = srgbEotf(color.rgb);\n    vec3 L = mix(uLogRatioMin, uLogRatioMax, pow(gainColor.rgb, uGainmapGamma));\n\n    float targetRatio = uLogDeviceHdrSdrRatio - uLogDisplaySdrRatio;\n    float maxRatio = uLogDisplayHdrRatio - uLogDisplaySdrRatio;\n    float W = clamp(targetRatio / maxRatio, 0.0f, 1.0f);\n    vec3 H = (color.rgb + uEpsilonSdr) * exp(L * W) - uEpsilonHdr;\n\n    // 归一化\n    H *= 1.0f / exp(W * maxRatio);\n\n    return vec4(H, color.a);\n}");
        new p4k(0, null, "float multiply(vec2 p0, vec2 p1, vec2 p2){\n    return ((p1.x - p0.x) * (p2.y - p0.y) - (p2.x - p0.x) * (p1.y - p0.y));\n}");
        new p4k(0, null, "bool isContain() {\n    vec2 p0 = vec2(vTexCoord.x, vTexCoord.y);\n    vec2 pLT = vec2(uPoint[0][0], uPoint[0][1]);\n    vec2 pLB = vec2(uPoint[1][0], uPoint[1][1]);\n    vec2 pRB = vec2(uPoint[2][0], uPoint[2][1]);\n    vec2 pRT = vec2(uPoint[3][0], uPoint[3][1]);\n    float bT = multiply(pLT, p0, pLB);\n    float bL = multiply(pLB, p0, pRB);\n    float bR = multiply(pRB, p0, pRT);\n    float bB = multiply(pRT, p0, pLT);\n    // 如果当前纹理坐标在四个点组成的向量的同一侧，则认为包含，否则不包含\n    return ((bT < 0.0) && (bL < 0.0) && (bR < 0.0) && (bB < 0.0)) || ((bT > 0.0) && (bL > 0.0) && (bR > 0.0) && (bB > 0.0));\n}");
        new p4k(0, null, "vec4 reginClip(vec4 color) {\n    if (uUseReginClip == 0) {\n        return color;\n    }\n    if (isContain() == true) {\n        return color;\n    } else {\n        return vec4(0.0f);\n    }\n}");
        new p4k(0, null, "vec4 calcOverlay(vec4 color) {\n    if (uUseOverlay == 0) {\n        return color;\n    }\n    if ((vOverlayTexCoord.x >= 0.0f) && (vOverlayTexCoord.x <= 1.0f) && (vOverlayTexCoord.y >= 0.0f && vOverlayTexCoord.y <= 1.0f)) {\n        vec4 overlayColor = texture(uOverlayTex, vOverlayTexCoord);\n        float alpha = overlayColor.a * uOverlayAlpha;\n        return color * (1.0f - alpha) + overlayColor * uOverlayAlpha;\n    } else {\n        return color;\n    }\n}");
        new p4k(0, null, "    color.a = color.a * uMixRatio;");
        new p4k(0, null, "    color = combineUhdr(color);");
        new p4k(0, null, "    vOverlayTexCoord = (uOverlayTexMat * vec4(aTexCoord, 0.0f, 1.0f)).xy;");
        new p4k(0, null, "    color = reginClip(color);");
        new p4k(0, null, "    color = calcOverlay(color);");
    }

    public p4k(int i2, Integer num, String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.f8340a = str;
        this.b = i2;
        this.c = num;
    }

    public final int a() {
        Integer num = this.c;
        if (num != null) {
            return num.intValue();
        }
        return this.f8340a.hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(p4k.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.common.opengl2.render.shader.ShaderFrag");
        p4k p4k = (p4k) obj;
        if (Intrinsics.areEqual(this.f8340a, p4k.f8340a) && this.b == p4k.b && Intrinsics.areEqual(this.c, p4k.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int hashCode = ((this.f8340a.hashCode() * 31) + this.b) * 31;
        Integer num = this.c;
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = 0;
        }
        return hashCode + i2;
    }

    public final String toString() {
        return this.f8340a;
    }
}
