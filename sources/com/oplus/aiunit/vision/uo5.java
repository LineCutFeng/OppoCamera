package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DmpTableChangeObserver.kt */
@SourceDebugExtension({"SMAP\nDmpTableChangeObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpTableChangeObserver.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/observer/DmpTableChangeObserver\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,73:1\n215#2,2:74\n*S KotlinDebug\n*F\n+ 1 DmpTableChangeObserver.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/observer/DmpTableChangeObserver\n*L\n43#1:74,2\n*E\n"})
/* loaded from: classes9.dex */
public final class uo5 implements c8a {

    /* renamed from: a  reason: collision with root package name */
    public final wo5 f10909a;

    /* compiled from: DmpTableChangeObserver.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10910a;

        static {
            int[] iArr = new int[OperationType.values().length];
            try {
                iArr[OperationType.INSERT_LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperationType.DELETE_LOCAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperationType.UPDATE_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10910a = iArr;
        }
    }

    /* compiled from: DmpTableChangeObserver.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isBatteryAllow;
        final /* synthetic */ boolean $isTemperatureAllow;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, boolean z2) {
            super(0);
            this.$isTemperatureAllow = z;
            this.$isBatteryAllow = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onChanged, isTemperatureAllow: " + this.$isTemperatureAllow + ", isBatteryAllow:" + this.$isBatteryAllow;
        }
    }

    public uo5(wo5 wo5) {
        Intrinsics.checkNotNullParameter(wo5, "processor");
        this.f10909a = wo5;
    }

    @Override // com.oplus.aiunit.vision.c8a
    public final void a(w35 w35) {
        Intrinsics.checkNotNullParameter(w35, "diffValuesSnapshot");
    }

    @Override // com.oplus.aiunit.vision.c8a
    public final void e(Map<OperationType, List<Pair<ContentValues, ContentValues>>> map, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(map, "diffDataMap");
        boolean b2 = uul.b(TemperatureThreshold.TEMPERATE_ALLOW_SYNC_DMP_LEVEL);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        float a2 = qz1.a(context);
        kg8.c("DmpTableChangeObserver", 3, new vo5(a2));
        if (a2 >= 0.3f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!b2 || !z2) {
            kg8.H("DmpTableChangeObserver", 3, new b(b2, z2));
            return;
        }
        for (Map.Entry<OperationType, List<Pair<ContentValues, ContentValues>>> entry : map.entrySet()) {
            List<Pair<ContentValues, ContentValues>> value = entry.getValue();
            int i = a.f10910a[entry.getKey().ordinal()];
            wo5 wo5 = this.f10909a;
            if (i == 1) {
                wo5.b(value);
            } else if (i == 2) {
                wo5.a(value);
            } else if (i == 3) {
                wo5.c(value);
            }
        }
    }
}
