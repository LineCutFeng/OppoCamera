package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShaderFrag.kt */
/* loaded from: classes9.dex */
public final class q4k {
    public static final q4k d;
    public static final q4k f;
    public static final q4k p;
    public static final q4k q;

    /* renamed from: a  reason: collision with root package name */
    public final String f8809a;
    public final int b;
    public final Integer c;
    public static final q4k e = new q4k("#version 300 es\n#extension GL_OES_texture_3D : enable\nprecision highp float;\nprecision highp int;\nprecision highp sampler3D;", 1, 4);
    public static final q4k g = new q4k("layout (location = 0) in vec3 aPosition;", 0, 6);
    public static final q4k h = new q4k("layout (location = 1) in vec2 aTexCoord;", 0, 6);
    public static final q4k i = new q4k("uniform mat4 uViewM;", 0, 6);
    public static final q4k j = new q4k("uniform mat4 uModelM;", 0, 6);
    public static final q4k k = new q4k("uniform mat4 uProjectionM;", 0, 6);
    public static final q4k l = new q4k("out vec2 vTexCoord;", 0, 6);
    public static final q4k m = new q4k("uniform float uMixRatio;", 0, 6);
    public static final q4k n = new q4k("out vec2 vOverlayTexCoord;", 0, 6);
    public static final q4k o = new q4k("uniform mat4 uOverlayTexMat;", 0, 6);
    public static final q4k r = new q4k("in vec2 vTexCoord;", 0, 6);
    public static final q4k s = new q4k("out vec4 FragColor;", 0, 6);
    public static final q4k t = new q4k("uniform sampler2D uGainmap;", 0, 6);
    public static final q4k u = new q4k("uniform vec3 uLogRatioMin;", 0, 6);
    public static final q4k v = new q4k("uniform vec3 uLogRatioMax;", 0, 6);
    public static final q4k w = new q4k("uniform vec3 uGainmapGamma;", 0, 6);
    public static final q4k x = new q4k("uniform vec3 uEpsilonSdr;", 0, 6);
    public static final q4k y = new q4k("uniform vec3 uEpsilonHdr;", 0, 6);
    public static final q4k z = new q4k("uniform float uLogDeviceHdrSdrRatio;", 0, 6);
    public static final q4k A = new q4k("uniform float uLogDisplaySdrRatio;", 0, 6);
    public static final q4k B = new q4k("uniform float uLogDisplayHdrRatio;", 0, 6);
    public static final q4k C = new q4k("uniform int uSingleChannel;", 0, 6);
    public static final q4k D = new q4k("uniform int uUseCombineUhdr;", 0, 6);
    public static final q4k E = new q4k("uniform int uUhdrSrcMode;", 0, 6);
    public static final q4k F = new q4k("uniform mat3 uCCMData;", 0, 6);
    public static final q4k G = new q4k("uniform int uHdrToSdrMappingType;", 0, 6);
    public static final q4k H = new q4k("in vec2 vOverlayTexCoord;", 0, 6);
    public static final q4k I = new q4k("uniform sampler2D uOverlayTex;", 0, 6);
    public static final q4k J = new q4k("uniform float uOverlayAlpha;", 0, 6);
    public static final q4k K = new q4k("uniform int uUseOverlay;", 0, 6);
    public static final q4k L = new q4k("uniform mat3 uGamutTransform;", 0, 6);
    public static final q4k M = new q4k("uniform int uSrcMode;", 0, 6);
    public static final q4k N = new q4k("uniform int uDestMode;", 0, 6);
    public static final q4k O = new q4k("uniform float uClamp;", 0, 6);
    public static final q4k P = new q4k("uniform float uDestClamp;", 0, 6);
    public static final q4k Q = new q4k("uniform mat4 uPoint;", 0, 6);
    public static final q4k R = new q4k("uniform int uUseReginClip;", 0, 6);
    public static final q4k S = new q4k("uniform sampler2D uSampler2dLut;", 0, 6);
    public static final q4k T = new q4k("uniform sampler3D uSampler3dLut;", 0, 6);
    public static final q4k U = new q4k("struct TfParams {\n    float a, b, c, d, e, f, g;\n};", 0, 6);
    public static final q4k V = new q4k("struct HlgTfParams {\n    float a, b, c;\n};", 0, 6);
    public static final q4k W = new q4k("struct PqTfParams {\n    float M1, M2, C1, C2, C3;\n};", 0, 6);
    public static final q4k X = new q4k("struct GainmapParams {\n    vec3 logRatioMin;\n    vec3 logRatioMax;\n    vec3 gainmapGamma;\n    float logDisplaySdrRatio;\n    float logDisplayHdrRatio;\n    vec3 epsilonSdr;\n    vec3 epsilonHdr;\n};", 0, 6);
    public static final q4k Y = new q4k("const TfParams srgb = TfParams(1.0f / 1.055f, 0.055f / 1.055f, 1.0f / 12.92f, 0.04045f, 0.0f, 0.0f, 2.4f);", 0, 6);
    public static final q4k Z = new q4k("const TfParams gamma_2_2 = TfParams(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.2f);", 0, 6);
    public static final q4k a0 = new q4k("const TfParams gamma_2_6 = TfParams(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.6f);", 0, 6);
    public static final q4k b0 = new q4k("const TfParams bt709 = TfParams(1.0f / 1.099f, 0.099f / 1.099f, 1.0f / 4.5f, 0.081f, 0.0f, 0.0f, 1.0f / 0.45f);", 0, 6);
    public static final q4k c0 = new q4k("const HlgTfParams hlg = HlgTfParams(0.17883277f, 0.28466892f, 0.55991073f);", 0, 6);
    public static final q4k d0 = new q4k("const PqTfParams pq = PqTfParams((2610.0f / 4096.0f) / 4.0f, (2523.0f / 4096.0f) * 128.0f, (3424.0f / 4096.0f), (2413.0f / 4096.0f) * 32.0f, (2392.0f / 4096.0f) * 32.0f);", 0, 6);
    public static final q4k e0 = new q4k("const highp float EPSILON_RATIO = 1e-4f;", 0, 6);
    public static final q4k f0 = new q4k("const highp float HLG_SDR_MAX_LUMINANCE_RATIO = 1000.0f / 203.0f;", 0, 6);
    public static final q4k g0 = new q4k("const float HLG_MAX_VALUE_INT = 1023.0; // hlg最大int值", 0, 6);
    public static final q4k h0 = new q4k("    // 转色域的矩阵，两种色域分别在白点65处转换\n    const mat3 bt2020LinearToP3HlgGamutTransform = mat3(\n    1.3435745, -0.06529567, 0.0028221924,\n    -0.2821856, 1.0757846, -0.019601798,\n    -0.061389863, -0.010488693, 1.0167794\n    );", 0, 6);
    public static final q4k i0 = new q4k("    // 转色域的矩阵，两种色域分别在白点65处转换\n    const mat3 p3LinearToBt2020LinearTransform = mat3(\n        0.7538351, 0.0457429, -0.0012105135,\n        0.19860266, 0.9417801, 0.01760469,\n        0.047562808, 0.01247685, 0.98360604\n    );", 0, 6);
    public static final q4k j0 = new q4k("const GainmapParams defaultGainmapParams = GainmapParams(\n    vec3(0.0),                           // logRatioMin ln(1.0)\n    vec3(1.5945493),                     // logRatioMax ln( HLG_MAX_LUMINANCE / SDR_MAX_LUMINANCE)\n    vec3(1.0),                           // gainmapGamma\n    0.0,                                 // logDisplaySdrRatio ln(0.0)\n    1.5945493,                          // logDisplayHdrRatio HLG_MAX_LUMINANCE / SDR_MAX_LUMINANCE\n    vec3(1.0E-4),                       // epsilonSdr\n    vec3(1.0E-4)                        // epsilonHdr\n);", 0, 6);
    public static final q4k k0 = new q4k("const int HDR_TO_SDR_MAPPING_LUT_TYPE_3D_LUT = 0; // hdr转sdr的映射表类型：3dlut表\nconst int HDR_TO_SDR_MAPPING_LUT_TYPE_GAMMA = 1; // hdr转sdr的映射表类型：gamma表", 0, 6);
    public static final q4k l0 = new q4k("vec3 srgbEotf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * mix(srgb.c * color + srgb.f, pow(srgb.a * color + srgb.b, vec3(srgb.g)) + srgb.e, step(srgb.d, color));\n}", 0, 6);
    public static final q4k m0 = new q4k("vec3 srgbOetf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * mix((color - srgb.f) / srgb.c, (pow(color - srgb.e, vec3(1.0f / srgb.g)) - srgb.b) / srgb.a, step(srgb.d * srgb.c, color));\n}", 0, 6);
    public static final q4k n0 = new q4k("vec3 bt709Eotf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * mix(bt709.c * color + bt709.f, pow(bt709.a * color + bt709.b, vec3(bt709.g)) + bt709.e, step(bt709.d, color));\n}", 0, 6);
    public static final q4k o0 = new q4k("vec3 bt709Oetf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * mix((color - bt709.f) / bt709.c, (pow(color - bt709.e, vec3(1.0f / bt709.g)) - bt709.b) / bt709.a, step(bt709.d * bt709.c, color));\n}", 0, 6);
    public static final q4k p0 = new q4k("vec3 gamma2_2Eotf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * pow(color, vec3(gamma_2_2.g));\n}", 0, 6);
    public static final q4k q0 = new q4k("vec3 gamma2_2Oetf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * pow(color, vec3(1.0f / gamma_2_2.g));\n}", 0, 6);
    public static final q4k r0 = new q4k("vec3 gamma2_6Eotf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * pow(color, vec3(gamma_2_6.g));\n}", 0, 6);
    public static final q4k s0 = new q4k("vec3 gamma2_6Oetf(vec3 color) {\n    vec3 s = sign(color);\n    color = abs(color);\n    return s * pow(color, vec3(1.0f / gamma_2_6.g));\n}", 0, 6);
    public static final q4k t0 = new q4k("vec3 hlgOotf(vec3 color) {\n    vec3 lumaPoint = vec3(0.2627f, 0.6780f, 0.0593f);\n    float luma = dot(lumaPoint, color.rgb);\n    color.rgb = color.rgb * pow(luma, 0.2f);\n\n    return color;\n}\n\nvec3 hlgEotf(vec3 color) {\n    return mix(pow(color, vec3(2.0f)) / 3.0f, (exp((color - hlg.c) / hlg.a) + hlg.b) / 12.0f, step(1.0f / 2.0f, color));\n}", 0, 6);
    public static final q4k u0 = new q4k("vec3 hlgOotfInv(vec3 color) {\n    vec3 lumaPoint = vec3(0.2627f, 0.6780f, 0.0593f);\n    float luma = dot(lumaPoint, color.rgb);\n    color.rgb = color.rgb * pow(luma, -0.2f / 1.2f);\n\n    return color;\n}\n\nvec3 hlgOetf(vec3 color) {\n    return mix(sqrt(color * 3.0f), hlg.a * log(12.0 * color - hlg.b) + hlg.c, step(1.0f / 12.0f, color));\n}", 0, 6);
    public static final q4k v0 = new q4k("vec3 pqEotf(vec3 color) {\n    vec3 tmp = pow(color, vec3(1.0f / pq.M2));\n    return pow(max(tmp - pq.C1, 0.0f) / (pq.C2 - pq.C3 * tmp), vec3(1.0f / pq.M1));\n}", 0, 6);
    public static final q4k w0 = new q4k("vec3 pqOetf(vec3 color) {\n    vec3 tmp = pow(color, vec3(pq.M1));\n    return pow((pq.C1 + pq.C2 * tmp) / (1.0f + pq.C3 * tmp), vec3(pq.M2));\n}", 0, 6);
    public static final q4k x0 = new q4k("vec3 eotf(vec3 color, int mode) {\n    if (mode == 1) {\n        return hlgOotf(hlgEotf(color.rgb));\n    } else if (mode == 2) {\n        return pqEotf(color.rgb);\n    } else if (mode == 3) {\n        return srgbEotf(color.rgb);\n    } else if (mode == 4) {\n        return bt709Eotf(color.rgb);\n    } else if (mode == 5) {\n        return gamma2_2Eotf(color.rgb);\n    } else if (mode == 6) {\n        return gamma2_6Eotf(color.rgb);\n    } else {\n        return color;\n    }\n}", 0, 6);
    public static final q4k y0 = new q4k("vec3 oetf(vec3 color, int mode) {\n    if (mode == 1) {\n        return hlgOetf(hlgOotfInv(color.rgb));\n    } else if (mode == 2) {\n        return pqOetf(color.rgb);\n    } else if (mode == 3) {\n        return srgbOetf(color.rgb);\n    } else if (mode == 4) {\n        return bt709Oetf(color.rgb);\n    } else if (mode == 5) {\n        return gamma2_2Oetf(color.rgb);\n    } else if (mode == 6) {\n        return gamma2_6Oetf(color.rgb);\n    } else {\n        return color;\n    }\n}", 0, 6);
    public static final q4k z0 = new q4k("vec4 combineUhdr(vec4 color) {\n    vec4 gainColor = texture(uGainmap, vTexCoord);\n    if (uSingleChannel == 1) {\n        gainColor = vec4(gainColor.rrr, 1.0f);\n    }\n\n    vec3 L = mix(uLogRatioMin, uLogRatioMax, pow(gainColor.rgb, uGainmapGamma));\n\n    float targetRatio = uLogDeviceHdrSdrRatio - uLogDisplaySdrRatio;\n    float maxRatio = uLogDisplayHdrRatio - uLogDisplaySdrRatio;\n    float W = clamp(targetRatio / maxRatio, 0.0f, 1.0f);\n    vec3 H = (color.rgb + uEpsilonSdr) * exp(L * W) - uEpsilonHdr;\n\n    // 归一化\n    H *= 1.0f / exp(W * maxRatio);\n\n    return vec4(H, color.a);\n}", 0, 6);
    public static final q4k A0 = new q4k("float multiply(vec2 p0, vec2 p1, vec2 p2){\n    return ((p1.x - p0.x) * (p2.y - p0.y) - (p2.x - p0.x) * (p1.y - p0.y));\n}", 0, 6);
    public static final q4k B0 = new q4k("bool isContain() {\n    vec2 p0 = vec2(vTexCoord.x, vTexCoord.y);\n    vec2 pLT = vec2(uPoint[0][0], uPoint[0][1]);\n    vec2 pLB = vec2(uPoint[1][0], uPoint[1][1]);\n    vec2 pRB = vec2(uPoint[2][0], uPoint[2][1]);\n    vec2 pRT = vec2(uPoint[3][0], uPoint[3][1]);\n    float bT = multiply(pLT, p0, pLB);\n    float bL = multiply(pLB, p0, pRB);\n    float bR = multiply(pRB, p0, pRT);\n    float bB = multiply(pRT, p0, pLT);\n    // 如果当前纹理坐标在四个点组成的向量的同一侧，则认为包含，否则不包含\n    return ((bT < 0.0) && (bL < 0.0) && (bR < 0.0) && (bB < 0.0)) || ((bT > 0.0) && (bL > 0.0) && (bR > 0.0) && (bB > 0.0));\n}", 0, 6);
    public static final q4k C0 = new q4k("vec4 reginClip(vec4 color) {\n    if (uUseReginClip == 0) {\n        return color;\n    }\n    if (isContain() == true) {\n        return color;\n    } else {\n        return vec4(0.0f);\n    }\n}", 0, 6);
    public static final q4k D0 = new q4k("vec4 calcOverlay(vec4 color) {\n    if (uUseOverlay == 0) {\n        return color;\n    }\n    if ((vOverlayTexCoord.x >= 0.0f) && (vOverlayTexCoord.x <= 1.0f) && (vOverlayTexCoord.y >= 0.0f && vOverlayTexCoord.y <= 1.0f)) {\n        vec4 overlayColor = texture(uOverlayTex, vOverlayTexCoord);\n        float alpha = overlayColor.a * uOverlayAlpha;\n        return color * (1.0f - alpha) + overlayColor * uOverlayAlpha;\n    } else {\n        return color;\n    }\n}", 0, 6);
    public static final q4k E0 = new q4k("highp float encodeGain(const highp float y_sdr, const highp float y_hdr, const highp float maxContentBoost , const highp float minContentBoost) {\n    float gain = 1.0f;\n    gain = (y_hdr + EPSILON_RATIO) / (y_sdr + EPSILON_RATIO);\n    gain = clamp(gain, minContentBoost, maxContentBoost);\n    float log2MinContentBoost = log2(minContentBoost);\n    float log2MaxContentBoost = log2(maxContentBoost);\n    float gain_normalized = (log2(gain) - log2MinContentBoost) / (log2MaxContentBoost - log2MinContentBoost);\n    return pow(gain_normalized, 1.0f);\n}", 0, 6);
    public static final q4k F0 = new q4k("highp vec4 encodeGain(const highp vec4 sdr_rgba, const highp vec4 hdr_rgba, const highp float maxContentBoost, const highp float minContentBoost) {\n    float r = encodeGain(sdr_rgba.r, hdr_rgba.r, maxContentBoost, minContentBoost);\n    float g = encodeGain(sdr_rgba.g, hdr_rgba.g, maxContentBoost, minContentBoost);\n    float b = encodeGain(sdr_rgba.b, hdr_rgba.b, maxContentBoost, minContentBoost);\n    return vec4(r,g,b,1.0f);\n}", 0, 6);
    public static final q4k G0 = new q4k("vec3 mappingHdrToSdr(vec3 hdrColor){\n    if(uHdrToSdrMappingType == HDR_TO_SDR_MAPPING_LUT_TYPE_3D_LUT){ // 3dlut 映射的方式\n        vec3 sdrColor = texture(uSampler3dLut, hdrColor).rgb;\n        return sdrColor;\n    }\n    // gamma映射的方式\n    vec3 sdrColor = clamp(hdrColor.rgb * HLG_MAX_VALUE_INT, 0.0, HLG_MAX_VALUE_INT);\n    sdrColor.r = texelFetch(uSampler2dLut, ivec2(sdrColor.r, 0), 0).r;\n    sdrColor.g = texelFetch(uSampler2dLut, ivec2(sdrColor.g, 0), 0).r;\n    sdrColor.b = texelFetch(uSampler2dLut, ivec2(sdrColor.b, 0), 0).r;\n    return sdrColor;\n}", 0, 6);
    public static final q4k H0 = new q4k("void main() {", 0, 6);
    public static final q4k I0 = new q4k("}", 0, 6);
    public static final q4k J0 = new q4k("    gl_Position = uProjectionM * uViewM * uModelM * vec4(aPosition, 1.0f);", 0, 6);
    public static final q4k K0 = new q4k("    vTexCoord = aTexCoord;", 0, 6);
    public static final q4k L0 = new q4k("    color.a = color.a * uMixRatio;", 0, 6);
    public static final q4k M0 = new q4k("    vec4 color = texture(uTex, vTexCoord);", 0, 6);
    public static final q4k N0 = new q4k("    if(uUseCombineUhdr == 1) {\n        color.rgb = eotf(color.rgb, uUhdrSrcMode);\n        color = combineUhdr(color);\n    }", 0, 6);
    public static final q4k O0 = new q4k("    FragColor = color;", 0, 6);
    public static final q4k P0 = new q4k("    vOverlayTexCoord = (uOverlayTexMat * vec4(aTexCoord, 0.0f, 1.0f)).xy;", 0, 6);
    public static final q4k Q0 = new q4k("    color.rgb = eotf(color.rgb, uSrcMode);", 0, 6);
    public static final q4k R0 = new q4k("    color.rgb = uGamutTransform * color.rgb;", 0, 6);
    public static final q4k S0 = new q4k("    color.rgb = min(color.rgb, uDestClamp);", 0, 6);
    public static final q4k T0 = new q4k("    color.rgb *= (uDestClamp / uClamp);", 0, 6);
    public static final q4k U0 = new q4k("    color.rgb = oetf(color.rgb, uDestMode);", 0, 6);
    public static final q4k V0 = new q4k("    color = reginClip(color);", 0, 6);
    public static final q4k W0 = new q4k("    color = calcOverlay(color);", 0, 6);
    public static final q4k X0 = new q4k("    // step1 计算bt2020线性色域转p3-hlg的HDR颜色\n    vec3 linearHdrColor = clamp(bt2020LinearToP3HlgGamutTransform * color.rgb, 0.0, 1.0); // 转色域\n    vec3 hdrColor = hlgOetf(hlgOotfInv(vec3(linearHdrColor))); // oetf\n    \n    // 颜色补偿\n    hdrColor = uCCMData * hdrColor;\n    \n    // step2 计算p3-hlg的HDR颜色转sdr的颜色，通过gamma/3dLut从p3-hlg的HDR颜色到p3-sdr的颜色\n    vec3 sdrColor = mappingHdrToSdr(hdrColor.rgb);\n\n    // step3 计算增益图（需提供 同一线性的 hdr和sdr）\n    // step3.1 p3-hlg线性转p3线性颜色\n    linearHdrColor.rgb *= HLG_SDR_MAX_LUMINANCE_RATIO;\n    linearHdrColor.rgb = min(linearHdrColor.rgb, HLG_SDR_MAX_LUMINANCE_RATIO);\n    // step3.2 p3-sdr转p3线性颜色\n    vec3 linearSdrColor = vec3(sdrColor);\n    linearSdrColor = srgbEotf(linearSdrColor.rgb); // eotf\n    linearSdrColor.rgb = min(linearSdrColor.rgb, 1.0);\n    // step3.3 计算增益图(srgb)\n    vec3 gainmapColor = encodeGain(vec4(linearSdrColor, 1.0f), vec4(linearHdrColor, 1.0f), HLG_SDR_MAX_LUMINANCE_RATIO, 1.0).rgb;\n    \n    // step4 计算最终的UHDR颜色\n    vec3 L = mix(defaultGainmapParams.logRatioMin, defaultGainmapParams.logRatioMax,\n        pow(gainmapColor, defaultGainmapParams.gainmapGamma));\n    float targetRatio = uLogDeviceHdrSdrRatio - defaultGainmapParams.logDisplaySdrRatio;\n    float maxRatio = defaultGainmapParams.logDisplayHdrRatio - defaultGainmapParams.logDisplaySdrRatio;\n    float W = clamp(targetRatio / maxRatio, 0.0f, 1.0f);\n    vec3 linearUhdrColor = (linearSdrColor + defaultGainmapParams.epsilonSdr) * exp(L * W) - defaultGainmapParams.epsilonHdr;\n    linearUhdrColor *= 1.0f / exp(W * maxRatio); // 归一化\n    \n    // step5 输出bt2020线性颜色\n    color.rgb = clamp(p3LinearToBt2020LinearTransform * linearUhdrColor, 0.0f, 1.0f);", 0, 6);

