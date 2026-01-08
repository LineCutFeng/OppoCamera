package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: PhotoStrategyLookup.kt */
@SourceDebugExtension({"SMAP\nPhotoStrategyLookup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoStrategyLookup.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoStrategyLookup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,480:1\n1#2:481\n*E\n"})
/* loaded from: classes9.dex */
public final class ayg extends h5o {
    public final PhotoViewModel c;
    public final Function0<Integer> d;
    public final Lazy e = LazyKt.lazy(vxg.INSTANCE);
    public final Lazy f = LazyKt.lazy(sxg.INSTANCE);
    public final Lazy g = LazyKt.lazy(uxg.INSTANCE);
    public final Lazy h = LazyKt.lazy(txg.INSTANCE);
    public final Lazy i = LazyKt.lazy(wxg.INSTANCE);
    public final Lazy j = LazyKt.lazy(xxg.INSTANCE);
    public final Lazy k = LazyKt.lazy(yxg.INSTANCE);
    public final Lazy l = LazyKt.lazy(zxg.INSTANCE);

    /* compiled from: PhotoStrategyLookup.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $selectedItemViewData;
        final /* synthetic */ PhotoItemViewData $slotItemViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoItemViewData photoItemViewData, PhotoItemViewData photoItemViewData2) {
            super(0);
            this.$slotItemViewData = photoItemViewData;
            this.$selectedItemViewData = photoItemViewData2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCalcMaxSlotState] shouldLimitToThumbState, slotItemViewData=" + this.$slotItemViewData + ", focusItemViewData=" + this.$selectedItemViewData;
        }
    }

    /* compiled from: PhotoStrategyLookup.kt */
    /* loaded from: classes9.dex */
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

    /* compiled from: PhotoStrategyLookup.kt */
    /* loaded from: classes9.dex */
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

    public ayg(Context context, PhotoViewModel photoViewModel, hog hog) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(hog, "selectionGetter");
        this.c = photoViewModel;
        this.d = hog;
    }

    public static boolean e(PhotoItemViewData photoItemViewData) {
        boolean z;
        if (photoItemViewData.n()) {
            return true;
        }
        if (!photoItemViewData.l() || !bq4.e("feature_is_support_olive", false, 6)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public static boolean j(PhotoItemViewData photoItemViewData) {
        boolean z;
        boolean z2;
        boolean z3;
        ExtraMap extraMap = photoItemViewData.k;
        int int$default = ExtraMap.getInt$default(extraMap, "width", 0, 2, null);
        int int$default2 = ExtraMap.getInt$default(extraMap, "height", 0, 2, null);
        String str = photoItemViewData.h;
        if (str == null || StringsKt.isBlank(str)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            z2 = t0d.i(str);
        } else {
            z2 = false;
        }
        if (!z2) {
            return false;
        }
        if (((long) int$default) * ((long) int$default2) > 192000000) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x0218  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0226  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0228  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0238  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0242 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x018d  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01eb  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01f1  */
    @Override // com.oplus.aiunit.vision.h5o
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.sxk d(int r18, int r19, int r20, androidx.lifecycle.Lifecycle.State r21) {
        /*
        // Method dump skipped, instructions count: 579
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ayg.d(int, int, int, androidx.lifecycle.Lifecycle$State):com.oplus.aiunit.vision.sxk");
    }

    public final long f(PhotoItemViewData photoItemViewData) {
        long j;
        float f;
        Float b2;
        Float b3;
        boolean n = photoItemViewData.n();
        int i = 0;
        qlc.c cVar = photoItemViewData.m;
        if (n) {
            j = ((long) h(photoItemViewData)) * ((long) g(photoItemViewData));
            if (!(cVar == null || (b3 = ((qlc.b) cVar).b(TrackHelper.VALUE_SOURCE_MESSENGER_0)) == null)) {
                f = b3.floatValue();
                i = (int) f;
            }
            return j * ((long) i);
        } else if (!photoItemViewData.l()) {
            return 0;
        } else {
            j = ((long) h(photoItemViewData)) * ((long) g(photoItemViewData));
            if (!(cVar == null || (b2 = ((qlc.b) cVar).b(TrackHelper.VALUE_SOURCE_QQ_1)) == null)) {
                f = b2.floatValue();
                i = (int) f;
            }
            return j * ((long) i);
        }
    }

    public final int g(PhotoItemViewData photoItemViewData) {
        qlc.c cVar;
        Integer num;
        if (photoItemViewData.n()) {
            return photoItemViewData.k.getInt("height", 0);
        }
        if (!photoItemViewData.l()) {
            return 0;
        }
        this.c.H().getClass();
        Intrinsics.checkNotNullParameter(photoItemViewData, "photoItemViewData");
        qlc u = j.u(photoItemViewData);
        if (u != null) {
            cVar = u.v();
        } else {
            cVar = null;
        }
        if (cVar == null || (num = ((qlc.b) cVar).c(TrackHelper.VALUE_SOURCE_QQ_0)) == null) {
            num = 0;
        }
        return num.intValue();
    }

    public final int h(PhotoItemViewData photoItemViewData) {
        qlc.c cVar;
        Integer num;
        if (photoItemViewData.n()) {
            return photoItemViewData.k.getInt("width", 0);
        }
        if (!photoItemViewData.l()) {
            return 0;
        }
        this.c.H().getClass();
        Intrinsics.checkNotNullParameter(photoItemViewData, "photoItemViewData");
        qlc u = j.u(photoItemViewData);
        if (u != null) {
            cVar = u.v();
        } else {
            cVar = null;
        }
        if (cVar == null || (num = ((qlc.b) cVar).c("4")) == null) {
            num = 0;
        }
        return num.intValue();
    }

    public final PhotoItemViewData i(int i) {
        v2h i2 = e7j.i(this.c.H());
        if (i2 != null) {
            return i2.a(i);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.h5o, com.oplus.aiunit.vision.edl
    public final void b() {
    }
}
