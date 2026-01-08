package com.oplus.aiunit.vision.result.scan;

import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ByteArrayEntity.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;", "", "byteArray", "", "width", "", "height", "([BII)V", "getByteArray", "()[B", "getHeight", "()I", "getWidth", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ByteArrayEntity {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f9432a;
    public final int b;
    public final int c;

    @JvmOverloads
    public ByteArrayEntity(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        this.f9432a = bArr;
        this.b = i;
        this.c = i2;
    }

    public static /* synthetic */ ByteArrayEntity copy$default(ByteArrayEntity byteArrayEntity, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bArr = byteArrayEntity.f9432a;
        }
        if ((i3 & 2) != 0) {
            i = byteArrayEntity.b;
        }
        if ((i3 & 4) != 0) {
            i2 = byteArrayEntity.c;
        }
        return byteArrayEntity.copy(bArr, i, i2);
    }

    public final byte[] component1() {
        return this.f9432a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final ByteArrayEntity copy(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        return new ByteArrayEntity(bArr, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ByteArrayEntity)) {
            return false;
        }
        ByteArrayEntity byteArrayEntity = (ByteArrayEntity) obj;
        if (Intrinsics.areEqual(this.f9432a, byteArrayEntity.f9432a) && this.b == byteArrayEntity.b && this.c == byteArrayEntity.c) {
            return true;
        }
        return false;
    }

    public final byte[] getByteArray() {
        return this.f9432a;
    }

    public final int getHeight() {
        return this.c;
    }

    public final int getWidth() {
        return this.b;
    }

    public int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Arrays.hashCode(this.f9432a) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Entity(size: ");
        sb.append(this.f9432a.length);
        sb.append(", width: ");
        sb.append(this.b);
        sb.append(", height: ");
        return kj1.a(sb, this.c, ')');
    }
}
