package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: TimelineTabTaskConfigStrategy.kt */
/* loaded from: classes10.dex */
public final class lfm extends xsl {

    /* renamed from: a  reason: collision with root package name */
    public final e f6749a;
    public final boolean b = true;

    public lfm(e eVar) {
        this.f6749a = eVar;
    }

    @Override // com.oplus.aiunit.vision.xsl
    public final ld7 a() {
        return new ld7(true, null, 6);
    }

    @Override // com.oplus.aiunit.vision.xsl
    public final <T> int b(T t) {
        if (!(t instanceof a)) {
            return 100;
        }
        return g((a) t);
    }

    @Override // com.oplus.aiunit.vision.xsl
    public final <T> int c(T t) {
        if (!(t instanceof a)) {
            return 100;
        }
        return g((a) t);
    }

    @Override // com.oplus.aiunit.vision.xsl
    public final <T> String e(T t) {
        if (!(t instanceof a)) {
            return "LoadTask";
        }
        String str = ((a) t).f13679a.f12011a;
        switch (str.hashCode()) {
            case -947784899:
                if (!str.equals("PICKED_DAY")) {
                    return "LoadTask";
                }
                return "TimelinePickedDayLoad";
            case -304379175:
                if (!str.equals("DAY_MORE_COL")) {
                    return "LoadTask";
                }
                return "TimelineDayMoreColumnLoad";
            case -279500319:
                if (!str.equals("PICKED_MONTH")) {
                    return "LoadTask";
                }
                return "TimelinePickedMonthLoad";
            case 67452:
                if (!str.equals("DAY")) {
                    return "LoadTask";
                }
                return "TimelineDayLoad";
            case 2719805:
                if (!str.equals("YEAR")) {
                    return "LoadTask";
                }
                return "TimelineYearLoad";
            case 73542240:
                if (!str.equals("MONTH")) {
                    return "LoadTask";
                }
                return "TimelineMonthLoad";
            case 684067996:
                if (!str.equals("PICKED_YEAR")) {
                    return "LoadTask";
                }
                return "TimelinePickedYearLoad";
            case 2004234013:
                if (!str.equals("DAY_LESS_COL")) {
                    return "LoadTask";
                }
                return "TimelineDayLessColumnLoad";
            default:
                return "LoadTask";
        }
    }

    @Override // com.oplus.aiunit.vision.xsl
    public final boolean f() {
        return this.b;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public final int g(a aVar) {
        String str;
        List list;
        a aVar2;
        e eVar = this.f6749a;
        if (eVar == null || (aVar2 = eVar.e) == null || (str = aVar2.f13679a.f12011a) == null) {
            str = "INVALID";
        }
        switch (str.hashCode()) {
            case -947784899:
                if (str.equals("PICKED_DAY")) {
                    list = CollectionsKt.listOf((Object[]) new String[]{"PICKED_DAY", "DAY", "PICKED_YEAR", "PICKED_MONTH", "YEAR"});
                    break;
                }
                list = CollectionsKt.emptyList();
                break;
            case -304379175:
                if (str.equals("DAY_MORE_COL")) {
                    list = CollectionsKt.listOf((Object[]) new String[]{"DAY_MORE_COL", "PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY", "YEAR"});
                    break;
                }
                list = CollectionsKt.emptyList();
                break;
            case -279500319:
                if (str.equals("PICKED_MONTH")) {
                    list = CollectionsKt.listOf((Object[]) new String[]{"PICKED_MONTH", "PICKED_DAY", "DAY", "PICKED_YEAR", "YEAR"});
                    break;
                }
                list = CollectionsKt.emptyList();
                break;
            case 67452:
                if (str.equals("DAY")) {
                    list = CollectionsKt.listOf((Object[]) new String[]{"DAY", "PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY", "YEAR"});
                    break;
                }
                list = CollectionsKt.emptyList();
                break;
            case 2719805:
                if (str.equals("YEAR")) {
                    list = CollectionsKt.listOf((Object[]) new String[]{"YEAR", "PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY"});
                    break;
                }
                list = CollectionsKt.emptyList();
                break;
            case 73542240:
                if (str.equals("MONTH")) {
                    list = CollectionsKt.listOf((Object[]) new String[]{"MONTH", "PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY", "YEAR"});
                    break;
                }
                list = CollectionsKt.emptyList();
                break;
            case 684067996:
                if (str.equals("PICKED_YEAR")) {
                    list = CollectionsKt.listOf((Object[]) new String[]{"PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY", "DAY", "YEAR"});
                    break;
                }
                list = CollectionsKt.emptyList();
                break;
            case 2004234013:
                if (str.equals("DAY_LESS_COL")) {
                    list = CollectionsKt.listOf((Object[]) new String[]{"DAY_LESS_COL", "PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY", "YEAR"});
                    break;
                }
                list = CollectionsKt.emptyList();
                break;
            default:
                list = CollectionsKt.emptyList();
                break;
        }
        int indexOf = list.indexOf(aVar.f13679a.f12011a);
        if (indexOf == -1) {
            indexOf = 0;
        }
        return 0 + indexOf;
    }
}
