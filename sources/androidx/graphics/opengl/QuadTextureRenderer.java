package androidx.graphics.opengl;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: QuadTextureRenderer.kt */
@RequiresApi(26)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u001c\u001a\u00020\u001aJ\u0015\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/graphics/opengl/QuadTextureRenderer;", "", "()V", "mFragmentShader", "", "mIsReleased", "", "mProgram", "mQuadCoords", "", "mQuadPositionHandle", "mQuadrantCoordinatesBuffer", "Ljava/nio/FloatBuffer;", "mSurfaceTexture", "Landroid/graphics/SurfaceTexture;", "mTexPositionHandle", "mTextureTransform", "mTextureTransformHandle", "mTextureUniformHandle", "mVertexShader", "mViewProjectionMatrixHandle", "configureQuad", "width", "", "height", "draw", "", "mvpMatrix", "release", "setSurfaceTexture", "surfaceTexture", "setSurfaceTexture$graphics_core_release", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuadTextureRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuadTextureRenderer.kt\nandroidx/graphics/opengl/QuadTextureRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,306:1\n1#2:307\n*E\n"})
/* loaded from: classes.dex */
public final class QuadTextureRenderer {
    public static final int CoordsPerVertex = 2;
    private static final short[] DrawOrder;
    private static final ShortBuffer DrawOrderBuffer;
    public static final String FragmentShader = "\n            #extension GL_OES_EGL_image_external : require\n            precision highp float;\n\n            uniform samplerExternalOES uTexture;\n\n            varying vec2 vTexCoord;\n\n            void main(void){\n                gl_FragColor = texture2D(uTexture, vTexCoord);\n            }\n            ";
    private static final float[] TextureCoordinates;
    private static final FloatBuffer TextureCoordinatesBuffer;
    public static final String VertexShader = "\n            uniform mat4 uVPMatrix;\n            uniform mat4 tVPMatrix;\n            attribute vec4 aPosition;\n            attribute vec2 aTexCoord;\n            varying vec2 vTexCoord;\n\n            void main(void)\n            {\n                gl_Position = uVPMatrix * aPosition;\n                vTexCoord = vec2(tVPMatrix * vec4(aTexCoord.x, 1.0 - aTexCoord.y, 1.0, 1.0));\n            }\n            ";
    public static final int VertexStride = 8;
    public static final String aPosition = "aPosition";
    public static final String aTexCoord = "aTexCoord";
    public static final String tVPMatrix = "tVPMatrix";
    public static final String uTexture = "uTexture";
    public static final String uVPMatrix = "uVPMatrix";
    private static final String vTexCoord = "vTexCoord";
    private int mFragmentShader;
    private boolean mIsReleased;
    private int mProgram;
    private final float[] mQuadCoords;
    private int mQuadPositionHandle;
    private final FloatBuffer mQuadrantCoordinatesBuffer;
    private SurfaceTexture mSurfaceTexture;
    private int mTexPositionHandle;
    private final float[] mTextureTransform = new float[16];
    private int mTextureTransformHandle;
    private int mTextureUniformHandle;
    private int mVertexShader;
    private int mViewProjectionMatrixHandle;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "TextureRenderer";

