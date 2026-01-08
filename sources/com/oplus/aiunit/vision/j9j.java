package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: SafeBoxDBHelper.java */
/* loaded from: classes8.dex */
public final class j9j extends mz1<Pair<String, Long>> {
    public final /* synthetic */ List d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j9j(ArrayList arrayList, ArrayList arrayList2) {
        super(arrayList, 999);
        this.d = arrayList2;
    }

    @Override // com.oplus.aiunit.vision.mz1
    @NonNull
    public final List<Pair<String, Long>> b(@NonNull List<? extends Pair<String, Long>> list) {
        String[] strArr = new String[list.size()];
        int size = list.size();
        for (int i = 0; i < size; i++) {
            strArr[i] = (String) ((Pair) list.get(i)).first;
        }
        String[] strArr2 = {"orignal_path"};
        StringBuilder sb = new StringBuilder();
        int size2 = list.size();
        int size3 = list.size() - 1;
        for (int i2 = 0; i2 < size2; i2++) {
            sb.append("(_size = ");
            sb.append(((Pair) list.get(i2)).second);
            sb.append(" AND orignal_path = ? )");
            if (i2 < size3) {
                sb.append(" OR ");
            }
        }
        Cursor a2 = k9j.a(strArr2, sb.toString(), strArr);
        if (a2 != null) {
            while (a2.moveToNext()) {
                String string = a2.getString(0);
                if (TextUtils.isEmpty(string)) {
                    kg8.o("SafeBoxDBHelper", "filterFromSafeBox filePath is null or empty!", null);
                } else {
                    this.d.add(string);
                }
            }
            a2.close();
        }
        return Collections.emptyList();
    }
}
