package com.oplus.gallery.business_lib.api;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IPushDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business_lib/api/IPushDM;", "", com.baidu.mapauto.auth.net.a.b, "PushEvent", "b", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface IPushDM {

    /* compiled from: IPushDM.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/api/IPushDM$PushEvent;", "", "(Ljava/lang/String;I)V", "PUSH_SHOW", "PUSH_CLICK", "PUSH_DELETE", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class PushEvent extends Enum<PushEvent> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PushEvent[] $VALUES;
        public static final PushEvent PUSH_SHOW = new PushEvent("PUSH_SHOW", 0);
        public static final PushEvent PUSH_CLICK = new PushEvent("PUSH_CLICK", 1);
        public static final PushEvent PUSH_DELETE = new PushEvent("PUSH_DELETE", 2);

        private static final /* synthetic */ PushEvent[] $values() {
            return new PushEvent[]{PUSH_SHOW, PUSH_CLICK, PUSH_DELETE};
        }

        static {
            PushEvent[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PushEvent(String str, int i) {
        }

        public static EnumEntries<PushEvent> getEntries() {
            return $ENTRIES;
        }

        public static PushEvent valueOf(String str) {
            return (PushEvent) Enum.valueOf(PushEvent.class, str);
        }

        public static PushEvent[] values() {
            return (PushEvent[]) $VALUES.clone();
        }
    }

    /* compiled from: IPushDM.kt */
    /* loaded from: classes8.dex */
    public interface a {
        boolean a(Context context, b bVar);
    }

    /* compiled from: IPushDM.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f13549a;
        public final String b;

        public b(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "content");
            this.f13549a = str;
            this.b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f13549a, bVar.f13549a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f13549a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PushMessage(id=");
            sb.append(this.f13549a);
            sb.append(", content=");
            return q15.a(sb, this.b, ')');
        }
    }

    @WorkerThread
    String a();

    void b(Context context, PushEvent pushEvent, String str);

    void c(a aVar);

    void init(Context context);
}
