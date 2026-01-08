package com.ai.slp.data;

import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\tHÆ\u0003J=\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\t8\u0006X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/ai/slp/data/DatabaseConfig;", "", "embeddingDBPath", "", "vectorDims", "", "version", "sparseDBPath", "maximumSize", "", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;J)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "clipsdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DatabaseConfig {
    @JvmField
    public final String embeddingDBPath;
    @JvmField
    public final long maximumSize;
    @JvmField
    public final String sparseDBPath;
    @JvmField
    public final int vectorDims;
    @JvmField
    public final String version;

    public DatabaseConfig(String str, int i, String str2, String str3, long j) {
        Intrinsics.checkNotNullParameter(str, "embeddingDBPath");
        Intrinsics.checkNotNullParameter(str2, "version");
        this.embeddingDBPath = str;
        this.vectorDims = i;
        this.version = str2;
        this.sparseDBPath = str3;
        this.maximumSize = j;
    }

    public static /* synthetic */ DatabaseConfig copy$default(DatabaseConfig databaseConfig, String str, int i, String str2, String str3, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = databaseConfig.embeddingDBPath;
        }
        if ((i2 & 2) != 0) {
            i = databaseConfig.vectorDims;
        }
        if ((i2 & 4) != 0) {
            str2 = databaseConfig.version;
        }
        if ((i2 & 8) != 0) {
            str3 = databaseConfig.sparseDBPath;
        }
        if ((i2 & 16) != 0) {
            j = databaseConfig.maximumSize;
        }
        return databaseConfig.copy(str, i, str2, str3, j);
    }

    public final String component1() {
        return this.embeddingDBPath;
    }

    public final int component2() {
        return this.vectorDims;
    }

    public final String component3() {
        return this.version;
    }

    public final String component4() {
        return this.sparseDBPath;
    }

    public final long component5() {
        return this.maximumSize;
    }

    public final DatabaseConfig copy(String str, int i, String str2, String str3, long j) {
        Intrinsics.checkNotNullParameter(str, "embeddingDBPath");
        Intrinsics.checkNotNullParameter(str2, "version");
        return new DatabaseConfig(str, i, str2, str3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DatabaseConfig)) {
            return false;
        }
        DatabaseConfig databaseConfig = (DatabaseConfig) obj;
        if (Intrinsics.areEqual(this.embeddingDBPath, databaseConfig.embeddingDBPath) && this.vectorDims == databaseConfig.vectorDims && Intrinsics.areEqual(this.version, databaseConfig.version) && Intrinsics.areEqual(this.sparseDBPath, databaseConfig.sparseDBPath) && this.maximumSize == databaseConfig.maximumSize) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int b = nl.b(this.version, l65.a(this.vectorDims, this.embeddingDBPath.hashCode() * 31, 31), 31);
        String str = this.sparseDBPath;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Long.hashCode(this.maximumSize) + ((b + i) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DatabaseConfig(embeddingDBPath=");
        sb.append(this.embeddingDBPath);
        sb.append(", vectorDims=");
        sb.append(this.vectorDims);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", sparseDBPath=");
        sb.append(this.sparseDBPath);
        sb.append(", maximumSize=");
        return mu7.a(sb, this.maximumSize, ')');
    }

    public /* synthetic */ DatabaseConfig(String str, int i, String str2, String str3, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? -1 : j);
    }
}
