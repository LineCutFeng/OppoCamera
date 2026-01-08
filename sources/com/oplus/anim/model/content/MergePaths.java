package com.oplus.anim.model.content;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.az6;
import com.oplus.aiunit.vision.ds4;
import com.oplus.aiunit.vision.hyc;
import com.oplus.aiunit.vision.ky6;
import com.oplus.aiunit.vision.l0c;
import com.oplus.aiunit.vision.xs4;
import com.oplus.anim.model.layer.a;

/* loaded from: classes7.dex */
public final class MergePaths implements xs4 {

    /* renamed from: a  reason: collision with root package name */
    public final MergePathsMode f13215a;
    public final boolean b;

    /* loaded from: classes7.dex */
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
        this.f13215a = mergePathsMode;
        this.b = z;
    }

    @Override // com.oplus.aiunit.vision.xs4
    @Nullable
    public final ds4 a(az6 az6, ky6 ky6, a aVar) {
        if (az6.n) {
            return new hyc(this);
        }
        l0c.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.f13215a + '}';
    }
}
