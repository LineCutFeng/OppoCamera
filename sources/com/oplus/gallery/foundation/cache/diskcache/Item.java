package com.oplus.gallery.foundation.cache.diskcache;

import com.oplus.aiunit.vision.kj1;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Block.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/foundation/cache/diskcache/Item;", "Ljava/io/Serializable;", "indexInBlock", "", "indexInNode", "itemKey", "", "(IIJ)V", "getIndexInBlock", "()I", "setIndexInBlock", "(I)V", "getIndexInNode", "getItemKey", "()J", "pixels", "", "getPixels", "()[I", "setPixels", "([I)V", "equals", "", "other", "", "hashCode", "toString", "", "libcache_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class Item implements Serializable {
    private int indexInBlock;
    private final int indexInNode;
    private final long itemKey;
    private int[] pixels;

    public Item(int i, int i2, long j) {
        this.indexInBlock = i;
        this.indexInNode = i2;
        this.itemKey = j;
        this.pixels = new int[4];
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        boolean z;
        boolean z2 = false;
        if (!(obj instanceof Item)) {
            return false;
        }
        if (this == obj) {
            z = true;
        } else {
            z = false;
        }
        if (this.itemKey == ((Item) obj).itemKey) {
            z2 = true;
        }
        return z2 | z;
    }

    public final int getIndexInBlock() {
        return this.indexInBlock;
    }

    public final int getIndexInNode() {
        return this.indexInNode;
    }

    public final long getItemKey() {
        return this.itemKey;
    }

    public final int[] getPixels() {
        return this.pixels;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Objects.hash(Long.valueOf(this.itemKey));
    }

    public final void setIndexInBlock(int i) {
        this.indexInBlock = i;
    }

    public final void setPixels(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.pixels = iArr;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("Item{");
        sb.append(this.itemKey);
        sb.append(", mediaId:");
        sb.append((int) this.itemKey);
        sb.append(", idxInBlock:");
        sb.append(this.indexInBlock);
        sb.append(", idxInNode:");
        return kj1.a(sb, this.indexInNode, '}');
    }

    public /* synthetic */ Item(int i, int i2, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, i2, j);
    }
}
