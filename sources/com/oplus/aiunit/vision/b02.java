package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BeautyRecord.kt */
@SourceDebugExtension({"SMAP\nBeautyRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeautyRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/data/BeautyRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,269:1\n22#2:270\n215#3,2:271\n215#3,2:273\n*S KotlinDebug\n*F\n+ 1 BeautyRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/data/BeautyRecord\n*L\n66#1:270\n76#1:271,2\n90#1:273,2\n*E\n"})
/* loaded from: classes10.dex */
public final class b02 extends ol4 {
    public final Integer k;
    public final String l;

    public b02() {
        this((String) null, false, false, (LinkedHashMap) null, 31);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean f() {
        return !Intrinsics.areEqual(d().get(Constants.GLOBAL_KEY_EXECUTE_COMMAND), "cmd_face_detection");
    }

    public /* synthetic */ b02(String str, boolean z, boolean z2, LinkedHashMap linkedHashMap, int i) {
        this((Integer) null, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z, (i & 8) == 0 ? z2 : false, (i & 16) != 0 ? new LinkedHashMap() : linkedHashMap);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b02(java.lang.Integer r4, java.lang.String r5, boolean r6, boolean r7, java.util.Map<java.lang.String, java.lang.Object> r8) {
        /*
            r3 = this;
            java.lang.String r0 = "specificArguments"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$o r0 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.o.f14117a
            r0.getClass()
            java.lang.String r0 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.o.b
            androidx.collection.ArrayMap r1 = new androidx.collection.ArrayMap
            r1.<init>()
            java.lang.String r2 = "global_key_execute_command"
            if (r6 == 0) goto L_0x0022
            java.lang.String r6 = "cmd_face_detection"
            r1.put(r2, r6)
            java.lang.String r6 = "key_face_detection"
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.put(r6, r2)
            goto L_0x0027
        L_0x0022:
            if (r5 == 0) goto L_0x0027
            r1.put(r2, r5)
        L_0x0027:
            java.util.Set r6 = r8.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x002f:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x0047
            java.lang.Object r8 = r6.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r2 = r8.getKey()
            java.lang.Object r8 = r8.getValue()
            r1.put(r2, r8)
            goto L_0x002f
        L_0x0047:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r7)
            java.lang.String r7 = "should_cached_for_user"
            r1.put(r7, r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            r3.<init>(r1, r0)
            r3.k = r4
            r3.l = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b02.<init>(java.lang.Integer, java.lang.String, boolean, boolean, java.util.Map):void");
    }
}