    /* compiled from: QuadTextureRenderer.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\nJ\u001d\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\nH\u0000¢\u0006\u0002\b\u001eR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nXD¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nXT¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/graphics/opengl/QuadTextureRenderer$Companion;", "", "()V", "CoordsPerVertex", "", "DrawOrder", "", "DrawOrderBuffer", "Ljava/nio/ShortBuffer;", "FragmentShader", "", "TAG", "TextureCoordinates", "", "TextureCoordinatesBuffer", "Ljava/nio/FloatBuffer;", "VertexShader", "VertexStride", QuadTextureRenderer.aPosition, QuadTextureRenderer.aTexCoord, QuadTextureRenderer.tVPMatrix, QuadTextureRenderer.uTexture, QuadTextureRenderer.uVPMatrix, QuadTextureRenderer.vTexCoord, "checkError", "", NotificationCompat.CATEGORY_MESSAGE, "loadShader", "type", "shaderCode", "loadShader$graphics_core_release", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void checkError(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            int glGetError = GLES20.glGetError();
            if (glGetError != 0) {
                String str2 = QuadTextureRenderer.TAG;
                Log.v(str2, "GLError " + str + ": " + glGetError);
            }
        }

        public final int loadShader$graphics_core_release(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "shaderCode");
            int glCreateShader = GLES20.glCreateShader(i);
            GLES20.glShaderSource(glCreateShader, str);
            GLES20.glCompileShader(glCreateShader);
            return glCreateShader;
        }

        private Companion() {
        }
    }

    static {
        float[] fArr = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        TextureCoordinates = fArr;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        Intrinsics.checkNotNullExpressionValue(asFloatBuffer, "allocateDirect(TextureCo…          }\n            }");
        TextureCoordinatesBuffer = asFloatBuffer;
        short[] sArr = {0, 1, 2, 0, 2, 3};
        DrawOrder = sArr;
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(sArr.length * 2);
        allocateDirect2.order(ByteOrder.nativeOrder());
        ShortBuffer asShortBuffer = allocateDirect2.asShortBuffer();
        asShortBuffer.put(sArr);
        asShortBuffer.position(0);
        Intrinsics.checkNotNullExpressionValue(asShortBuffer, "allocateDirect(DrawOrder…          }\n            }");
        DrawOrderBuffer = asShortBuffer;
    }

    public QuadTextureRenderer() {
        float[] fArr = new float[8];
        this.mQuadCoords = fArr;
        this.mQuadPositionHandle = -1;
        this.mTexPositionHandle = -1;
        this.mTextureUniformHandle = -1;
        this.mViewProjectionMatrixHandle = -1;
        this.mTextureTransformHandle = -1;
        this.mProgram = -1;
        this.mVertexShader = -1;
        this.mFragmentShader = -1;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.position(0);
        Intrinsics.checkNotNullExpressionValue(asFloatBuffer, "allocateDirect(mQuadCoor…{ position(0) }\n        }");
        this.mQuadrantCoordinatesBuffer = asFloatBuffer;
        Companion companion = Companion;
        this.mVertexShader = companion.loadShader$graphics_core_release(35633, VertexShader);
        this.mFragmentShader = companion.loadShader$graphics_core_release(35632, FragmentShader);
        int glCreateProgram = GLES20.glCreateProgram();
        this.mProgram = glCreateProgram;
        GLES20.glAttachShader(glCreateProgram, this.mVertexShader);
        GLES20.glAttachShader(this.mProgram, this.mFragmentShader);
        GLES20.glLinkProgram(this.mProgram);
        GLES20.glUseProgram(this.mProgram);
        this.mQuadPositionHandle = GLES20.glGetAttribLocation(this.mProgram, aPosition);
        this.mTexPositionHandle = GLES20.glGetAttribLocation(this.mProgram, aTexCoord);
        this.mTextureUniformHandle = GLES20.glGetUniformLocation(this.mProgram, uTexture);
        this.mViewProjectionMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, uVPMatrix);
        this.mTextureTransformHandle = GLES20.glGetUniformLocation(this.mProgram, tVPMatrix);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
    }

    private final FloatBuffer configureQuad(float f, float f2) {
        FloatBuffer floatBuffer = this.mQuadrantCoordinatesBuffer;
        float[] fArr = this.mQuadCoords;
        fArr[0] = 0.0f;
        fArr[1] = f2;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = f;
        fArr[5] = 0.0f;
        fArr[6] = f;
        fArr[7] = f2;
        floatBuffer.put(fArr);
        floatBuffer.position(0);
        return floatBuffer;
    }

    public final void draw(float[] fArr, float f, float f2) {
        Intrinsics.checkNotNullParameter(fArr, "mvpMatrix");
        if (this.mIsReleased) {
            Log.w(TAG, "Attempt to render when TextureRenderer has been released");
            return;
        }
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture == null) {
            Log.w(TAG, "Attempt to render without texture source");
            return;
        }
        GLES20.glUseProgram(this.mProgram);
        surfaceTexture.updateTexImage();
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glUniform1i(this.mTextureUniformHandle, 0);
        GLES20.glUniformMatrix4fv(this.mViewProjectionMatrixHandle, 1, false, fArr, 0);
        int i = this.mTextureTransformHandle;
        float[] fArr2 = this.mTextureTransform;
        surfaceTexture.getTransformMatrix(fArr2);
        Unit unit = Unit.INSTANCE;
        GLES20.glUniformMatrix4fv(i, 1, false, fArr2, 0);
        GLES20.glVertexAttribPointer(this.mQuadPositionHandle, 2, 5126, false, 8, (Buffer) configureQuad(f, f2));
        GLES20.glVertexAttribPointer(this.mTexPositionHandle, 2, 5126, false, 8, (Buffer) TextureCoordinatesBuffer);
        GLES20.glEnableVertexAttribArray(this.mQuadPositionHandle);
        GLES20.glEnableVertexAttribArray(this.mTexPositionHandle);
        GLES20.glDrawElements(4, DrawOrder.length, 5123, DrawOrderBuffer);
        GLES20.glDisableVertexAttribArray(this.mQuadPositionHandle);
        GLES20.glDisableVertexAttribArray(this.mTexPositionHandle);
    }

    public final void release() {
        if (!this.mIsReleased) {
            int i = this.mVertexShader;
            if (i != -1) {
                GLES20.glDeleteShader(i);
                this.mVertexShader = -1;
            }
            int i2 = this.mFragmentShader;
            if (i2 != -1) {
                GLES20.glDeleteShader(i2);
                this.mFragmentShader = -1;
            }
            int i3 = this.mProgram;
            if (i3 != -1) {
                GLES20.glDeleteProgram(i3);
                this.mProgram = -1;
            }
            this.mIsReleased = true;
        }
    }

    public final void setSurfaceTexture$graphics_core_release(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        this.mSurfaceTexture = surfaceTexture;
    }
}
