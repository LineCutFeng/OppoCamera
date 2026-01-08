package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.SystemClock;
import com.google.gson.reflect.TypeToken;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.Grid;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.GridConfigItem;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.GridConfigs;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.GridTemplate;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.PickedDayTypesettingConfig;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickedDayTypesettingSelector.kt */
@SourceDebugExtension({"SMAP\nPickedDayTypesettingSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedDayTypesettingSelector.kt\ncom/oplus/gallery/business_lib/seniorpicked/layout/PickedDayTypesettingSelector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
/* loaded from: classes8.dex */
public final class t5h {
    public static final Lazy<t5h> b = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<b, s5h> f10217a = new HashMap<>();

    /* compiled from: PickedDayTypesettingSelector.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<t5h> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final t5h invoke() {
            return new t5h();
        }
    }

    /* compiled from: PickedDayTypesettingSelector.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class b extends Enum<b> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final int column;
        public static final b THREE_GRID = new b("THREE_GRID", 0, 3);
        public static final b FOUR_GRID = new b("FOUR_GRID", 1, 4);
        public static final b SIX_GRID = new b("SIX_GRID", 2, 6);

        private static final /* synthetic */ b[] $values() {
            return new b[]{THREE_GRID, FOUR_GRID, SIX_GRID};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private b(String str, int i, int i2) {
            this.column = i2;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final int getColumn() {
            return this.column;
        }
    }

    /* compiled from: PickedDayTypesettingSelector.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class c extends Enum<c> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        private final String config;
        public static final c THREE_GRID = new c("THREE_GRID", 0, "picked_day_three_grid_typesetting.json");
        public static final c FOUR_GRID = new c("FOUR_GRID", 1, "picked_day_four_grid_typesetting.json");
        public static final c SIX_GRID = new c("SIX_GRID", 2, "picked_day_six_grid_typesetting.json");

        private static final /* synthetic */ c[] $values() {
            return new c[]{THREE_GRID, FOUR_GRID, SIX_GRID};
        }

        static {
            c[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private c(String str, int i, String str2) {
            this.config = str2;
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        public final String getConfig() {
            return this.config;
        }
    }

    /* compiled from: PickedDayTypesettingSelector.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10218a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.THREE_GRID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.FOUR_GRID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.SIX_GRID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10218a = iArr;
        }
    }

    public final void a(b bVar) {
        s5h s5h;
        Integer num;
        Integer num2;
        Integer num3;
        List<List<GridConfigItem>> extraTemplates;
        List<List<GridConfigItem>> bodyTemplates;
        List<GridConfigItem> headTemplate;
        HashMap<b, s5h> hashMap = this.f10217a;
        if (hashMap.get(bVar) == null) {
            int i = d.f10218a[bVar.ordinal()];
            if (i == 1) {
                s5h = new s5h(b.THREE_GRID.getColumn(), new r5h(c.THREE_GRID.getConfig(), new y0m()));
            } else if (i == 2) {
                s5h = new s5h(b.FOUR_GRID.getColumn(), new r5h(c.FOUR_GRID.getConfig(), new b58()));
            } else if (i == 3) {
                s5h = new s5h(b.SIX_GRID.getColumn(), new r5h(c.SIX_GRID.getConfig(), new tsk()));
            } else {
                throw new NoWhenBranchMatchedException();
            }
            r5h r5h = s5h.b;
            if (r5h.c == null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Type type = new TypeToken<GridConfigs>() { // from class: com.oplus.gallery.business_lib.seniorpicked.layout.PickedDayTemplater$load$1$1
                }.getType();
                String str = r5h.f9287a;
                r5h.c = (GridConfigs) k71.h(context, str, type);
                StringBuilder a2 = yxh.a("load:configName=", str, ",head config =");
                GridConfigs gridConfigs = r5h.c;
                if (gridConfigs == null || (headTemplate = gridConfigs.getHeadTemplate()) == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(headTemplate.size());
                }
                a2.append(num);
                a2.append(",body configs=");
                GridConfigs gridConfigs2 = r5h.c;
                if (gridConfigs2 == null || (bodyTemplates = gridConfigs2.getBodyTemplates()) == null) {
                    num2 = null;
                } else {
                    num2 = Integer.valueOf(bodyTemplates.size());
                }
                a2.append(num2);
                a2.append(",extraSize=");
                GridConfigs gridConfigs3 = r5h.c;
                if (gridConfigs3 == null || (extraTemplates = gridConfigs3.getExtraTemplates()) == null) {
                    num3 = null;
                } else {
                    num3 = Integer.valueOf(extraTemplates.size());
                }
                a2.append(num3);
                a2.append("cost=");
                a2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                kg8.e("PickedDayTemplater", a2.toString(), null);
                Unit unit = Unit.INSTANCE;
            }
            hashMap.put(bVar, s5h);
        }
    }

    public final PickedDayTypesettingConfig b(float f, int i) {
        s5h s5h;
        List<GridConfigItem> list;
        List<List<GridConfigItem>> list2;
        if (this.f10217a.isEmpty()) {
            kg8.b("PickedDayTypesettingSelector", 3, "load.");
            a(b.THREE_GRID);
            a(b.FOUR_GRID);
            a(b.SIX_GRID);
        }
        PickedDayTypesettingConfig pickedDayTypesettingConfig = null;
        if (Float.compare(f, 0.0f) != 0) {
            b bVar = b.THREE_GRID;
            if (i != bVar.getColumn()) {
                bVar = b.FOUR_GRID;
                if (i != bVar.getColumn()) {
                    bVar = b.SIX_GRID;
                    if (i != bVar.getColumn()) {
                        bVar = null;
                    }
                }
            }
            if (!(bVar == null || (s5h = this.f10217a.get(bVar)) == null)) {
                synchronized (s5h) {
                    if (Float.compare(s5h.c, f) != 0) {
                        s5h.c = f;
                        r5h r5h = s5h.b;
                        float f2 = (float) s5h.f9767a;
                        up1 up1 = r5h.b;
                        up1.getClass();
                        HashMap<Integer, Grid> hashMap = new HashMap<>();
                        for (Integer num : up1.f10919a) {
                            int intValue = num.intValue();
                            hashMap.put(Integer.valueOf(intValue), up1.a(f, f2, intValue));
                        }
                        PickedDayTypesettingConfig pickedDayTypesettingConfig2 = s5h.d;
                        Intrinsics.checkNotNullParameter(hashMap, "gridTypeMap");
                        GridConfigs gridConfigs = r5h.c;
                        if (gridConfigs != null) {
                            list = gridConfigs.getHeadTemplate();
                        } else {
                            list = null;
                        }
                        GridTemplate a2 = r5h.a(hashMap, list);
                        Intrinsics.checkNotNullParameter(hashMap, "gridTypeMap");
                        GridConfigs gridConfigs2 = r5h.c;
                        if (gridConfigs2 != null) {
                            list2 = gridConfigs2.getBodyTemplates();
                        } else {
                            list2 = null;
                        }
                        pickedDayTypesettingConfig2.initialize(a2, r5h.b(hashMap, list2), r5h.c(hashMap));
                        kg8.e("PickedDayTypesetting", "makeConfig: aspectRatio:" + f + ",column=" + s5h.f9767a, null);
                    }
                    pickedDayTypesettingConfig = s5h.d;
                }
            }
        }
        return pickedDayTypesettingConfig;
    }
}
