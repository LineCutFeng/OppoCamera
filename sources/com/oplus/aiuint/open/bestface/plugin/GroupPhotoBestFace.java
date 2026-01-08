package com.oplus.aiuint.open.bestface.plugin;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GroupPhotoBestFace.kt */
/* loaded from: classes6.dex */
public final class GroupPhotoBestFace {
    private final Bitmap dstImg;
    private final int error;
    private final int groupId;
    private final Rect rect;

    public GroupPhotoBestFace(int i, Rect rect, Bitmap bitmap, int i2) {
        this.groupId = i;
        this.rect = rect;
        this.dstImg = bitmap;
        this.error = i2;
    }

    public static /* synthetic */ GroupPhotoBestFace copy$default(GroupPhotoBestFace groupPhotoBestFace, int i, Rect rect, Bitmap bitmap, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = groupPhotoBestFace.groupId;
        }
        if ((i3 & 2) != 0) {
            rect = groupPhotoBestFace.rect;
        }
        if ((i3 & 4) != 0) {
            bitmap = groupPhotoBestFace.dstImg;
        }
        if ((i3 & 8) != 0) {
            i2 = groupPhotoBestFace.error;
        }
        return groupPhotoBestFace.copy(i, rect, bitmap, i2);
    }

    public final int component1() {
        return this.groupId;
    }

    public final Rect component2() {
        return this.rect;
    }

    public final Bitmap component3() {
        return this.dstImg;
    }

    public final int component4() {
        return this.error;
    }

    public final GroupPhotoBestFace copy(int i, Rect rect, Bitmap bitmap, int i2) {
        return new GroupPhotoBestFace(i, rect, bitmap, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupPhotoBestFace)) {
            return false;
        }
        GroupPhotoBestFace groupPhotoBestFace = (GroupPhotoBestFace) obj;
        if (this.groupId == groupPhotoBestFace.groupId && Intrinsics.areEqual(this.rect, groupPhotoBestFace.rect) && Intrinsics.areEqual(this.dstImg, groupPhotoBestFace.dstImg) && this.error == groupPhotoBestFace.error) {
            return true;
        }
        return false;
    }

    public final Bitmap getDstImg() {
        return this.dstImg;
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
        int i;
        int hashCode = Integer.hashCode(this.groupId) * 31;
        Rect rect = this.rect;
        int i2 = 0;
        if (rect == null) {
            i = 0;
        } else {
            i = rect.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        Bitmap bitmap = this.dstImg;
        if (bitmap != null) {
            i2 = bitmap.hashCode();
        }
        return Integer.hashCode(this.error) + ((i3 + i2) * 31);
    }

    public String toString() {
        int i = this.groupId;
        Rect rect = this.rect;
        Bitmap bitmap = this.dstImg;
        int i2 = this.error;
        return "GroupPhotoBestFace(groupId=" + i + ", rect=" + rect + ", dstImg=" + bitmap + ", error=" + i2 + ")";
    }
}
