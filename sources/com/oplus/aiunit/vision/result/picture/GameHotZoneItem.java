package com.oplus.aiunit.vision.result.picture;

import android.graphics.RectF;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.ou8;
import com.oplus.aiunit.vision.ym4;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: GameHotZoneItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/GameHotZoneItem;", "", "type", "", "name", "", "score", "", "rect", "Landroid/graphics/RectF;", "(ILjava/lang/String;FLandroid/graphics/RectF;)V", "getName", "()Ljava/lang/String;", "getRect", "()Landroid/graphics/RectF;", "getScore", "()F", "getType", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class GameHotZoneItem {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final int f9422a;
    public final String b;
    public final float c;
    public final RectF d;

    /* compiled from: GameHotZoneItem.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/GameHotZoneItem$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/GameHotZoneItem;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final GameHotZoneItem fromJsonObject(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            try {
                int i = jSONObject.getInt("labelId");
                String string = jSONObject.getString("text");
                float floatValue = BigDecimal.valueOf(jSONObject.getDouble("score")).floatValue();
                JSONArray jSONArray = jSONObject.getJSONArray("bbox");
                RectF rectF = new RectF(BigDecimal.valueOf(jSONArray.getDouble(0)).floatValue(), BigDecimal.valueOf(jSONArray.getDouble(1)).floatValue(), BigDecimal.valueOf(jSONArray.getDouble(2)).floatValue(), BigDecimal.valueOf(jSONArray.getDouble(3)).floatValue());
                Intrinsics.checkNotNull(string);
                return new GameHotZoneItem(i, string, floatValue, rectF);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public GameHotZoneItem(int i, String str, float f, RectF rectF) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(rectF, "rect");
        this.f9422a = i;
        this.b = str;
        this.c = f;
        this.d = rectF;
    }

    public static /* synthetic */ GameHotZoneItem copy$default(GameHotZoneItem gameHotZoneItem, int i, String str, float f, RectF rectF, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = gameHotZoneItem.f9422a;
        }
        if ((i2 & 2) != 0) {
            str = gameHotZoneItem.b;
        }
        if ((i2 & 4) != 0) {
            f = gameHotZoneItem.c;
        }
        if ((i2 & 8) != 0) {
            rectF = gameHotZoneItem.d;
        }
        return gameHotZoneItem.copy(i, str, f, rectF);
    }

    @JvmStatic
    public static final GameHotZoneItem fromJsonObject(JSONObject jSONObject) {
        return Companion.fromJsonObject(jSONObject);
    }

    public final int component1() {
        return this.f9422a;
    }

    public final String component2() {
        return this.b;
    }

    public final float component3() {
        return this.c;
    }

    public final RectF component4() {
        return this.d;
    }

    public final GameHotZoneItem copy(int i, String str, float f, RectF rectF) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(rectF, "rect");
        return new GameHotZoneItem(i, str, f, rectF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameHotZoneItem)) {
            return false;
        }
        GameHotZoneItem gameHotZoneItem = (GameHotZoneItem) obj;
        if (this.f9422a == gameHotZoneItem.f9422a && Intrinsics.areEqual(this.b, gameHotZoneItem.b) && Float.compare(this.c, gameHotZoneItem.c) == 0 && Intrinsics.areEqual(this.d, gameHotZoneItem.d)) {
            return true;
        }
        return false;
    }

    public final String getName() {
        return this.b;
    }

    public final RectF getRect() {
        return this.d;
    }

    public final float getScore() {
        return this.c;
    }

    public final int getType() {
        return this.f9422a;
    }

    public int hashCode() {
        return this.d.hashCode() + ym4.a(this.c, nl.b(this.b, Integer.hashCode(this.f9422a) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GameHotZoneItem(type=");
        sb.append(this.f9422a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", score=");
        sb.append(this.c);
        sb.append(", rect=");
        return ou8.a(sb, this.d, ')');
    }
}
