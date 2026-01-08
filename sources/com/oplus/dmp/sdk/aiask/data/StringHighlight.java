package com.oplus.dmp.sdk.aiask.data;

import com.oplus.aiunit.vision.rd5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: StringHighlight.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u001aj\b\u0012\u0004\u0012\u00020\u0003`\u001bJ\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "", "content", "", "position", "", "", "hasPrefix", "", "hasSuffix", "(Ljava/lang/String;Ljava/util/List;ZZ)V", "getContent", "()Ljava/lang/String;", "getHasPrefix", "()Z", "getHasSuffix", "getPosition", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "getHighlightWord", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "hashCode", "toString", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StringHighlight {
    private final String content;
    private final boolean hasPrefix;
    private final boolean hasSuffix;
    private final List<Integer> position;

    public StringHighlight() {
        this(null, null, false, false, 15, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.dmp.sdk.aiask.data.StringHighlight */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StringHighlight copy$default(StringHighlight stringHighlight, String str, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stringHighlight.content;
        }
        if ((i & 2) != 0) {
            list = stringHighlight.position;
        }
        if ((i & 4) != 0) {
            z = stringHighlight.hasPrefix;
        }
        if ((i & 8) != 0) {
            z2 = stringHighlight.hasSuffix;
        }
        return stringHighlight.copy(str, list, z, z2);
    }

    public final String component1() {
        return this.content;
    }

    public final List<Integer> component2() {
        return this.position;
    }

    public final boolean component3() {
        return this.hasPrefix;
    }

    public final boolean component4() {
        return this.hasSuffix;
    }

    public final StringHighlight copy(String str, List<Integer> list, boolean z, boolean z2) {
        return new StringHighlight(str, list, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StringHighlight)) {
            return false;
        }
        StringHighlight stringHighlight = (StringHighlight) obj;
        if (Intrinsics.areEqual(this.content, stringHighlight.content) && Intrinsics.areEqual(this.position, stringHighlight.position) && this.hasPrefix == stringHighlight.hasPrefix && this.hasSuffix == stringHighlight.hasSuffix) {
            return true;
        }
        return false;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean getHasPrefix() {
        return this.hasPrefix;
    }

    public final boolean getHasSuffix() {
        return this.hasSuffix;
    }

    public final ArrayList<String> getHighlightWord() {
        boolean z;
        int progressionLastElement;
        ArrayList<String> arrayList = new ArrayList<>();
        List<Integer> list = this.position;
        boolean z2 = true;
        int i = 0;
        if (list == null || list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String str = this.content;
            if (str != null && !StringsKt.isBlank(str)) {
                z2 = false;
            }
            if (!z2 && (progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, this.position.size() - 2, 2)) >= 0) {
                while (true) {
                    int i2 = i + 1;
                    if (this.position.get(i).intValue() <= this.position.get(i2).intValue() && this.position.get(i).intValue() >= 0 && this.position.get(i2).intValue() >= 0 && this.position.get(i).intValue() < this.content.length() && this.position.get(i2).intValue() <= this.content.length()) {
                        String substring = this.content.substring(this.position.get(i).intValue(), this.position.get(i2).intValue());
                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                        arrayList.add(substring);
                    }
                    if (i == progressionLastElement) {
                        break;
                    }
                    i += 2;
                }
            }
        }
        return arrayList;
    }

    public final List<Integer> getPosition() {
        return this.position;
    }

    public int hashCode() {
        int i;
        String str = this.content;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = i * 31;
        List<Integer> list = this.position;
        if (list != null) {
            i2 = list.hashCode();
        }
        return Boolean.hashCode(this.hasSuffix) + rd5.a(this.hasPrefix, (i3 + i2) * 31, 31);
    }

    public String toString() {
        String str = this.content;
        List<Integer> list = this.position;
        boolean z = this.hasPrefix;
        boolean z2 = this.hasSuffix;
        return "StringHighlight(content=" + str + ", position=" + list + ", hasPrefix=" + z + ", hasSuffix=" + z2 + ")";
    }

    public StringHighlight(String str, List<Integer> list, boolean z, boolean z2) {
        this.content = str;
        this.position = list;
        this.hasPrefix = z;
        this.hasSuffix = z2;
    }

    public /* synthetic */ StringHighlight(String str, List list, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
    }
}
