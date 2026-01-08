package com.oplus.gallery.foundation.database.trigger.operator.entry;

import android.content.ContentValues;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.l65;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperationEntry.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\b\u0018\u0000 52\u00020\u0001:\u00016B9\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\u0004\b3\u00104J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\u0019\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÆ\u0003JA\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\b2\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÆ\u0001J\t\u0010\u0013\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003R\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0004¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R2\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010)\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u001e\"\u0004\b+\u0010,R*\u0010-\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001c\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u0010,R*\u00100\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001c\u001a\u0004\b1\u0010\u001e\"\u0004\b2\u0010,¨\u00067"}, d2 = {"Lcom/oplus/gallery/foundation/database/trigger/operator/entry/CShotAlbum;", "Ljava/io/Serializable;", "", "value", "ensureCountPositive", "", "component1", "component2", "Lcom/oplus/gallery/foundation/database/trigger/operator/OperationType;", "component3", "Lkotlin/Pair;", "Landroid/content/ContentValues;", "component4", "cShotId", "bucketId", "operationType", "rowContent", "copy", "", "toString", "hashCode", "", "other", "", "equals", "J", "getCShotId", "()J", "I", "getBucketId", "()I", "Lcom/oplus/gallery/foundation/database/trigger/operator/OperationType;", "getOperationType", "()Lcom/oplus/gallery/foundation/database/trigger/operator/OperationType;", "setOperationType", "(Lcom/oplus/gallery/foundation/database/trigger/operator/OperationType;)V", "Lkotlin/Pair;", "getRowContent", "()Lkotlin/Pair;", "setRowContent", "(Lkotlin/Pair;)V", "totalCount", "getTotalCount", "setTotalCount", "(I)V", "updateCount", "getUpdateCount", "setUpdateCount", "localCount", "getLocalCount", "setLocalCount", "<init>", "(JILcom/oplus/gallery/foundation/database/trigger/operator/OperationType;Lkotlin/Pair;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "libdbaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CShotAlbum implements Serializable {
    public static final a Companion = new a();
    private static final long serialVersionUID = 1;
    @SerializedName("bucketId")
    private final int bucketId;
    @SerializedName("cShotId")
    private final long cShotId;
    @SerializedName("localCount")
    private int localCount;
    @SerializedName("operationType")
    private OperationType operationType;
    @SerializedName("rowContent")
    private Pair<ContentValues, ContentValues> rowContent;
    @SerializedName("totalCount")
    private int totalCount;
    @SerializedName("updateCount")
    private int updateCount;

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public CShotAlbum(long j, int i, OperationType operationType, Pair<ContentValues, ContentValues> pair) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        this.cShotId = j;
        this.bucketId = i;
        this.operationType = operationType;
        this.rowContent = pair;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.oplus.gallery.foundation.database.trigger.operator.entry.CShotAlbum */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CShotAlbum copy$default(CShotAlbum cShotAlbum, long j, int i, OperationType operationType, Pair pair, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = cShotAlbum.cShotId;
        }
        if ((i2 & 2) != 0) {
            i = cShotAlbum.bucketId;
        }
        if ((i2 & 4) != 0) {
            operationType = cShotAlbum.operationType;
        }
        if ((i2 & 8) != 0) {
            pair = cShotAlbum.rowContent;
        }
        return cShotAlbum.copy(j, i, operationType, pair);
    }

    private final int ensureCountPositive(int i) {
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final long component1() {
        return this.cShotId;
    }

    public final int component2() {
        return this.bucketId;
    }

    public final OperationType component3() {
        return this.operationType;
    }

    public final Pair<ContentValues, ContentValues> component4() {
        return this.rowContent;
    }

    public final CShotAlbum copy(long j, int i, OperationType operationType, Pair<ContentValues, ContentValues> pair) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        return new CShotAlbum(j, i, operationType, pair);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CShotAlbum)) {
            return false;
        }
        CShotAlbum cShotAlbum = (CShotAlbum) obj;
        if (this.cShotId == cShotAlbum.cShotId && this.bucketId == cShotAlbum.bucketId && this.operationType == cShotAlbum.operationType && Intrinsics.areEqual(this.rowContent, cShotAlbum.rowContent)) {
            return true;
        }
        return false;
    }

    public final int getBucketId() {
        return this.bucketId;
    }

    public final long getCShotId() {
        return this.cShotId;
    }

    public final int getLocalCount() {
        return this.localCount;
    }

    public final OperationType getOperationType() {
        return this.operationType;
    }

    public final Pair<ContentValues, ContentValues> getRowContent() {
        return this.rowContent;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final int getUpdateCount() {
        return this.updateCount;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = (this.operationType.hashCode() + l65.a(this.bucketId, Long.hashCode(this.cShotId) * 31, 31)) * 31;
        Pair<ContentValues, ContentValues> pair = this.rowContent;
        if (pair == null) {
            i = 0;
        } else {
            i = pair.hashCode();
        }
        return hashCode + i;
    }

    public final void setLocalCount(int i) {
        this.localCount = ensureCountPositive(i);
    }

    public final void setOperationType(OperationType operationType) {
        Intrinsics.checkNotNullParameter(operationType, "<set-?>");
        this.operationType = operationType;
    }

    public final void setRowContent(Pair<ContentValues, ContentValues> pair) {
        this.rowContent = pair;
    }

    public final void setTotalCount(int i) {
        this.totalCount = ensureCountPositive(i);
    }

    public final void setUpdateCount(int i) {
        this.updateCount = ensureCountPositive(i);
    }

    @Override // java.lang.Object
    public String toString() {
        return "CShotAlbum(cShotId=" + this.cShotId + ", bucketId=" + this.bucketId + ", operationType=" + this.operationType + ", rowContent=" + this.rowContent + ')';
    }

    public /* synthetic */ CShotAlbum(long j, int i, OperationType operationType, Pair pair, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i, operationType, (i2 & 8) != 0 ? null : pair);
    }
}
