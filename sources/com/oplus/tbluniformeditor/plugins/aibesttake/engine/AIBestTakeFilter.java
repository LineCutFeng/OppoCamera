package com.oplus.tbluniformeditor.plugins.aibesttake.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Pair;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.u61;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.plugins.aibesttake.R;
import com.oplus.tbluniformeditor.plugins.aibesttake.engine.AIBestTakeFilter;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/* loaded from: classes12.dex */
public class AIBestTakeFilter {
    private static final int COUNT_4 = 4;
    private static final int SIZE_2 = 2;
    private int mBestTakeProgramId;
    private final Context mContext;
    private int mFrameBufferId;
    private boolean mIsInitialized = false;
    private int mPositionLoc;
    private int mSourceTextureLoc;
    private int mTexCoordLoc;
    private static final String TAG = e93.d("AIBestTakeFilter");
    private static final float[] VERTEX_DATA = {-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f};
    private static final float[] FBO_TEXTURE_DATA = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    public AIBestTakeFilter(Context context) {
        this.mContext = context;
    }

    private float[] calculateVertexData(float[] fArr, int i, int i2, int i3, int i4) {
        float[] fArr2 = new float[fArr.length];
        if (!(i == i3 && i2 == i4)) {
            float f = ((float) i) / ((float) i3);
            float f2 = ((float) i2) / ((float) i4);
            Matrix matrix = new Matrix();
            matrix.setScale(f, f2);
            matrix.mapPoints(fArr2, fArr);
            fArr = fArr2;
        }
        String str = TAG;
        cj0.c(str, "[calculateVertexData]  fixedPoints:" + Arrays.toString(fArr));
        float f3 = (float) i;
        float f4 = (float) i2;
        return new float[]{((fArr[4] / f3) * 2.0f) - 1.0f, ((fArr[5] / f4) * 2.0f) - 1.0f, ((fArr[0] / f3) * 2.0f) - 1.0f, ((fArr[1] / f4) * 2.0f) - 1.0f, ((fArr[6] / f3) * 2.0f) - 1.0f, ((fArr[7] / f4) * 2.0f) - 1.0f, ((fArr[2] / f3) * 2.0f) - 1.0f, ((fArr[3] / f4) * 2.0f) - 1.0f};
    }

    private void drawBitmap(Bitmap bitmap, float[] fArr, int i, int i2, int i3, int i4) {
        int i5;
        String str = TAG;
        StringBuilder a2 = bl2.a("[drawBitmap]  textureW: ", i, ", textureH: ", i2, ", orgWidth: ");
        u61.b(a2, i3, ", orgHeight : ", i4, ", dstPoints:");
        a2.append(Arrays.toString(fArr));
        cj0.c(str, a2.toString());
        if (bitmap == null) {
            cj0.f(OpenGlUtil.f16200a, "[loadTexture] fail: bitmap is null", null);
            i5 = -1;
        } else {
            String str2 = OpenGlUtil.f16200a;
            int[] iArr = new int[1];
            GLES20.glPixelStorei(3317, 1);
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(3553, iArr[0]);
            GLES20.glTexParameterf(3553, 10241, 9728.0f);
            GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glPixelStorei(3317, 4);
            i5 = iArr[0];
        }
        float[] calculateVertexData = calculateVertexData(fArr, i, i2, i3, i4);
        cj0.c(str, "[drawBitmap]  vertexData:" + Arrays.toString(calculateVertexData));
        drawTexture(i5, calculateVertexData);
        OpenGlUtil.g(i5);
    }

