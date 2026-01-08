package com.oplus.tblplayer.processor;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram;
import com.oplus.tbl.exoplayer2.effect.ProcessingGlShaderProgram;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tblplayer.processor.GlProcessorEffect;

/* loaded from: classes8.dex */
public class GlProcessorShaderProgram extends BaseGlShaderProgram implements ProcessingGlShaderProgram {
    private int inputHeight;
    private int inputWidth;
    @Nullable
    private final GlProcessorEffect.Processor processor;
    @Nullable
    private ColorInfo streamColorInfo;
    private final boolean useHighPrecisionColorComponents;
    @Nullable
    private ColorInfo workingColorInfo;

    public GlProcessorShaderProgram(Context context, boolean z, @NonNull GlProcessorEffect.Processor processor) {
        super(z, 1);
        this.useHighPrecisionColorComponents = z;
        try {
            if (processor.isColorComponentsSupported(z)) {
                processor.init(context, z);
                this.processor = processor;
                return;
            }
            this.processor = null;
        } catch (Exception e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    private void processTexture(GlTextureInfo glTextureInfo, GlTextureInfo glTextureInfo2, long j) {
        try {
            ((GlProcessorEffect.Processor) Assertions.checkNotNull(this.processor)).processTexture(new GlProcessorEffect.GlFrameInfo(glTextureInfo, this.workingColorInfo), new GlProcessorEffect.GlFrameInfo(glTextureInfo2, this.workingColorInfo), j);
        } catch (Exception e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram
    @NonNull
    public Size configure(int i, int i2) {
        try {
            return ((GlProcessorEffect.Processor) Assertions.checkNotNull(this.processor)).configureSize(i, i2);
        } catch (Exception e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.ProcessingGlShaderProgram
    public boolean isColorComponentsSupported(boolean z) {
        if (this.processor != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram, com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public void queueInputFrame(@NonNull GlObjectsProvider glObjectsProvider, @NonNull GlTextureInfo glTextureInfo, long j) {
        try {
            if (!(this.inputWidth == glTextureInfo.width && this.inputHeight == glTextureInfo.height && this.outputTexturePool.isConfigured())) {
                int i = glTextureInfo.width;
                this.inputWidth = i;
                int i2 = glTextureInfo.height;
                this.inputHeight = i2;
                Size configure = configure(i, i2);
                this.outputTexturePool.ensureConfigured(glObjectsProvider, configure.getWidth(), configure.getHeight());
            }
            GlTextureInfo useTexture = this.outputTexturePool.useTexture();
            GlUtil.focusFramebufferUsingCurrentContext(useTexture.fboId, useTexture.width, useTexture.height);
            processTexture(glTextureInfo, useTexture, j);
            getInputListener().onInputFrameProcessed(glTextureInfo);
            getOutputListener().onOutputFrameAvailable(useTexture, j);
        } catch (VideoFrameProcessingException | GlUtil.GlException e) {
            onError(VideoFrameProcessingException.from(e));
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram, com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public void release() {
        try {
            ((GlProcessorEffect.Processor) Assertions.checkNotNull(this.processor)).release();
            super.release();
        } catch (Exception e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.ProcessingGlShaderProgram
    public void setWorkingColorInfo(@NonNull ColorInfo colorInfo, @NonNull ColorInfo colorInfo2) {
        this.streamColorInfo = colorInfo;
        this.workingColorInfo = colorInfo2;
        try {
            ((GlProcessorEffect.Processor) Assertions.checkNotNull(this.processor)).configureWorkingColorInfo(colorInfo, colorInfo2);
        } catch (Exception e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram
    public void drawFrame(int i, long j) {
    }
}
