package com.oplus.aiunit.vision;

import android.os.Debug;
import com.oplus.gallery.foundation.taskscheduling.monitor.MonitorEventName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.apache.commons.io.FileUtils;

/* compiled from: MemoryMonitorStrategy.kt */
/* loaded from: classes9.dex */
public final class iwc implements sda {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5661a;
    public final ArrayList b = new ArrayList();
    public final LinkedHashMap c = new LinkedHashMap();
    public long d;

    /* compiled from: MemoryMonitorStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f5662a;
        public final long b;

        public a(long j, long j2) {
            this.f5662a = j;
            this.b = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f5662a == aVar.f5662a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (Long.hashCode(this.f5662a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MonitorThreshold(lowerThreshold=");
            sb.append(this.f5662a);
            sb.append(", upperThreshold=");
            return mu7.a(sb, this.b, ')');
        }
    }

    /* compiled from: MemoryMonitorStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ iwc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(iwc iwc) {
            super(0);
            this.this$0 = iwc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkMonitorEvent, currentNativeHeapSize=" + this.this$0.d;
        }
    }

    /* compiled from: MemoryMonitorStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $needRecord;
        final /* synthetic */ iwc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.BooleanRef booleanRef, iwc iwc) {
            super(0);
            this.$needRecord = booleanRef;
            this.this$0 = iwc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("checkMonitorEvent, needRecord=");
            sb.append(this.$needRecord.element);
            sb.append(", listenerList.size=");
            return z53.b(this.this$0.b, sb);
        }
    }

    public iwc() {
        ArrayList arrayList = new ArrayList();
        this.f5661a = arrayList;
        arrayList.add(new a(FileUtils.ONE_GB, 1572864000));
        arrayList.add(new a(1572864000, 2147483648L));
        arrayList.add(new a(2147483648L, 10737418240L));
    }

    @Override // com.oplus.aiunit.vision.sda
    public final void a() {
        boolean z;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.d = Debug.getNativeHeapSize();
        kg8.i("MemoryMonitorStrategy", new b(this), 2);
        Iterator it = this.f5661a.iterator();
        while (true) {
            boolean z2 = false;
            if (!it.hasNext()) {
                break;
            }
            a aVar = (a) it.next();
            long j = aVar.f5662a;
            long j2 = this.d;
            if (j <= j2 && j2 <= aVar.b) {
                z2 = true;
            }
            if (z2) {
                LinkedHashMap linkedHashMap = this.c;
                Object obj = linkedHashMap.get(aVar.toString());
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(obj, bool)) {
                    linkedHashMap.put(aVar.toString(), bool);
                    booleanRef.element = true;
                }
            }
        }
        kg8.i("MemoryMonitorStrategy", new c(booleanRef, this), 2);
        if (booleanRef.element) {
            Iterator it2 = this.b.iterator();
            while (it2.hasNext()) {
                rda rda = (rda) it2.next();
                v3d v3d = new v3d(MonitorEventName.MEMORY, Long.valueOf(this.d));
                if (this.d > 2147483648L) {
                    z = true;
                } else {
                    z = false;
                }
                rda.onMonitorRecord(v3d, z);
            }
        }
    }
}