    static {
        q4k q4k = new q4k("#version 300 es\nprecision highp float;\nprecision highp int;", 0, 6);
        d = q4k;
        f = new q4k(1, Integer.valueOf(q4k.a()), "#version 300 es\n#extension GL_OES_EGL_image_external_essl3: require\nprecision highp float;\nprecision highp int;");
        q4k q4k2 = new q4k("uniform sampler2D uTex;", 0, 6);
        p = q4k2;
        q = new q4k(1, Integer.valueOf(q4k2.a()), "uniform samplerExternalOES uTex;");
        new q4k("uniform sampler2D sdrTexture;", 0, 6);
        new q4k("uniform sampler2D hdrTexture;", 0, 6);
        new q4k("uniform int gainmapType;", 0, 6);
        new q4k("uniform float gainmapGamma;", 0, 6);
        new q4k("const highp float HLG_MAX_LUMINANCE = 1000.0f;", 0, 6);
        new q4k("const highp float SDR_MAX_LUMINANCE = 203.0f;", 0, 6);
        new q4k("    mediump vec4 sdr_rgba = texture(sdrTexture, vTexCoord);", 0, 6);
        new q4k("    mediump vec4 hdr_rgba = texture(hdrTexture, vTexCoord);", 0, 6);
        new q4k("    float maxContentBoost = HLG_MAX_LUMINANCE / SDR_MAX_LUMINANCE;", 0, 6);
        new q4k("    float minContentBoost = 1.0f;", 0, 6);
        new q4k("    if (gainmapType == 2) {\n        FragColor = encodeGain(sdr_rgba, hdr_rgba, maxContentBoost, minContentBoost);\n    } else if (gainmapType == 1) {\n        float sdr_lum = max(sdr_rgba.r, max(sdr_rgba.g, sdr_rgba.b));\n        float hdr_lum = max(hdr_rgba.r, max(hdr_rgba.g, hdr_rgba.b));\n        FragColor = vec4(encodeGain(sdr_lum, hdr_lum, maxContentBoost, minContentBoost));\n    } else {\n        vec3 lumaPoint = vec3(0.2126, 0.7152, 0.0722);\n        float sdr_y_nits = dot(lumaPoint, sdr_rgba.rgb) * SDR_MAX_LUMINANCE;\n        float hdr_y_nits = dot(lumaPoint, hdr_rgba.rgb) * SDR_MAX_LUMINANCE;\n        FragColor = vec4(encodeGain(sdr_y_nits, hdr_y_nits, maxContentBoost, minContentBoost));\n    }", 0, 6);
        new q4k("    color.rgb = clamp(color.rgb * HLG_MAX_VALUE_INT, 0.0, HLG_MAX_VALUE_INT);\n    color.r = texelFetch(uSampler2dLut, ivec2(color.r, 0), 0).r;\n    color.g = texelFetch(uSampler2dLut, ivec2(color.g, 0), 0).r;\n    color.b = texelFetch(uSampler2dLut, ivec2(color.b, 0), 0).r;\n    color.a = 1.0;", 0, 6);
    }

    public q4k(int i2, Integer num, String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.f8809a = str;
        this.b = i2;
        this.c = num;
    }

    public final int a() {
        Integer num = this.c;
        if (num != null) {
            return num.intValue();
        }
        return this.f8809a.hashCode();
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
        if (!Intrinsics.areEqual(q4k.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl2.render.shader.ShaderFrag");
        q4k q4k = (q4k) obj;
        if (Intrinsics.areEqual(this.f8809a, q4k.f8809a) && this.b == q4k.b && Intrinsics.areEqual(this.c, q4k.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int hashCode = ((this.f8809a.hashCode() * 31) + this.b) * 31;
        Integer num = this.c;
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = 0;
        }
        return hashCode + i2;
    }

    public final String toString() {
        return this.f8809a;
    }

    public /* synthetic */ q4k(String str, int i2, int i3) {
        this((i3 & 2) != 0 ? 0 : i2, (Integer) null, str);
    }
}
