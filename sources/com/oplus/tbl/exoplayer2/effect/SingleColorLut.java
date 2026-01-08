package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tbl.exoplayer2.util.Util;

@UnstableApi
/* loaded from: classes11.dex */
public final class SingleColorLut implements ColorLut {
    private final Bitmap lut;
    private int lutTextureId = -1;

    private SingleColorLut(Bitmap bitmap) {
        this.lut = bitmap;
    }

    public static SingleColorLut createFromBitmap(Bitmap bitmap) {
        boolean z;
        boolean z2 = true;
        if (bitmap.getWidth() * bitmap.getWidth() == bitmap.getHeight()) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z, Util.formatInvariant("LUT needs to be in a N x N^2 format, received %d x %d.", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight())));
        if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            z2 = false;
        }
        Assertions.checkArgument(z2, "Color representation needs to be ARGB_8888.");
        return new SingleColorLut(bitmap);
    }

    public static SingleColorLut createFromCube(int[][][] iArr) {
        boolean z;
        int length;
        int[][] iArr2;
        boolean z2 = true;
        if (iArr.length > 0) {
            int[][] iArr3 = iArr[0];
            if (iArr3.length > 0 && iArr3[0].length > 0) {
                z = true;
                Assertions.checkArgument(z, "LUT must have three dimensions.");
                length = iArr.length;
                iArr2 = iArr[0];
                if (length == iArr2.length || iArr.length != iArr2[0].length) {
                    z2 = false;
                }
                Assertions.checkArgument(z2, Util.formatInvariant("All three dimensions of a LUT must match, received %d x %d x %d.", Integer.valueOf(iArr.length), Integer.valueOf(iArr[0].length), Integer.valueOf(iArr[0][0].length)));
                return new SingleColorLut(transformCubeIntoBitmap(iArr));
            }
        }
        z = false;
        Assertions.checkArgument(z, "LUT must have three dimensions.");
        length = iArr.length;
        iArr2 = iArr[0];
        if (length == iArr2.length) {
        }
        z2 = false;
        Assertions.checkArgument(z2, Util.formatInvariant("All three dimensions of a LUT must match, received %d x %d x %d.", Integer.valueOf(iArr.length), Integer.valueOf(iArr[0].length), Integer.valueOf(iArr[0][0].length)));
        return new SingleColorLut(transformCubeIntoBitmap(iArr));
    }

    private static Bitmap transformCubeIntoBitmap(int[][][] iArr) {
        int length = iArr.length;
        int i = length * length;
        int[] iArr2 = new int[i * length];
        for (int i2 = 0; i2 < length; i2++) {
            for (int i3 = 0; i3 < length; i3++) {
                for (int i4 = 0; i4 < length; i4++) {
                    iArr2[(((length * i2) + i3) * length) + i4] = iArr[i2][i3][i4];
                }
            }
        }
        return Bitmap.createBitmap(iArr2, length, i, Bitmap.Config.ARGB_8888);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.ColorLut
    public int getLength(long j) {
        return this.lut.getWidth();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.ColorLut
    public int getLutTextureId(long j) {
        boolean z;
        if (this.lutTextureId != -1) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkState(z, "The LUT has not been stored as a texture in OpenGL yet. You must to call #toGlShaderProgram() first.");
        return this.lutTextureId;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.ColorLut
    public void release() {
        GlUtil.deleteTexture(this.lutTextureId);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.ColorLut, com.oplus.tbl.exoplayer2.effect.GlEffect
    public BaseGlShaderProgram toGlShaderProgram(Context context, boolean z) {
        Assertions.checkState(!z, "HDR is currently not supported.");
        try {
            this.lutTextureId = GlUtil.createTexture(this.lut);
            return new ColorLutShaderProgram(context, this, z);
        } catch (GlUtil.GlException e) {
            throw new VideoFrameProcessingException("Could not store the LUT as a texture.", e);
        }
    }
}
