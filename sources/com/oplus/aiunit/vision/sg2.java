package com.oplus.aiunit.vision;

/* compiled from: ExportOptions.kt */
/* loaded from: classes8.dex */
public abstract class sg2 implements om7 {

    /* compiled from: ExportOptions.kt */
    /* loaded from: classes8.dex */
    public static final class a extends sg2 {

        /* renamed from: a  reason: collision with root package name */
        public static final a f9916a = new a();

        @Override // com.oplus.aiunit.vision.om7
        public final boolean a(int i, int i2) {
            if (i == 0 || i2 == 0) {
                return false;
            }
            return true;
        }

        @Override // com.oplus.aiunit.vision.om7
        public final lnb b() {
            return new lnb(Integer.MAX_VALUE);
        }
    }
}
