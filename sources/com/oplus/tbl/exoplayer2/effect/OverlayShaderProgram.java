package com.oplus.tbl.exoplayer2.effect;

import android.opengl.GLES20;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlProgram;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tbl.exoplayer2.util.Util;

@UnstableApi
/* loaded from: classes11.dex */
final class OverlayShaderProgram extends BaseGlShaderProgram {
    private final GlProgram glProgram;
    private final ImmutableList<TextureOverlay> overlays;
    private final SamplerOverlayMatrixProvider samplerOverlayMatrixProvider;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayShaderProgram(boolean z, ImmutableList<TextureOverlay> immutableList) {
        super(z, 1);
        boolean z2 = true;
        Assertions.checkArgument(!z, "OverlayShaderProgram does not support HDR colors yet.");
        Assertions.checkArgument(immutableList.size() > 15 ? false : z2, "OverlayShaderProgram does not support more than 15 overlays in the same instance.");
        this.overlays = immutableList;
        this.samplerOverlayMatrixProvider = new SamplerOverlayMatrixProvider();
        try {
            GlProgram glProgram = new GlProgram(createVertexShader(immutableList.size()), createFragmentShader(immutableList.size()));
            this.glProgram = glProgram;
            glProgram.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);
        } catch (GlUtil.GlException e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    private static String createFragmentShader(int i) {
        StringBuilder sb = new StringBuilder("#version 100\nprecision mediump float;\nuniform sampler2D uVideoTexSampler0;\nvarying vec2 vVideoTexSamplingCoord0;\n// Manually implementing the CLAMP_TO_BORDER texture wrapping option\n// (https://open.gl/textures) since it's not implemented until OpenGL ES 3.2.\nvec4 getClampToBorderOverlayColor(\n    sampler2D texSampler, vec2 texSamplingCoord, float alphaScale){\n  if (texSamplingCoord.x > 1.0 || texSamplingCoord.x < 0.0\n      || texSamplingCoord.y > 1.0 || texSamplingCoord.y < 0.0) {\n    return vec4(0.0, 0.0, 0.0, 0.0);\n  } else {\n    vec4 overlayColor = vec4(texture2D(texSampler, texSamplingCoord));\n    overlayColor.a = alphaScale * overlayColor.a;\n    return overlayColor;\n  }\n}\n\nvec4 getMixColor(vec4 videoColor, vec4 overlayColor) {\n  vec4 outputColor;\n  outputColor.rgb = overlayColor.rgb * overlayColor.a\n      + videoColor.rgb * (1.0 - overlayColor.a);\n  outputColor.a = overlayColor.a + videoColor.a * (1.0 - overlayColor.a);\n  return outputColor;\n}\n\nfloat srgbEotfSingleChannel(float srgb) {\n  return srgb <= 0.04045 ? srgb / 12.92 : pow((srgb + 0.055) / 1.055, 2.4);\n}\n// sRGB EOTF.\nvec3 applyEotf(const vec3 srgb) {\n// Reference implementation:\n// https://cs.android.com/android/platform/superproject/+/master:frameworks/native/libs/renderengine/gl/ProgramCache.cpp;drc=de09f10aa504fd8066370591a00c9ff1cafbb7fa;l=235\n  return vec3(\n    srgbEotfSingleChannel(srgb.r),\n    srgbEotfSingleChannel(srgb.g),\n    srgbEotfSingleChannel(srgb.b)\n  );\n}\n");
        for (int i2 = 1; i2 <= i; i2++) {
            sb.append(Util.formatInvariant("uniform sampler2D uOverlayTexSampler%d;\n", Integer.valueOf(i2)));
            sb.append(Util.formatInvariant("uniform float uOverlayAlphaScale%d;\n", Integer.valueOf(i2)));
            sb.append(Util.formatInvariant("varying vec2 vOverlayTexSamplingCoord%d;\n", Integer.valueOf(i2)));
        }
        sb.append("void main() {\n  vec4 videoColor = vec4(texture2D(uVideoTexSampler0, vVideoTexSamplingCoord0));\n  vec4 fragColor = videoColor;\n");
        for (int i3 = 1; i3 <= i; i3++) {
            sb.append(Util.formatInvariant("  vec4 electricalOverlayColor%d = getClampToBorderOverlayColor(\n", Integer.valueOf(i3)));
            sb.append(Util.formatInvariant("    uOverlayTexSampler%d, vOverlayTexSamplingCoord%d, uOverlayAlphaScale%d);\n", Integer.valueOf(i3), Integer.valueOf(i3), Integer.valueOf(i3)));
            sb.append(Util.formatInvariant("  vec4 opticalOverlayColor%d = vec4(\n", Integer.valueOf(i3)));
            sb.append(Util.formatInvariant("    applyEotf(electricalOverlayColor%d.rgb), electricalOverlayColor%d.a);\n", Integer.valueOf(i3), Integer.valueOf(i3)));
            sb.append(Util.formatInvariant("  fragColor = getMixColor(fragColor, opticalOverlayColor%d);\n", Integer.valueOf(i3)));
        }
        sb.append("  gl_FragColor = fragColor;\n}\n");
        return sb.toString();
    }

    private static String createVertexShader(int i) {
        StringBuilder sb = new StringBuilder("#version 100\nattribute vec4 aFramePosition;\nvarying vec2 vVideoTexSamplingCoord0;\n");
        for (int i2 = 1; i2 <= i; i2++) {
            sb.append(Util.formatInvariant("uniform mat4 uTransformationMatrix%s;\n", Integer.valueOf(i2)));
            sb.append(Util.formatInvariant("uniform mat4 uVertexTransformationMatrix%s;\n", Integer.valueOf(i2)));
            sb.append(Util.formatInvariant("varying vec2 vOverlayTexSamplingCoord%s;\n", Integer.valueOf(i2)));
        }
        sb.append("vec2 getTexSamplingCoord(vec2 ndcPosition){\n  return vec2(ndcPosition.x * 0.5 + 0.5, ndcPosition.y * 0.5 + 0.5);\n}\nvoid main() {\n  gl_Position = aFramePosition;\n  vVideoTexSamplingCoord0 = getTexSamplingCoord(aFramePosition.xy);\n");
        for (int i3 = 1; i3 <= i; i3++) {
            sb.append(Util.formatInvariant("  vec4 aOverlayPosition%d = \n", Integer.valueOf(i3)));
            sb.append(Util.formatInvariant("  uVertexTransformationMatrix%s * uTransformationMatrix%s * aFramePosition;\n", Integer.valueOf(i3), Integer.valueOf(i3)));
            sb.append(Util.formatInvariant("  vOverlayTexSamplingCoord%d = getTexSamplingCoord(aOverlayPosition%d.xy);\n", Integer.valueOf(i3), Integer.valueOf(i3)));
        }
        sb.append("}\n");
        return sb.toString();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram
    public Size configure(int i, int i2) {
        Size size = new Size(i, i2);
        this.samplerOverlayMatrixProvider.configure(size);
        UnmodifiableIterator<TextureOverlay> it = this.overlays.iterator();
        while (it.hasNext()) {
            it.next().configure(size);
        }
        return size;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram
    public void drawFrame(int i, long j) {
        try {
            this.glProgram.use();
            for (int i2 = 1; i2 <= this.overlays.size(); i2++) {
                TextureOverlay textureOverlay = this.overlays.get(i2 - 1);
                this.glProgram.setSamplerTexIdUniform(Util.formatInvariant("uOverlayTexSampler%d", Integer.valueOf(i2)), textureOverlay.getTextureId(j), i2);
                this.glProgram.setFloatsUniform(Util.formatInvariant("uVertexTransformationMatrix%d", Integer.valueOf(i2)), textureOverlay.getVertexTransformation(j));
                OverlaySettings overlaySettings = textureOverlay.getOverlaySettings(j);
                this.glProgram.setFloatsUniform(Util.formatInvariant("uTransformationMatrix%d", Integer.valueOf(i2)), this.samplerOverlayMatrixProvider.getTransformationMatrix(textureOverlay.getTextureSize(j), overlaySettings));
                this.glProgram.setFloatUniform(Util.formatInvariant("uOverlayAlphaScale%d", Integer.valueOf(i2)), overlaySettings.alphaScale);
            }
            this.glProgram.setSamplerTexIdUniform("uVideoTexSampler0", i, 0);
            this.glProgram.bindAttributesAndUniforms();
            GLES20.glDrawArrays(5, 0, 4);
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e) {
            throw new VideoFrameProcessingException(e, j);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram, com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public void release() {
        super.release();
        try {
            this.glProgram.delete();
            for (int i = 0; i < this.overlays.size(); i++) {
                this.overlays.get(i).release();
            }
        } catch (GlUtil.GlException e) {
            throw new VideoFrameProcessingException(e);
        }
    }
}
