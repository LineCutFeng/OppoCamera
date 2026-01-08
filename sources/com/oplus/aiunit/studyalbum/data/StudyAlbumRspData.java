package com.oplus.aiunit.studyalbum.data;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes7.dex */
public final class StudyAlbumRspData {
    private final List<Float> score;
    private final List<String> tag;

    public StudyAlbumRspData() {
        this(null, null, 3, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.studyalbum.data.StudyAlbumRspData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StudyAlbumRspData copy$default(StudyAlbumRspData studyAlbumRspData, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = studyAlbumRspData.tag;
        }
        if ((i & 2) != 0) {
            list2 = studyAlbumRspData.score;
        }
        return studyAlbumRspData.copy(list, list2);
    }

    public final List<String> component1() {
        return this.tag;
    }

    public final List<Float> component2() {
        return this.score;
    }

    public final StudyAlbumRspData copy(List<String> list, List<Float> list2) {
        return new StudyAlbumRspData(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StudyAlbumRspData)) {
            return false;
        }
        StudyAlbumRspData studyAlbumRspData = (StudyAlbumRspData) obj;
        if (Intrinsics.areEqual(this.tag, studyAlbumRspData.tag) && Intrinsics.areEqual(this.score, studyAlbumRspData.score)) {
            return true;
        }
        return false;
    }

    public final List<Float> getScore() {
        return this.score;
    }

    public final List<String> getTag() {
        return this.tag;
    }

    public int hashCode() {
        int i;
        List<String> list = this.tag;
        int i2 = 0;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i3 = i * 31;
        List<Float> list2 = this.score;
        if (list2 != null) {
            i2 = list2.hashCode();
        }
        return i3 + i2;
    }

    public String toString() {
        List<String> list = this.tag;
        List<Float> list2 = this.score;
        return "StudyAlbumRspData(tag=" + list + ", score=" + list2 + ")";
    }

    public StudyAlbumRspData(List<String> list, List<Float> list2) {
        this.tag = list;
        this.score = list2;
    }

    public /* synthetic */ StudyAlbumRspData(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2);
    }
}
