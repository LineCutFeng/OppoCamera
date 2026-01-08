package com.oplus.tbluniformeditor.plugins.transform.drawer;

import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.kk;
import com.oplus.aiunit.vision.p15;
import com.oplus.aiunit.vision.zm7;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import java.nio.FloatBuffer;

/* loaded from: classes4.dex */
public class TransformDrawer {
    private static final String ATTRIBUTE_POSITION = "aPosition";
    private static final float[] BOX_COORDINATES = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f};
    private static final float COLOR_COMPONENT_DEPTH = 255.0f;
    private static final int COORDS_PER_VERTEX = 2;
    private static final int COUNT_FILL_VERTEX = 4;
    private static final int INDEX_ALPHA = 4;
    private static final int INDEX_CHANGE_COLOR = 6;
    private static final int INDEX_COVER_COLOR = 5;
    private static final int INDEX_MATRIX = 1;
    private static final int INDEX_POSITION = 0;
    private static final int INDEX_TEXTURE_MATRIX = 2;
    private static final int INDEX_TEXTURE_SAMPLER = 3;
    private static final int INITIAL_RESTORE_SIZE = 4;
    private static final int MATRIX_SIZE = 16;
    private static final int OFFSET_FILL_RECT = 0;
    private static final float OPAQUE_ALPHA = 0.95f;
    private static final int RGBA_ELEM_COUNT = 4;
    private static final String TEXTURE_FRAGMENT_SHADER = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform float uAlpha;\nuniform int uChangeColor;\nuniform sampler2D uTextureSampler;\nuniform vec4 uCoverColor;\nvoid main() {\n  gl_FragColor = texture2D(uTextureSampler, vTextureCoord);\n  gl_FragColor *= uAlpha;\n  vec4 coverColor = uCoverColor;\n  if (uChangeColor == 1) {\n    gl_FragColor = coverColor * gl_FragColor.a;\n  } else {\n    if (coverColor.a > 0.0) {\n      gl_FragColor.rgb = (gl_FragColor.rgb * (1.0 - coverColor.a) + coverColor.rgb)\n                         * (coverColor.a + gl_FragColor.a * (1.0 - coverColor.a));\n    }\n  }}\n";
    private static final String TEXTURE_VERTEX_SHADER = "uniform mat4 uMatrix;\nuniform mat4 uTextureMatrix;\nattribute vec2 aPosition;\nvarying vec2 vTextureCoord;\nvoid main() {\n  vec4 pos = vec4(aPosition, 0.0, 1.0);\n  gl_Position = uMatrix * pos;\n  vTextureCoord = (uTextureMatrix * pos).xy;\n}\n";
    private static final String UNIFORM_ALPHA = "uAlpha";
    private static final String UNIFORM_CHANGE_COLOR = "uChangeColor";
    private static final String UNIFORM_COVER_COLOR = "uCoverColor";
    private static final String UNIFORM_MATRIX = "uMatrix";
    private static final String UNIFORM_TEXTURE_MATRIX = "uTextureMatrix";
    private static final String UNIFORM_TEXTURE_SAMPLER = "uTextureSampler";
    private static final int VEC_ELEM_COUNT = 2;
    private static final int VERTEX_STRIDE = 8;
    private final float[] mAlphas;
    private int mBoxCoordinates;
    private int mClearColor;
    private final float[] mMatrices;
    private final RectF mTempClipRect;
    private final float[] mTempTextureMatrix;
    private final ShaderParameter[] mTextureParameters;
    private int mTextureProgram;
    private int mViewportHeight;
    private int mViewportWidth;
    private final int mMatrixOffset = 0;
    private final float[] mProjectionMatrix = new float[16];
    private final float[] mTempMatrix = new float[32];
    private final RectF mTempSourceRect = new RectF();
    private final RectF mTempTargetRect = new RectF();
    private final float[] mMapPointsBuffer = new float[4];
    private int[] mPreFramebuffer = new int[1];
    private int mFramebuffer = OpenGlUtil.h();

    /* loaded from: classes4.dex */
    public static class AttributeShaderParameter extends ShaderParameter {
        public AttributeShaderParameter(String str) {
            super(str);
        }

        @Override // com.oplus.tbluniformeditor.plugins.transform.drawer.TransformDrawer.ShaderParameter
        public void loadHandle(int i) {
            this.mHandle = GLES20.glGetAttribLocation(i, this.mName);
            OpenGlUtil.b();
        }
    }

    /* loaded from: classes4.dex */
    public static abstract class ShaderParameter {
        public int mHandle;
        public final String mName;

        public ShaderParameter(String str) {
            this.mName = str;
        }

        public abstract void loadHandle(int i);
    }

    /* loaded from: classes4.dex */
    public static class UniformShaderParameter extends ShaderParameter {
        public UniformShaderParameter(String str) {
            super(str);
        }

        @Override // com.oplus.tbluniformeditor.plugins.transform.drawer.TransformDrawer.ShaderParameter
        public void loadHandle(int i) {
            this.mHandle = GLES20.glGetUniformLocation(i, this.mName);
            OpenGlUtil.b();
        }
    }

    public TransformDrawer() {
        ShaderParameter[] shaderParameterArr = {new AttributeShaderParameter("aPosition"), new UniformShaderParameter(UNIFORM_MATRIX), new UniformShaderParameter(UNIFORM_TEXTURE_MATRIX), new UniformShaderParameter(UNIFORM_TEXTURE_SAMPLER), new UniformShaderParameter(UNIFORM_ALPHA), new UniformShaderParameter(UNIFORM_COVER_COLOR), new UniformShaderParameter(UNIFORM_CHANGE_COLOR)};
        this.mTextureParameters = shaderParameterArr;
        float[] fArr = new float[64];
        this.mMatrices = fArr;
        RectF rectF = new RectF();
        this.mTempClipRect = rectF;
        float[] fArr2 = new float[16];
        this.mTempTextureMatrix = fArr2;
        float[] fArr3 = new float[4];
        this.mAlphas = fArr3;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr, 0);
        rectF.set(0.0f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE);
        fArr3[0] = 1.0f;
        FloatBuffer g = jxc.g(BOX_COORDINATES);
        String str = OpenGlUtil.f16200a;
        int[] iArr = new int[1];
        GLES20.glGenBuffers(1, iArr, 0);
        OpenGlUtil.b();
        int i = iArr[0];
        GLES20.glBindBuffer(34962, i);
        OpenGlUtil.b();
        GLES20.glBufferData(34962, g.capacity() * 4, g, 35048);
        OpenGlUtil.b();
        GLES20.glBindBuffer(34962, 0);
        OpenGlUtil.b();
        this.mBoxCoordinates = i;
        int j = OpenGlUtil.j(TEXTURE_VERTEX_SHADER, TEXTURE_FRAGMENT_SHADER);
        this.mTextureProgram = j;
        if (j != 0) {
            for (ShaderParameter shaderParameter : shaderParameterArr) {
                shaderParameter.loadHandle(this.mTextureProgram);
            }
        }
    }

    private void convertCoordinate(int i, int i2, RectF rectF, RectF rectF2) {
        double d = (double) i;
        double d2 = (double) i2;
        float f = (float) i;
        rectF.left /= f;
        float f2 = rectF.right / f;
        rectF.right = f2;
        float f3 = (float) i2;
        rectF.top /= f3;
        rectF.bottom /= f3;
        double d3 = d / d;
        if (((double) f2) > d3) {
            rectF2.right = (float) ((((d3 - ((double) rectF.left)) * ((double) rectF2.width())) / ((double) rectF.width())) + ((double) rectF2.left));
            rectF.right = (float) d3;
        }
        double d4 = d2 / d2;
        if (((double) rectF.bottom) > d4) {
            rectF2.bottom = (float) ((((d4 - ((double) rectF.top)) * ((double) rectF2.height())) / ((double) rectF.height())) + ((double) rectF2.top));
            rectF.bottom = (float) d4;
        }
    }

    private void copyTextureCoordinates(int i, int i2, RectF rectF) {
        float f = (float) 0;
        rectF.set(f, f, (float) i, (float) i2);
    }

    private void draw(ShaderParameter[] shaderParameterArr, int i, int i2, RectF rectF) {
        setMatrix(shaderParameterArr, rectF.left, rectF.top, rectF.width(), rectF.height());
        int i3 = shaderParameterArr[0].mHandle;
        GLES20.glEnableVertexAttribArray(i3);
        OpenGlUtil.b();
        GLES20.glDrawArrays(i, 0, i2);
        OpenGlUtil.b();
        GLES20.glDisableVertexAttribArray(i3);
        OpenGlUtil.b();
    }

    private void drawTextureRect(int i, RectF rectF, RectF rectF2) {
        setTextureMatrix(rectF);
        drawTextureRect(i, this.mTempTextureMatrix, rectF2);
    }

    private void drawTextureRectWithCoverColor(int i, float[] fArr, RectF rectF, int i2) {
        float[] color = getColor(i2);
        ShaderParameter[] prepareTexture = prepareTexture(i);
        setPosition(prepareTexture, 0);
        GLES20.glUniformMatrix4fv(prepareTexture[2].mHandle, 1, false, fArr, 0);
        GLES20.glUniform4fv(prepareTexture[5].mHandle, 1, color, 0);
        OpenGlUtil.b();
        draw(prepareTexture, 5, 4, rectF);
    }

    private void enableBlending(boolean z) {
        if (z) {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
        } else {
            GLES20.glDisable(3042);
        }
        OpenGlUtil.b();
    }

    private float getAlpha() {
        return this.mAlphas[0];
    }

    private float[] getColor(int i) {
        float alpha = (((float) ((i >>> 24) & 255)) / 255.0f) * getAlpha();
        return new float[]{(((float) ((i >>> 16) & 255)) / 255.0f) * alpha, (((float) ((i >>> 8) & 255)) / 255.0f) * alpha, (((float) (i & 255)) / 255.0f) * alpha, alpha};
    }

    private float[] mapPoints(float[] fArr, int i, int i2, int i3, int i4, int i5) {
        float[] fArr2 = this.mMapPointsBuffer;
        int i6 = i + 0;
        float f = (float) i2;
        int i7 = i + 4;
        float f2 = (float) i3;
        int i8 = i + 12;
        float f3 = (fArr[i7] * f2) + (fArr[i6] * f) + fArr[i8];
        int i9 = i + 1;
        int i10 = i + 5;
        int i11 = i + 13;
        float f4 = (fArr[i10] * f2) + (fArr[i9] * f) + fArr[i11];
        int i12 = i + 3;
        float f5 = fArr[i12] * f;
        int i13 = i + 7;
        int i14 = i + 15;
        float f6 = (fArr[i13] * f2) + f5 + fArr[i14];
        fArr2[0] = f3 / f6;
        fArr2[1] = f4 / f6;
        float f7 = (float) i4;
        float f8 = (float) i5;
        float f9 = (fArr[i7] * f8) + (fArr[i6] * f7) + fArr[i8];
        float f10 = (fArr[i10] * f8) + (fArr[i9] * f7) + fArr[i11];
        float f11 = (fArr[i13] * f8) + (fArr[i12] * f7) + fArr[i14];
        fArr2[2] = f9 / f11;
        fArr2[3] = f10 / f11;
        return fArr2;
    }

    private ShaderParameter[] prepareTexture(int i) {
        boolean z;
        GLES20.glUseProgram(this.mTextureProgram);
        OpenGlUtil.b();
        if (getAlpha() < OPAQUE_ALPHA) {
            z = true;
        } else {
            z = false;
        }
        enableBlending(z);
        GLES20.glActiveTexture(33984);
        OpenGlUtil.b();
        GLES20.glBindTexture(3553, i);
        OpenGlUtil.b();
        GLES20.glUniform1i(this.mTextureParameters[3].mHandle, 0);
        OpenGlUtil.b();
        GLES20.glUniform1f(this.mTextureParameters[4].mHandle, getAlpha());
        OpenGlUtil.b();
        return this.mTextureParameters;
    }

    private void setMatrix(ShaderParameter[] shaderParameterArr, float f, float f2, float f3, float f4) {
        Matrix.translateM(this.mTempMatrix, 0, this.mMatrices, 0, f, f2, 0.0f);
        Matrix.scaleM(this.mTempMatrix, 0, f3, f4, 1.0f);
        float[] fArr = this.mTempMatrix;
        Matrix.multiplyMM(fArr, 16, this.mProjectionMatrix, 0, fArr, 0);
        GLES20.glUniformMatrix4fv(shaderParameterArr[1].mHandle, 1, false, this.mTempMatrix, 16);
        OpenGlUtil.b();
    }

    private void setPosition(ShaderParameter[] shaderParameterArr, int i) {
        GLES20.glBindBuffer(34962, this.mBoxCoordinates);
        OpenGlUtil.b();
        GLES20.glVertexAttribPointer(shaderParameterArr[0].mHandle, 2, 5126, false, 8, i * 8);
        OpenGlUtil.b();
        GLES20.glBindBuffer(34962, 0);
        OpenGlUtil.b();
    }

    private void setTextureMatrix(RectF rectF) {
        this.mTempTextureMatrix[0] = rectF.width();
        this.mTempTextureMatrix[5] = rectF.height();
        float[] fArr = this.mTempTextureMatrix;
        fArr[12] = rectF.left;
        fArr[13] = rectF.top;
    }

    public void clearBuffer() {
        OpenGlUtil.b();
        GLES20.glClear(16384);
        OpenGlUtil.b();
    }

    public void clipRect(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        float[] mapPoints = mapPoints(this.mMatrices, 0, i, i2, i3, i4);
        float f = mapPoints[0];
        float f2 = mapPoints[2];
        if (f > f2) {
            i5 = (int) f2;
            i6 = (int) f;
        } else {
            int i9 = (int) f2;
            i5 = (int) f;
            i6 = i9;
        }
        float f3 = mapPoints[1];
        float f4 = mapPoints[3];
        if (f3 > f4) {
            i7 = (int) f4;
            i8 = (int) f3;
        } else {
            int i10 = (int) f3;
            i8 = (int) f4;
            i7 = i10;
        }
        this.mTempClipRect.set((float) i5, (float) i7, (float) i6, (float) i8);
        if (this.mTempClipRect.isEmpty()) {
            GLES20.glScissor(0, 0, this.mViewportWidth, this.mViewportHeight);
            return;
        }
        RectF rectF = this.mTempClipRect;
        GLES20.glScissor((int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) this.mTempClipRect.height());
    }

    public void destroy() {
        int i = this.mTextureProgram;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            this.mTextureProgram = 0;
        }
        int i2 = this.mBoxCoordinates;
        if (i2 != 0) {
            String str = OpenGlUtil.f16200a;
            if (i2 != 0) {
                GLES20.glDeleteBuffers(1, new int[]{i2}, 0);
                OpenGlUtil.b();
            }
            this.mBoxCoordinates = 0;
        }
        int i3 = this.mFramebuffer;
        if (i3 != 0) {
            OpenGlUtil.f(i3);
            this.mFramebuffer = 0;
        }
    }

    public void drawTexture(int i, int i2, int i3, RectF rectF) {
        int i4 = (int) rectF.left;
        int i5 = (int) rectF.top;
        int width = (int) rectF.width();
        int height = (int) rectF.height();
        if (width > 0 && height > 0) {
            copyTextureCoordinates(i2, i3, this.mTempSourceRect);
            this.mTempTargetRect.set((float) i4, (float) i5, (float) (i4 + width), (float) (i5 + height));
            convertCoordinate(i2, i3, this.mTempSourceRect, this.mTempTargetRect);
            drawTextureRect(i, this.mTempSourceRect, this.mTempTargetRect);
        }
    }

    public void endRTT() {
        GLES20.glBindFramebuffer(36160, this.mPreFramebuffer[0]);
        OpenGlUtil.b();
        GLES20.glBindTexture(3553, 0);
        GLES20.glViewport(0, 0, this.mViewportWidth, this.mViewportHeight);
        clipRect(0, 0, this.mViewportWidth, this.mViewportHeight);
        Matrix.setIdentityM(this.mMatrices, 0);
        Matrix.orthoM(this.mProjectionMatrix, 0, 0.0f, (float) this.mViewportWidth, 0.0f, (float) this.mViewportHeight, -1.0f, 1.0f);
        Matrix.translateM(this.mMatrices, 0, 0.0f, (float) this.mViewportHeight, 0.0f);
        Matrix.scaleM(this.mMatrices, 0, 1.0f, -1.0f, 1.0f);
        GLES20.glDisable(3089);
        OpenGlUtil.b();
        GLES20.glDisable(3042);
        OpenGlUtil.b();
    }

    public void multiplyMatrix(float[] fArr, int i) {
        float[] fArr2 = this.mTempMatrix;
        float[] fArr3 = this.mMatrices;
        Matrix.multiplyMM(fArr2, 0, fArr3, 0, fArr, i);
        System.arraycopy(fArr2, 0, fArr3, 0, 16);
    }

    public void prepareRTT(int i, int i2, int i3) {
        String str;
        GLES20.glEnable(3089);
        OpenGlUtil.b();
        GLES20.glGetIntegerv(36006, this.mPreFramebuffer, 0);
        OpenGlUtil.b();
        GLES20.glBindFramebuffer(36160, this.mFramebuffer);
        OpenGlUtil.b();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        OpenGlUtil.b();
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
            cj0.f(OpenGlUtil.f16200a, "[checkFramebufferStatus]", new RuntimeException(p15.a(glCheckFramebufferStatus, zm7.b(str, EventType.EventAssociationExtra.JOINT))));
        }
        GLES20.glViewport(0, 0, i2, i3);
        OpenGlUtil.b();
        Matrix.setIdentityM(this.mMatrices, 0);
        Matrix.orthoM(this.mProjectionMatrix, 0, 0.0f, (float) i2, 0.0f, (float) i3, -1.0f, 1.0f);
    }

    public void resetProjectionMatrix() {
        Matrix.orthoM(this.mProjectionMatrix, 0, 0.0f, (float) this.mViewportWidth, 0.0f, (float) this.mViewportHeight, -1.0f, 1.0f);
    }

    public void rotate(float f, float f2, float f3, float f4) {
        if (f != 0.0f) {
            float[] fArr = this.mTempMatrix;
            Matrix.setRotateM(fArr, 0, f, f2, f3, f4);
            float[] fArr2 = this.mMatrices;
            Matrix.multiplyMM(fArr, 16, fArr2, 0, fArr, 0);
            System.arraycopy(fArr, 16, fArr2, 0, 16);
        }
    }

    public void scale(float f, float f2, float f3) {
        Matrix.scaleM(this.mMatrices, 0, f, f2, f3);
    }

    public void setClearColor(int i) {
        if (this.mClearColor != i) {
            this.mClearColor = i;
            GLES20.glClearColor(((float) ((i >> 16) & 255)) / 255.0f, ((float) ((i >> 8) & 255)) / 255.0f, ((float) ((i >> 0) & 255)) / 255.0f, ((float) ((i >> 24) & 255)) / 255.0f);
        }
    }

    public void setViewportSize(int i, int i2) {
        this.mViewportWidth = i;
        this.mViewportHeight = i2;
        GLES20.glViewport(0, 0, i, i2);
        OpenGlUtil.b();
        Matrix.setIdentityM(this.mMatrices, 0);
        float f = (float) i;
        float f2 = (float) i2;
        Matrix.orthoM(this.mProjectionMatrix, 0, 0.0f, f, 0.0f, f2, -1.0f, 1.0f);
        Matrix.translateM(this.mMatrices, 0, 0.0f, f2, 0.0f);
        Matrix.scaleM(this.mMatrices, 0, 1.0f, -1.0f, 1.0f);
    }

    public void translate(float f, float f2, float f3) {
        Matrix.translateM(this.mMatrices, 0, f, f2, f3);
    }

    public void updateProjectionMatrixZ(float f) {
        float max = Math.max(f, 1.0f);
        Matrix.orthoM(this.mProjectionMatrix, 0, 0.0f, (float) this.mViewportWidth, 0.0f, (float) this.mViewportHeight, -max, max);
    }

    public void translate(float f, float f2) {
        float[] fArr = this.mMatrices;
        float f3 = fArr[12];
        fArr[12] = kk.a(fArr[4], f2, fArr[0] * f, f3);
        float f4 = fArr[13];
        fArr[13] = kk.a(fArr[5], f2, fArr[1] * f, f4);
        float f5 = fArr[14];
        fArr[14] = kk.a(fArr[6], f2, fArr[2] * f, f5);
        float f6 = fArr[15];
        fArr[15] = kk.a(fArr[7], f2, fArr[3] * f, f6);
    }

    private void drawTextureRect(int i, float[] fArr, RectF rectF) {
        drawTextureRectWithCoverColor(i, fArr, rectF, 0);
    }

    public void drawTexture(int i, int i2, int i3, RectF rectF, RectF rectF2) {
        if (rectF2.width() > 0.0f && rectF2.height() > 0.0f) {
            this.mTempSourceRect.set(rectF);
            this.mTempTargetRect.set(rectF2);
            convertCoordinate(i2, i3, this.mTempSourceRect, this.mTempTargetRect);
            drawTextureRect(i, this.mTempSourceRect, this.mTempTargetRect);
        }
    }
}
