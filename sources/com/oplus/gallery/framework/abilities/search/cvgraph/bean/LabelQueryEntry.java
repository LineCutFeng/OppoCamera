package com.oplus.gallery.framework.abilities.search.cvgraph.bean;

import com.oplus.aiunit.vision.ihb;
import com.oplus.aiunit.vision.vjb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelQueryEntry.kt */
/* loaded from: classes9.dex */
public final class LabelQueryEntry {

    /* renamed from: a  reason: collision with root package name */
    public String f14236a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    /* compiled from: LabelQueryEntry.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/search/cvgraph/bean/LabelQueryEntry$QueryType;", "", "(Ljava/lang/String;I)V", "LABEL_WORD", "COMPLETION_WORD", "OTHER_WORD", "searchability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class QueryType extends Enum<QueryType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ QueryType[] $VALUES;
        public static final QueryType LABEL_WORD = new QueryType("LABEL_WORD", 0);
        public static final QueryType COMPLETION_WORD = new QueryType("COMPLETION_WORD", 1);
        public static final QueryType OTHER_WORD = new QueryType("OTHER_WORD", 2);

        private static final /* synthetic */ QueryType[] $values() {
            return new QueryType[]{LABEL_WORD, COMPLETION_WORD, OTHER_WORD};
        }

        static {
            QueryType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private QueryType(String str, int i) {
        }

        public static EnumEntries<QueryType> getEntries() {
            return $ENTRIES;
        }

        public static QueryType valueOf(String str) {
            return (QueryType) Enum.valueOf(QueryType.class, str);
        }

        public static QueryType[] values() {
            return (QueryType[]) $VALUES.clone();
        }
    }

    /* compiled from: LabelQueryEntry.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14237a;

        static {
            int[] iArr = new int[QueryType.values().length];
            try {
                iArr[QueryType.LABEL_WORD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QueryType.COMPLETION_WORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QueryType.OTHER_WORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14237a = iArr;
        }
    }

    public LabelQueryEntry(String str) {
        Intrinsics.checkNotNullParameter(str, "word");
        this.f14236a = str;
    }

    public final void a(QueryType queryType, List<ihb> list) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        Intrinsics.checkNotNullParameter(list, "beans");
        if (!list.isEmpty()) {
            vjb.a b = vjb.b();
            Intrinsics.checkNotNullParameter(queryType, "queryType");
            Intrinsics.checkNotNullParameter(list, "labels");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            if (!(b == null || (arrayList = b.c) == null)) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    vjb.b bVar = (vjb.b) it.next();
                    for (ihb ihb : list) {
                        if (ihb.f5499a == bVar.d) {
                            arrayList2.remove(ihb);
                        }
                    }
                }
            }
            arrayList2.remove(new ihb(0, "", ""));
            if (!arrayList2.isEmpty()) {
                int i = a.f14237a[queryType.ordinal()];
                if (i == 1) {
                    this.b.addAll(arrayList2);
                } else if (i == 2) {
                    this.c.addAll(arrayList2);
                } else if (i == 3) {
                    this.d.addAll(arrayList2);
                }
            }
        }
    }
}
