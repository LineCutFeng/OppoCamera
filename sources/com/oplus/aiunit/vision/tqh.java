package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.sxk;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: PresentationStrategyLookup.kt */
/* loaded from: classes8.dex */
public final class tqh extends h5o {
    public final PresentationContentViewModel c;
    public final Function0<Integer> e;
    public final boolean d = true;
    public final Lazy f = LazyKt.lazy(new sqh(this));
    public final Lazy g = LazyKt.lazy(rqh.INSTANCE);

    /* compiled from: PresentationStrategyLookup.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PresentationContentViewModel.h $selectedItemViewData;
        final /* synthetic */ PresentationContentViewModel.h $slotItemViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PresentationContentViewModel.h hVar, PresentationContentViewModel.h hVar2) {
            super(0);
            this.$slotItemViewData = hVar;
            this.$selectedItemViewData = hVar2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCalcMaxSlotState] shouldLimitToThumbState, slotItemViewData=" + this.$slotItemViewData + ", focusItemViewData=" + this.$selectedItemViewData;
        }
    }

    /* compiled from: PresentationStrategyLookup.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCalcMaxSlotState] no focusItemViewData, limit to THUMB";
        }
    }

    /* compiled from: PresentationStrategyLookup.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCalcMaxSlotState] no slotItemViewData, limit to THUMB, slot=" + this.$slot;
        }
    }

    public tqh(Context context, PresentationContentViewModel presentationContentViewModel, aoh aoh) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(presentationContentViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(aoh, "selectionGetter");
        this.c = presentationContentViewModel;
        this.e = aoh;
    }

    public static boolean e(PresentationContentViewModel.h hVar) {
        int i = hVar.b;
        boolean z = true;
        if (i == 0) {
            String str = hVar.f;
            if (str != null && !StringsKt.isBlank(str)) {
                z = false;
            }
            if (!z) {
                return t0d.n(hVar.f);
            }
        } else if (i == 3) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.h5o
    public final sxk d(int i, int i2, int i3, Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "lifecycleState");
        sxk d = super.d(i, i2, i3, state);
        if (i == 0) {
            return d;
        }
        sxk.f fVar = sxk.f.b;
        if (d.compareTo(fVar) < 0) {
            return d;
        }
        int intValue = this.e.invoke().intValue();
        int i4 = PresentationContentViewModel.X;
        PresentationContentViewModel presentationContentViewModel = this.c;
        PresentationContentViewModel.h b2 = PresentationContentViewModel.Companion.b(intValue, presentationContentViewModel.u);
        if (b2 == null) {
            kg8.i("PresentationStrategyLookup", b.INSTANCE, 2);
            return fVar;
        }
        int i5 = intValue + i;
        PresentationContentViewModel.h b3 = PresentationContentViewModel.Companion.b(i5, presentationContentViewModel.u);
        if (b3 == null) {
            kg8.i("PresentationStrategyLookup", new c(i5), 2);
            return fVar;
        }
        boolean z = false;
        if (e(b3)) {
            if (((Boolean) this.f.getValue()).booleanValue()) {
                kg8.z("PresentationStrategyLookup", null, new uqh(b3));
            } else {
                boolean e = e(b2);
                Lazy lazy = this.g;
                if (e) {
                    ExtraMap extraMap = b2.e;
                    int i6 = extraMap.getInt("width", 0);
                    int i7 = extraMap.getInt("height", 0);
                    if (Math.max(i6, i7) > 3840) {
                        kg8.z("PresentationStrategyLookup", null, new vqh(b3, b2));
                    } else if (((Boolean) lazy.getValue()).booleanValue() && t0d.g(ExtraMap.getString$default(extraMap, "codecType", null, 2, null)) && Math.max(i6, i7) >= 3840) {
                        kg8.e("PresentationStrategyLookup", "[shouldLimitToThumbState], focus slot at least 4k, should limit to thumbnail state, slotItemViewData=" + b3 + ", focusItemViewData=" + b2, null);
                    }
                }
                ExtraMap extraMap2 = b3.e;
                int i8 = extraMap2.getInt("width", 0);
                int i9 = extraMap2.getInt("height", 0);
                if (Math.max(i8, i9) > 3840) {
                    kg8.z("PresentationStrategyLookup", null, new wqh(b3, b2));
                } else if (!((Boolean) lazy.getValue()).booleanValue() || !t0d.g(ExtraMap.getString$default(extraMap2, "codecType", null, 2, null)) || Math.max(i8, i9) < 3840) {
                    z = false;
                } else {
                    kg8.e("PresentationStrategyLookup", "[shouldLimitToThumbState], slot at least 4k, should limit to thumbnail state, slotItemViewData=" + b3 + ", focusItemViewData=" + b2, null);
                }
            }
            z = true;
        }
        if (!z) {
            return d;
        }
        kg8.i("PresentationStrategyLookup", new a(b3, b2), 2);
        return fVar;
    }
}
