package com.oplus.aiunit.vision;

import java.io.Serializable;

/* compiled from: EventSamplingUtils.kt */
/* loaded from: classes11.dex */
public abstract class ho9 {
    public static final a Companion = new a();

    /* compiled from: EventSamplingUtils.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    /* compiled from: EventSamplingUtils.kt */
    /* loaded from: classes11.dex */
    public static final class b extends ho9 implements Serializable {
        public static final a Companion = new a();
        private static final long serialVersionUID = 0;
        private final int hash;

        /* compiled from: EventSamplingUtils.kt */
        /* loaded from: classes11.dex */
        public static final class a {
        }

        public b(int i) {
            this.hash = i;
        }

        @Override // com.oplus.aiunit.vision.ho9
        public int asInt() {
            return this.hash;
        }

        public final int getHash() {
            return this.hash;
        }

        @Override // com.oplus.aiunit.vision.ho9
        public void writeBytesToImpl(byte[] bArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                if (bArr != null) {
                    bArr[i + i3] = (byte) (this.hash >> (i3 * 8));
                }
            }
        }
    }

    public abstract int asInt();

    public abstract void writeBytesToImpl(byte[] bArr, int i, int i2);
}
