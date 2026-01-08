package com.oplus.aiunit.nlp.result;

import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.yxh;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: NlpEntity.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/nlp/result/NlpEntity;", "", "()V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "endIndex", "", "getEndIndex", "()I", "setEndIndex", "(I)V", "entityType", "getEntityType", "setEntityType", GalleryOpenProvider.START_INDEX, "getStartIndex", "setStartIndex", "toJson", "Lorg/json/JSONObject;", "toString", "Companion", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class NlpEntity {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "NlpEntity";
    private String content;
    private int endIndex;
    private String entityType;
    private int startIndex;

    /* compiled from: NlpEntity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/nlp/result/NlpEntity$Companion;", "", "()V", "TAG", "", "fromJson", "Lcom/oplus/aiunit/nlp/result/NlpEntity;", "jsonString", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final NlpEntity fromJson(String str) {
            boolean z;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
            NlpEntity nlpEntity = new NlpEntity();
            try {
                JSONObject jSONObject = new JSONObject(str);
                nlpEntity.setStartIndex(jSONObject.optInt(GalleryOpenProvider.START_INDEX));
                nlpEntity.setEndIndex(jSONObject.optInt("endIndex"));
                nlpEntity.setContent(jSONObject.getString("content"));
                nlpEntity.setEntityType(jSONObject.getString("entityType"));
                return nlpEntity;
            } catch (Exception e) {
                it1.b(e, yxh.a("fromJson ", str, " failed. "), NlpEntity.TAG);
                return null;
            }
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final NlpEntity fromJson(String str) {
        return Companion.fromJson(str);
    }

    public final String getContent() {
        return this.content;
    }

    public final int getEndIndex() {
        return this.endIndex;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setEndIndex(int i) {
        this.endIndex = i;
    }

    public final void setEntityType(String str) {
        this.entityType = str;
    }

    public final void setStartIndex(int i) {
        this.startIndex = i;
    }

    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt(GalleryOpenProvider.START_INDEX, Integer.valueOf(this.startIndex));
        jSONObject.putOpt("endIndex", Integer.valueOf(this.endIndex));
        jSONObject.putOpt("content", this.content);
        jSONObject.putOpt("entityType", this.entityType);
        return jSONObject;
    }

    public String toString() {
        String jSONObject = toJson().toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return jSONObject;
    }
}
