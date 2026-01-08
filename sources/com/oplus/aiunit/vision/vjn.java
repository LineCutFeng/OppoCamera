package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsStreamingContext;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoTransformEditorImpl.kt */
@SourceDebugExtension({"SMAP\nVideoTransformEditorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoTransformEditorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/transform/VideoTransformEditorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,186:1\n1855#2,2:187\n1855#2,2:189\n372#3,7:191\n*S KotlinDebug\n*F\n+ 1 VideoTransformEditorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/transform/VideoTransformEditorImpl\n*L\n73#1:187,2\n86#1:189,2\n111#1:191,7\n*E\n"})
/* loaded from: classes10.dex */
public final class vjn {

    /* renamed from: a  reason: collision with root package name */
    public final wam f11300a;
    public final LinkedHashMap b = new LinkedHashMap();
    public jbe c;

    /* compiled from: VideoTransformEditorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float[] f11301a;
        public final int b;
        public final int c;

        public a(float[] fArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(fArr, "matrix");
            this.f11301a = fArr;
            this.b = i;
            this.c = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f11301a, aVar.f11301a) && this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + l65.a(this.b, Arrays.hashCode(this.f11301a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TransformPose(matrix=");
            zd8.a(this.f11301a, sb, ", width=");
            sb.append(this.b);
            sb.append(", height=");
            return kj1.a(sb, this.c, ')');
        }
    }

    public vjn(NvsStreamingContext nvsStreamingContext, wam wam) {
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        Intrinsics.checkNotNullParameter(wam, "timeline");
        this.f11300a = wam;
    }
}
