package com.oplus.gallery.photo_page.ui.section.thumblinesection.climber;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.h1m;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.a;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClimberStateMachine.kt */
/* loaded from: classes9.dex */
public abstract class ClimberStateMachine extends a<b, a> {

    /* renamed from: a  reason: collision with root package name */
    public b f14524a;
    public b b;
    public ClimbOperation c = ClimbOperation.Climb;
    public boolean d;

    /* compiled from: ClimberStateMachine.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/climber/ClimberStateMachine$ClimbOperation;", "", "(Ljava/lang/String;I)V", "Climb", "FallOff", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class ClimbOperation extends Enum<ClimbOperation> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ClimbOperation[] $VALUES;
        public static final ClimbOperation Climb = new ClimbOperation("Climb", 0);
        public static final ClimbOperation FallOff = new ClimbOperation("FallOff", 1);

        private static final /* synthetic */ ClimbOperation[] $values() {
            return new ClimbOperation[]{Climb, FallOff};
        }

        static {
            ClimbOperation[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ClimbOperation(String str, int i) {
        }

        public static EnumEntries<ClimbOperation> getEntries() {
            return $ENTRIES;
        }

        public static ClimbOperation valueOf(String str) {
            return (ClimbOperation) Enum.valueOf(ClimbOperation.class, str);
        }

        public static ClimbOperation[] values() {
            return (ClimbOperation[]) $VALUES.clone();
        }
    }

    /* compiled from: ClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static class a extends a.C0858a {
    }

    /* compiled from: ClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static abstract class b extends a.b {

        /* renamed from: a  reason: collision with root package name */
        public final int f14525a;

        public b(int i) {
            this.f14525a = i;
        }

        public abstract void a();

        public abstract void b();

        public final String toString() {
            return "State: " + this.f14525a;
        }
    }

    /* compiled from: ClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14526a;

        static {
            int[] iArr = new int[ClimbOperation.values().length];
            try {
                iArr[ClimbOperation.Climb.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClimbOperation.FallOff.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14526a = iArr;
        }
    }

    public final void b(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "state");
        this.f14524a = bVar;
        if (this.d) {
            this.d = false;
            b bVar2 = (b) this;
            kg8.i("ThumbLineClimber", h1m.INSTANCE, 2);
            bVar2.c(bVar2.f);
            return;
        }
        d();
    }

    public final void c(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "state");
        if (this.d) {
            this.d = false;
            b bVar2 = (b) this;
            kg8.i("ThumbLineClimber", h1m.INSTANCE, 2);
            bVar2.c(bVar2.f);
            return;
        }
        int i = bVar.f14525a;
        if (i < ((b) this).i.f14525a) {
            b bVar3 = this.b;
            if (bVar3 == null || i < bVar3.f14525a) {
                this.c = ClimbOperation.FallOff;
                this.b = bVar;
                d();
            }
        }
    }

    public final void d() {
        b bVar;
        int i = c.f14526a[this.c.ordinal()];
        if (i == 1) {
            bVar = this.f14524a;
        } else if (i == 2) {
            bVar = this.b;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (bVar != null) {
            b bVar2 = ((b) this).i;
            int i2 = bVar2.f14525a;
            int i3 = bVar.f14525a;
            if (i2 < i3) {
                bVar2.b();
            } else if (i2 > i3) {
                bVar2.a();
            }
        }
    }

    public final void e(a aVar) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(aVar, NotificationCompat.CATEGORY_EVENT);
        b bVar = (b) this;
        Iterator<T> it = bVar.j.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            a.c cVar = (a.c) obj;
            b bVar2 = bVar.i;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(bVar2, "current");
            Intrinsics.checkNotNullParameter(aVar, NotificationCompat.CATEGORY_EVENT);
            if (!Intrinsics.areEqual(bVar2, cVar.f14527a) || !Intrinsics.areEqual(aVar, cVar.c)) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                break;
            }
        }
        a.c cVar2 = (a.c) obj;
        if (cVar2 != null) {
            bVar.i.getClass();
            Intrinsics.checkNotNullParameter(aVar, NotificationCompat.CATEGORY_EVENT);
            a(cVar2.b);
        }
        if (this.c == ClimbOperation.FallOff && Intrinsics.areEqual(bVar.i, this.b)) {
            this.b = null;
            this.c = ClimbOperation.Climb;
        }
        d();
    }

    public String toString() {
        b bVar;
        Integer num;
        Integer num2;
        StringBuilder sb = new StringBuilder("currentState:");
        sb.append(((b) this).i.f14525a);
        sb.append(", targetState:");
        int i = c.f14526a[this.c.ordinal()];
        if (i == 1) {
            bVar = this.f14524a;
        } else if (i == 2) {
            bVar = this.b;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Integer num3 = null;
        if (bVar != null) {
            num = Integer.valueOf(bVar.f14525a);
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", climbTargetState:");
        b bVar2 = this.f14524a;
        if (bVar2 != null) {
            num2 = Integer.valueOf(bVar2.f14525a);
        } else {
            num2 = null;
        }
        sb.append(num2);
        sb.append(", fallOffTargetState:");
        b bVar3 = this.b;
        if (bVar3 != null) {
            num3 = Integer.valueOf(bVar3.f14525a);
        }
        sb.append(num3);
        return sb.toString();
    }
}
