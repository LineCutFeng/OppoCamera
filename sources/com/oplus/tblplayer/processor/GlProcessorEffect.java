package com.oplus.tblplayer.processor;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.effect.GlEffect;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;
import com.oplus.tbl.exoplayer2.util.Size;
import java.util.List;

/* loaded from: classes8.dex */
public class GlProcessorEffect implements GlEffect {
    private final Processor processor;

    /* loaded from: classes8.dex */
    public static class GlFrameInfo {
        @Nullable
        private final ColorInfo colorInfo;
        @NonNull
        private final GlTextureInfo textureInfo;

        public GlFrameInfo(@NonNull GlTextureInfo glTextureInfo, @Nullable ColorInfo colorInfo) {
            this.textureInfo = glTextureInfo;
            this.colorInfo = colorInfo;
        }

        @Nullable
        public ColorInfo getColorInfo() {
            return this.colorInfo;
        }

        public int getFrameBufferId() {
            return this.textureInfo.fboId;
        }

        public int getTextureHeight() {
            return this.textureInfo.height;
        }

        public int getTextureId() {
            return this.textureInfo.texId;
        }

        public int getTextureWidth() {
            return this.textureInfo.width;
        }
    }

    /* loaded from: classes8.dex */
    public interface Processor {
        default Size configureSize(int i, int i2) {
            return new Size(i, i2);
        }

        void configureWorkingColorInfo(ColorInfo colorInfo, ColorInfo colorInfo2);

        void init(Context context, boolean z);

        default boolean isColorComponentsSupported(boolean z) {
            return true;
        }

        void processTexture(GlFrameInfo glFrameInfo, GlFrameInfo glFrameInfo2, long j);

        @Deprecated
        default void processTexture(List<GlFrameInfo> list, GlFrameInfo glFrameInfo, long j) {
        }

        void release();
    }

    public GlProcessorEffect(Processor processor) {
        this.processor = processor;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    @NonNull
    public GlShaderProgram toGlShaderProgram(@NonNull Context context, boolean z) {
        return new GlProcessorShaderProgram(context, z, this.processor);
    }
}
