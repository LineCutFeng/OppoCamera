package com.oplus.aiuint.open.bestface.plugin;

import android.graphics.Rect;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.vm2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GroupPhotoFaceResponse.kt */
/* loaded from: classes6.dex */
public final class GroupPhotoFaceResponse {
    private final String dstImgTag;
    private final int error;
    private final int groupId;
    private final Rect rect;

    public GroupPhotoFaceResponse(int i, Rect rect, String str, int i2) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(str, "dstImgTag");
        this.groupId = i;
        this.rect = rect;
        this.dstImgTag = str;
        this.error = i2;
    }

    public static /* synthetic */ GroupPhotoFaceResponse copy$default(GroupPhotoFaceResponse groupPhotoFaceResponse, int i, Rect rect, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = groupPhotoFaceResponse.groupId;
        }
        if ((i3 & 2) != 0) {
            rect = groupPhotoFaceResponse.rect;
        }
        if ((i3 & 4) != 0) {
            str = groupPhotoFaceResponse.dstImgTag;
        }
        if ((i3 & 8) != 0) {
            i2 = groupPhotoFaceResponse.error;
        }
        return groupPhotoFaceResponse.copy(i, rect, str, i2);
    }

    public final int component1() {
        return this.groupId;
    }

    public final Rect component2() {
        return this.rect;
    }

    public final String component3() {
        return this.dstImgTag;
    }

    public final int component4() {
        return this.error;
    }

    public final GroupPhotoFaceResponse copy(int i, Rect rect, String str, int i2) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(str, "dstImgTag");
        return new GroupPhotoFaceResponse(i, rect, str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupPhotoFaceResponse)) {
            return false;
        }
        GroupPhotoFaceResponse groupPhotoFaceResponse = (GroupPhotoFaceResponse) obj;
        if (this.groupId == groupPhotoFaceResponse.groupId && Intrinsics.areEqual(this.rect, groupPhotoFaceResponse.rect) && Intrinsics.areEqual(this.dstImgTag, groupPhotoFaceResponse.dstImgTag) && this.error == groupPhotoFaceResponse.error) {
            return true;
        }
        return false;
    }

    public final String getDstImgTag() {
        return this.dstImgTag;
    }

    public final int getError() {
        return this.error;
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public int hashCode() {
        return Integer.hashCode(this.error) + nl.b(this.dstImgTag, vm2.a(this.rect, Integer.hashCode(this.groupId) * 31, 31), 31);
    }

    public String toString() {
        int i = this.groupId;
        Rect rect = this.rect;
        String str = this.dstImgTag;
        int i2 = this.error;
        return "GroupPhotoFaceResponse(groupId=" + i + ", rect=" + rect + ", dstImgTag=" + str + ", error=" + i2 + ")";
    }
}
