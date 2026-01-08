package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import com.oplus.aiunit.vision.mu7;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlimmingTextState.kt */
/* loaded from: classes9.dex */
public final class SlimmingTextState {

    /* renamed from: a  reason: collision with root package name */
    public final TextDisplayState f14217a;
    public final long b;

    /* compiled from: SlimmingTextState.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/ui/SlimmingTextState$TextDisplayState;", "", "(Ljava/lang/String;I)V", "Default", "ExpectedRelease", "ActualRelease", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class TextDisplayState extends Enum<TextDisplayState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TextDisplayState[] $VALUES;
        public static final TextDisplayState Default = new TextDisplayState("Default", 0);
        public static final TextDisplayState ExpectedRelease = new TextDisplayState("ExpectedRelease", 1);
        public static final TextDisplayState ActualRelease = new TextDisplayState("ActualRelease", 2);

        private static final /* synthetic */ TextDisplayState[] $values() {
            return new TextDisplayState[]{Default, ExpectedRelease, ActualRelease};
        }

        static {
            TextDisplayState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TextDisplayState(String str, int i) {
        }

        public static EnumEntries<TextDisplayState> getEntries() {
            return $ENTRIES;
        }

        public static TextDisplayState valueOf(String str) {
            return (TextDisplayState) Enum.valueOf(TextDisplayState.class, str);
        }

        public static TextDisplayState[] values() {
            return (TextDisplayState[]) $VALUES.clone();
        }
    }

    public SlimmingTextState(TextDisplayState textDisplayState, long j) {
        Intrinsics.checkNotNullParameter(textDisplayState, "state");
        this.f14217a = textDisplayState;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        SlimmingTextState slimmingTextState;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof SlimmingTextState) && this.f14217a == (slimmingTextState = (SlimmingTextState) obj).f14217a && this.b == slimmingTextState.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f14217a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlimmingTextState(state=");
        sb.append(this.f14217a);
        sb.append(", displaySize=");
        return mu7.a(sb, this.b, ')');
    }
}
