package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: LookUpTable.kt */
/* loaded from: classes7.dex */
public final class e5l extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $dataCondition;
    final /* synthetic */ Map<String, Integer> $dataIdMap;
    final /* synthetic */ pma $sqliteAbility;
    final /* synthetic */ f5l this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e5l(f5l f5l, pma pma, String str, Map<String, Integer> map) {
        super(0);
        this.this$0 = f5l;
        this.$sqliteAbility = pma;
        this.$dataCondition = str;
        this.$dataIdMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        nyc nyc;
        List<Integer> list;
        f5l f5l = this.this$0;
        pma pma = this.$sqliteAbility;
        String str = this.$dataCondition;
        Map<String, Integer> map = this.$dataIdMap;
        f5l.getClass();
        Cursor a2 = pma.a(StringsKt.trimIndent("\n                SELECT _data,scene_id \n                FROM scan_label \n                WHERE _data IN (" + str + ")\n                "));
        if (a2 != null) {
            while (a2.moveToNext()) {
                String string = a2.getString(0);
                int i = a2.getInt(1);
                Integer num = map.get(string);
                if (!(num == null || (nyc = (nyc) f5l.c.get(num)) == null || (list = nyc.g) == null)) {
                    list.add(Integer.valueOf(i));
                }
            }
        }
    }
}
