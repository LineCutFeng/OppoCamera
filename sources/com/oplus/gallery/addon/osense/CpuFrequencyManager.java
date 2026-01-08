package com.oplus.gallery.addon.osense;

import com.heytap.addon.orms.OplusResourceManager;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.gbn;
import com.oplus.aiunit.vision.q8j;
import com.oplus.osense.OsenseResClient;
import com.oplus.osense.info.OsenseSaRequest;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.uah.UAHResClient;
import com.oplus.uah.info.UAHEventRequest;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CpuFrequencyManager.kt */
/* loaded from: classes6.dex */
public final class CpuFrequencyManager {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f13298a = LazyKt.lazy(f.INSTANCE);
    public static final Lazy b = LazyKt.lazy(g.INSTANCE);

    /* compiled from: CpuFrequencyManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/addon/osense/CpuFrequencyManager$Action;", "", "(Ljava/lang/String;I)V", "ACTIVITY_START", "GAME_BOOST_L3", "STORAGE_BOOST", "HIGHLIGHT_BOOST", "TOUCH_BOOST", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Action extends Enum<Action> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Action[] $VALUES;
        public static final Action ACTIVITY_START = new Action("ACTIVITY_START", 0);
        public static final Action GAME_BOOST_L3 = new Action("GAME_BOOST_L3", 1);
        public static final Action STORAGE_BOOST = new Action("STORAGE_BOOST", 2);
        public static final Action HIGHLIGHT_BOOST = new Action("HIGHLIGHT_BOOST", 3);
        public static final Action TOUCH_BOOST = new Action("TOUCH_BOOST", 4);

        private static final /* synthetic */ Action[] $values() {
            return new Action[]{ACTIVITY_START, GAME_BOOST_L3, STORAGE_BOOST, HIGHLIGHT_BOOST, TOUCH_BOOST};
        }

        static {
            Action[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Action(String str, int i) {
        }

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }
    }

    /* compiled from: CpuFrequencyManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/addon/osense/CpuFrequencyManager$OsenseCpuFrequencySetter;", "Lcom/oplus/gallery/addon/osense/CpuFrequencyManager$b;", "<init>", "()V", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes6.dex */
    public static final class OsenseCpuFrequencySetter extends b {

        /* renamed from: a  reason: collision with root package name */
        public OsenseResClient f13299a;
        public final Map<Action, String> b = MapsKt.mapOf(TuplesKt.to(Action.ACTIVITY_START, "OSENSE_ACTION_ACTIVITY_START"), TuplesKt.to(Action.GAME_BOOST_L3, "OSENSE_ACTION_OIFACE_GAME_BOOST_L3"), TuplesKt.to(Action.STORAGE_BOOST, "OSENSE_ACTION_STORAGE_BOOST"));

