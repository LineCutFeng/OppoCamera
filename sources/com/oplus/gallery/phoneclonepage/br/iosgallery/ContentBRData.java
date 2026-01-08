package com.oplus.gallery.phoneclonepage.br.iosgallery;

import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentBRData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/phoneclonepage/br/iosgallery/ContentBRData;", "", "path", "", "customName", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCustomName", "()Ljava/lang/String;", "getPath", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "phoneclonepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ContentBRData {
    private final String customName;
    private final String path;
    private final String type;

    public ContentBRData(String str, String str2, String str3) {
        this.path = str;
        this.customName = str2;
        this.type = str3;
    }

    public static /* synthetic */ ContentBRData copy$default(ContentBRData contentBRData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = contentBRData.path;
        }
        if ((i & 2) != 0) {
            str2 = contentBRData.customName;
        }
        if ((i & 4) != 0) {
            str3 = contentBRData.type;
        }
        return contentBRData.copy(str, str2, str3);
    }

    public final String component1() {
        return this.path;
    }

    public final String component2() {
        return this.customName;
    }

    public final String component3() {
        return this.type;
    }

    public final ContentBRData copy(String str, String str2, String str3) {
        return new ContentBRData(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentBRData)) {
            return false;
        }
        ContentBRData contentBRData = (ContentBRData) obj;
        if (Intrinsics.areEqual(this.path, contentBRData.path) && Intrinsics.areEqual(this.customName, contentBRData.customName) && Intrinsics.areEqual(this.type, contentBRData.type)) {
            return true;
        }
        return false;
    }

    public final String getCustomName() {
        return this.customName;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.path;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        String str2 = this.customName;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.type;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return i5 + i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ContentBRData(path=");
        sb.append(this.path);
        sb.append(", customName=");
        sb.append(this.customName);
        sb.append(", type=");
        return q15.a(sb, this.type, ')');
    }
}
