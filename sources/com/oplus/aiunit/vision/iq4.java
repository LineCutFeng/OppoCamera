package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfigExtraArgs.kt */
/* loaded from: classes9.dex */
public abstract class iq4 {

    /* compiled from: ConfigExtraArgs.kt */
    /* loaded from: classes9.dex */
    public static final class a extends iq4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f5601a;
        public final boolean b = false;

        public a(String str) {
            Intrinsics.checkNotNullParameter(str, "codecType");
            this.f5601a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f5601a, aVar.f5601a) && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (this.f5601a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CodecConfigExtraArgs(codecType=");
            sb.append(this.f5601a);
            sb.append(", isEncoder=");
            return lg2.c(sb, this.b, ')');
        }
    }
}
