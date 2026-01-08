package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J%\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J9\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032$\b\u0002\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/oplus/vfxsdk/common/PostProcessorData;", "", "id", "", "properties", "Ljava/util/HashMap;", "Lcom/oplus/vfxsdk/common/Uniform;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/util/HashMap;)V", "getId", "()Ljava/lang/String;", "getProperties", "()Ljava/util/HashMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PostProcessorData {
    private final String id;
    private final HashMap<String, Uniform> properties;

    public PostProcessorData(String str, HashMap<String, Uniform> hashMap) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(hashMap, "properties");
        this.id = str;
        this.properties = hashMap;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.vfxsdk.common.PostProcessorData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostProcessorData copy$default(PostProcessorData postProcessorData, String str, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = postProcessorData.id;
        }
        if ((i & 2) != 0) {
            hashMap = postProcessorData.properties;
        }
        return postProcessorData.copy(str, hashMap);
    }

    public final String component1() {
        return this.id;
    }

    public final HashMap<String, Uniform> component2() {
        return this.properties;
    }

    public final PostProcessorData copy(String str, HashMap<String, Uniform> hashMap) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(hashMap, "properties");
        return new PostProcessorData(str, hashMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostProcessorData)) {
            return false;
        }
        PostProcessorData postProcessorData = (PostProcessorData) obj;
        if (Intrinsics.areEqual(this.id, postProcessorData.id) && Intrinsics.areEqual(this.properties, postProcessorData.properties)) {
            return true;
        }
        return false;
    }

    public final String getId() {
        return this.id;
    }

    public final HashMap<String, Uniform> getProperties() {
        return this.properties;
    }

    public int hashCode() {
        return this.properties.hashCode() + (this.id.hashCode() * 31);
    }

    public String toString() {
        String str = this.id;
        HashMap<String, Uniform> hashMap = this.properties;
        return "PostProcessorData(id=" + str + ", properties=" + hashMap + ")";
    }
}
