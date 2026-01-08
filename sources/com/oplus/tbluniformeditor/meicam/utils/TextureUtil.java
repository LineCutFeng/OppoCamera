package com.oplus.tbluniformeditor.meicam.utils;

import android.opengl.GLES20;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes12.dex */
public class TextureUtil {
    private static FloatBuffer mGlCubeBuffer;
    private static FloatBuffer mTextureBuffer;
    private static final String TAG = e93.c("TextureUtil");
    private static int[] mFrameBuffers = null;
    private static int mConvertProgramId = -1;
    private static int mProcessTextures = -1;

    public static int convertOesToTexture2D(int i, int i2, int i3, int i4, boolean z) {
        if (mConvertProgramId <= 0) {
            mConvertProgramId = EGLUtil.loadProgramForSurfaceTexture();
            float[] fArr = EGLUtil.CUBE;
            FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            mGlCubeBuffer = asFloatBuffer;
            asFloatBuffer.put(fArr).position(0);
            float[] fArr2 = EGLUtil.TEXTURE_NO_ROTATION;
            FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            mTextureBuffer = asFloatBuffer2;
            asFloatBuffer2.clear();
            mTextureBuffer.put(fArr2).position(0);
        }
        if (mConvertProgramId < 0) {
            return -1;
        }
        float[] rotation = EGLUtil.getRotation(i4, z, true);
        mTextureBuffer.clear();
        mTextureBuffer.put(rotation).position(0);
        OpenGlUtil.c("preProcess");
        GLES20.glUseProgram(mConvertProgramId);
        OpenGlUtil.c("glUseProgram");
        if (mProcessTextures <= 0) {
            int createGlTexture = createGlTexture(i2, i3);
            mProcessTextures = createGlTexture;
            EGLUtil.bindFrameBuffer(createGlTexture, mFrameBuffers[0], i2, i3);
        }
        GLES20.glBindTexture(3553, mProcessTextures);
        GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glBindFramebuffer(36160, mFrameBuffers[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, mProcessTextures, 0);
        mGlCubeBuffer.position(0);
        int glGetAttribLocation = GLES20.glGetAttribLocation(mConvertProgramId, "position");
        GLES20.glVertexAttribPointer(glGetAttribLocation, 2, 5126, false, 0, (Buffer) mGlCubeBuffer);
        GLES20.glEnableVertexAttribArray(glGetAttribLocation);
        OpenGlUtil.c("glEnableVertexAttributeArray");
        mTextureBuffer.clear();
        int glGetAttribLocation2 = GLES20.glGetAttribLocation(mConvertProgramId, "inputTextureCoordinate");
        GLES20.glVertexAttribPointer(glGetAttribLocation2, 2, 5126, false, 0, (Buffer) mTextureBuffer);
        GLES20.glEnableVertexAttribArray(glGetAttribLocation2);
        OpenGlUtil.c("glEnableVertexAttributeArray");
        if (i != -1) {
            GLES20.glBindTexture(36197, i);
            int glGetUniformLocation = GLES20.glGetUniformLocation(mConvertProgramId, "inputImageTexture");
            GLES20.glActiveTexture(33984);
            GLES20.glUniform1i(glGetUniformLocation, 0);
            OpenGlUtil.c("glBindTexture");
        }
        GLES20.glActiveTexture(33984);
        GLES20.glViewport(0, 0, i2, i3);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(glGetAttribLocation);
        GLES20.glDisableVertexAttribArray(glGetAttribLocation2);
        GLES20.glBindTexture(36197, 0);
        OpenGlUtil.c("glBindTexture");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glUseProgram(0);
        return mProcessTextures;
    }

    public static int createGlTexture(int i, int i2) {
        GLES20.glActiveTexture(33984);
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i3 = iArr[0];
        GLES20.glBindTexture(3553, i3);
        if (mFrameBuffers == null) {
            int[] iArr2 = new int[1];
            mFrameBuffers = iArr2;
            GLES20.glGenFramebuffers(1, iArr2, 0);
        }
        GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
        EGLUtil.bindFrameBuffer(i3, mFrameBuffers[0], i, i2);
        return i3;
    }

    public static void destroyGlTexture(int i) {
        if (i <= 0) {
            cj0.f(TAG, "[destroyGlTexture] fail: invalid texture id", null);
        } else {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
        }
    }

    public static void releaseResource() {
        int[] iArr = mFrameBuffers;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            mFrameBuffers = null;
        }
        int i = mConvertProgramId;
        if (i > 0) {
            GLES20.glDeleteProgram(i);
        }
        mConvertProgramId = -1;
        mProcessTextures = -1;
    }
}
