package com.oplus.aiunit.antispam.image;

import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.q15;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AntiSpamImageResult.kt */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JP\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/antispam/image/AntiSpamImageResult;", "", "sceneId", "", "status", "", NotificationCompat.CATEGORY_MESSAGE, "label", "", RequestParamConstant.RSP_KEY_SESSIONDID, "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getLabel", "()Ljava/util/List;", "getMsg", "()Ljava/lang/String;", "getSceneId", "getSessionId", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/oplus/aiunit/antispam/image/AntiSpamImageResult;", "equals", "", "other", "hashCode", "toString", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AntiSpamImageResult {
    private final List<Integer> label;
    private final String msg;
    private final String sceneId;
    private final String sessionId;
    private final Integer status;

    public AntiSpamImageResult(String str, Integer num, String str2, List<Integer> list, String str3) {
        this.sceneId = str;
        this.status = num;
        this.msg = str2;
        this.label = list;
        this.sessionId = str3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.antispam.image.AntiSpamImageResult */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AntiSpamImageResult copy$default(AntiSpamImageResult antiSpamImageResult, String str, Integer num, String str2, List list, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = antiSpamImageResult.sceneId;
        }
        if ((i & 2) != 0) {
            num = antiSpamImageResult.status;
        }
        if ((i & 4) != 0) {
            str2 = antiSpamImageResult.msg;
        }
        if ((i & 8) != 0) {
            list = antiSpamImageResult.label;
        }
        if ((i & 16) != 0) {
            str3 = antiSpamImageResult.sessionId;
        }
        return antiSpamImageResult.copy(str, num, str2, list, str3);
    }

    public final String component1() {
        return this.sceneId;
    }

    public final Integer component2() {
        return this.status;
    }

    public final String component3() {
        return this.msg;
    }

    public final List<Integer> component4() {
        return this.label;
    }

    public final String component5() {
        return this.sessionId;
    }

    public final AntiSpamImageResult copy(String str, Integer num, String str2, List<Integer> list, String str3) {
        return new AntiSpamImageResult(str, num, str2, list, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntiSpamImageResult)) {
            return false;
        }
        AntiSpamImageResult antiSpamImageResult = (AntiSpamImageResult) obj;
        if (Intrinsics.areEqual(this.sceneId, antiSpamImageResult.sceneId) && Intrinsics.areEqual(this.status, antiSpamImageResult.status) && Intrinsics.areEqual(this.msg, antiSpamImageResult.msg) && Intrinsics.areEqual(this.label, antiSpamImageResult.label) && Intrinsics.areEqual(this.sessionId, antiSpamImageResult.sessionId)) {
            return true;
        }
        return false;
    }

    public final List<Integer> getLabel() {
        return this.label;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.sceneId;
        int i5 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i6 = i * 31;
        Integer num = this.status;
        if (num == null) {
            i2 = 0;
        } else {
            i2 = num.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        String str2 = this.msg;
        if (str2 == null) {
            i3 = 0;
        } else {
            i3 = str2.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        List<Integer> list = this.label;
        if (list == null) {
            i4 = 0;
        } else {
            i4 = list.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        String str3 = this.sessionId;
        if (str3 != null) {
            i5 = str3.hashCode();
        }
        return i9 + i5;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AntiSpamImageResult(sceneId=");
        sb.append(this.sceneId);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", label=");
        sb.append(this.label);
        sb.append(", sessionId=");
        return q15.a(sb, this.sessionId, ')');
    }
}