        @Override // com.oplus.gallery.addon.osense.CpuFrequencyManager.b
        public final void a() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                this.f13299a = OsenseResClient.get(OsenseCpuFrequencySetter.class);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                q8j.f("OsenseCpuFrequencySetter", "init, failed, e=", r2);
            }
        }

        @Override // com.oplus.gallery.addon.osense.CpuFrequencyManager.b
        public final void b(Action action, int i) {
            Object obj;
            Long l;
            OsenseResClient osenseResClient;
            Intrinsics.checkNotNullParameter(action, TrackHelper.KEY_ACTION_NAME);
            try {
                Result.Companion companion = Result.Companion;
                String str = this.b.get(action);
                if (str == null || (osenseResClient = this.f13299a) == null) {
                    l = null;
                } else {
                    l = Long.valueOf(osenseResClient.osenseSetSceneAction(new OsenseSaRequest("", str, i)));
                }
                obj = Result.m99constructorimpl(l);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                q8j.f("OsenseCpuFrequencySetter", "setAction, failed, e=", r2);
            }
        }
    }

    /* compiled from: CpuFrequencyManager.kt */
    /* loaded from: classes6.dex */
    public static abstract class b {
        public abstract void a();

        public abstract void b(Action action, int i);
    }

    /* compiled from: CpuFrequencyManager.kt */
    /* loaded from: classes6.dex */
    public static final class c extends b {

        /* renamed from: a  reason: collision with root package name */
        public OplusResourceManager f13300a;
        public final Map<Action, String> b = MapsKt.mapOf(TuplesKt.to(Action.ACTIVITY_START, "ORMS_ACTION_ACTIVITY_START"), TuplesKt.to(Action.GAME_BOOST_L3, "ORMS_ACTION_OIFACE_GAME_BOOST_L3"), TuplesKt.to(Action.STORAGE_BOOST, "ORMS_ACTION_STORAGE_BOOST"));

        @Override // com.oplus.gallery.addon.osense.CpuFrequencyManager.b
        public final void a() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                this.f13300a = OplusResourceManager.getInstance(OplusResourceManager.class);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                q8j.f("ORMSCpuFrequencySetter", "init, failed, e=", r2);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:9:0x002b, code lost:
            if (r6 == null) goto L_0x002d;
         */
        @Override // com.oplus.gallery.addon.osense.CpuFrequencyManager.b
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(com.oplus.gallery.addon.osense.CpuFrequencyManager.Action r7, int r8) {
            /*
                r6 = this;
                java.lang.String r0 = "ORMSCpuFrequencySetter"
                java.lang.String r1 = "setAction, failed, action="
                java.lang.String r2 = "action"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
                kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x0048
                java.util.Map<com.oplus.gallery.addon.osense.CpuFrequencyManager$Action, java.lang.String> r2 = r6.b     // Catch: all -> 0x0048
                java.lang.Object r2 = r2.get(r7)     // Catch: all -> 0x0048
                java.lang.String r2 = (java.lang.String) r2     // Catch: all -> 0x0048
                r3 = 0
                if (r2 == 0) goto L_0x002d
                com.heytap.addon.orms.OplusResourceManager r6 = r6.f13300a     // Catch: all -> 0x0048
                if (r6 == 0) goto L_0x002a
                com.heytap.addon.orms.info.OrmsSaParam r4 = new com.heytap.addon.orms.info.OrmsSaParam     // Catch: all -> 0x0048
                java.lang.String r5 = ""
                r4.<init>(r5, r2, r8)     // Catch: all -> 0x0048
                long r4 = r6.ormsSetSceneAction(r4)     // Catch: all -> 0x0048
                java.lang.Long r6 = java.lang.Long.valueOf(r4)     // Catch: all -> 0x0048
                goto L_0x002b
            L_0x002a:
                r6 = r3
            L_0x002b:
                if (r6 != 0) goto L_0x0043
            L_0x002d:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0048
                r6.<init>(r1)     // Catch: all -> 0x0048
                r6.append(r7)     // Catch: all -> 0x0048
                java.lang.String r7 = " can't find!"
                r6.append(r7)     // Catch: all -> 0x0048
                java.lang.String r6 = r6.toString()     // Catch: all -> 0x0048
                com.oplus.aiunit.vision.q8j.f(r0, r6, r3)     // Catch: all -> 0x0048
                kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0048
            L_0x0043:
                java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)     // Catch: all -> 0x0048
                goto L_0x0053
            L_0x0048:
                r6 = move-exception
                kotlin.Result$Companion r7 = kotlin.Result.Companion
                java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
                java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)
            L_0x0053:
                java.lang.Throwable r6 = kotlin.Result.m102exceptionOrNullimpl(r6)
                if (r6 == 0) goto L_0x005e
                java.lang.String r7 = "setAction, failed, e="
                com.oplus.aiunit.vision.q8j.f(r0, r7, r6)
            L_0x005e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.addon.osense.CpuFrequencyManager.c.b(com.oplus.gallery.addon.osense.CpuFrequencyManager$Action, int):void");
        }
    }

    /* compiled from: CpuFrequencyManager.kt */
    /* loaded from: classes6.dex */
    public static final class d extends b {

        /* renamed from: a  reason: collision with root package name */
        public UAHResClient f13301a;
        public final Map<Action, Integer> b = MapsKt.mapOf(TuplesKt.to(Action.TOUCH_BOOST, 37));

        @Override // com.oplus.gallery.addon.osense.CpuFrequencyManager.b
        public final void a() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                this.f13301a = UAHResClient.get(d.class);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                q8j.f("UahCpuFrequencySetter", "init, failed, e=", r2);
            }
        }

        @Override // com.oplus.gallery.addon.osense.CpuFrequencyManager.b
        public final void b(Action action, int i) {
            Object obj;
            Intrinsics.checkNotNullParameter(action, TrackHelper.KEY_ACTION_NAME);
            try {
                Result.Companion companion = Result.Companion;
                Integer num = this.b.get(action);
                Integer num2 = null;
                if (num != null) {
                    int intValue = num.intValue();
                    UAHResClient uAHResClient = this.f13301a;
                    if (uAHResClient != null) {
                        num2 = Integer.valueOf(uAHResClient.acquireEvent(new UAHEventRequest(intValue, "com.coloros.gallery3d", i, (ArrayList) null)));
                    }
                }
                obj = Result.m99constructorimpl(num2);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                q8j.f("UahCpuFrequencySetter", "setAction, failed, e=", r3);
            }
        }
    }

    /* compiled from: CpuFrequencyManager.kt */
    /* loaded from: classes6.dex */
    public /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13302a;

        static {
            int[] iArr = new int[Action.values().length];
            try {
                iArr[Action.ACTIVITY_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Action.GAME_BOOST_L3.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Action.STORAGE_BOOST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Action.HIGHLIGHT_BOOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Action.TOUCH_BOOST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13302a = iArr;
        }
    }

    /* compiled from: CpuFrequencyManager.kt */
    /* loaded from: classes6.dex */
    public static final class f extends Lambda implements Function0<b> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            if (!gbn.f(-1, -1)) {
                return new c();
            }
            return new OsenseCpuFrequencySetter();
        }
    }

    /* compiled from: CpuFrequencyManager.kt */
    /* loaded from: classes6.dex */
    public static final class g extends Lambda implements Function0<b> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            if (csd.a() >= 30) {
                return new d();
            }
            return new a();
        }
    }

    @JvmStatic
    public static final void a(Action action, int i) {
        Intrinsics.checkNotNullParameter(action, TrackHelper.KEY_ACTION_NAME);
        int i2 = e.f13302a[action.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            ((b) f13298a.getValue()).b(action, i);
        } else if (i2 == 5) {
            ((b) b.getValue()).b(action, i);
        }
    }

    /* compiled from: CpuFrequencyManager.kt */
    /* loaded from: classes6.dex */
    public static final class a extends b {
        @Override // com.oplus.gallery.addon.osense.CpuFrequencyManager.b
        public final void b(Action action, int i) {
            Intrinsics.checkNotNullParameter(action, TrackHelper.KEY_ACTION_NAME);
        }

        @Override // com.oplus.gallery.addon.osense.CpuFrequencyManager.b
        public final void a() {
        }
    }
}
