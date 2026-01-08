package com.oplus.gallery.framework.abilities.videoedit.data;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TemplateInfo.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u001d\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0007HÆ\u0003J?\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0007HÆ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R+\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/oplus/gallery/framework/abilities/videoedit/data/TemplateInfo;", "", "", "component1", "Lcom/oplus/gallery/framework/abilities/videoedit/data/SongInfo;", "component2", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "component3", "filePath", "songInfo", "strategyList", "copy", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getFilePath", "()Ljava/lang/String;", "Lcom/oplus/gallery/framework/abilities/videoedit/data/SongInfo;", "getSongInfo", "()Lcom/oplus/gallery/framework/abilities/videoedit/data/SongInfo;", "Ljava/util/ArrayList;", "getStrategyList", "()Ljava/util/ArrayList;", "<init>", "(Ljava/lang/String;Lcom/oplus/gallery/framework/abilities/videoedit/data/SongInfo;Ljava/util/ArrayList;)V", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TemplateInfo {
    private final String filePath;
    private final SongInfo songInfo;
    private final ArrayList<Object> strategyList;

    public TemplateInfo(String str, SongInfo songInfo, ArrayList<Object> arrayList) {
        this.filePath = str;
        this.songInfo = songInfo;
        this.strategyList = arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.framework.abilities.videoedit.data.TemplateInfo */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateInfo copy$default(TemplateInfo templateInfo, String str, SongInfo songInfo, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = templateInfo.filePath;
        }
        if ((i & 2) != 0) {
            songInfo = templateInfo.songInfo;
        }
        if ((i & 4) != 0) {
            arrayList = templateInfo.strategyList;
        }
        return templateInfo.copy(str, songInfo, arrayList);
    }

    public final String component1() {
        return this.filePath;
    }

    public final SongInfo component2() {
        return this.songInfo;
    }

    public final ArrayList<Object> component3() {
        return this.strategyList;
    }

    public final TemplateInfo copy(String str, SongInfo songInfo, ArrayList<Object> arrayList) {
        return new TemplateInfo(str, songInfo, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplateInfo)) {
            return false;
        }
        TemplateInfo templateInfo = (TemplateInfo) obj;
        if (Intrinsics.areEqual(this.filePath, templateInfo.filePath) && Intrinsics.areEqual(this.songInfo, templateInfo.songInfo) && Intrinsics.areEqual(this.strategyList, templateInfo.strategyList)) {
            return true;
        }
        return false;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final SongInfo getSongInfo() {
        return this.songInfo;
    }

    public final ArrayList<Object> getStrategyList() {
        return this.strategyList;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.filePath;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        SongInfo songInfo = this.songInfo;
        if (songInfo == null) {
            i2 = 0;
        } else {
            i2 = songInfo.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        ArrayList<Object> arrayList = this.strategyList;
        if (arrayList != null) {
            i3 = arrayList.hashCode();
        }
        return i5 + i3;
    }

    public String toString() {
        return "TemplateInfo(filePath=" + this.filePath + ", songInfo=" + this.songInfo + ", strategyList=" + this.strategyList + ')';
    }

    public /* synthetic */ TemplateInfo(String str, SongInfo songInfo, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, songInfo, (i & 4) != 0 ? null : arrayList);
    }
}
