package com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker;

import com.oplus.aiunit.vision.dnb;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.opb;
import com.oplus.aiunit.vision.ppb;
import com.oplus.aiunit.vision.prb;
import com.oplus.aiunit.vision.tkb;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LiftShiftProductTracker.kt */
@SourceDebugExtension({"SMAP\nLiftShiftProductTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiftShiftProductTracker.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/LiftShiftProductTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,314:1\n1855#2,2:315\n1855#2,2:317\n*S KotlinDebug\n*F\n+ 1 LiftShiftProductTracker.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/LiftShiftProductTracker\n*L\n209#1:315,2\n219#1:317,2\n*E\n"})
/* loaded from: classes8.dex */
public final class LiftShiftProductTracker {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f14651a;
    public boolean b;

    /* compiled from: LiftShiftProductTracker.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/LiftShiftProductTracker$LiftShiftSubAction;", "", TrackHelper.KEY_ACTION_NAME, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getAction", "()Ljava/lang/String;", "LIFT_SHIFT_CANCEL", "LIFT_SHIFT_SAVE_STICKER", "LIFT_SHIFT_SAVE", "LIFT_SHIFT_SHARE", "LIFT_SHIFT_COPY", "LIFT_SHIFT_DRAG2", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class LiftShiftSubAction extends Enum<LiftShiftSubAction> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LiftShiftSubAction[] $VALUES;
        private final String action;
        public static final LiftShiftSubAction LIFT_SHIFT_CANCEL = new LiftShiftSubAction("LIFT_SHIFT_CANCEL", 0, "1");
        public static final LiftShiftSubAction LIFT_SHIFT_SAVE_STICKER = new LiftShiftSubAction("LIFT_SHIFT_SAVE_STICKER", 1, "2");
        public static final LiftShiftSubAction LIFT_SHIFT_SAVE = new LiftShiftSubAction("LIFT_SHIFT_SAVE", 2, "3");
        public static final LiftShiftSubAction LIFT_SHIFT_SHARE = new LiftShiftSubAction("LIFT_SHIFT_SHARE", 3, "4");
        public static final LiftShiftSubAction LIFT_SHIFT_COPY = new LiftShiftSubAction("LIFT_SHIFT_COPY", 4, TrackHelper.VALUE_SOURCE_QQ_0);
        public static final LiftShiftSubAction LIFT_SHIFT_DRAG2 = new LiftShiftSubAction("LIFT_SHIFT_DRAG2", 5, TrackHelper.VALUE_SOURCE_QQ_1);

        private static final /* synthetic */ LiftShiftSubAction[] $values() {
            return new LiftShiftSubAction[]{LIFT_SHIFT_CANCEL, LIFT_SHIFT_SAVE_STICKER, LIFT_SHIFT_SAVE, LIFT_SHIFT_SHARE, LIFT_SHIFT_COPY, LIFT_SHIFT_DRAG2};
        }

        static {
            LiftShiftSubAction[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private LiftShiftSubAction(String str, int i, String str2) {
            this.action = str2;
        }

        public static EnumEntries<LiftShiftSubAction> getEntries() {
            return $ENTRIES;
        }

        public static LiftShiftSubAction valueOf(String str) {
            return (LiftShiftSubAction) Enum.valueOf(LiftShiftSubAction.class, str);
        }

        public static LiftShiftSubAction[] values() {
            return (LiftShiftSubAction[]) $VALUES.clone();
        }

        public final String getAction() {
            return this.action;
        }
    }

    public LiftShiftProductTracker(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        this.f14651a = photoViewModel;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000f, code lost:
        if ((!r0.isEmpty()) == true) goto L_0x0013;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String a(com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.LiftShiftProductTracker r6, java.lang.String r7, android.content.Context r8) {
        /*
            r6.getClass()
            java.util.ArrayList r0 = com.oplus.aiunit.vision.cjj.e(r7)
            if (r0 == 0) goto L_0x0012
            boolean r6 = r0.isEmpty()
            r7 = 1
            r6 = r6 ^ r7
            if (r6 != r7) goto L_0x0012
            goto L_0x0013
        L_0x0012:
            r7 = 0
        L_0x0013:
            if (r7 == 0) goto L_0x002a
            int r6 = com.oplus.gallery.basebiz.R$string.base_join_symbol
            java.lang.String r1 = r8.getString(r6)
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 62
            java.lang.String r6 = kotlin.collections.CollectionsKt.l(r0, r1, r2, r3, r4, r5)
            goto L_0x0035
        L_0x002a:
            com.oplus.aiunit.vision.anb r6 = com.oplus.aiunit.vision.anb.INSTANCE
            r7 = 0
            r8 = 2
            java.lang.String r0 = "LiftShiftProductTracker"
            com.oplus.aiunit.vision.kg8.P(r0, r7, r6, r8)
            java.lang.String r6 = ""
        L_0x0035:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.LiftShiftProductTracker.a(com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.LiftShiftProductTracker, java.lang.String, android.content.Context):java.lang.String");
    }

    public static final void b(LiftShiftProductTracker liftShiftProductTracker, String str, ExtraMap extraMap) {
        liftShiftProductTracker.getClass();
        dnb dnb = new dnb(extraMap);
        ynm.c(kom.b, str, "2006007", new DcsSingleTrackTemplate(), false, dnb, 8);
    }

    public final ExtraMap c() {
        String str;
        int i;
        opb opb;
        ppb ppb;
        List<prb> list;
        ExtraMap extraMap = new ExtraMap();
        PhotoItemViewData d = d();
        if (d == null || (str = d.h) == null) {
            str = "";
        }
        PhotoViewModel photoViewModel = this.f14651a;
        tkb value = photoViewModel.K().n.getValue();
        if (value == null || (opb = value.c) == null || (ppb = opb.b) == null || (list = ppb.f8597a) == null) {
            i = 0;
        } else {
            i = list.size();
        }
        long j = photoViewModel.K().j;
        extraMap.put("lift_shift_mime_type", str);
        extraMap.put("lift_shift_subject_number", Integer.valueOf(i));
        extraMap.put("lift_shift_time", Long.valueOf(j));
        return extraMap;
    }

    public final PhotoItemViewData d() {
        return e7j.f(this.f14651a.H());
    }
}
