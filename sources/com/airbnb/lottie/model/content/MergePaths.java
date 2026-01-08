package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.es4;
import com.oplus.aiunit.vision.g1c;
import com.oplus.aiunit.vision.gyc;
import com.oplus.aiunit.vision.p0c;
import com.oplus.aiunit.vision.ys4;

/* loaded from: classes.dex */
public final class MergePaths implements ys4 {

    /* renamed from: a  reason: collision with root package name */
    public final MergePathsMode f461a;
    public final boolean b;

    /* loaded from: classes.dex */
    public enum MergePathsMode {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static MergePathsMode forId(int i) {
            if (i == 1) {
                return MERGE;
            }
            if (i == 2) {
                return ADD;
            }
            if (i == 3) {
                return SUBTRACT;
            }
            if (i == 4) {
                return INTERSECT;
            }
            if (i != 5) {
                return MERGE;
            }
            return EXCLUDE_INTERSECTIONS;
        }
    }

    public MergePaths(String str, MergePathsMode mergePathsMode, boolean z) {
        this.f461a = mergePathsMode;
        this.b = z;
    }

    @Override // com.oplus.aiunit.vision.ys4
    @Nullable
    public final es4 a(g1c g1c, a aVar) {
        if (g1c.k) {
            return new gyc(this);
        }
        p0c.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.f461a + '}';
    }
}
