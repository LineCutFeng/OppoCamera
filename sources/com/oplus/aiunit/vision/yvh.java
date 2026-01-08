package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrimaryXmpInfo.kt */
/* loaded from: classes9.dex */
public final class yvh {
    public int b;
    public long e;
    public long h;
    public String i;
    public List<a> j;
    public String k;
    public Boolean l;
    public Boolean m;
    public Integer n;
    public Long o;
    public Long p;
    public Long q;

    /* renamed from: a  reason: collision with root package name */
    public int f12733a = -1;
    public String c = "";
    public int d = 1;
    public long f = -1;
    public long g = -1;

    /* compiled from: PrimaryXmpInfo.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f12734a;
        public String b;
        public int c;
        public int d;

        public a() {
            this(0, 15, null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f12734a, aVar.f12734a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l65.a(this.c, nl.b(this.b, this.f12734a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("\n                ContainerItem(\n                    mimeType='");
            sb.append(this.f12734a);
            sb.append("', \n                    semantic='");
            sb.append(this.b);
            sb.append("', \n                    length=");
            sb.append(this.c);
            sb.append(", \n                    padding=");
            return cic.a(sb, this.d, "\n                )");
        }

        public a(int i, int i2, String str, String str2) {
            str = (i2 & 1) != 0 ? "" : str;
            str2 = (i2 & 2) != 0 ? "" : str2;
            int i3 = -1;
            i = (i2 & 4) != 0 ? -1 : i;
            i3 = (i2 & 8) == 0 ? 0 : i3;
            Intrinsics.checkNotNullParameter(str, "mimeType");
            Intrinsics.checkNotNullParameter(str2, "semantic");
            this.f12734a = str;
            this.b = str2;
            this.c = i;
            this.d = i3;
        }
    }

    public final String toString() {
        return "PrimaryXmpInfo(\n            livePhotoSpecVersion=" + this.f12733a + ",\n            motionPhoto=" + this.b + ", \n            motionPhotoVersion=" + this.c + ", \n            oLivePhotoVersion=" + this.d + ",\n            motionPhotoPresentationTimestampUs=" + this.f + ", \n            motionPhotoPrimaryPresentationTimestampUs=" + this.g + ", \n            motionPhotoVideoOffset=" + this.h + "\n            motionPhotoEnable=" + this.l + "\n            motionPhotoSoundEnable=" + this.m + "\n            motionPhotoEditorFlag=" + this.n + "\n            motionPhotoFeatureFlag=" + this.o + "\n            motionPhotoVideoStart=" + this.p + "\n            motionPhotoVideoEnd=" + this.q + "\n            owner=" + ((Object) this.i) + "\n            containerItems=" + this.j + "\n            )";
    }
}
