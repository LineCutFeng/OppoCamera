package com.heytap.nearx.cloudconfig.bean;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.oplus.aiunit.vision.p7i;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* compiled from: wireUtil.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a*\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u001a<\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0006*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u001a\u001e\u0010\u000e\u001a\u00020\r*\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u001a\u0012\u0010\u0011\u001a\u00020\u0010*\u00020\b2\u0006\u0010\u000f\u001a\u00020\n¨\u0006\u0012"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "adapter", "redactElements", "K", "V", "", "Lcom/oplus/aiunit/vision/p7i;", "Lkotlin/Function1;", "", "", "tagHandler", "Lokio/ByteString;", "forEachTag", TriggerEvent.NOTIFICATION_TAG, "", "readUnknownField", "cloudconfig-proto"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class WireUtilKt {
    public static final ByteString forEachTag(p7i p7i, Function1<? super Integer, ? extends Object> function1) {
        Intrinsics.checkParameterIsNotNull(p7i, "$this$forEachTag");
        Intrinsics.checkParameterIsNotNull(function1, "tagHandler");
        long c = p7i.c();
        while (true) {
            int f = p7i.f();
            if (f == -1) {
                p7i.d(c);
                return ByteString.EMPTY;
            }
            function1.invoke(Integer.valueOf(f));
        }
    }

    public static final void readUnknownField(p7i p7i, int i) {
        Intrinsics.checkParameterIsNotNull(p7i, "$this$readUnknownField");
    }

    public static final <T> List<T> redactElements(List<? extends T> list, ProtoAdapter<T> protoAdapter) {
        Intrinsics.checkParameterIsNotNull(list, "$this$redactElements");
        Intrinsics.checkParameterIsNotNull(protoAdapter, "adapter");
        List<? extends T> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (T t : list2) {
            arrayList.add(protoAdapter.redact(t));
        }
        return arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.heytap.nearx.protobuff.wire.ProtoAdapter<V> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> redactElements(Map<K, ? extends V> map, ProtoAdapter<V> protoAdapter) {
        Intrinsics.checkParameterIsNotNull(map, "$this$redactElements");
        Intrinsics.checkParameterIsNotNull(protoAdapter, "adapter");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getKey(), protoAdapter.redact(entry.getValue())));
        }
        return MapsKt.toMap(arrayList);
    }
}
