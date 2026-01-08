package com.oplus.gallery.cobox.technologies;

import android.graphics.Matrix;
import androidx.hardware.DataSpace;
import com.oplus.aiunit.vision.asa;
import com.oplus.aiunit.vision.asi;
import com.oplus.aiunit.vision.bsa;
import com.oplus.aiunit.vision.bzl;
import com.oplus.aiunit.vision.cj;
import com.oplus.aiunit.vision.f38;
import com.oplus.aiunit.vision.f65;
import com.oplus.aiunit.vision.g06;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.lyc;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.p38;
import com.oplus.aiunit.vision.pri;
import com.oplus.aiunit.vision.q38;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.vyl;
import com.oplus.aiunit.vision.wj4;
import com.oplus.aiunit.vision.xj9;
import com.oplus.aiunit.vision.xra;
import com.oplus.aiunit.vision.xtl;
import com.oplus.aiunit.vision.y4k;
import com.oplus.aiunit.vision.yfb;
import com.oplus.aiunit.vision.zfb;
import com.oplus.gallery.cobox.technologies.ImageRenderingScope;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* compiled from: ImageContentPass.kt */
@SourceDebugExtension({"SMAP\nImageContentPass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageContentPass.kt\ncom/oplus/gallery/cobox/technologies/ImageContentPass\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RenderPass.kt\ncom/oplus/gallery/cobox/gfx/technology/RenderPass\n*L\n1#1,1446:1\n1#2:1447\n242#3:1448\n*S KotlinDebug\n*F\n+ 1 ImageContentPass.kt\ncom/oplus/gallery/cobox/technologies/ImageContentPass\n*L\n456#1:1448\n*E\n"})
/* loaded from: classes8.dex */
public final class c extends pri {
    public final yfb D;
    public final yfb E;
    public final yfb F;
    public final yfb J;
    public final yfb K;
    public final yfb N;
    public boolean O;
    public float Q;
    public final yfb R;
    public final yfb S;
    public final yfb T;
    public final yfb U;
    public static final /* synthetic */ KProperty<Object>[] W = {it1.a(c.class, "drawViewport", "getDrawViewport()Lcom/oplus/gallery/cobox/math3d/geometry/Rect;", 0), it1.a(c.class, "drawBound", "getDrawBound()Lcom/oplus/gallery/cobox/math3d/geometry/Rect;", 0), it1.a(c.class, "cornerRadius", "getCornerRadius()F", 0), it1.a(c.class, "cameraPose", "getCameraPose()Lcom/oplus/gallery/cobox/technologies/ImageRenderingScope$CameraPose;", 0), it1.a(c.class, "alpha", "getAlpha()F", 0), it1.a(c.class, "depth", "getDepth()I", 0), it1.a(c.class, "maskId", "getMaskId()I", 0), it1.a(c.class, "disableMask", "getDisableMask()Z", 0), Reflection.property1(new PropertyReference1Impl(c.class, "imageTransform", "getImageTransform()Lcom/oplus/gallery/cobox/math3d/arithmetic/FloatMat4;", 0)), it1.a(c.class, "image", "getImage()Lcom/oplus/gallery/cobox/gfx/runtime/res/Texture;", 0), it1.a(c.class, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "getBackgroundColor()Lcom/oplus/gallery/cobox/math3d/color/Color;", 0), it1.a(c.class, "usage", "getUsage()Lcom/oplus/gallery/cobox/technologies/ImageRenderingScope$Usage;", 0), it1.a(c.class, "overlayMask", "getOverlayMask()Lcom/oplus/gallery/cobox/gfx/runtime/res/Texture;", 0), it1.a(c.class, "popoutLeft", "getPopoutLeft()Z", 0), it1.a(c.class, "popoutTop", "getPopoutTop()Z", 0), it1.a(c.class, "popoutRight", "getPopoutRight()Z", 0), it1.a(c.class, "popoutBottom", "getPopoutBottom()Z", 0)};
    public static final a V = new a();
    public static final y4k X = new y4k("#version 300 es\n                #line 3 1\n                layout (location = 0) in vec3 aPos;\n                layout (location = 2) in vec2 aUv;\n\n                uniform highp mat4 uMvp;\n                uniform highp mat3 uTexMainUvTransform;\n                uniform highp mat3 uTexGainUvTransform;\n                uniform highp mat3 uTexOverlayUvTransform;\n\n                out vec2 vUv;\n                out vec4 vScreenPos;\n                out vec3 vMainUv;\n                out vec3 vGainUv;\n                out vec3 vOverlayUv;\n                \n                void main() {\n                    gl_Position = uMvp * vec4(aPos, 1.0);\n                    vUv         = aUv;\n                    vScreenPos  = gl_Position;\n                    vMainUv     = uTexMainUvTransform    * vec3(aUv, 1.0);\n                    vGainUv     = uTexGainUvTransform    * vec3(aUv, 1.0);\n                    vOverlayUv  = uTexOverlayUvTransform * vec3(aUv, 1.0);\n                }\n            ", "#version 300 es\n                #line 3 2\n                #extension GL_OES_EGL_image_external_essl3: require\n                \n                precision highp float;\n                precision highp int;\n                \n                struct TfParams {\n                    float a, b, c, d, e, f, g;\n                };\n                \n                struct HlgTfParams {\n                    float a, b, c;\n                };\n                \n                struct PqTfParams {\n                    float M1, M2, C1, C2, C3;\n                };\n                \n                const TfParams srgb = TfParams(1.0f / 1.055f, 0.055f / 1.055f, 1.0f / 12.92f, 0.04045f, 0.0f, 0.0f, 2.4f);\n                const TfParams gamma_2_2 = TfParams(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.2f);\n                const TfParams gamma_2_6 = TfParams(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.6f);\n                const TfParams gamma_2_8 = TfParams(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.8f);\n                const TfParams bt709 = TfParams(1.0f / 1.099f, 0.099f / 1.099f, 1.0f / 4.5f, 0.081f, 0.0f, 0.0f, 1.0f / 0.45f);\n                const HlgTfParams hlg = HlgTfParams(0.17883277f, 0.28466892f, 0.55991073f);\n                const PqTfParams pq = PqTfParams((2610.0f / 4096.0f) / 4.0f, (2523.0f / 4096.0f) * 128.0f, (3424.0f / 4096.0f), (2413.0f / 4096.0f) * 32.0f, (2392.0f / 4096.0f) * 32.0f);\n                \n                const mat3 d65Bt601_525ToBt601_625 = mat3(\n                    0.9006555, 0.017771667, -0.0018533412,\n                    0.088809654, 0.9657965, -0.01595094,\n                    0.010534674, 0.016431872, 1.0178043\n                );\n                \n                const mat3 d65Bt601_525ToSrgb = mat3(\n                    0.93954194, 0.017771667, -0.0016218591,\n                    0.050183136, 0.96579635, -0.0043706074,\n                    0.010274947, 0.01643186, 1.0059922\n                );\n                \n                const mat3 d65Bt601_525ToP3 = mat3(\n                    0.7758884, 0.048368253, 0.015862245,\n                    0.21274322, 0.9354044, 0.066811055,\n                    0.011367917, 0.016227514, 0.9173267\n                );\n                \n                const mat3 d65Bt601_525ToBt2020 = mat3(\n                    0.5952524, 0.08124157, 0.015514484,\n                    0.34932485, 0.8915104, 0.081925735,\n                    0.055423066, 0.027248098, 0.90255994\n                );\n                \n                const mat3 d65Bt601_625ToBt601_525 = mat3(\n                    1.1123035, -0.020496536, 0.0017041955,\n                    -0.102444604, 1.0370265, 0.016065612,\n                    -0.009858847, -0.016530074, 0.98222995\n                );\n                \n                const mat3 d65Bt601_625ToSrgb = mat3(\n                    1.044045, 1.17579475E-8, -5.5879354E-9,\n                    -0.04404474, 0.9999999, 0.01179564,\n                    0.0, 7.450581E-9, 0.9882041\n                );\n                \n                const mat3 d65Bt601_625ToP3 = mat3(\n                    0.8586823, 0.03465528, 0.017837543,\n                    0.14131749, 0.9653448, 0.08239728,\n                    -1.1920929E-7, 5.5879354E-9, 0.89976513\n                );\n                \n                const mat3 d65Bt601_625ToBt2020 = mat3(\n                    0.655036, 0.07213882, 0.017115764,\n                    0.30216923, 0.9166349, 0.09786999,\n                    0.04279533, 0.011226237, 0.88501436\n                );\n                \n                const mat3 d65SrgbToBt601_525 = mat3(\n                    1.0653789, -0.019631874, 0.0016322993,\n                    -0.05540257, 1.0363592, 0.0044131875,\n                    -0.009976506, -0.016727377, 0.9939544\n                );\n                \n                const mat3 d65SrgbToBt601_625 = mat3(\n                    0.95781314, 7.3341653E-9, 1.8626451E-9,\n                    0.042186562, 1.0000001, -0.011936441,\n                    0.0, 0.0, 1.0119365\n                );\n                \n                const mat3 d65SrgbToP3 = mat3(\n                    0.82245725, 0.03319327, 0.017085034,\n                    0.17754236, 0.96680695, 0.072409794,\n                    -8.940697E-8, 3.7252903E-9, 0.91050524\n                );\n                \n                const mat3 d65SrgbToBt2020 = mat3(\n                    0.627402, 0.069095485, 0.016393704,\n                    0.32929218, 0.91954416, 0.088028125,\n                    0.043306172, 0.011360239, 0.89557844\n                );\n                \n                const mat3 d65P3ToBt601_525 = mat3(\n                    1.307559, -0.06730458, -0.017708125,\n                    -0.29660162, 1.085676, -0.073943555,\n                    -0.010957122, -0.018371541, 1.0916516\n                );\n                \n                const mat3 d65P3ToBt601_625 = mat3(\n                    1.1714964, -0.042055964, -0.019373182,\n                    -0.17149623, 1.0420561, -0.0920279,\n                    5.9604645E-8, -1.1175871E-8, 1.1114012\n                );\n                \n                const mat3 d65P3ToSrgb = mat3(\n                    1.2249471, -0.042055964, -0.019640747,\n                    -0.22494681, 1.0420557, -0.07865065,\n                    5.9604645E-8, -7.450581E-9, 1.0982913\n                );\n                \n                const mat3 d65P3ToBt2020 = mat3(\n                    0.7538351, 0.0457429, -0.0012105135,\n                    0.19860266, 0.9417801, 0.01760469,\n                    0.047562808, 0.01247685, 0.98360604\n                );\n                \n                const mat3 d65Bt2020ToBt601_525 = mat3(\n                    1.776139, -0.16137052, -0.01588314,\n                    -0.68783885, 1.1873059, -0.095948696,\n                    -0.088300765, -0.025935318, 1.1118317\n                );\n                \n                const mat3 d65Bt2020ToBt601_625 = mat3(\n                    1.5851909, -0.124547094, -0.016883709,\n                    -0.51507235, 1.1328955, -0.11532085,\n                    -0.07011914, -0.008347999, 1.1322045\n                );\n                \n                const mat3 d65Bt2020ToSrgb = mat3(\n                    1.6604959, -0.124547064, -0.018153671,\n                    -0.5876567, 1.1328952, -0.10059731,\n                    -0.07283983, -0.008348003, 1.1187506\n                );\n                \n                const mat3 d65Bt2020ToP3 = mat3(\n                    1.3435745, -0.06529567, 0.0028221924,\n                    -0.2821856, 1.0757846, -0.019601798,\n                    -0.061389863, -0.010488693, 1.0167794\n                );\n\n                const int TRANSFORM_NONE = 0;\n                const int TRANSFORM_D65_BT601_525_TO_BT601_625 = 1;\n                const int TRANSFORM_D65_BT601_525_TO_SRGB = 2;\n                const int TRANSFORM_D65_BT601_525_TO_P3 = 3;\n                const int TRANSFORM_D65_BT601_525_TO_BT2020 = 4;\n                const int TRANSFORM_D65_BT601_625_TO_BT601_525 = 5;\n                const int TRANSFORM_D65_BT601_625_TO_SRGB = 6;\n                const int TRANSFORM_D65_BT601_625_TO_P3 = 7;\n                const int TRANSFORM_D65_BT601_625_TO_BT2020 = 8;\n                const int TRANSFORM_D65_SRGB_TO_BT601_525 = 9;\n                const int TRANSFORM_D65_SRGB_TO_BT601_625 = 10;\n                const int TRANSFORM_D65_SRGB_TO_P3 = 11;\n                const int TRANSFORM_D65_SRGB_TO_BT2020 = 12;\n                const int TRANSFORM_D65_P3_TO_BT601_525 = 13;\n                const int TRANSFORM_D65_P3_TO_BT601_625 = 14;\n                const int TRANSFORM_D65_P3_TO_SRGB = 15;\n                const int TRANSFORM_D65_P3_TO_BT2020 = 16;\n                const int TRANSFORM_D65_BT2020_TO_BT601_525 = 17;\n                const int TRANSFORM_D65_BT2020_TO_BT601_625 = 18;\n                const int TRANSFORM_D65_BT2020_TO_SRGB = 19;\n                const int TRANSFORM_D65_BT2020_TO_P3 = 20;\n                \n                const int TRANSFER_LINEAR = 0;\n                const int TRANSFER_HLG = 1;\n                const int TRANSFER_PQ = 2;\n                const int TRANSFER_SRGB = 3;\n                const int TRANSFER_BT709 = 4;\n                const int TRANSFER_GAMMA_2_2 = 5;\n                const int TRANSFER_GAMMA_2_6 = 6;\n                const int TRANSFER_GAMMA_2_8 = 7;\n                \n                const float LUMA_RED_COEFFICIENT = 0.2126;\n                const float LUMA_GREEN_COEFFICIENT = 0.7152;\n                const float LUMA_BLUE_COEFFICIENT = 0.0722;\n                const float VIDEO_LUMA_LIMITED_START = 16.0;\n                const float VIDEO_LUMA_LIMITED_END = 235.0;\n                \n                const vec4 TRANSPARENT = vec4(0.0);\n                const vec4 COLOR_BLACK = vec4(0.0, 0.0, 0.0, 1.0);\n                const vec4 UV_BOUNDARY = vec4(0.0, 0.0, 1.0, 1.0);\n                \n                // region FS: sampleColor\n                uniform highp float uTexMainAlpha;\n                uniform bool uHasMain;\n                uniform bool uIsOesMain;\n                uniform highp sampler2D uTexMain;\n                uniform highp samplerExternalOES uTexMainOes;\n\n                uniform bool uShouldCombineUhdr;\n                uniform bool uHasGain;\n                uniform bool uIsOesGain;\n                uniform highp sampler2D uTexGain;\n                uniform highp samplerExternalOES uTexGainOes;\n                // endregion FS: sampleColor\n                \n                // region FS: bg::gamut convert\n                uniform float uBgLumaScale;\n                uniform int uBgTransfer;\n                uniform int uBgToDstTransform;\n                // endregion FS: bg::gamut convert\n                \n                // region FS: image::gamut convert\n                uniform float uSrcLumaScale;\n                uniform int uSrcTransfer;\n                uniform int uDstTransfer;\n                uniform int uSrcToDstTransform;\n                // endregion FS: image::gamut convert\n                \n                // region FS: combine UHDR\n                uniform bool uIsSingleChannelGain;\n                uniform vec3 uLogRatioMin;\n                uniform vec3 uLogRatioMax;\n                uniform float uLogDeviceHdrSdrRatio;\n                uniform float uLogDisplaySdrRatio;\n                uniform float uLogDisplayHdrRatio;\n                uniform vec3 uGainmapGamma;\n                uniform vec3 uEpsilonSdr;\n                uniform vec3 uEpsilonHdr;\n                // endregion FS: combine UHDR\n                \n                // region FS: main\n                uniform highp vec4 uBgColor;\n                uniform bool uHasContent;\n                uniform bool uHasBound;\n                uniform bool uHasOverlayMask;\n                uniform highp float uAlpha;\n                uniform highp vec4 uBound;\n                uniform bool uIsOesOverlayMask;\n                uniform highp sampler2D uOverlayMask;\n                uniform highp samplerExternalOES uOverlayMaskOes;\n                uniform highp int uMaskID;\n                /* 出圈状态控制：true=允许出圈，false=裁剪超出部分 */\n                uniform bool uBreakingLeftBound;\n                uniform bool uBreakingTopBound;\n                uniform bool uBreakingRightBound;\n                uniform bool uBreakingBottomBound;\n                uniform highp float uBoundRadius;\n                \n                // endregion FS: main\n                \n                in vec3 vMainUv;\n                in vec3 vGainUv;\n                in vec3 vOverlayUv;\n\n                in vec2 vUv;\n                in vec4 vScreenPos;\n                layout (location = 0) out vec4 fragMainColor;\n                layout (location = 1) out vec4 fragGainColor;\n                layout (location = 2) out vec4 overlayColor;\n                \n                vec3 srgbEotf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * mix(srgb.c * color + srgb.f, pow(srgb.a * color + srgb.b, vec3(srgb.g)) + srgb.e, step(srgb.d, color));\n                }\n                \n                vec3 srgbOetf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * mix((color - srgb.f) / srgb.c, (pow(color - srgb.e, vec3(1.0f / srgb.g)) - srgb.b) / srgb.a, step(srgb.d * srgb.c, color));\n                }\n                \n                vec3 hlgOotf(vec3 color) {\n                    vec3 lumaPoint = vec3(0.2627f, 0.6780f, 0.0593f);\n                    float luma = dot(lumaPoint, color.rgb);\n                    color.rgb = color.rgb * pow(luma, 0.2f);\n                    return color;\n                }\n                \n                vec3 hlgEotf(vec3 color) {\n                    return mix(pow(color, vec3(2.0f)) / 3.0f, (exp((color - hlg.c) / hlg.a) + hlg.b) / 12.0f, step(1.0f / 2.0f, color));\n                }\n                \n                vec3 hlgOotfInv(vec3 color) {\n                    vec3 lumaPoint = vec3(0.2627f, 0.6780f, 0.0593f);\n                    float luma = dot(lumaPoint, color.rgb);\n                    color.rgb = color.rgb * pow(max(luma, 1e-6), -0.2f / 1.2f);\n                    return color;\n                }\n                \n                vec3 hlgOetf(vec3 color) {\n                    return mix(sqrt(color * 3.0f), hlg.a * log(12.0 * color - hlg.b) + hlg.c, step(1.0f / 12.0f, color));\n                }\n                \n                vec3 pqEotf(vec3 color) {\n                    vec3 tmp = pow(color, vec3(1.0f / pq.M2));\n                    return pow(max(tmp - pq.C1, 0.0f) / (pq.C2 - pq.C3 * tmp), vec3(1.0f / pq.M1));\n                }\n                \n                vec3 pqOetf(vec3 color) {\n                    vec3 tmp = pow(color, vec3(pq.M1));\n                    return pow((pq.C1 + pq.C2 * tmp) / (1.0f + pq.C3 * tmp), vec3(pq.M2));\n                }\n                \n                vec3 bt709Eotf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * mix(bt709.c * color + bt709.f, pow(bt709.a * color + bt709.b, vec3(bt709.g)) + bt709.e, step(bt709.d, color));\n                }\n                \n                vec3 bt709Oetf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * mix((color - bt709.f) / bt709.c, (pow(color - bt709.e, vec3(1.0f / bt709.g)) - bt709.b) / bt709.a, step(bt709.d * bt709.c, color));\n                }\n                \n                vec3 gamma2_2Eotf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(gamma_2_2.g));\n                }\n                \n                vec3 gamma2_2Oetf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(1.0f / gamma_2_2.g));\n                }\n                \n                vec3 gamma2_6Eotf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(gamma_2_6.g));\n                }\n                \n                vec3 gamma2_6Oetf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(1.0f / gamma_2_6.g));\n                }\n                \n                vec3 gamma2_8Eotf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(gamma_2_8.g));\n                }\n                \n                vec3 gamma2_8Oetf(vec3 color) {\n                    vec3 s = sign(color);\n                    color = abs(color);\n                    return s * pow(color, vec3(1.0f / gamma_2_8.g));\n                }\n                \n                vec3 eotf(vec3 color, int mode) {\n                    if (mode == TRANSFER_HLG) {\n                        return hlgOotf(hlgEotf(color));\n                    } else if (mode == TRANSFER_PQ) {\n                        return pqEotf(color);\n                    } else if (mode == TRANSFER_SRGB) {\n                        return srgbEotf(color);\n                    } else if (mode == TRANSFER_BT709) {\n                        return bt709Eotf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_2) {\n                        return gamma2_2Eotf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_6) {\n                        return gamma2_6Eotf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_8) {\n                        return gamma2_8Eotf(color);\n                    } else {\n                        return color;\n                    }\n                }\n                \n                vec3 oetf(vec3 color, int mode) {\n                    if (mode == TRANSFER_HLG) {\n                        return hlgOetf(hlgOotfInv(color));\n                    } else if (mode == TRANSFER_PQ) {\n                        return pqOetf(color);\n                    } else if (mode == TRANSFER_SRGB) {\n                        return srgbOetf(color);\n                    } else if (mode == TRANSFER_BT709) {\n                        return bt709Oetf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_2) {\n                        return gamma2_2Oetf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_6) {\n                        return gamma2_6Oetf(color);\n                    } else if (mode == TRANSFER_GAMMA_2_8) {\n                        return gamma2_8Oetf(color);\n                    } else {\n                        return color;\n                    }\n                }\n                \n                vec3 gamut(vec3 color, int mode) {\n                    if (mode == TRANSFORM_NONE) {\n                        return color;\n                    } else if (mode == TRANSFORM_D65_BT601_525_TO_BT601_625) {\n                        return d65Bt601_525ToBt601_625 * color;\n                    } else if (mode == TRANSFORM_D65_BT601_525_TO_SRGB) {\n                        return d65Bt601_525ToSrgb * color;\n                    } else if (mode == TRANSFORM_D65_BT601_525_TO_P3) {\n                        return d65Bt601_525ToP3 * color;\n                    } else if (mode == TRANSFORM_D65_BT601_525_TO_BT2020) {\n                        return d65Bt601_525ToBt2020 * color;\n                    } else if (mode == TRANSFORM_D65_BT601_625_TO_BT601_525) {\n                        return d65Bt601_625ToBt601_525 * color;\n                    } else if (mode == TRANSFORM_D65_BT601_625_TO_SRGB) {\n                        return d65Bt601_625ToSrgb * color;\n                    } else if (mode == TRANSFORM_D65_BT601_625_TO_P3) {\n                        return d65Bt601_625ToP3 * color;\n                    } else if (mode == TRANSFORM_D65_BT601_625_TO_BT2020) {\n                        return d65Bt601_625ToBt2020 * color;\n                    } else if (mode == TRANSFORM_D65_SRGB_TO_BT601_525) {\n                        return d65SrgbToBt601_525 * color;\n                    } else if (mode == TRANSFORM_D65_SRGB_TO_BT601_625) {\n                        return d65SrgbToBt601_625 * color;\n                    } else if (mode == TRANSFORM_D65_SRGB_TO_P3) {\n                        return d65SrgbToP3 * color;\n                    } else if (mode == TRANSFORM_D65_SRGB_TO_BT2020) {\n                        return d65SrgbToBt2020 * color;\n                    } else if (mode == TRANSFORM_D65_P3_TO_BT601_525) {\n                        return d65P3ToBt601_525 * color;\n                    } else if (mode == TRANSFORM_D65_P3_TO_BT601_625) {\n                        return d65P3ToBt601_625 * color;\n                    } else if (mode == TRANSFORM_D65_P3_TO_SRGB) {\n                        return d65P3ToSrgb * color;\n                    } else if (mode == TRANSFORM_D65_P3_TO_BT2020) {\n                        return d65P3ToBt2020 * color;\n                    } else if (mode == TRANSFORM_D65_BT2020_TO_BT601_525) {\n                        return d65Bt2020ToBt601_525 * color;\n                    } else if (mode == TRANSFORM_D65_BT2020_TO_BT601_625) {\n                        return d65Bt2020ToBt601_625 * color;\n                    } else if (mode == TRANSFORM_D65_BT2020_TO_SRGB) {\n                        return d65Bt2020ToSrgb * color;\n                    } else if (mode == TRANSFORM_D65_BT2020_TO_P3) {\n                        return d65Bt2020ToP3 * color;\n                    } else {\n                        return color;\n                    }\n                }\n                \n                /**\n                 * 可以优化\n                 */\n                vec3 combineUhdr(vec3 mainColor, vec3 gainColor) {\n                    vec3 L = mix(uLogRatioMin, uLogRatioMax, pow(gainColor, uGainmapGamma));\n                    float targetRatio = uLogDeviceHdrSdrRatio - uLogDisplaySdrRatio;\n                    float maxRatio = uLogDisplayHdrRatio - uLogDisplaySdrRatio;\n                    float W = clamp(targetRatio / maxRatio, 0.0f, 1.0f);\n                    vec3 H = (mainColor + uEpsilonSdr) * exp(L * W) - uEpsilonHdr;\n                    H *= 1.0f / exp(W * maxRatio); // 归一化\n                    return H;\n                }\n                \n                /**\n                 * if [uv] is out of (0.0, 0.0, 1.0, 1.0), take [TRANSPARENT]\n                 * else take [map]\n                 * @Notice No.1\n                 */\n                vec4 getInBoundColorOrDefault(vec2 uv, vec4 color, vec4 defaultColor) {\n                    vec2 isInRangeUV = step(UV_BOUNDARY.xy, uv) - step(UV_BOUNDARY.pq, uv);\n                    float isInRange = isInRangeUV.s * isInRangeUV.t;\n                    return mix(defaultColor, color, isInRange);\n                }\n                \n                vec4 sampleBackgroundColor() {\n                    // 背景色，需要预乘\n                    vec4 mainColor = vec4(uBgColor.rgb * uBgColor.a, uBgColor.a);\n                    vec4 resultColor = mainColor;\n                    resultColor.rgb = eotf(resultColor.rgb, uBgTransfer);\n                    resultColor.rgb = gamut(resultColor.rgb, uBgToDstTransform);\n                    resultColor.rgb *= uBgLumaScale;\n                    resultColor.rgb = oetf(resultColor.rgb, uDstTransfer);\n                    return resultColor;\n                }\n                \n                vec4 sampleMainColorOrDefault(vec2 uv, vec4 defaultColor) {\n                    if (uHasMain) {\n                        return uIsOesMain ? texture(uTexMainOes, uv) : texture(uTexMain, uv);\n                    } else {\n                        return defaultColor;\n                    }\n                }\n                \n                vec4 sampleGainColorOrDefault(vec2 uv, vec4 defaultColor) {\n                    if (uHasGain) {\n                        vec4 gainColor = uIsOesGain ? texture(uTexGainOes, uv) : texture(uTexGain, uv);\n                        if (uIsSingleChannelGain) {\n                            gainColor.rgb = gainColor.rrr;\n                        }\n                        return gainColor;\n                    } else {\n                        return defaultColor;\n                    }\n                }\n                \n                vec4 compositeUhdrContentColor(vec4 mainColor, vec4 gainColor) {\n                    vec4 resultColor = mainColor;\n                    resultColor.rgb = eotf(resultColor.rgb, uSrcTransfer);\n                \n                    if (uShouldCombineUhdr) {\n                        resultColor.rgb = combineUhdr(resultColor.rgb, gainColor.rgb);\n                    }\n                \n                    resultColor.rgb = gamut(resultColor.rgb, uSrcToDstTransform);\n                    resultColor.rgb *= uSrcLumaScale;\n                    resultColor.rgb = oetf(resultColor.rgb, uDstTransfer);\n                    resultColor *= uTexMainAlpha;\n                \n                    return resultColor;\n                }\n\n\n                /**\n                 * 应用裁剪模式\n                 *\n                 * 执行顺序：\n                 * 1. 边界检查：计算像素相对于bound的位置\n                 * 2. 范围内优化：如果在范围内直接return\n                 * 3. 出圈检查：根据出圈状态决定是否裁剪超出边界的像素\n                 * 4. 透明度检查：采样overlay_mask并检查透明度\n                 */\n                float breakingOverlayAlpha() {\n                    if (uHasBound && uHasOverlayMask) {\n                        // bound格式: (x, y, width, height)\n                        vec2 boundMin = uBound.xy;                    // 左下角\n                        vec2 boundMax = uBound.xy + uBound.zw;    // 右上角\n\n                        // 检查各个方向是否超出边界\n                        bool isOutLeft   = gl_FragCoord.x < boundMin.x;\n                        bool isOutTop    = gl_FragCoord.y < boundMin.y;\n                        bool isOutRight  = gl_FragCoord.x > boundMax.x;\n                        bool isOutBottom = gl_FragCoord.y > boundMax.y;\n\n                        // 检查各个方向的出圈状态，如果不允许出圈则discard\n                        if (!uBreakingLeftBound && isOutLeft) {\n                            return 0.0;\n                        }\n                        if (!uBreakingTopBound && isOutTop) {\n                            return 0.0;\n                        }\n                        if (!uBreakingRightBound && isOutRight) {\n                            return 0.0;\n                        }\n                        if (!uBreakingBottomBound && isOutBottom) {\n                            return 0.0;\n                        }\n                        vec4 color;\n                        vec2 overlayUv = vOverlayUv.xy / vOverlayUv.z;\n                        if (uIsOesOverlayMask) {\n                            color = texture(uOverlayMaskOes, overlayUv);\n                        } else {\n                            color = texture(uOverlayMask, overlayUv);\n                        }\n                        // 设置overlay mask ID输出到红色通道（Alpha8格式实际使用GL_RED）\n                        float maskIdNormalized = float(uMaskID) / 255.0;\n                        \n                        // 根据RGB算出 YUV 中的y通道\n                        float y = LUMA_RED_COEFFICIENT * color.r + LUMA_GREEN_COEFFICIENT * color.g + LUMA_BLUE_COEFFICIENT * color.b;\n                        // 映射y通道的范围 [16, 235] 到 [0, 1], 作为出圈的alpha\n                        float overlayAlpha = (y * 255.0 - VIDEO_LUMA_LIMITED_START) / (VIDEO_LUMA_LIMITED_END - VIDEO_LUMA_LIMITED_START);\n                        overlayAlpha = clamp(overlayAlpha, 0.0, 1.0);\n                        if(overlayAlpha > 0.01) {\n                             // 这里的 color 是给触摸检测用的\n                             overlayColor = vec4(maskIdNormalized, 0.0, 0.0, 1.0);\n                        }\n                        \n                        // 这里返回的是抠图信息\n                        return overlayAlpha;\n                    }\n                    return 0.0;\n                }\n                \n                /**\n                 * if [uv] is out of (0.0, 0.0, 1.0, 1.0), take [TRANSPARENT]\n                 * else take [map]\n                 * @Notice No.1\n                 */\n                lowp float getInBoundAlpha(vec2 uv) {\n                    lowp vec2 isInRangeUV = step(UV_BOUNDARY.xy, uv) - step(UV_BOUNDARY.pq, uv);\n                    return isInRangeUV.s * isInRangeUV.t;\n                }\n                \n                /**\n                 * 获取圆角裁切区域alpha，0.0在裁切区域，>0.0在裁切区域内\n                 */\n                lowp float roundClipRegionAlpha(vec2 uv) {\n                    if (uHasBound) {\n                        vec2 clipCenter = uBound.xy + uBound.zw / 2.0;\n                        vec2 halfClipSize = uBound.zw / 2.0;\n                        float clipRadius = uBoundRadius;\n                        \n                        // 计算距离\n                        vec2 p = gl_FragCoord.xy - clipCenter;\n                        vec2 halfSize = vec2(halfClipSize - clipRadius);\n                        vec2 q = abs(p) - halfSize;\n                        float dist = length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - clipRadius;\n                        \n                        return 1.0 - step(0.0, dist);\n                    }\n                    return 1.0;\n                }\n                \n                void main() {\n                    // 背景颜色\n                    vec4 bgFragColor = sampleBackgroundColor();\n                \n                    // 背景增益，hdr buffer 上绘制 SDR 内容时，SDR 的增益要输出为 0\n                    vec4 bgGainColor = COLOR_BLACK * bgFragColor.a;\n                \n                    vec4 outFragColor = bgFragColor;\n                    vec4 outGainColor = bgGainColor;\n                    \n                    if (uHasContent) {\n                        lowp float alpha = 0.0;\n                        if (uHasOverlayMask) {\n                            alpha = breakingOverlayAlpha();\n                        } else {\n                            // 圆角裁切区域alpha，0.0在裁切区域，>0.0在裁切区域内\n                            alpha = roundClipRegionAlpha(vUv);\n                        }\n                    \n                        if (alpha > 0.0) {\n                            vec2 mainUv = vMainUv.xy / vMainUv.z;\n                            vec2 gainUv = vGainUv.xy / vGainUv.z;\n                        \n                            vec4 mainColor = sampleMainColorOrDefault(mainUv, TRANSPARENT);\n                            vec4 gainColor = sampleGainColorOrDefault(gainUv, COLOR_BLACK);\n                \n                            mainColor    = compositeUhdrContentColor(mainColor, gainColor);\n                            mainColor    = getInBoundColorOrDefault(mainUv, mainColor, TRANSPARENT);\n                            mainColor    = mainColor * alpha;\n                            \n                            outFragColor = mainColor + bgFragColor * (1.0 - mainColor.a);\n                \n                            gainColor    = getInBoundColorOrDefault(gainUv, gainColor, TRANSPARENT);\n                            outGainColor = gainColor * mainColor.a + bgGainColor * (1.0 - mainColor.a);\n                        } else {\n                            discard;\n                        }\n                    }\n                    \n                    // 整体透明度\n                    outFragColor = outFragColor * uAlpha;\n                    outGainColor = outGainColor * uAlpha;\n                    fragMainColor = outFragColor;\n                    fragGainColor = outGainColor;\n                }\n            ");
    public final g38 p = g38.a.a();
    public final g38 q = g38.a.a();
    public final g38 r = g38.a.a();
    public final f38 s = f38.a.a();
    public final f38 t = f38.a.a();
    public final f38 u = f38.a.a();
    public final p38 v = p38.a.a(0.0f, 0.0f, 0.0f);
    public final p38 w = p38.a.a(0.0f, 0.0f, 0.0f);
    public final p38 x = p38.a.a(0.0f, 0.0f, 0.0f);
    public final p38 y = p38.a.a(0.0f, 0.0f, 0.0f);
    public final p38 z = p38.a.a(0.0f, 0.0f, 0.0f);
    public final bzl A = new bzl();
    public final String B = "ImageContent";
    public final yfb C = a.b(V, new tii());
    public final yfb G = a.a(Float.valueOf(1.0f), new Function1<Float, Unit>(this) { // from class: com.oplus.gallery.cobox.technologies.c.b
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f2) {
            invoke(f2.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f2) {
            c cVar = (c) this.receiver;
            a aVar = c.V;
            cVar.getClass();
            cVar.j(RangesKt.coerceIn(f2, 0.0f, 1.0f), "uAlpha");
        }
    });
    public final yfb H = a.a(0, new Function1<Integer, Unit>(this) { // from class: com.oplus.gallery.cobox.technologies.c.d
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            a aVar = c.V;
            ((c) this.receiver).getClass();
            if (!(i >= 0 && i < 256)) {
                throw new IllegalArgumentException(onb.a("depth(", i, ") must be in [0, 255]"));
            }
        }
    });
    public final yfb I = a.a(0, new Function1<Integer, Unit>(this) { // from class: com.oplus.gallery.cobox.technologies.c.f
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            c cVar = (c) this.receiver;
            a aVar = c.V;
            cVar.getClass();
            if (i >= 0 && i < 256) {
                cVar.k(i, "uMaskID");
                return;
            }
            throw new IllegalArgumentException(onb.a("maskId(", i, ") must be in [0, 255]"));
        }
    });
    public final yfb L = a.a(null, new Function1<vyl, Unit>(this) { // from class: com.oplus.gallery.cobox.technologies.c.e
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(vyl vyl) {
            invoke(vyl);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:38:0x0088, code lost:
            if (com.oplus.aiunit.vision.vyl.e.b.b(r3.getType()) == false) goto L_0x008b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x009f, code lost:
            if ((!com.oplus.aiunit.vision.vyl.e.b.b(r4.getType())) == false) goto L_0x00a2;
         */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0030  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0041  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0053  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x0070  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x0075  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x0078  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x008e  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00a5  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x00c2  */
        /* JADX WARNING: Removed duplicated region for block: B:64:0x00e9  */
        /* JADX WARNING: Removed duplicated region for block: B:67:0x00f2  */
        /* JADX WARNING: Removed duplicated region for block: B:68:0x00f7  */
        /* JADX WARNING: Removed duplicated region for block: B:71:0x011a  */
        /* JADX WARNING: Removed duplicated region for block: B:72:0x011f  */
        /* JADX WARNING: Removed duplicated region for block: B:75:0x0139  */
        /* JADX WARNING: Removed duplicated region for block: B:76:0x0144  */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x014d  */
        /* JADX WARNING: Removed duplicated region for block: B:82:0x015f  */
        /* JADX WARNING: Removed duplicated region for block: B:83:0x0164  */
        /* JADX WARNING: Removed duplicated region for block: B:86:0x0172  */
        /* JADX WARNING: Removed duplicated region for block: B:87:0x0177  */
        /* JADX WARNING: Removed duplicated region for block: B:90:0x0185  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.vyl r9) {
            /*
            // Method dump skipped, instructions count: 405
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.technologies.c.e.invoke(com.oplus.aiunit.vision.vyl):void");
        }
    });
    public final yfb M = a.a(wj4.g.c(0.0f, 0.0f, 0.0f, 0.0f), new Function1<wj4, Unit>(this) { // from class: com.oplus.gallery.cobox.technologies.c.c
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(wj4 wj4) {
            invoke(wj4);
            return Unit.INSTANCE;
        }

        public final void invoke(wj4 wj4) {
            Intrinsics.checkNotNullParameter(wj4, "p0");
            a aVar = c.V;
            ((c) this.receiver).n("uBgColor", wj4);
        }
    });
    public final yfb P = a.a(null, new Function1<vyl, Unit>(this) { // from class: com.oplus.gallery.cobox.technologies.c.g
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(vyl vyl) {
            invoke(vyl);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0058, code lost:
            if ((true ^ com.oplus.aiunit.vision.vyl.e.b.b(r5.getType())) != false) goto L_0x005c;
         */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x002c  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0036  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x004d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.vyl r5) {
            /*
                r4 = this;
                java.lang.Object r4 = r4.receiver
                com.oplus.gallery.cobox.technologies.c r4 = (com.oplus.gallery.cobox.technologies.c) r4
                com.oplus.gallery.cobox.technologies.c$a r0 = com.oplus.gallery.cobox.technologies.c.V
                r0 = 0
                r1 = 1
                if (r5 == 0) goto L_0x0015
                r4.getClass()
                boolean r2 = r5.isValid()
                if (r2 != r1) goto L_0x0015
                r2 = r1
                goto L_0x0016
            L_0x0015:
                r2 = r0
            L_0x0016:
                java.lang.String r3 = "uHasOverlayMask"
                r4.p(r3, r2)
                if (r5 == 0) goto L_0x002d
                com.oplus.aiunit.vision.vyl$e r2 = r5.getType()
                if (r2 == 0) goto L_0x002d
                kotlin.Lazy<java.util.List<com.oplus.aiunit.vision.vyl$e>> r3 = com.oplus.aiunit.vision.vyl.e.b
                boolean r2 = com.oplus.aiunit.vision.vyl.e.b.b(r2)
                if (r2 != r1) goto L_0x002d
                r0 = r1
            L_0x002d:
                java.lang.String r2 = "uIsOesOverlayMask"
                r4.p(r2, r0)
                r0 = 0
                if (r5 == 0) goto L_0x0044
                kotlin.Lazy<java.util.List<com.oplus.aiunit.vision.vyl$e>> r2 = com.oplus.aiunit.vision.vyl.e.b
                com.oplus.aiunit.vision.vyl$e r2 = r5.getType()
                boolean r2 = com.oplus.aiunit.vision.vyl.e.b.b(r2)
                if (r2 == 0) goto L_0x0044
                r2 = r5
                goto L_0x0045
            L_0x0044:
                r2 = r0
            L_0x0045:
                java.lang.String r3 = "uOverlayMaskOes"
                r4.o(r3, r2)
                if (r5 == 0) goto L_0x005b
                kotlin.Lazy<java.util.List<com.oplus.aiunit.vision.vyl$e>> r2 = com.oplus.aiunit.vision.vyl.e.b
                com.oplus.aiunit.vision.vyl$e r2 = r5.getType()
                boolean r2 = com.oplus.aiunit.vision.vyl.e.b.b(r2)
                r1 = r1 ^ r2
                if (r1 == 0) goto L_0x005b
                goto L_0x005c
            L_0x005b:
                r5 = r0
            L_0x005c:
                java.lang.String r0 = "uOverlayMask"
                r4.o(r0, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.technologies.c.g.invoke(com.oplus.aiunit.vision.vyl):void");
        }
    });

    /* compiled from: ImageContentPass.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static yfb a(Object obj, Function1 function1) {
            return zfb.c(obj, new b(function1), true, true);
        }

        public static /* synthetic */ yfb b(a aVar, Object obj) {
            a aVar2 = a.INSTANCE;
            aVar.getClass();
            return a(obj, aVar2);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(xj9 xj9) {
        super(xj9);
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        LinkedList linkedList = g38.g;
        LinkedList linkedList2 = f38.f;
        int i = p38.d;
        tii tii = new tii();
        a aVar = a.INSTANCE;
        this.D = a.a(tii, aVar);
        this.E = a.a(Float.valueOf(0.0f), aVar);
        this.F = a.a(new ImageRenderingScope.a(0), aVar);
        Boolean bool = Boolean.FALSE;
        this.J = a.a(bool, aVar);
        this.K = a.a(g38.a.a(), aVar);
        Lazy<wj4> lazy = wj4.d;
        this.N = a.a(ImageRenderingScope.Usage.Unspecified, aVar);
        this.R = a.a(bool, aVar);
        this.S = a.a(bool, aVar);
        this.T = a.a(bool, aVar);
        this.U = a.a(bool, aVar);
    }

    public static void s(p38 p38, p38 p382) {
        float f2;
        float f3;
        float f4 = 0.0f;
        if (p382 != null) {
            f2 = p382.f8797a[0];
        } else {
            f2 = 0.0f;
        }
        p38.n0(f2);
        if (p382 != null) {
            f3 = p382.f8797a[1];
        } else {
            f3 = 0.0f;
        }
        p38.t0(f3);
        if (p382 != null) {
            f4 = p382.f8797a[2];
        }
        p38.G0(f4);
    }

    public static void z(p38 p38, p38 p382) {
        float f2;
        float f3;
        float f4 = 0.0f;
        if (p382 != null) {
            f2 = (float) Math.log((double) p382.f8797a[0]);
        } else {
            f2 = 0.0f;
        }
        p38.n0(f2);
        if (p382 != null) {
            f3 = (float) Math.log((double) p382.f8797a[1]);
        } else {
            f3 = 0.0f;
        }
        p38.t0(f3);
        if (p382 != null) {
            f4 = (float) Math.log((double) p382.f8797a[2]);
        }
        p38.G0(f4);
    }

    @Override // com.oplus.aiunit.vision.pri
    public final String a() {
        return this.B;
    }

    @Override // com.oplus.aiunit.vision.pri
    public final void d(xtl.a aVar) {
        boolean z;
        pri.j jVar;
        pri.c cVar;
        pri.l lVar;
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
        pri.h.c cVar2 = pri.h.c.b;
        Intrinsics.checkNotNullParameter(cVar2, "<set-?>");
        this.i = cVar2;
        pri.d.c cVar3 = pri.d.c.c;
        Intrinsics.checkNotNullParameter(cVar3, "<set-?>");
        this.e = cVar3;
        pri.e.a aVar2 = pri.e.a.b;
        Intrinsics.checkNotNullParameter(aVar2, "<set-?>");
        this.f = aVar2;
        KProperty<?>[] kPropertyArr = W;
        if (((Boolean) this.J.getValue(this, kPropertyArr[7])).booleanValue() || x() <= 0 || y() != null) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            jVar = new pri.j.c(x());
        } else {
            jVar = pri.j.b.d;
        }
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        this.g = jVar;
        pri.a.b bVar = pri.a.b.d;
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.h = bVar;
        pri.b.a aVar3 = pri.b.a.f8640a;
        Intrinsics.checkNotNullParameter(aVar3, "<set-?>");
        this.d = aVar3;
        if (u().u2() || y() != null) {
            cVar = pri.c.a.f8642a;
        } else {
            cVar = new pri.c.C0398c(u());
        }
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.c = cVar;
        KProperty<?> kProperty = kPropertyArr[0];
        yfb yfb = this.C;
        if (((tii) yfb.getValue(this, kProperty)).u2()) {
            lVar = pri.l.b.f8658a;
        } else {
            lVar = new pri.l.a((tii) yfb.getValue(this, kPropertyArr[0]));
        }
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.b = lVar;
        cj.f("ImageContentPass", new xra(aVar, this, z));
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0065 A[RETURN] */
    @Override // com.oplus.aiunit.vision.pri
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(com.oplus.aiunit.vision.xtl.a r6) {
        /*
            r5 = this;
            java.lang.String r0 = "drawContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.aiunit.vision.vyl r0 = r5.w()
            r1 = 0
            if (r0 != 0) goto L_0x0025
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = com.oplus.gallery.cobox.technologies.c.W
            r3 = 10
            r2 = r2[r3]
            com.oplus.aiunit.vision.yfb r3 = r5.M
            java.lang.Object r5 = r3.getValue(r5, r2)
            com.oplus.aiunit.vision.wj4 r5 = (com.oplus.aiunit.vision.wj4) r5
            r2 = 3
            float[] r5 = r5.f8797a
            r5 = r5[r2]
            r2 = 0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 > 0) goto L_0x0025
            return r1
        L_0x0025:
            r5 = 1
            if (r0 == 0) goto L_0x0030
            boolean r2 = r0.isValid()
            if (r2 != 0) goto L_0x0030
            r2 = r5
            goto L_0x0031
        L_0x0030:
            r2 = r1
        L_0x0031:
            r3 = 0
            java.lang.String r4 = "ImageContentPass"
            if (r2 == 0) goto L_0x003f
            com.oplus.aiunit.vision.yra r5 = new com.oplus.aiunit.vision.yra
            r5.<init>(r0)
            com.oplus.aiunit.vision.cj.g(r4, r3, r5)
            return r1
        L_0x003f:
            com.oplus.aiunit.vision.asi r6 = r6.b
            com.oplus.aiunit.vision.asi$b$a r0 = com.oplus.aiunit.vision.asi.b.a.c
            if (r6 == r0) goto L_0x0059
            com.oplus.aiunit.vision.vyl r0 = r6.h()
            if (r0 == 0) goto L_0x0053
            boolean r0 = r0.isValid()
            if (r0 != r5) goto L_0x0053
            r0 = r5
            goto L_0x0054
        L_0x0053:
            r0 = r1
        L_0x0054:
            if (r0 == 0) goto L_0x0057
            goto L_0x0059
        L_0x0057:
            r0 = r1
            goto L_0x005a
        L_0x0059:
            r0 = r5
        L_0x005a:
            if (r0 != 0) goto L_0x0065
            com.oplus.aiunit.vision.zra r5 = new com.oplus.aiunit.vision.zra
            r5.<init>(r6)
            com.oplus.aiunit.vision.cj.g(r4, r3, r5)
            return r1
        L_0x0065:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.technologies.c.e(com.oplus.aiunit.vision.xtl$a):boolean");
    }

    @Override // com.oplus.aiunit.vision.pri
    public final lyc g() {
        return lyc.b.a();
    }

    @Override // com.oplus.aiunit.vision.pri
    public final y4k h() {
        return X;
    }

    @Override // com.oplus.aiunit.vision.pri
    public final void i(xtl.a aVar, int i, int i2) {
        Object obj;
        int i3;
        vyl vyl;
        int i4;
        vyl vyl2;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        float f2;
        boolean z4;
        float f3;
        vyl.c i6;
        vyl content;
        vyl.c i7;
        vyl content2;
        vyl.c i8;
        vyl h;
        vyl h2;
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
        g38 g38 = this.p;
        g38.s();
        g38.G0((float) i, (float) i2);
        g38 g382 = this.q;
        g382.s();
        g382.n0(t().b.f8797a[0], t().b.f8797a[1], t().b.f8797a[2], t().f13833a.f8797a[0], t().f13833a.f8797a[1], t().f13833a.f8797a[2], t().c.f8797a[0], t().c.f8797a[1], t().c.f8797a[2]);
        g38 g383 = this.r;
        g383.s();
        g383.L1(0.5f, 0.5f, 0.0f);
        Boolean bool = Boolean.FALSE;
        Intrinsics.checkNotNullParameter("uHasContent", "name");
        pri.k kVar = (pri.k) this.j.get("uHasContent");
        if (kVar != null) {
            obj = kVar.b;
        } else {
            obj = null;
        }
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        Boolean bool2 = (Boolean) obj;
        if (bool2 != null) {
            bool = bool2;
        }
        boolean booleanValue = bool.booleanValue();
        KProperty<?>[] kPropertyArr = W;
        if (booleanValue) {
            g383.U0((g38) this.K.getValue(this, kPropertyArr[8]));
        } else {
            g383.a1(u().m2(), u().L1(), 1.0f);
        }
        g383.L1(u().f8797a[0], u().f8797a[1], ((float) ((Number) this.H.getValue(this, kPropertyArr[5])).intValue()) / 256.0f);
        g383.U0(g382);
        g383.U0(g38);
        m("uMvp", g383);
        asi asi = aVar.b;
        if (asi == null || (h2 = asi.h()) == null) {
            i3 = 142671872;
        } else {
            i3 = h2.d();
        }
        asi asi2 = aVar.b;
        if (asi2 != null) {
            vyl = asi2.h();
        } else {
            vyl = null;
        }
        float v = v(vyl);
        ClosedFloatingPointRange<Float> closedFloatingPointRange = g06.f4356a;
        Integer valueOf = Integer.valueOf((int) DataSpace.DATASPACE_SRGB);
        float a2 = g06.a(1.0f, v, g06.c(DataSpace.DATASPACE_SRGB), g06.c(i3));
        j(a2, "uBgLumaScale");
        k(q(valueOf, false), "uBgTransfer");
        k(r(valueOf, Integer.valueOf(i3)), "uBgToDstTransform");
        cj.f("ImageContentPass", new asa(this, DataSpace.DATASPACE_SRGB, i3, 1.0f, v, a2));
        asi asi3 = aVar.b;
        if (asi3 == null || (h = asi3.h()) == null) {
            i4 = 142671872;
        } else {
            i4 = h.d();
        }
        asi asi4 = aVar.b;
        if (asi4 != null) {
            vyl2 = asi4.h();
        } else {
            vyl2 = null;
        }
        float v2 = v(vyl2);
        vyl w = w();
        if (w != null) {
            i5 = w.d();
        } else {
            i5 = 142671872;
        }
        vyl w2 = w();
        if (w2 == null || (i8 = w2.i()) == null || !i8.isValid()) {
            z = false;
        } else {
            z = true;
        }
        if (!z || !g06.c(i4) || this.O) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (g06.c(i5) || z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            f2 = v(w());
        } else {
            f2 = 1.0f;
        }
        float a3 = g06.a(f2, v2, z3, g06.c(i4));
        p("uShouldCombineUhdr", z2);
        p("uHasGain", z);
        j(a3, "uSrcLumaScale");
        k(q(Integer.valueOf(i5), false), "uSrcTransfer");
        Integer valueOf2 = Integer.valueOf(i4);
        if (((ImageRenderingScope.Usage) this.N.getValue(this, kPropertyArr[11])) == ImageRenderingScope.Usage.Presentation) {
            z4 = true;
        } else {
            z4 = false;
        }
        k(q(valueOf2, z4), "uDstTransfer");
        k(r(Integer.valueOf(i5), Integer.valueOf(i4)), "uSrcToDstTransform");
        j((float) Math.log((double) v2), "uLogDeviceHdrSdrRatio");
        vyl w3 = w();
        if (w3 != null) {
            f3 = w3.c();
        } else {
            f3 = 1.0f;
        }
        j(f3, "uTexMainAlpha");
        cj.f("ImageContentPass", new bsa(this, i5, i4, f2, v2, a3));
        boolean z5 = !u().u2();
        p("uHasBound", z5);
        if (z5) {
            LinkedList linkedList = q38.c;
            n("uBound", q38.a.b(u().f8797a[0], u().f8797a[1], u().m2(), u().L1()));
        } else {
            LinkedList linkedList2 = q38.c;
            n("uBound", q38.a.b(0.0f, 0.0f, 0.0f, 0.0f));
        }
        p("uBreakingLeftBound", ((Boolean) this.R.getValue(this, kPropertyArr[13])).booleanValue());
        p("uBreakingTopBound", ((Boolean) this.S.getValue(this, kPropertyArr[14])).booleanValue());
        p("uBreakingRightBound", ((Boolean) this.T.getValue(this, kPropertyArr[15])).booleanValue());
        p("uBreakingBottomBound", ((Boolean) this.U.getValue(this, kPropertyArr[16])).booleanValue());
        j((Math.min(u().m2(), u().L1()) * ((Number) this.E.getValue(this, kPropertyArr[2])).floatValue()) / 2.0f, "uBoundRadius");
        vyl w4 = w();
        f38 f38 = this.s;
        bzl bzl = this.A;
        if (w4 != null) {
            bzl.getClass();
            f38 = bzl.a(w4, f38);
        } else {
            f38.k();
        }
        l("uTexMainUvTransform", f38);
        vyl w5 = w();
        f38 f382 = this.t;
        if (w5 == null || (i7 = w5.i()) == null || (content2 = i7.getContent()) == null) {
            f382.k();
        } else {
            bzl.getClass();
            f382 = bzl.a(content2, f382);
        }
        l("uTexGainUvTransform", f382);
        vyl y = y();
        f38 f383 = this.u;
        if (y == null || (i6 = y.i()) == null || (content = i6.getContent()) == null) {
            f383.k();
        } else {
            bzl.getClass();
            f383 = bzl.a(content, f383);
        }
        float f4 = this.Q;
        f383.a();
        f383.c();
        Matrix matrix = f383.d;
        matrix.postRotate(f4, 0.5f, 0.5f);
        float[] fArr = f383.e;
        matrix.getValues(fArr);
        f38.m(f383.f3945a, fArr);
        l("uTexOverlayUvTransform", f383);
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
        int transfer = android.hardware.DataSpace.getTransfer(num.intValue());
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

    public final int r(Integer num, Integer num2) {
        if (num == null || num2 == null) {
            return 0;
        }
        int standard = android.hardware.DataSpace.getStandard(num.intValue());
        int standard2 = android.hardware.DataSpace.getStandard(num2.intValue());
        if (standard != 65536) {
            if (standard != 131072) {
                if (standard != 262144) {
                    if (standard != 393216) {
                        if (standard != 655360) {
                            return 0;
                        }
                        if (standard2 == 65536) {
                            return 15;
                        }
                        if (standard2 == 131072) {
                            return 14;
                        }
                        if (standard2 == 262144) {
                            return 13;
                        }
                        if (standard2 != 393216) {
                            return 0;
                        }
                        return 16;
                    } else if (standard2 == 65536) {
                        return 19;
                    } else {
                        if (standard2 == 131072) {
                            return 18;
                        }
                        if (standard2 == 262144) {
                            return 17;
                        }
                        if (standard2 != 655360) {
                            return 0;
                        }
                        return 20;
                    }
                } else if (standard2 == 65536) {
                    return 2;
                } else {
                    if (standard2 == 131072) {
                        return 1;
                    }
                    if (standard2 == 393216) {
                        return 4;
                    }
                    if (standard2 != 655360) {
                        return 0;
                    }
                    return 3;
                }
            } else if (standard2 == 65536) {
                return 6;
            } else {
                if (standard2 == 262144) {
                    return 5;
                }
                if (standard2 == 393216) {
                    return 8;
                }
                if (standard2 != 655360) {
                    return 0;
                }
                return 7;
            }
        } else if (standard2 == 131072) {
            return 10;
        } else {
            if (standard2 == 262144) {
                return 9;
            }
            if (standard2 == 393216) {
                return 12;
            }
            if (standard2 != 655360) {
                return 0;
            }
            return 11;
        }
    }

    public final ImageRenderingScope.a t() {
        return (ImageRenderingScope.a) this.F.getValue(this, W[3]);
    }

    public final tii u() {
        return (tii) this.D.getValue(this, W[1]);
    }

    public final float v(vyl vyl) {
        boolean z;
        if (vyl != null) {
            Float valueOf = Float.valueOf(vyl.s());
            if (valueOf.floatValue() > 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                return valueOf.floatValue();
            }
        }
        return 1.0f;
    }

    public final vyl w() {
        return (vyl) this.L.getValue(this, W[9]);
    }

    public final int x() {
        return ((Number) this.I.getValue(this, W[6])).intValue();
    }

    public final vyl y() {
        return (vyl) this.P.getValue(this, W[12]);
    }
}
