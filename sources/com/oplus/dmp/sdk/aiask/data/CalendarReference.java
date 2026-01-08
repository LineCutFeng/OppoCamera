package com.oplus.dmp.sdk.aiask.data;

import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.ydo;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CalendarReference.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\b\u0018\u0000 82\u00020\u0001:\u000278Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0011HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u00020\u0003HÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014¨\u00069"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/CalendarReference;", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", SearchProtocol.DOC_ID_FIELD_NAME, "", "uri", "", "title", "startTime", "endTime", "location", "description", "descriptionHighlight", "Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "isRepeat", "remindTime", "timeZone", "type", "Lcom/oplus/dmp/sdk/aiask/data/CalendarReference$CalendarType;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/dmp/sdk/aiask/data/CalendarReference$CalendarType;)V", "getDescription", "()Ljava/lang/String;", "getDescriptionHighlight$annotations", "()V", "getDescriptionHighlight", "()Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "getDocID", "()I", "getEndTime", "getLocation", "getRemindTime", "getStartTime", "getTimeZone", "getTitle", "getType", "()Lcom/oplus/dmp/sdk/aiask/data/CalendarReference$CalendarType;", "getUri", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "CalendarType", "Companion", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CalendarReference extends Reference {
    public static final Companion Companion = new Companion(null);
    private static final HashMap<String, CalendarType> calendarTypeMap = MapsKt.hashMapOf(TuplesKt.to("local account", CalendarType.TYPE_NORMAL), TuplesKt.to("oplus_countdown_default_calendar", CalendarType.TYPE_COUNTDOWN), TuplesKt.to("oplus_anniversary_default_calendar", CalendarType.TYPE_ANNIVERSARY), TuplesKt.to("oplus_new_birthday_default_calendar", CalendarType.TYPE_BIRTH));
    private final String description;
    private final StringHighlight descriptionHighlight;
    private final int docID;
    private final String endTime;
    private final String isRepeat;
    private final String location;
    private final String remindTime;
    private final String startTime;
    private final String timeZone;
    private final String title;
    private final CalendarType type;
    private final String uri;

    /* compiled from: CalendarReference.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/CalendarReference$CalendarType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "TYPE_NORMAL", "TYPE_BIRTH", "TYPE_ANNIVERSARY", "TYPE_COUNTDOWN", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class CalendarType extends Enum<CalendarType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CalendarType[] $VALUES;
        private final int value;
        public static final CalendarType TYPE_NORMAL = new CalendarType("TYPE_NORMAL", 0, 0);
        public static final CalendarType TYPE_BIRTH = new CalendarType("TYPE_BIRTH", 1, 7);
        public static final CalendarType TYPE_ANNIVERSARY = new CalendarType("TYPE_ANNIVERSARY", 2, 8);
        public static final CalendarType TYPE_COUNTDOWN = new CalendarType("TYPE_COUNTDOWN", 3, 9);

        private static final /* synthetic */ CalendarType[] $values() {
            return new CalendarType[]{TYPE_NORMAL, TYPE_BIRTH, TYPE_ANNIVERSARY, TYPE_COUNTDOWN};
        }

        static {
            CalendarType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private CalendarType(String str, int i, int i2) {
            this.value = i2;
        }

        public static EnumEntries<CalendarType> getEntries() {
            return $ENTRIES;
        }

        public static CalendarType valueOf(String str) {
            return (CalendarType) Enum.valueOf(CalendarType.class, str);
        }

        public static CalendarType[] values() {
            return (CalendarType[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* compiled from: CalendarReference.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R-\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/CalendarReference$Companion;", "", "()V", "calendarTypeMap", "Ljava/util/HashMap;", "", "Lcom/oplus/dmp/sdk/aiask/data/CalendarReference$CalendarType;", "Lkotlin/collections/HashMap;", "getCalendarTypeMap", "()Ljava/util/HashMap;", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HashMap<String, CalendarType> getCalendarTypeMap() {
            return CalendarReference.calendarTypeMap;
        }

        private Companion() {
        }
    }

    public /* synthetic */ CalendarReference(int i, String str, String str2, String str3, String str4, String str5, String str6, StringHighlight stringHighlight, String str7, String str8, String str9, CalendarType calendarType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, str, str2, str3, str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? null : stringHighlight, (i2 & 256) != 0 ? "" : str7, (i2 & 512) != 0 ? "" : str8, (i2 & 1024) != 0 ? "" : str9, (i2 & 2048) != 0 ? CalendarType.TYPE_NORMAL : calendarType);
    }

    public final int component1() {
        return this.docID;
    }

    public final String component10() {
        return this.remindTime;
    }

    public final String component11() {
        return this.timeZone;
    }

    public final CalendarType component12() {
        return this.type;
    }

    public final String component2() {
        return this.uri;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.startTime;
    }

    public final String component5() {
        return this.endTime;
    }

    public final String component6() {
        return this.location;
    }

    public final String component7() {
        return this.description;
    }

    public final StringHighlight component8() {
        return this.descriptionHighlight;
    }

    public final String component9() {
        return this.isRepeat;
    }

    public final CalendarReference copy(int i, String str, String str2, String str3, String str4, String str5, String str6, StringHighlight stringHighlight, String str7, String str8, String str9, CalendarType calendarType) {
        Intrinsics.checkNotNullParameter(str, "uri");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "startTime");
        Intrinsics.checkNotNullParameter(str4, "endTime");
        Intrinsics.checkNotNullParameter(str5, "location");
        Intrinsics.checkNotNullParameter(str6, "description");
        Intrinsics.checkNotNullParameter(str7, "isRepeat");
        Intrinsics.checkNotNullParameter(str8, "remindTime");
        Intrinsics.checkNotNullParameter(str9, "timeZone");
        Intrinsics.checkNotNullParameter(calendarType, "type");
        return new CalendarReference(i, str, str2, str3, str4, str5, str6, stringHighlight, str7, str8, str9, calendarType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarReference)) {
            return false;
        }
        CalendarReference calendarReference = (CalendarReference) obj;
        if (this.docID == calendarReference.docID && Intrinsics.areEqual(this.uri, calendarReference.uri) && Intrinsics.areEqual(this.title, calendarReference.title) && Intrinsics.areEqual(this.startTime, calendarReference.startTime) && Intrinsics.areEqual(this.endTime, calendarReference.endTime) && Intrinsics.areEqual(this.location, calendarReference.location) && Intrinsics.areEqual(this.description, calendarReference.description) && Intrinsics.areEqual(this.descriptionHighlight, calendarReference.descriptionHighlight) && Intrinsics.areEqual(this.isRepeat, calendarReference.isRepeat) && Intrinsics.areEqual(this.remindTime, calendarReference.remindTime) && Intrinsics.areEqual(this.timeZone, calendarReference.timeZone) && this.type == calendarReference.type) {
            return true;
        }
        return false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final StringHighlight getDescriptionHighlight() {
        return this.descriptionHighlight;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.Reference
    public int getDocID() {
        return this.docID;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getRemindTime() {
        return this.remindTime;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getTimeZone() {
        return this.timeZone;
    }

    public final String getTitle() {
        return this.title;
    }

    public final CalendarType getType() {
        return this.type;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int i;
        int b = nl.b(this.description, nl.b(this.location, nl.b(this.endTime, nl.b(this.startTime, nl.b(this.title, nl.b(this.uri, Integer.hashCode(this.docID) * 31, 31), 31), 31), 31), 31), 31);
        StringHighlight stringHighlight = this.descriptionHighlight;
        if (stringHighlight == null) {
            i = 0;
        } else {
            i = stringHighlight.hashCode();
        }
        return this.type.hashCode() + nl.b(this.timeZone, nl.b(this.remindTime, nl.b(this.isRepeat, (b + i) * 31, 31), 31), 31);
    }

    public final String isRepeat() {
        return this.isRepeat;
    }

    public String toString() {
        int i = this.docID;
        String str = this.uri;
        String str2 = this.title;
        String str3 = this.startTime;
        String str4 = this.endTime;
        String str5 = this.location;
        String str6 = this.description;
        StringHighlight stringHighlight = this.descriptionHighlight;
        String str7 = this.isRepeat;
        String str8 = this.remindTime;
        String str9 = this.timeZone;
        CalendarType calendarType = this.type;
        StringBuilder b = s13.b("CalendarReference(docID=", i, ", uri=", str, ", title=");
        ydo.a(b, str2, ", startTime=", str3, ", endTime=");
        ydo.a(b, str4, ", location=", str5, ", description=");
        b.append(str6);
        b.append(", descriptionHighlight=");
        b.append(stringHighlight);
        b.append(", isRepeat=");
        ydo.a(b, str7, ", remindTime=", str8, ", timeZone=");
        b.append(str9);
        b.append(", type=");
        b.append(calendarType);
        b.append(")");
        return b.toString();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarReference(int i, String str, String str2, String str3, String str4, String str5, String str6, StringHighlight stringHighlight, String str7, String str8, String str9, CalendarType calendarType) {
        super(QueryScope.CALENDAR, i, null, 4, null);
        Intrinsics.checkNotNullParameter(str, "uri");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "startTime");
        Intrinsics.checkNotNullParameter(str4, "endTime");
        Intrinsics.checkNotNullParameter(str5, "location");
        Intrinsics.checkNotNullParameter(str6, "description");
        Intrinsics.checkNotNullParameter(str7, "isRepeat");
        Intrinsics.checkNotNullParameter(str8, "remindTime");
        Intrinsics.checkNotNullParameter(str9, "timeZone");
        Intrinsics.checkNotNullParameter(calendarType, "type");
        this.docID = i;
        this.uri = str;
        this.title = str2;
        this.startTime = str3;
        this.endTime = str4;
        this.location = str5;
        this.description = str6;
        this.descriptionHighlight = stringHighlight;
        this.isRepeat = str7;
        this.remindTime = str8;
        this.timeZone = str9;
        this.type = calendarType;
    }

    @Deprecated(message = "界面暂未使用")
    public static /* synthetic */ void getDescriptionHighlight$annotations() {
    }
}
