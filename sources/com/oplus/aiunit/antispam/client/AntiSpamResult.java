package com.oplus.aiunit.antispam.client;

import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AntiSpamResult.kt */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001f\b\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u0015Jt\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0006HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u000e\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lcom/oplus/aiunit/antispam/client/AntiSpamResult;", "", "content", "", "sceneId", "status", "", NotificationCompat.CATEGORY_MESSAGE, "rate", "", "hits", "", "Lcom/oplus/aiunit/antispam/client/Hits;", RequestParamConstant.RSP_KEY_SESSIONDID, "isSample", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Float;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)V", "getContent", "()Ljava/lang/String;", "getHits", "()Ljava/util/List;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMsg", "getRate", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getSceneId", "getSessionId", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Float;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/oplus/aiunit/antispam/client/AntiSpamResult;", "equals", "other", "hashCode", "toString", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AntiSpamResult {
    private final String content;
    private final List<Hits> hits;
    private final Boolean isSample;
    private final String msg;
    private final Float rate;
    private final String sceneId;
    private final String sessionId;
    private final Integer status;

    public AntiSpamResult(String str, String str2, Integer num, String str3, Float f, List<Hits> list, String str4, Boolean bool) {
        this.content = str;
        this.sceneId = str2;
        this.status = num;
        this.msg = str3;
        this.rate = f;
        this.hits = list;
        this.sessionId = str4;
        this.isSample = bool;
    }

    public static /* synthetic */ AntiSpamResult copy$default(AntiSpamResult antiSpamResult, String str, String str2, Integer num, String str3, Float f, List list, String str4, Boolean bool, int i, Object obj) {
        String str5;
        String str6;
        Integer num2;
        String str7;
        Float f2;
        List list2;
        String str8;
        Boolean bool2;
        if ((i & 1) != 0) {
            str5 = antiSpamResult.content;
        } else {
            str5 = str;
        }
        if ((i & 2) != 0) {
            str6 = antiSpamResult.sceneId;
        } else {
            str6 = str2;
        }
        if ((i & 4) != 0) {
            num2 = antiSpamResult.status;
        } else {
            num2 = num;
        }
        if ((i & 8) != 0) {
            str7 = antiSpamResult.msg;
        } else {
            str7 = str3;
        }
        if ((i & 16) != 0) {
            f2 = antiSpamResult.rate;
        } else {
            f2 = f;
        }
        if ((i & 32) != 0) {
            list2 = antiSpamResult.hits;
        } else {
            list2 = list;
        }
        if ((i & 64) != 0) {
            str8 = antiSpamResult.sessionId;
        } else {
            str8 = str4;
        }
        if ((i & 128) != 0) {
            bool2 = antiSpamResult.isSample;
        } else {
            bool2 = bool;
        }
        return antiSpamResult.copy(str5, str6, num2, str7, f2, list2, str8, bool2);
    }

    public final String component1() {
        return this.content;
    }

    public final String component2() {
        return this.sceneId;
    }

    public final Integer component3() {
        return this.status;
    }

    public final String component4() {
        return this.msg;
    }

    public final Float component5() {
        return this.rate;
    }

    public final List<Hits> component6() {
        return this.hits;
    }

    public final String component7() {
        return this.sessionId;
    }

    public final Boolean component8() {
        return this.isSample;
    }

    public final AntiSpamResult copy(String str, String str2, Integer num, String str3, Float f, List<Hits> list, String str4, Boolean bool) {
        return new AntiSpamResult(str, str2, num, str3, f, list, str4, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntiSpamResult)) {
            return false;
        }
        AntiSpamResult antiSpamResult = (AntiSpamResult) obj;
        if (Intrinsics.areEqual(this.content, antiSpamResult.content) && Intrinsics.areEqual(this.sceneId, antiSpamResult.sceneId) && Intrinsics.areEqual(this.status, antiSpamResult.status) && Intrinsics.areEqual(this.msg, antiSpamResult.msg) && Intrinsics.areEqual((Object) this.rate, (Object) antiSpamResult.rate) && Intrinsics.areEqual(this.hits, antiSpamResult.hits) && Intrinsics.areEqual(this.sessionId, antiSpamResult.sessionId) && Intrinsics.areEqual(this.isSample, antiSpamResult.isSample)) {
            return true;
        }
        return false;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<Hits> getHits() {
        return this.hits;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Float getRate() {
        return this.rate;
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
        int i5;
        int i6;
        int i7;
        String str = this.content;
        int i8 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i9 = i * 31;
        String str2 = this.sceneId;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i10 = (i9 + i2) * 31;
        Integer num = this.status;
        if (num == null) {
            i3 = 0;
        } else {
            i3 = num.hashCode();
        }
        int i11 = (i10 + i3) * 31;
        String str3 = this.msg;
        if (str3 == null) {
            i4 = 0;
        } else {
            i4 = str3.hashCode();
        }
        int i12 = (i11 + i4) * 31;
        Float f = this.rate;
        if (f == null) {
            i5 = 0;
        } else {
            i5 = f.hashCode();
        }
        int i13 = (i12 + i5) * 31;
        List<Hits> list = this.hits;
        if (list == null) {
            i6 = 0;
        } else {
            i6 = list.hashCode();
        }
        int i14 = (i13 + i6) * 31;
        String str4 = this.sessionId;
        if (str4 == null) {
            i7 = 0;
        } else {
            i7 = str4.hashCode();
        }
        int i15 = (i14 + i7) * 31;
        Boolean bool = this.isSample;
        if (bool != null) {
            i8 = bool.hashCode();
        }
        return i15 + i8;
    }

    public final Boolean isSample() {
        return this.isSample;
    }

    public String toString() {
        return "AntiSpamResult(content=" + this.content + ", sceneId=" + this.sceneId + ", status=" + this.status + ", msg=" + this.msg + ", rate=" + this.rate + ", hits=" + this.hits + ", sessionId=" + this.sessionId + ", isSample=" + this.isSample + ')';
    }
}
