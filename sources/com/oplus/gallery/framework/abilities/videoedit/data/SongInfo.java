package com.oplus.gallery.framework.abilities.videoedit.data;

import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.q62;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.xr4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SongInfo.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\b\u0010#\u001a\u00020\u0003H\u0016R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006$"}, d2 = {"Lcom/oplus/gallery/framework/abilities/videoedit/data/SongInfo;", "", "uri", "", "filePath", "position", "", "trimInt", "", "trimOut", "duration", "localSongPath", "(Ljava/lang/String;Ljava/lang/String;IJJJLjava/lang/String;)V", "getDuration", "()J", "getFilePath", "()Ljava/lang/String;", "getLocalSongPath", "getPosition", "()I", "getTrimInt", "getTrimOut", "getUri", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class SongInfo {
    private final long duration;
    private final String filePath;
    private final String localSongPath;
    private final int position;
    private final long trimInt;
    private final long trimOut;
    private final String uri;

    public SongInfo(String str, String str2, int i, long j, long j2, long j3, String str3) {
        this.uri = str;
        this.filePath = str2;
        this.position = i;
        this.trimInt = j;
        this.trimOut = j2;
        this.duration = j3;
        this.localSongPath = str3;
    }

    public static /* synthetic */ SongInfo copy$default(SongInfo songInfo, String str, String str2, int i, long j, long j2, long j3, String str3, int i2, Object obj) {
        String str4;
        String str5;
        int i3;
        long j4;
        long j5;
        long j6;
        String str6;
        if ((i2 & 1) != 0) {
            str4 = songInfo.uri;
        } else {
            str4 = str;
        }
        if ((i2 & 2) != 0) {
            str5 = songInfo.filePath;
        } else {
            str5 = str2;
        }
        if ((i2 & 4) != 0) {
            i3 = songInfo.position;
        } else {
            i3 = i;
        }
        if ((i2 & 8) != 0) {
            j4 = songInfo.trimInt;
        } else {
            j4 = j;
        }
        if ((i2 & 16) != 0) {
            j5 = songInfo.trimOut;
        } else {
            j5 = j2;
        }
        if ((i2 & 32) != 0) {
            j6 = songInfo.duration;
        } else {
            j6 = j3;
        }
        if ((i2 & 64) != 0) {
            str6 = songInfo.localSongPath;
        } else {
            str6 = str3;
        }
        return songInfo.copy(str4, str5, i3, j4, j5, j6, str6);
    }

    public final String component1() {
        return this.uri;
    }

    public final String component2() {
        return this.filePath;
    }

    public final int component3() {
        return this.position;
    }

    public final long component4() {
        return this.trimInt;
    }

    public final long component5() {
        return this.trimOut;
    }

    public final long component6() {
        return this.duration;
    }

    public final String component7() {
        return this.localSongPath;
    }

    public final SongInfo copy(String str, String str2, int i, long j, long j2, long j3, String str3) {
        return new SongInfo(str, str2, i, j, j2, j3, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SongInfo)) {
            return false;
        }
        SongInfo songInfo = (SongInfo) obj;
        if (Intrinsics.areEqual(this.uri, songInfo.uri) && Intrinsics.areEqual(this.filePath, songInfo.filePath) && this.position == songInfo.position && this.trimInt == songInfo.trimInt && this.trimOut == songInfo.trimOut && this.duration == songInfo.duration && Intrinsics.areEqual(this.localSongPath, songInfo.localSongPath)) {
            return true;
        }
        return false;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getLocalSongPath() {
        return this.localSongPath;
    }

    public final int getPosition() {
        return this.position;
    }

    public final long getTrimInt() {
        return this.trimInt;
    }

    public final long getTrimOut() {
        return this.trimOut;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.uri;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        String str2 = this.filePath;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a2 = u8b.a(this.duration, u8b.a(this.trimOut, u8b.a(this.trimInt, l65.a(this.position, (i4 + i2) * 31, 31), 31), 31), 31);
        String str3 = this.localSongPath;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return a2 + i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SongItem(path = '");
        que que = que.b;
        xr4.c(que, this.filePath, sb, "', position = ");
        sb.append(this.position);
        sb.append(", trimInt = ");
        sb.append(this.trimInt);
        sb.append(", trimOut = ");
        sb.append(this.trimOut);
        sb.append(", position = ");
        sb.append(this.position);
        sb.append(", duration = ");
        sb.append(this.duration);
        sb.append(", localSongPath = ");
        return q62.a(que, this.localSongPath, sb);
    }

    public /* synthetic */ SongInfo(String str, String str2, int i, long j, long j2, long j3, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, j, j2, j3, (i2 & 64) != 0 ? null : str3);
    }
}
