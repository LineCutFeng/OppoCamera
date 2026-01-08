package com.oplus.gallery.photo_page.viewmodel.funcRecommend;

import com.oplus.aiunit.vision.o90;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.vlc;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.Soundex;

/* compiled from: FuncItem.kt */
/* loaded from: classes8.dex */
public abstract class FuncItem {

    /* renamed from: a  reason: collision with root package name */
    public State f14600a;

    /* compiled from: FuncItem.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/funcRecommend/FuncItem$State;", "", "(Ljava/lang/String;I)V", "UNDETECTED", "UNSUPPORTED", "SUPPORTED", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class State extends Enum<State> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State UNDETECTED = new State("UNDETECTED", 0);
        public static final State UNSUPPORTED = new State("UNSUPPORTED", 1);
        public static final State SUPPORTED = new State("SUPPORTED", 2);

        private static final /* synthetic */ State[] $values() {
            return new State[]{UNDETECTED, UNSUPPORTED, SUPPORTED};
        }

        static {
            State[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private State(String str, int i) {
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        @Override // com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem
        public final boolean b(qlc qlc, boolean z) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            return z;
        }

        public final String toString() {
            return "AiLighting-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class b extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        @Override // com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem
        public final boolean b(qlc qlc, boolean z) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            return z;
        }

        public final String toString() {
            return "BestTake-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class c extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        @Override // com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem
        public final boolean b(qlc qlc, boolean z) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            return z;
        }

        public final String toString() {
            return "DeBluring-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class d extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        @Override // com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem
        public final boolean b(qlc qlc, boolean z) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            return z;
        }

        public final String toString() {
            return "DeReflectiveLight-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class e extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        public final String toString() {
            return "GoogleLens-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class f extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        @Override // com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem
        public final boolean b(qlc qlc, boolean z) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            return !vlc.j(qlc);
        }

        public final String toString() {
            return "GooglePassScan-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class g extends FuncItem {
        public final String toString() {
            return "GroupPhoto-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class h extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        @Override // com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem
        public final boolean b(qlc qlc, boolean z) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            return z;
        }

        public final String toString() {
            return "ImageQualityEnhance-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class i extends FuncItem {
        public o90 b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(State state, o90 o90) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
            this.b = o90;
        }

        @Override // com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem
        public final void a(FuncItem funcItem) {
            Intrinsics.checkNotNullParameter(funcItem, "other");
            FuncItem.super.a(funcItem);
            this.b = ((i) funcItem).b;
        }

        public final String toString() {
            return "LongPressTextOcr-" + this.f14600a + Soundex.SILENT_MARKER + this.b;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class j extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        public final String toString() {
            return "OcrScanner-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class k extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        @Override // com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem
        public final boolean b(qlc qlc, boolean z) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            return z;
        }

        public final String toString() {
            return "PasserbyEliminate-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class l extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        public final String toString() {
            return "PrivacyWatermark-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class m extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        public final String toString() {
            return "TextOcr-" + this.f14600a;
        }
    }

    /* compiled from: FuncItem.kt */
    /* loaded from: classes8.dex */
    public static final class n extends FuncItem {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(State state) {
            super(state);
            Intrinsics.checkNotNullParameter(state, "detectStatus");
        }

        public final String toString() {
            return "TextTranslate-" + this.f14600a;
        }
    }

    public FuncItem(State state) {
        this.f14600a = state;
    }

    public void a(FuncItem funcItem) {
        Intrinsics.checkNotNullParameter(funcItem, "other");
        this.f14600a = funcItem.f14600a;
    }

    public boolean b(qlc qlc, boolean z) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        return true;
    }
}
