package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge;

import android.content.Context;
import android.opengl.ETC1Util;
import android.opengl.GLES20;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.gson.annotations.SerializedName;
import com.meicam.sdk.NvsCustomVideoFx;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.dyc;
import com.oplus.aiunit.vision.gq1;
import com.oplus.aiunit.vision.ujd;
import com.oplus.aiunit.vision.wy7;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.IMeicamCustomerEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.decoder.ShaderDecoder;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class OpMergeEffect extends MeicamTimelineEffect implements IMeicamCustomerEffect {
    public static final String EFFECT_NAME = "op";
    public static final String JSON_TYPE_NAME = "opmerge";
    private static final String TAG = "OpMergeEffect";
    @SerializedName("filePath")
    private String mFilePath;
    @SerializedName("height")
    private int mHeight;
    private transient List<NvsCustomVideoFx.Renderer> mRendererList;
    @SerializedName("trans_x")
    private float mTransX;
    @SerializedName("trans_y")
    private float mTransY;
    @SerializedName("width")
    private int mWidth;
    @SerializedName("class_type")
    private String mEffectNameForSave = JSON_TYPE_NAME;
    @SerializedName("repeat")
    private int mRepeatType = 0;

    public OpMergeEffect(String str) {
        super(EFFECT_NAME, 2);
        this.mFilePath = str;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.IMeicamCustomerEffect
    public List<NvsCustomVideoFx.Renderer> getRendererList() {
        if (this.mRendererList == null) {
            this.mRendererList = new ArrayList();
        }
        this.mRendererList.add(new Renderer());
        return this.mRendererList;
    }

    public void setFilePath(String str) {
        this.mFilePath = str;
    }

    public void setPasteRect(int i, int i2, int i3, int i4) {
        this.mWidth = i3;
        this.mHeight = i4;
        this.mTransX = (float) i;
        this.mTransY = (float) i2;
    }

    public void setRepeatType(int i) {
        this.mRepeatType = i;
    }

    /* loaded from: classes11.dex */
    public class Renderer implements NvsCustomVideoFx.Renderer {
        private DirPkmReader mDirPkmReader;
        private dyc mMergeFilter = new dyc(NvsStreamingContext.getContext());
        private ujd mShowFilter;

        public Renderer() {
            Context context = NvsStreamingContext.getContext();
            this.mDirPkmReader = new DirPkmReader(context, OpMergeEffect.this.mFilePath + "/", true, 1);
        }

        public void initProgram() {
            boolean z;
            dyc dyc = this.mMergeFilter;
            if (dyc.f7691a > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int c = gq1.c("attribute vec4 vPosition;\nattribute vec2 inputTextureCoordinate;\nvarying vec2 textureCoordinate;\nvoid main()\n           {\n             gl_Position = vPosition;\n             textureCoordinate = inputTextureCoordinate;\n           }", ShaderDecoder.decode(dyc.o, "assets:/mergeFilter.fs"));
                dyc.f7691a = c;
                dyc.d = GLES20.glGetUniformLocation(c, "inputImageTexture");
                dyc.n = GLES20.glGetUniformLocation(dyc.f7691a, "inputImageTexture2");
                dyc.e = GLES20.glGetAttribLocation(dyc.f7691a, "vPosition");
                dyc.f = GLES20.glGetAttribLocation(dyc.f7691a, "inputTextureCoordinate");
                dyc.b = wy7.f11906a;
                dyc.c = wy7.b;
                this.mShowFilter = new ujd();
            }
        }

        @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
        public void onRender(NvsCustomVideoFx.RenderContext renderContext) {
            initProgram();
            ETC1Util.ETC1Texture eTC1Texture = this.mDirPkmReader.getETC1Texture(renderContext.effectTime - ((BaseVideoTimelineEffect) OpMergeEffect.this).mInTime, OpMergeEffect.this.mRepeatType);
            if (eTC1Texture != null) {
                dyc dyc = this.mMergeFilter;
                NvsCustomVideoFx.VideoFrame videoFrame = renderContext.inputVideoFrame;
                dyc.d(videoFrame.width, videoFrame.height);
                dyc dyc2 = this.mMergeFilter;
                dyc2.i = renderContext.inputVideoFrame.texId;
                dyc2.j = renderContext.outputVideoFrame.texId;
                if (dyc2.m == null) {
                    int[] iArr = new int[1];
                    dyc2.m = iArr;
                    GLES20.glGenTextures(1, iArr, 0);
                    GLES20.glBindTexture(3553, iArr[0]);
                    GLES20.glTexParameterf(3553, 10241, 9728.0f);
                    GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
                    GLES20.glTexParameterf(3553, 10242, 33071.0f);
                    GLES20.glTexParameterf(3553, 10243, 33071.0f);
                }
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, dyc2.m[0]);
                ETC1Util.loadTexture(3553, 0, 0, 6407, 33635, eTC1Texture);
                GLES20.glBindTexture(3553, 0);
                this.mMergeFilter.a();
                return;
            }
            ujd ujd = this.mShowFilter;
            NvsCustomVideoFx.VideoFrame videoFrame2 = renderContext.inputVideoFrame;
            ujd.d(videoFrame2.width, videoFrame2.height);
            ujd ujd2 = this.mShowFilter;
            ujd2.i = renderContext.inputVideoFrame.texId;
            this.mMergeFilter.j = renderContext.outputVideoFrame.texId;
            ujd2.a();
        }

        @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
        public void onCleanup() {
        }

        @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
        public void onInit() {
        }

        @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
        public void onPreloadResources() {
        }
    }
}
