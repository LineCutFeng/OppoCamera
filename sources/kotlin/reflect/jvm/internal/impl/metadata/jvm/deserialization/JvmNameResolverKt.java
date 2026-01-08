package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import com.oplus.aiunit.vision.k90;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;

/* compiled from: JvmNameResolver.kt */
/* loaded from: classes12.dex */
public final class JvmNameResolverKt {
    public static final List<JvmProtoBuf.StringTableTypes.Record> toExpandedRecordsList(List<JvmProtoBuf.StringTableTypes.Record> list) {
        ArrayList a2 = k90.a(list, "<this>");
        a2.ensureCapacity(list.size());
        for (JvmProtoBuf.StringTableTypes.Record record : list) {
            int range = record.getRange();
            for (int i = 0; i < range; i++) {
                a2.add(record);
            }
        }
        a2.trimToSize();
        return a2;
    }
}
