package com.oplus.gallery.photoeditor.track;

import com.oplus.aiunit.vision.cpd;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: OLiveEditorTracker.kt */
/* loaded from: classes10.dex */
public final class OLiveEditorTracker {

    /* compiled from: OLiveEditorTracker.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/track/OLiveEditorTracker$OLivePlayType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "LONG_PRESS_PHOTO_EDIT_FIRST_LEVEL", "LONG_PRESS_PHOTO_EDIT_SECOND_LEVEL", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class OLivePlayType extends Enum<OLivePlayType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OLivePlayType[] $VALUES;
        public static final OLivePlayType LONG_PRESS_PHOTO_EDIT_FIRST_LEVEL = new OLivePlayType("LONG_PRESS_PHOTO_EDIT_FIRST_LEVEL", 0, 3);
        public static final OLivePlayType LONG_PRESS_PHOTO_EDIT_SECOND_LEVEL = new OLivePlayType("LONG_PRESS_PHOTO_EDIT_SECOND_LEVEL", 1, 4);
        private final int type;

        private static final /* synthetic */ OLivePlayType[] $values() {
            return new OLivePlayType[]{LONG_PRESS_PHOTO_EDIT_FIRST_LEVEL, LONG_PRESS_PHOTO_EDIT_SECOND_LEVEL};
        }

        static {
            OLivePlayType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private OLivePlayType(String str, int i, int i2) {
            this.type = i2;
        }

        public static EnumEntries<OLivePlayType> getEntries() {
            return $ENTRIES;
        }

        public static OLivePlayType valueOf(String str) {
            return (OLivePlayType) Enum.valueOf(OLivePlayType.class, str);
        }

        public static OLivePlayType[] values() {
            return (OLivePlayType[]) $VALUES.clone();
        }

        public final int getType() {
            return this.type;
        }
    }

    public static void a(String str, String str2, Function1 function1, int i) {
        DcsSingleTrackTemplate dcsSingleTrackTemplate;
        cpd cpd;
        if ((i & 2) != 0) {
            dcsSingleTrackTemplate = new DcsSingleTrackTemplate();
        } else {
            dcsSingleTrackTemplate = null;
        }
        if ((i & 4) != 0) {
            str2 = "2006007";
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        ynm ynm = kom.b;
        if (function1 == null) {
            cpd = cpd.INSTANCE;
        } else {
            cpd = function1;
        }
        ynm.c(ynm, str, str2, dcsSingleTrackTemplate, false, cpd, 8);
    }
}
