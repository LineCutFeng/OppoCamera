package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MediaIdObserver.kt */
@SourceDebugExtension({"SMAP\nMediaIdObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaIdObserver.kt\ncom/oplus/gallery/basebiz/dataprocessor/MediaIdObserver\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,65:1\n215#2,2:66\n*S KotlinDebug\n*F\n+ 1 MediaIdObserver.kt\ncom/oplus/gallery/basebiz/dataprocessor/MediaIdObserver\n*L\n36#1:66,2\n*E\n"})
/* loaded from: classes8.dex */
public final class klc implements c8a {

    /* compiled from: MediaIdObserver.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6371a;

        static {
            int[] iArr = new int[OperationType.values().length];
            try {
                iArr[OperationType.UPDATE_LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f6371a = iArr;
        }
    }

    @Override // com.oplus.aiunit.vision.c8a
    public final void a(w35 w35) {
        Intrinsics.checkNotNullParameter(w35, "diffValuesSnapshot");
    }

    @Override // com.oplus.aiunit.vision.c8a
    public final void e(Map<OperationType, List<Pair<ContentValues, ContentValues>>> map, boolean z) {
        Intrinsics.checkNotNullParameter(map, "diffDataMap");
        for (Map.Entry<OperationType, List<Pair<ContentValues, ContentValues>>> entry : map.entrySet()) {
            List<Pair<ContentValues, ContentValues>> value = entry.getValue();
            if (a.f6371a[entry.getKey().ordinal()] == 1 && !value.isEmpty()) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new llc(value, null), 2, null);
            }
        }
    }
}
