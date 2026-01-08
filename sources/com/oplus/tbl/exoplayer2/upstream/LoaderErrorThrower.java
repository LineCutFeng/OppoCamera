package com.oplus.tbl.exoplayer2.upstream;

/* loaded from: classes5.dex */
public interface LoaderErrorThrower {

    /* loaded from: classes5.dex */
    public static final class Dummy implements LoaderErrorThrower {
        @Override // com.oplus.tbl.exoplayer2.upstream.LoaderErrorThrower
        public void maybeThrowError() {
        }

        @Override // com.oplus.tbl.exoplayer2.upstream.LoaderErrorThrower
        public void maybeThrowError(int i) {
        }
    }

    void maybeThrowError();

    void maybeThrowError(int i);
}
