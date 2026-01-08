package com.oplus.aiunit.vision;

/* compiled from: DCIP3ToSrgbFilter.kt */
/* loaded from: classes9.dex */
public final class n25 extends al4 {
    @Override // com.oplus.aiunit.vision.al4
    public final String b() {
        return "precision highp float;\n                varying vec2 textureCoordinate;\n                uniform sampler2D vTexture;\n                float dcip3Line(float x){\n                    return pow(x, 2.6);\n                }\n                float rcplineSrgb(float x) {\n                    float res= x < 0.0031308 ? x*12.92 :pow(x, 0.41666667)*1.055 - 0.055;\n                    return clamp(res, 0.0, 1.0);\n                }\n                \n                vec4 dcip3ToSrgb(vec4 tempvalue) {\n                    vec3 linearrgb = vec3(dcip3Line(tempvalue.r), dcip3Line(tempvalue.g), dcip3Line(tempvalue.b));\n                    mat3 rgb2xyz2rgb = mat3(1.15752, -0.154962, -0.00255412, -0.0415002, 1.04557, -0.00406786, -0.01805, -0.0785782, 1.09663);\n                    vec3 linearP3error = linearrgb * rgb2xyz2rgb;\n                    return vec4(rcplineSrgb(linearP3error.r), rcplineSrgb(linearP3error.g), rcplineSrgb(linearP3error.b), tempvalue.a);\n                }\n                void main() {\n                    gl_FragColor = texture2D(vTexture, textureCoordinate);\n                    gl_FragColor = dcip3ToSrgb(gl_FragColor);\n                }";
    }

    @Override // com.oplus.aiunit.vision.al4
    public final String c() {
        return "#extension GL_OES_EGL_image_external : require\n                precision highp float;\n                varying vec2 textureCoordinate;\n                uniform samplerExternalOES vOesTexture;\n                float dcip3Line(float x){\n                    return pow(x, 2.6);\n                }\n                float rcplineSrgb(float x) {\n                    float res= x < 0.0031308 ? x*12.92 :pow(x, 0.41666667)*1.055 - 0.055;\n                    return clamp(res, 0.0, 1.0);\n                }\n                vec4 dcip3ToSrgb(vec4 tempvalue) {\n                    vec3 linearrgb = vec3(dcip3Line(tempvalue.r), dcip3Line(tempvalue.g), dcip3Line(tempvalue.b));\n                    mat3 rgb2xyz2rgb = mat3(1.15752, -0.154962, -0.00255412, -0.0415002, 1.04557, -0.00406786, -0.01805, -0.0785782, 1.09663);\n                    vec3 linearP3error = linearrgb * rgb2xyz2rgb;\n                    return vec4(rcplineSrgb(linearP3error.r), rcplineSrgb(linearP3error.g), rcplineSrgb(linearP3error.b), tempvalue.a);\n                }\n                void main() {\n                    gl_FragColor = texture2D(vOesTexture, textureCoordinate);\n                    gl_FragColor = dcip3ToSrgb(gl_FragColor);\n                }";
    }
}
