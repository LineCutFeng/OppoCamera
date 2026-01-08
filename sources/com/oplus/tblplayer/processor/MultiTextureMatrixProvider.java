package com.oplus.tblplayer.processor;

import android.graphics.Matrix;
import android.util.Pair;
import com.oplus.aiunit.vision.k73;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tblplayer.processor.HomoMatrixTransformation;
import com.oplus.tblplayer.utils.AssertUtil;
import java.util.List;

/* loaded from: classes8.dex */
public class MultiTextureMatrixProvider implements HomoMatrixTransformation.SamplerTextureMatrixProvider {
    private static final long DEFAULT_TIME_DIFFERENCE_US = 5000;
    private final long mExoPresentationTimeOffsetUs = 1000000000000L;
    private final long mFirstTimestamp;
    private final boolean mIsAscending;
    private final long mLastTimestamp;
    private final List<Pair<Long, float[]>> mTextureMatrixList;

    public MultiTextureMatrixProvider(List<Pair<Long, float[]>> list) {
        Object obj;
        Object obj2;
        this.mTextureMatrixList = list;
        boolean z = true;
        if (list == null || list.isEmpty()) {
            this.mIsAscending = true;
            this.mFirstTimestamp = -9223372036854775807L;
            this.mLastTimestamp = -9223372036854775807L;
            return;
        }
        Pair pair = (Pair) Util.castNonNull(list.get(0));
        Pair pair2 = (Pair) Util.castNonNull((Pair) k73.a(list, 1));
        z = ((Long) pair.first).longValue() > ((Long) pair2.first).longValue() ? false : z;
        this.mIsAscending = z;
        if (z) {
            obj = pair.first;
        } else {
            obj = pair2.first;
        }
        this.mFirstTimestamp = ((Long) obj).longValue();
        if (z) {
            obj2 = pair2.first;
        } else {
            obj2 = pair.first;
        }
        this.mLastTimestamp = ((Long) obj2).longValue();
    }

    public Pair<Long, float[]> findPair(long j) {
        List<Pair<Long, float[]>> list = this.mTextureMatrixList;
        if (list != null && !list.isEmpty()) {
            long j2 = this.mFirstTimestamp;
            if (j2 != -9223372036854775807L) {
                long j3 = this.mLastTimestamp;
                if (j3 != -9223372036854775807L && j >= j2 - 5000 && j <= j3 + 5000) {
                    if (this.mIsAscending) {
                        for (Pair<Long, float[]> pair : this.mTextureMatrixList) {
                            if (Math.abs(((Long) pair.first).longValue() - j) <= 5000) {
                                return pair;
                            }
                        }
                    } else {
                        for (int size = this.mTextureMatrixList.size() - 1; size >= 0; size--) {
                            Pair<Long, float[]> pair2 = this.mTextureMatrixList.get(size);
                            if (Math.abs(((Long) pair2.first).longValue() - j) <= 5000) {
                                return pair2;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public long getFirstTimestamp() {
        return this.mFirstTimestamp;
    }

    public long getLastTimestamp() {
        return this.mLastTimestamp;
    }

    @Override // com.oplus.tblplayer.processor.HomoMatrixTransformation.SamplerTextureMatrixProvider
    public Matrix getMatrix(long j) {
        if (j > 1000000000000L) {
            j -= 1000000000000L;
        }
        Pair pair = (Pair) AssertUtil.checkNotNull(findPair(j));
        if (pair == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setValues((float[]) pair.second);
        return matrix;
    }

    public boolean shouldApplyTextureMatrix(long j) {
        if (findPair(j) != null) {
            return true;
        }
        return false;
    }
}
