package com.oplus.interconnect.share.sdk.data;

import com.oplus.aiunit.vision.q15;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ButtonOptions.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0015\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\t\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/ButtonOptions;", "", "buttonExtras", "", "", "(Ljava/util/Map;)V", "getButtonExtras", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ButtonOptions {
    private final Map<String, String> buttonExtras;

    public ButtonOptions() {
        this(null, 1, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.interconnect.share.sdk.data.ButtonOptions */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ButtonOptions copy$default(ButtonOptions buttonOptions, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = buttonOptions.buttonExtras;
        }
        return buttonOptions.copy(map);
    }

    public final Map<String, String> component1() {
        return this.buttonExtras;
    }

    public final ButtonOptions copy(Map<String, String> map) {
        return new ButtonOptions(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ButtonOptions) && Intrinsics.areEqual(this.buttonExtras, ((ButtonOptions) obj).buttonExtras)) {
            return true;
        }
        return false;
    }

    public final Map<String, String> getButtonExtras() {
        return this.buttonExtras;
    }

    public int hashCode() {
        return this.buttonExtras.hashCode();
    }

    public String toString() {
        return q15.b(new StringBuilder("ButtonOptions(buttonExtras="), this.buttonExtras, ')');
    }

    public ButtonOptions(Map<String, String> map) {
        this.buttonExtras = map;
    }

    public /* synthetic */ ButtonOptions(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map);
    }
}