    private void drawTexture(int i, float[] fArr) {
        GLES20.glVertexAttribPointer(this.mPositionLoc, 2, 5126, false, 0, (Buffer) jxc.g(fArr));
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i);
        GLES20.glUniform1i(this.mSourceTextureLoc, 0);
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void initialize() {
        Context context = this.mContext;
        int i = R.raw.ver_shader;
        int i2 = R.raw.ai_best_take_frag_shader;
        String str = OpenGlUtil.f16200a;
        this.mBestTakeProgramId = OpenGlUtil.j(OpenGlUtil.l(i, context.getResources()), OpenGlUtil.l(i2, context.getResources()));
        OpenGlUtil.b();
        int i3 = this.mBestTakeProgramId;
        if (i3 == 0) {
            cj0.f(TAG, "[initialize] fail: program id is zero", null);
            return;
        }
        this.mPositionLoc = GLES20.glGetAttribLocation(i3, "a_Position");
        OpenGlUtil.b();
        if (this.mPositionLoc == -1) {
            cj0.f(TAG, "[initialize] fail: cannot get aPositionLoc", null);
            return;
        }
        this.mTexCoordLoc = GLES20.glGetAttribLocation(this.mBestTakeProgramId, "a_TexCoord");
        OpenGlUtil.b();
        if (this.mTexCoordLoc == -1) {
            cj0.f(TAG, "[initialize] fail: cannot get a_TexCoord", null);
            return;
        }
        this.mSourceTextureLoc = GLES20.glGetUniformLocation(this.mBestTakeProgramId, "s_srcTexture");
        OpenGlUtil.b();
        if (this.mSourceTextureLoc == -1) {
            cj0.f(TAG, "[initialize] fail: cannot get sSourceTextureLoc", null);
            return;
        }
        this.mIsInitialized = true;
        cj0.c(TAG, "[initialize] success");
    }

    private boolean isOvlTextureListInvalid(List<Pair<Bitmap, float[]>> list) {
        if (list.isEmpty()) {
            return true;
        }
        for (Pair<Bitmap, float[]> pair : list) {
            if (pair.first == null) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$blendFrame$0(int i, int i2, int i3, int i4, Pair pair) {
        drawBitmap((Bitmap) pair.first, (float[]) pair.second, i, i2, i3, i4);
    }

    public int blendFrame(int i, List<Pair<Bitmap, float[]>> list, int i2, int i3, int i4, int i5) {
        if (i == 0 || isOvlTextureListInvalid(list)) {
            cj0.f(TAG, "[blendFrame] fail: textureId is invalid", null);
            return 1;
        } else if (!this.mIsInitialized) {
            cj0.f(TAG, "[blendFrame] fail: please initialize drawer firstly", null);
            return 1;
        } else {
            GLES20.glDisable(2929);
            GLES20.glDisable(2884);
            GLES20.glDisable(3089);
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            FloatBuffer g = jxc.g(FBO_TEXTURE_DATA);
            GLES20.glUseProgram(this.mBestTakeProgramId);
            GLES20.glBindFramebuffer(36160, this.mFrameBufferId);
            GLES20.glViewport(0, 0, i2, i3);
            GLES20.glEnableVertexAttribArray(this.mPositionLoc);
            GLES20.glEnableVertexAttribArray(this.mTexCoordLoc);
            GLES20.glVertexAttribPointer(this.mTexCoordLoc, 2, 5126, false, 0, (Buffer) g);
            drawTexture(i, VERTEX_DATA);
            list.forEach(new Consumer(i2, i3, i4, i5) { // from class: com.oplus.aiunit.vision.q1
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;
                public final /* synthetic */ int d;
                public final /* synthetic */ int e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    AIBestTakeFilter.this.lambda$blendFrame$0(this.b, this.c, this.d, this.e, (Pair) obj);
                }
            });
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glDisableVertexAttribArray(this.mPositionLoc);
            GLES20.glDisableVertexAttribArray(this.mTexCoordLoc);
            return 0;
        }
    }

    public void ifNeedInit() {
        if (!this.mIsInitialized) {
            initialize();
        }
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public void release() {
        this.mIsInitialized = false;
        GLES20.glDeleteProgram(this.mBestTakeProgramId);
    }

    public void setFrameBufferId(int i) {
        this.mFrameBufferId = i;
    }
}
