package com.oplus.gallery.cobox.technologies;

import android.hardware.DataSpace;
import com.meicam.sdk.NvsCaptionSpan;
import com.oplus.aiunit.vision.bzl;
import com.oplus.aiunit.vision.f38;
import com.oplus.aiunit.vision.f65;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.lyc;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.pri;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.vyl;
import com.oplus.aiunit.vision.wj4;
import com.oplus.aiunit.vision.xj9;
import com.oplus.aiunit.vision.xtl;
import com.oplus.aiunit.vision.y4k;
import com.oplus.aiunit.vision.yfb;
import com.oplus.aiunit.vision.zfb;
import com.oplus.gallery.cobox.technologies.ImageRenderingScope;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* compiled from: ImageOutlinePass.kt */
@SourceDebugExtension({"SMAP\nImageOutlinePass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageOutlinePass.kt\ncom/oplus/gallery/cobox/technologies/ImageOutlinePass\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1010:1\n1#2:1011\n*E\n"})
/* loaded from: classes8.dex */
public final class f extends pri {
    public final yfb D;
    public final yfb E;
    public final yfb w;
    public final yfb x;
    public static final /* synthetic */ KProperty<Object>[] G = {it1.a(f.class, "drawViewport", "getDrawViewport()Lcom/oplus/gallery/cobox/math3d/geometry/Rect;", 0), it1.a(f.class, "drawBound", "getDrawBound()Lcom/oplus/gallery/cobox/math3d/geometry/Rect;", 0), it1.a(f.class, "cameraPose", "getCameraPose()Lcom/oplus/gallery/cobox/technologies/ImageRenderingScope$CameraPose;", 0), it1.a(f.class, "alpha", "getAlpha()F", 0), it1.a(f.class, "depth", "getDepth()I", 0), it1.a(f.class, "outlineMode", "getOutlineMode()Lcom/oplus/gallery/cobox/technologies/ImageRenderingScope$OutlineMode;", 0), it1.a(f.class, "outlineMask", "getOutlineMask()Lcom/oplus/gallery/cobox/gfx/runtime/res/Texture;", 0), Reflection.property1(new PropertyReference1Impl(f.class, NvsCaptionSpan.SPAN_TYPE_OUTLINE_COLOR, "getOutlineColor()Lcom/oplus/gallery/cobox/math3d/color/Color;", 0)), it1.a(f.class, NvsCaptionSpan.SPAN_TYPE_OUTLINE_WIDTH, "getOutlineWidth()F", 0), it1.a(f.class, "usage", "getUsage()Lcom/oplus/gallery/cobox/technologies/ImageRenderingScope$Usage;", 0)};
    public static final a F = new a();
    public static final y4k H = new y4k("#version 300 es\n                #line 3 1\n                layout (location = 0) in vec3 aPos;\n                layout (location = 2) in vec2 aUv;\n\n                uniform highp mat4 uMvp;\n                uniform highp mat3 uTexMainUvTransform;\n\n                out vec3 vMainUv;\n                out vec2 vOutlineUv;\n\n                void main() {\n                    gl_Position = uMvp * vec4(aPos, 1.0);\n                    vMainUv     = uTexMainUvTransform * vec3(aUv, 1.0);\n                    vOutlineUv  = aUv;\n                }\n            ", "#version 300 es\n                #line 3 2\n                #extension GL_OES_EGL_image_external_essl3: require\n                \n                precision highp float;\n                precision highp int;\n                \n                struct TfParams {\n                    float a, b, c, d, e, f, g;\n                };\n                \n                struct HlgTfParams {\n                    float a, b, c;\n                };\n                \n                struct PqTfParams {\n                    float M1, M2, C1, C2, C3;\n                };\n                \n                const TfParams srgb = TfParams(1.0f / 1.055f, 0.055f / 1.055f, 1.0f / 12.92f, 0.04045f, 0.0f, 0.0f, 2.4f);\n                const TfParams gamma_2_2 = TfParams(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.2f);\n                const TfParams gamma_2_6 = TfParams(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.6f);\n                const TfParams gamma_2_8 = TfParams(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.8f);\n                const TfParams bt709 = TfParams(1.0f / 1.099f, 0.099f / 1.099f, 1.0f / 4.5f, 0.081f, 0.0f, 0.0f, 1.0f / 0.45f);\n                const HlgTfParams hlg = HlgTfParams(0.17883277f, 0.28466892f, 0.55991073f);\n                const PqTfParams pq = PqTfParams((2610.0f / 4096.0f) / 4.0f, (2523.0f / 4096.0f) * 128.0f, (3424.0f / 4096.0f), (2413.0f / 4096.0f) * 32.0f, (2392.0f / 4096.0f) * 32.0f);\n                \n                const mat3 d65Bt601_525ToBt601_625 = mat3(\n                    0.9006555, 0.017771667, -0.0018533412,\n                    0.088809654, 0.9657965, -0.01595094,\n                    0.010534674, 0.016431872, 1.0178043\n                );\n                \n                const mat3 d65Bt601_525ToSrgb = mat3(\n                    0.93954194, 0.017771667, -0.0016218591,\n                    0.050183136, 0.96579635, -0.0043706074,\n                    0.010274947, 0.01643186, 1.0059922\n                );\n                \n                const mat3 d65Bt601_525ToP3 = mat3(\n                    0.7758884, 0.048368253, 0.015862245,\n                    0.21274322, 0.9354044, 0.066811055,\n                    0.011367917, 0.016227514, 0.9173267\n                );\n                \n                const mat3 d65Bt601_525ToBt2020 = mat3(\n                    0.5952524, 0.08124157, 0.015514484,\n                    0.34932485, 0.8915104, 0.081925735,\n                    0.055423066, 0.027248098, 0.90255994\n                );\n                \n                const mat3 d65Bt601_625ToBt601_525 = mat3(\n                    1.1123035, -0.020496536, 0.0017041955,\n                    -0.102444604, 1.0370265, 0.016065612,\n                    -0.009858847, -0.016530074, 0.98222995\n                );\n                \n                const mat3 d65Bt601_625ToSrgb = mat3(\n                    1.044045, 1.17579475E-8, -5.5879354E-9,\n                    -0.04404474, 0.9999999, 0.01179564,\n                    0.0, 7.450581E-9, 0.9882041\n                );\n                \n                const mat3 d65Bt601_625ToP3 = mat3(\n                    0.8586823, 0.03465528, 0.017837543,\n                    0.14131749, 0.9653448, 0.08239728,\n                    -1.1920929E-7, 5.5879354E-9, 0.89976513\n                );\n                \n                const mat3 d65Bt601_625ToBt2020 = mat3(\n                    0.655036, 0.07213882, 0.017115764,\n                    0.30216923, 0.9166349, 0.09786999,\n                    0.04279533, 0.011226237, 0.88501436\n                );\n                \n                const mat3 d65SrgbToBt601_525 = mat3(\n                    1.0653789, -0.019631874, 0.0016322993,\n                    -0.05540257, 1.0363592, 0.0044131875,\n                    -0.009976506, -0.016727377, 0.9939544\n                );\n                \n                const mat3 d65SrgbToBt601_625 = mat3(\n                    0.95781314, 7.3341653E-9, 1.8626451E-9,\n                    0.042186562, 1.0000001, -0.011936441,\n                    0.0, 0.0, 1.0119365\n                );\n                \n                const mat3 d65SrgbToP3 = mat3(\n                    0.82245725, 0.03319327, 0.017085034,\n                    0.17754236, 0.96680695, 0.072409794,\n                    -8.940697E-8, 3.7252903E-9, 0.91050524\n                );\n                \n                const mat3 d65SrgbToBt2020 = mat3(\n                    0.627402, 0.069095485, 0.016393704,\n                    0.32929218, 0.91954416, 0.088028125,\n                    0.043306172, 0.011360239, 0.89557844\n                );\n                \n                const mat3 d65P3ToBt601_525 = mat3(\n                    1.307559, -0.06730458, -0.017708125,\n                    -0.29660162, 1.085676, -0.073943555,\n                    -0.010957122, -0.018371541, 1.0916516\n                );\n                \n                const mat3 d65P3ToBt601_625 = mat3(\n                    1.1714964, -0.042055964, -0.019373182,\n                    -0.17149623, 1.0420561, -0.0920279,\n                    5.9604645E-8, -1.1175871E-8, 1.1114012\n                );\n                \n                const mat3 d65P3ToSrgb = mat3(\n                    1.2249471, -0.042055964, -0.019640747,\n                    -0.22494681, 1.0420557, -0.07865065,\n                    5.9604645E-8, -7.450581E-9, 1.0982913\n                );\n                \n                const mat3 d65P3ToBt2020 = mat3(\n                    0.7538351, 0.0457429, -0.0012105135,\n                    0.19860266, 0.9417801, 0.01760469,\n                    0.047562808, 0.01247685, 0.98360604\n                );\n                \n                const mat3 d65Bt2020ToBt601_525 = mat3(\n                    1.776139, -0.16137052, -0.01588314,\n                    -0.68783885, 1.1873059, -0.095948696,\n                    -0.088300765, -0.025935318, 1.1118317\n                );\n                \n                const mat3 d65Bt2020ToBt601_625 = mat3(\n                    1.5851909, -0.124547094, -0.016883709,\n                    -0.51507235, 1.1328955, -0.11532085,\n                    -0.07011914, -0.008347999, 1.1322045\n                );\n                \n                const mat3 d65Bt2020ToSrgb = mat3(\n                    1.6604959, -0.124547064, -0.018153671,\n                    -0.5876567, 1.1328952, -0.10059731,\n                    -0.07283983, -0.008348003, 1.1187506\n                );\n                \n                const mat3 d65Bt2020ToP3 = mat3(\n                    1.3435745, -0.06529567, 0.0028221924,\n                    -0.2821856, 1.0757846, -0.019601798,\n                    -0.061389863, -0.010488693, 1.0167794\n                );\n\n                const int TRANSFORM_NONE = 0;\n                const int TRANSFORM_D65_BT601_525_TO_BT601_625 = 1;\n                const int TRANSFORM_D65_BT601_525_TO_SRGB = 2;\n                const int TRANSFORM_D65_BT601_525_TO_P3 = 3;\n                const int TRANSFORM_D65_BT601_525_TO_BT2020 = 4;\n                const int TRANSFORM_D65_BT601_625_TO_BT601_525 = 5;\n                const int TRANSFORM_D65_BT601_625_TO_SRGB = 6;\n                const int TRANSFORM_D65_BT601_625_TO_P3 = 7;\n                const int TRANSFORM_D65_BT601_625_TO_BT2020 = 8;\n                const int TRANSFORM_D65_SRGB_TO_BT601_525 = 9;\n                const int TRANSFORM_D65_SRGB_TO_BT601_625 = 10;\n                const int TRANSFORM_D65_SRGB_TO_P3 = 11;\n                const int TRANSFORM_D65_SRGB_TO_BT2020 = 12;\n                const int TRANSFORM_D65_P3_TO_BT601_525 = 13;\n                const int TRANSFORM_D65_P3_TO_BT601_625 = 14;\n                const int TRANSFORM_D65_P3_TO_SRGB = 15;\n                const int TRANSFORM_D65_P3_TO_BT2020 = 16;\n                const int TRANSFORM_D65_BT2020_TO_BT601_525 = 17;\n                const int TRANSFORM_D65_BT2020_TO_BT601_625 = 18;\n                const int TRANSFORM_D65_BT2020_TO_SRGB = 19;\n                const int TRANSFORM_D65_BT2020_TO_P3 = 20;\n                \n                const int TRANSFER_LINEAR = 0;\n                const int TRANSFER_HLG = 1;\n                const int TRANSFER_PQ = 2;\n                const int TRANSFER_SRGB = 3;\n                const int TRANSFER_BT709 = 4;\n                const int TRANSFER_GAMMA_2_2 = 5;\n                const int TRANSFER_GAMMA_2_6 = 6;\n                const int TRANSFER_GAMMA_2_8 = 7;\n\n                const int OUTLINE_MODE_NONE = 0;\n                const int OUTLINE_MODE_MASK = 1;\n                const int OUTLINE_MODE_RECT = 2;\n                \n                const vec4 TRANSPARENT = vec4(0.0);\n                const vec4 COLOR_BLACK = vec4(0.0, 0.0, 0.0, 1.0);\n                const vec4 UV_BOUNDARY = vec4(0.0, 0.0, 1.0, 1.0);\n                \n                // region FS: sampleColor\n                uniform bool uHasMain;\n                uniform bool uIsOesMain;\n                uniform highp sampler2D uTexMain;\n                uniform highp samplerExternalOES uTexMainOes;\n                // endregion FS: sampleColor\n                \n                // region FS: bg::gamut convert\n                uniform float uOutlineLumaScale;\n                uniform int uOutlineTransfer;\n                uniform int uOutlineToDstTransform;\n                uniform int uDstTransfer;\n                // endregion FS: bg::gamut convert\n                \n                // region FS: main\n                uniform int uOutlineMode;\n                uniform highp vec4 uOutlineColor;\n                uniform highp float uOutlineHSize;\n                uniform highp float uOutlineVSize;\n                uniform highp float uAlpha;\n                // endregion FS: main\n                \n                in vec3 vMainUv;\n                in vec2 vOutlineUv;\n                layout (location = 0) out vec4 fragMainColor;\n                \n                vec3 srgbEotf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * mix(srgb.c * color + srgb.f, pow(srgb.a * color + srgb.b, vec3(srgb.g)) + srgb.e, step(srgb.d, color));\n                }\n                \n                vec3 srgbOetf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * mix((color - srgb.f) / srgb.c, (pow(color - srgb.e, vec3(1.0f / srgb.g)) - srgb.b) / srgb.a, step(srgb.d * srgb.c, color));\n                }\n                \n                vec3 hlgOotf(vec3 color) {\n                    vec3 lumaPoint = vec3(0.2627f, 0.6780f, 0.0593f);\n                    float luma = dot(lumaPoint, color.rgb);\n                    color.rgb = color.rgb * pow(luma, 0.2f);\n                    return color;\n                }\n                \n                vec3 hlgEotf(vec3 color) {\n                    return mix(pow(color, vec3(2.0f)) / 3.0f, (exp((color - hlg.c) / hlg.a) + hlg.b) / 12.0f, step(1.0f / 2.0f, color));\n                }\n                \n                vec3 hlgOotfInv(vec3 color) {\n                    vec3 lumaPoint = vec3(0.2627f, 0.6780f, 0.0593f);\n                    float luma = dot(lumaPoint, color.rgb);\n                    color.rgb = color.rgb * pow(max(luma, 1e-6), -0.2f / 1.2f);\n                    return color;\n                }\n                \n                vec3 hlgOetf(vec3 color) {\n                    return mix(sqrt(color * 3.0f), hlg.a * log(12.0 * color - hlg.b) + hlg.c, step(1.0f / 12.0f, color));\n                }\n                \n                vec3 pqEotf(vec3 color) {\n                    vec3 tmp = pow(color, vec3(1.0f / pq.M2));\n                    return pow(max(tmp - pq.C1, 0.0f) / (pq.C2 - pq.C3 * tmp), vec3(1.0f / pq.M1));\n                }\n                \n                vec3 pqOetf(vec3 color) {\n                    vec3 tmp = pow(color, vec3(pq.M1));\n                    return pow((pq.C1 + pq.C2 * tmp) / (1.0f + pq.C3 * tmp), vec3(pq.M2));\n                }\n                \n                vec3 bt709Eotf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * mix(bt709.c * color + bt709.f, pow(bt709.a * color + bt709.b, vec3(bt709.g)) + bt709.e, step(bt709.d, color));\n                }\n                \n                vec3 bt709Oetf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * mix((color - bt709.f) / bt709.c, (pow(color - bt709.e, vec3(1.0f / bt709.g)) - bt709.b) / bt709.a, step(bt709.d * bt709.c, color));\n                }\n                \n                vec3 gamma2_2Eotf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(gamma_2_2.g));\n                }\n                \n                vec3 gamma2_2Oetf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(1.0f / gamma_2_2.g));\n                }\n                \n                vec3 gamma2_6Eotf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(gamma_2_6.g));\n                }\n                \n                vec3 gamma2_6Oetf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(1.0f / gamma_2_6.g));\n                }\n                \n                vec3 gamma2_8Eotf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(gamma_2_8.g));\n                }\n                \n                vec3 gamma2_8Oetf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(1.0f / gamma_2_8.g));\n                }\n                \n                vec3 eotf(vec3 color, int mode) {\n                    if (mode == TRANSFER_HLG) {\n                        return hlgOotf(hlgEotf(color));\n                    } else if (mode == TRANSFER_PQ) {\n                        return pqEotf(color);\n                    } else if (mode == TRANSFER_SRGB) {\n                        return srgbEotf(color);\n                    } else if (mode == TRANSFER_BT709) {\n                        return bt709Eotf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_2) {\n                        return gamma2_2Eotf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_6) {\n                        return gamma2_6Eotf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_8) {\n                        return gamma2_8Eotf(color);\n                    } else {\n                        return color;\n                    }\n                }\n                \n                vec3 oetf(vec3 color, int mode) {\n                    if (mode == TRANSFER_HLG) {\n                        return hlgOetf(hlgOotfInv(color));\n                    } else if (mode == TRANSFER_PQ) {\n                        return pqOetf(color);\n                    } else if (mode == TRANSFER_SRGB) {\n                        return srgbOetf(color);\n                    } else if (mode == TRANSFER_BT709) {\n                        return bt709Oetf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_2) {\n                        return gamma2_2Oetf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_6) {\n                        return gamma2_6Oetf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_8) {\n                        return gamma2_8Oetf(color);\n                    } else {\n                        return color;\n                    }\n                }\n                \n                vec3 gamut(vec3 color, int mode) {\n                    if (mode == TRANSFORM_NONE) {\n                        return color;\n                    } else if (mode == TRANSFORM_D65_BT601_525_TO_BT601_625) {\n                        return d65Bt601_525ToBt601_625 * color;\n                    } else if (mode == TRANSFORM_D65_BT601_525_TO_SRGB) {\n                        return d65Bt601_525ToSrgb * color;\n                    } else if (mode == TRANSFORM_D65_BT601_525_TO_P3) {\n                        return d65Bt601_525ToP3 * color;\n                    } else if (mode == TRANSFORM_D65_BT601_525_TO_BT2020) {\n                        return d65Bt601_525ToBt2020 * color;\n                    } else if (mode == TRANSFORM_D65_BT601_625_TO_BT601_525) {\n                        return d65Bt601_625ToBt601_525 * color;\n                    } else if (mode == TRANSFORM_D65_BT601_625_TO_SRGB) {\n                        return d65Bt601_625ToSrgb * color;\n                    } else if (mode == TRANSFORM_D65_BT601_625_TO_P3) {\n                        return d65Bt601_625ToP3 * color;\n                    } else if (mode == TRANSFORM_D65_BT601_625_TO_BT2020) {\n                        return d65Bt601_625ToBt2020 * color;\n                    } else if (mode == TRANSFORM_D65_SRGB_TO_BT601_525) {\n                        return d65SrgbToBt601_525 * color;\n                    } else if (mode == TRANSFORM_D65_SRGB_TO_BT601_625) {\n                        return d65SrgbToBt601_625 * color;\n                    } else if (mode == TRANSFORM_D65_SRGB_TO_P3) {\n                        return d65SrgbToP3 * color;\n                    } else if (mode == TRANSFORM_D65_SRGB_TO_BT2020) {\n                        return d65SrgbToBt2020 * color;\n                    } else if (mode == TRANSFORM_D65_P3_TO_BT601_525) {\n                        return d65P3ToBt601_525 * color;\n                    } else if (mode == TRANSFORM_D65_P3_TO_BT601_625) {\n                        return d65P3ToBt601_625 * color;\n                    } else if (mode == TRANSFORM_D65_P3_TO_SRGB) {\n                        return d65P3ToSrgb * color;\n                    } else if (mode == TRANSFORM_D65_P3_TO_BT2020) {\n                        return d65P3ToBt2020 * color;\n                    } else if (mode == TRANSFORM_D65_BT2020_TO_BT601_525) {\n                        return d65Bt2020ToBt601_525 * color;\n                    } else if (mode == TRANSFORM_D65_BT2020_TO_BT601_625) {\n                        return d65Bt2020ToBt601_625 * color;\n                    } else if (mode == TRANSFORM_D65_BT2020_TO_SRGB) {\n                        return d65Bt2020ToSrgb * color;\n                    } else if (mode == TRANSFORM_D65_BT2020_TO_P3) {\n                        return d65Bt2020ToP3 * color;\n                    } else {\n                        return color;\n                    }\n                }\n\n                vec4 sampleOutlineColor() {\n                    // 外边框，需要预乘\n                    vec4 mainColor = vec4(uOutlineColor.rgb * uOutlineColor.a, uOutlineColor.a);\n                    vec4 resultColor = mainColor;\n                    resultColor.rgb = eotf(resultColor.rgb, uOutlineTransfer);\n                    resultColor.rgb = gamut(resultColor.rgb, uOutlineToDstTransform);\n                    resultColor.rgb *= uOutlineLumaScale;\n                    resultColor.rgb = oetf(resultColor.rgb, uDstTransfer);\n                    return resultColor;\n                }\n                \n                vec4 sampleOutlineMaskOrDefault(vec2 uv, vec4 defaultColor) {\n                    if (uHasMain) {\n                        return uIsOesMain ? texture(uTexMainOes, uv) : texture(uTexMain, uv);\n                    } else {\n                        return defaultColor;\n                    }\n                }\n                \n                void main() {\n                    vec4 outFragColor = TRANSPARENT;\n                \n                    // 边框色\n                    vec4 outlineColor = sampleOutlineColor();\n                    \n                    if (uOutlineMode == OUTLINE_MODE_MASK) {\n                        vec2 mainUv    = vMainUv.xy / vMainUv.z;\n                        vec4 maskColor = sampleOutlineMaskOrDefault(mainUv, TRANSPARENT);\n                        outlineColor   = outlineColor * maskColor.a;\n                    } else if (uOutlineMode == OUTLINE_MODE_RECT) {\n                        float hOutline  = step(uOutlineHSize, vOutlineUv.x) * step(uOutlineHSize, 1.0 - vOutlineUv.x);\n                        float vOutline  = step(uOutlineVSize, vOutlineUv.y) * step(uOutlineVSize, 1.0 - vOutlineUv.y);\n                        float isInRange = hOutline * vOutline;\n                        outlineColor    = outlineColor * (1.0 - isInRange);\n                    } else {\n                        outlineColor = TRANSPARENT;\n                    }\n                \n                    // 整体透明度\n                    outFragColor = outlineColor * uAlpha;\n                \n                    fragMainColor = outFragColor;\n                }\n            ");
    public final g38 p = g38.a.a();
    public final g38 q = g38.a.a();
    public final g38 r = g38.a.a();
    public final f38 s = f38.a.a();
    public final bzl t = new bzl();
    public final String u = "ImageOutline";
    public final yfb v = a.b(F, new tii());
    public final yfb y = a.a(Float.valueOf(1.0f), new Function1<Float, Unit>(this) { // from class: com.oplus.gallery.cobox.technologies.f.c
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            f fVar = (f) this.receiver;
            a aVar = f.F;
            fVar.getClass();
            fVar.j(RangesKt.coerceIn(f, 0.0f, 1.0f), "uAlpha");
        }
    });
    public final yfb z = a.a(0, new Function1<Integer, Unit>(this) { // from class: com.oplus.gallery.cobox.technologies.f.d
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            a aVar = f.F;
            ((f) this.receiver).getClass();
            if (!(i >= 0 && i < 256)) {
                throw new IllegalArgumentException(onb.a("depth(", i, ") must be in [0, 255]"));
            }
        }
    });
    public final yfb A = a.a(ImageRenderingScope.OutlineMode.None, new Function1<ImageRenderingScope.OutlineMode, Unit>(this) { // from class: com.oplus.gallery.cobox.technologies.f.g
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageRenderingScope.OutlineMode outlineMode) {
            invoke(outlineMode);
            return Unit.INSTANCE;
        }

        public final void invoke(ImageRenderingScope.OutlineMode outlineMode) {
            Intrinsics.checkNotNullParameter(outlineMode, "p0");
            f fVar = (f) this.receiver;
            a aVar = f.F;
            fVar.getClass();
            int i = b.f13834a[outlineMode.ordinal()];
            int i2 = 1;
            if (i == 1) {
                i2 = 0;
            } else if (i != 2) {
                if (i == 3) {
                    i2 = 2;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            fVar.k(i2, "uOutlineMode");
        }
    });
    public final yfb B = a.a(null, new Function1<vyl, Unit>(this) { // from class: com.oplus.gallery.cobox.technologies.f.f
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(vyl vyl) {
            invoke(vyl);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:0x003b, code lost:
            if ((!com.oplus.aiunit.vision.vyl.e.b.b(r6.getType())) != false) goto L_0x003f;
         */
        /* JADX WARNING: Removed duplicated region for block: B:10:0x001f  */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x0030  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0041  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.vyl r6) {
            /*
                r5 = this;
                java.lang.Object r5 = r5.receiver
                com.oplus.gallery.cobox.technologies.f r5 = (com.oplus.gallery.cobox.technologies.f) r5
                com.oplus.gallery.cobox.technologies.f$a r0 = com.oplus.gallery.cobox.technologies.f.F
                r0 = 0
                r1 = 1
                if (r6 == 0) goto L_0x0015
                r5.getClass()
                boolean r2 = r6.isValid()
                if (r2 != r1) goto L_0x0015
                r2 = r1
                goto L_0x0016
            L_0x0015:
                r2 = r0
            L_0x0016:
                java.lang.String r3 = "uHasMain"
                r5.p(r3, r2)
                r2 = 0
                if (r6 == 0) goto L_0x002d
                kotlin.Lazy<java.util.List<com.oplus.aiunit.vision.vyl$e>> r3 = com.oplus.aiunit.vision.vyl.e.b
                com.oplus.aiunit.vision.vyl$e r3 = r6.getType()
                boolean r3 = com.oplus.aiunit.vision.vyl.e.b.b(r3)
                if (r3 == 0) goto L_0x002d
                r3 = r6
                goto L_0x002e
            L_0x002d:
                r3 = r2
            L_0x002e:
                if (r6 == 0) goto L_0x003e
                kotlin.Lazy<java.util.List<com.oplus.aiunit.vision.vyl$e>> r4 = com.oplus.aiunit.vision.vyl.e.b
                com.oplus.aiunit.vision.vyl$e r4 = r6.getType()
                boolean r4 = com.oplus.aiunit.vision.vyl.e.b.b(r4)
                r4 = r4 ^ r1
                if (r4 == 0) goto L_0x003e
                goto L_0x003f
            L_0x003e:
                r6 = r2
            L_0x003f:
                if (r3 == 0) goto L_0x0048
                boolean r2 = r3.isValid()
                if (r2 != r1) goto L_0x0048
                r0 = r1
            L_0x0048:
                java.lang.String r1 = "uIsOesMain"
                r5.p(r1, r0)
                java.lang.String r0 = "uTexMainOes"
                r5.o(r0, r3)
                java.lang.String r0 = "uTexMain"
                r5.o(r0, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.technologies.f.C0735f.invoke(com.oplus.aiunit.vision.vyl):void");
        }
    });
    public final yfb C = a.a(wj4.g.c(0.0f, 0.0f, 0.0f, 0.0f), new Function1<wj4, Unit>(this) { // from class: com.oplus.gallery.cobox.technologies.f.e
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(wj4 wj4) {
            invoke(wj4);
            return Unit.INSTANCE;
        }

        public final void invoke(wj4 wj4) {
            a aVar = f.F;
            ((f) this.receiver).n("uOutlineColor", wj4);
        }
    });

    /* compiled from: ImageOutlinePass.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static yfb a(Object obj, Function1 function1) {
            return zfb.c(obj, new e(function1), true, true);
        }

        public static /* synthetic */ yfb b(a aVar, Object obj) {
            d dVar = d.INSTANCE;
            aVar.getClass();
            return a(obj, dVar);
        }
    }

    /* compiled from: ImageOutlinePass.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13834a;

        static {
            int[] iArr = new int[ImageRenderingScope.OutlineMode.values().length];
            try {
                iArr[ImageRenderingScope.OutlineMode.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageRenderingScope.OutlineMode.Mask.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageRenderingScope.OutlineMode.Rect.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13834a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(xj9 xj9) {
        super(xj9);
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        LinkedList linkedList = g38.g;
        LinkedList linkedList2 = f38.f;
        tii tii = new tii();
        d dVar = d.INSTANCE;
        this.w = a.a(tii, dVar);
        this.x = a.a(new ImageRenderingScope.a(0), dVar);
        Lazy<wj4> lazy = wj4.d;
        this.D = a.a(Float.valueOf(0.0f), dVar);
        this.E = a.a(ImageRenderingScope.Usage.Unspecified, dVar);
    }

    @Override // com.oplus.aiunit.vision.pri
    public final String a() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.pri
    public final void d(xtl.a aVar) {
        pri.c cVar;
        pri.l lVar;
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
        pri.h.b bVar = pri.h.b.b;
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.i = bVar;
        pri.d.c cVar2 = pri.d.c.c;
        Intrinsics.checkNotNullParameter(cVar2, "<set-?>");
        this.e = cVar2;
        pri.e.a aVar2 = pri.e.a.b;
        Intrinsics.checkNotNullParameter(aVar2, "<set-?>");
        this.f = aVar2;
        pri.j.b bVar2 = pri.j.b.d;
        Intrinsics.checkNotNullParameter(bVar2, "<set-?>");
        this.g = bVar2;
        pri.a.b bVar3 = pri.a.b.d;
        Intrinsics.checkNotNullParameter(bVar3, "<set-?>");
        this.h = bVar3;
        pri.b.a aVar3 = pri.b.a.f8640a;
        Intrinsics.checkNotNullParameter(aVar3, "<set-?>");
        this.d = aVar3;
        if (s().u2()) {
            cVar = pri.c.a.f8642a;
        } else {
            cVar = new pri.c.C0398c(s());
        }
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.c = cVar;
        KProperty<?>[] kPropertyArr = G;
        KProperty<?> kProperty = kPropertyArr[0];
        yfb yfb = this.v;
        if (((tii) yfb.getValue(this, kProperty)).u2()) {
            lVar = pri.l.b.f8658a;
        } else {
            lVar = new pri.l.a((tii) yfb.getValue(this, kPropertyArr[0]));
        }
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.b = lVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0043, code lost:
        if (r0 == false) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0046, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002b, code lost:
        if (u() <= 0.0f) goto L_0x0048;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x007d A[RETURN] */
    @Override // com.oplus.aiunit.vision.pri
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(com.oplus.aiunit.vision.xtl.a r5) {
        /*
            r4 = this;
            java.lang.String r0 = "drawContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.oplus.gallery.cobox.technologies.f.G
            r1 = 5
            r0 = r0[r1]
            com.oplus.aiunit.vision.yfb r1 = r4.A
            java.lang.Object r0 = r1.getValue(r4, r0)
            com.oplus.gallery.cobox.technologies.ImageRenderingScope$OutlineMode r0 = (com.oplus.gallery.cobox.technologies.ImageRenderingScope.OutlineMode) r0
            int[] r1 = com.oplus.gallery.cobox.technologies.f.b.f13834a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L_0x0048
            r3 = 2
            if (r0 == r3) goto L_0x0034
            r3 = 3
            if (r0 != r3) goto L_0x002e
            float r0 = r4.u()
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto L_0x0046
            goto L_0x0048
        L_0x002e:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L_0x0034:
            com.oplus.aiunit.vision.vyl r0 = r4.t()
            if (r0 == 0) goto L_0x0042
            boolean r0 = r0.isValid()
            if (r0 != r2) goto L_0x0042
            r0 = r2
            goto L_0x0043
        L_0x0042:
            r0 = r1
        L_0x0043:
            if (r0 != 0) goto L_0x0046
            goto L_0x0048
        L_0x0046:
            r0 = r1
            goto L_0x0049
        L_0x0048:
            r0 = r2
        L_0x0049:
            java.lang.String r3 = "ImageOutlinePass"
            if (r0 == 0) goto L_0x0056
            com.oplus.gallery.cobox.technologies.g r5 = new com.oplus.gallery.cobox.technologies.g
            r5.<init>(r4)
            com.oplus.aiunit.vision.cj.f(r3, r5)
            return r1
        L_0x0056:
            com.oplus.aiunit.vision.asi r4 = r5.b
            com.oplus.aiunit.vision.asi$b$a r5 = com.oplus.aiunit.vision.asi.b.a.c
            if (r4 == r5) goto L_0x0070
            com.oplus.aiunit.vision.vyl r5 = r4.h()
            if (r5 == 0) goto L_0x006a
            boolean r5 = r5.isValid()
            if (r5 != r2) goto L_0x006a
            r5 = r2
            goto L_0x006b
        L_0x006a:
            r5 = r1
        L_0x006b:
            if (r5 == 0) goto L_0x006e
            goto L_0x0070
        L_0x006e:
            r5 = r1
            goto L_0x0071
        L_0x0070:
            r5 = r2
        L_0x0071:
            if (r5 != 0) goto L_0x007d
            com.oplus.aiunit.vision.pua r5 = new com.oplus.aiunit.vision.pua
            r5.<init>(r4)
            r4 = 0
            com.oplus.aiunit.vision.cj.g(r3, r4, r5)
            return r1
        L_0x007d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.technologies.f.e(com.oplus.aiunit.vision.xtl$a):boolean");
    }

    @Override // com.oplus.aiunit.vision.pri
    public final lyc g() {
        return lyc.b.a();
    }

    @Override // com.oplus.aiunit.vision.pri
    public final y4k h() {
        return H;
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01f4  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0221  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0223  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0249  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0253  */
    @Override // com.oplus.aiunit.vision.pri
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(com.oplus.aiunit.vision.xtl.a r19, int r20, int r21) {
        /*
        // Method dump skipped, instructions count: 605
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.technologies.f.i(com.oplus.aiunit.vision.xtl$a, int, int):void");
    }

    public final int q(Integer num, boolean z) {
        if (num == null) {
            return 0;
        }
        if (z) {
            f65 f65 = f65.f4006a;
            if (num.intValue() == f65.c) {
                return 5;
            }
        }
        int transfer = DataSpace.getTransfer(num.intValue());
        if (transfer == 0 || transfer == 4194304) {
            return 0;
        }
        if (transfer == 8388608) {
            return 3;
        }
        if (transfer == 12582912) {
            return 4;
        }
        if (transfer == 16777216) {
            return 5;
        }
        if (transfer == 20971520) {
            return 6;
        }
        if (transfer == 25165824) {
            return 7;
        }
        if (transfer == 29360128) {
            return 2;
        }
        if (transfer != 33554432) {
            return 0;
        }
        return 1;
    }

    public final ImageRenderingScope.a r() {
        return (ImageRenderingScope.a) this.x.getValue(this, G[2]);
    }

    public final tii s() {
        return (tii) this.w.getValue(this, G[1]);
    }

    public final vyl t() {
        return (vyl) this.B.getValue(this, G[6]);
    }

    public final float u() {
        return ((Number) this.D.getValue(this, G[8])).floatValue();
    }
}
