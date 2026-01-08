package com.oplus.gallery.foundation.cache.diskcache;

import com.baidu.platform.comapi.map.MapController;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: Block.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\t\u0018\u0000 $2\u00020\u0001:\u0001%B)\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002J\u0016\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bJ\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR#\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/oplus/gallery/foundation/cache/diskcache/Block;", "Ljava/io/Serializable;", "", "itemIndexInBlock", "", "containItem", "findEmptyItemIndexInBlock", "getItemCount", "", "itemKey", "Lcom/oplus/gallery/foundation/cache/diskcache/Item;", MapController.ITEM_LAYER_TAG, "", "addItem", "removeItem", "getItemIndexInBlock", "", "toString", "dateKey", "I", "getDateKey", "()I", "indexInNode", "getIndexInNode", "maxSize", "getMaxSize", "isSupportLossLess", "Z", "()Z", "", "itemList", "Ljava/util/Map;", "getItemList", "()Ljava/util/Map;", "<init>", "(IIIZ)V", "Companion", com.baidu.mapauto.auth.net.a.b, "libcache_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Block.kt\ncom/oplus/gallery/foundation/cache/diskcache/Block\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n1855#2,2:103\n*S KotlinDebug\n*F\n+ 1 Block.kt\ncom/oplus/gallery/foundation/cache/diskcache/Block\n*L\n41#1:103,2\n*E\n"})
/* loaded from: classes9.dex */
public final class Block implements Serializable {
    public static final a Companion = new a();
    public static final int INVALID_VALUE = -1;
    public static final int PIXEL_COL_MAX = 2;
    public static final int PIXEL_ROW_MAX = 2;
    private final int dateKey;
    private final int indexInNode;
    private final boolean isSupportLossLess;
    private final Map<Long, Item> itemList;
    private final int maxSize;

    /* compiled from: Block.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public Block(int i, int i2, int i3, boolean z) {
        this.dateKey = i;
        this.indexInNode = i2;
        this.maxSize = i3;
        this.isSupportLossLess = z;
        this.itemList = new LinkedHashMap();
    }

    private final boolean containItem(int i) {
        for (Item item : this.itemList.values()) {
            if (item.getIndexInBlock() == i) {
                return true;
            }
        }
        return false;
    }

    public final void addItem(long j, Item item) {
        Intrinsics.checkNotNullParameter(item, MapController.ITEM_LAYER_TAG);
        this.itemList.put(Long.valueOf(j), item);
    }

    public final int findEmptyItemIndexInBlock() {
        int coerceAtMost = RangesKt.coerceAtMost(this.itemList.size(), this.maxSize - 1);
        if (!containItem(coerceAtMost)) {
            return coerceAtMost;
        }
        int i = this.maxSize;
        for (int i2 = 0; i2 < i; i2++) {
            if (!containItem(i2)) {
                return i2;
            }
        }
        return coerceAtMost;
    }

    public final int getDateKey() {
        return this.dateKey;
    }

    public final int getIndexInNode() {
        return this.indexInNode;
    }

    public final int getItemCount() {
        return this.itemList.size();
    }

    public final int getItemIndexInBlock(long j) {
        Item item = this.itemList.get(Long.valueOf(j));
        if (item != null) {
            return item.getIndexInBlock();
        }
        return -1;
    }

    public final Map<Long, Item> getItemList() {
        return this.itemList;
    }

    public final int getMaxSize() {
        return this.maxSize;
    }

    public final boolean isSupportLossLess() {
        return this.isSupportLossLess;
    }

    public final Item removeItem(long j) {
        return this.itemList.remove(Long.valueOf(j));
    }

    @Override // java.lang.Object
    public String toString() {
        return "Block{" + this.dateKey + ", idx:" + this.indexInNode + ", mapSize:" + this.itemList.size() + '}';
    }

    public /* synthetic */ Block(int i, int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, (i4 & 8) != 0 ? true : z);
    }
}
