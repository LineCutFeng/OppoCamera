package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.seniorpicked.layout.data.Grid;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.GridConfigItem;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.GridConfigs;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.GridTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PickedDayTemplater.kt */
/* loaded from: classes8.dex */
public final class r5h {

    /* renamed from: a  reason: collision with root package name */
    public final String f9287a;
    public final up1 b;
    public GridConfigs c;

    public r5h(String str, up1 up1) {
        Intrinsics.checkNotNullParameter(str, "configName");
        Intrinsics.checkNotNullParameter(up1, "gridFactory");
        this.f9287a = str;
        this.b = up1;
    }

    public static GridTemplate a(HashMap hashMap, List list) {
        float f;
        if (list == null) {
            return null;
        }
        GridTemplate gridTemplate = new GridTemplate();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GridConfigItem gridConfigItem = (GridConfigItem) it.next();
            List list2 = StringsKt__StringsKt.split$default(gridConfigItem.getX(), new String[]{"-"}, false, 0, 6, (Object) null);
            List<String> list3 = StringsKt__StringsKt.split$default(gridConfigItem.getY(), new String[]{"-"}, false, 0, 6, (Object) null);
            Grid grid = (Grid) hashMap.get(Integer.valueOf(gridConfigItem.getType()));
            if (grid == null) {
                grid = new Grid(0, 0.0f, 0.0f, 0.0f, 0.0f, 31, null);
            }
            Grid copy$default = Grid.copy$default(grid, 0, 0.0f, 0.0f, 0.0f, 0.0f, 31, null);
            Iterator it2 = list2.iterator();
            int i = 0;
            int i2 = 0;
            while (true) {
                float f2 = 0.0f;
                if (!it2.hasNext()) {
                    break;
                }
                int i3 = i2 + 1;
                String str = (String) it2.next();
                float x = copy$default.getX();
                Grid grid2 = (Grid) hashMap.get(Integer.valueOf(i2));
                if (grid2 != null) {
                    f2 = grid2.getWidth();
                }
                copy$default.setX((f2 * ((float) Integer.parseInt(str))) + x);
                i2 = i3;
            }
            for (String str2 : list3) {
                int i4 = i + 1;
                float y = copy$default.getY();
                Grid grid3 = (Grid) hashMap.get(Integer.valueOf(i));
                if (grid3 != null) {
                    f = grid3.getHeight();
                } else {
                    f = 0.0f;
                }
                copy$default.setY((f * ((float) Integer.parseInt(str2))) + y);
                i = i4;
            }
            gridTemplate.add(copy$default);
        }
        return gridTemplate;
    }

    public static ArrayList b(HashMap hashMap, List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GridTemplate a2 = a(hashMap, (List) it.next());
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return arrayList;
    }

    public final HashMap<Integer, GridTemplate> c(HashMap<Integer, Grid> hashMap) {
        List<List<GridConfigItem>> list;
        Intrinsics.checkNotNullParameter(hashMap, "gridTypeMap");
        GridConfigs gridConfigs = this.c;
        if (gridConfigs != null) {
            list = gridConfigs.getExtraTemplates();
        } else {
            list = null;
        }
        ArrayList b = b(hashMap, list);
        if (b == null) {
            return null;
        }
        HashMap<Integer, GridTemplate> hashMap2 = new HashMap<>();
        Iterator it = b.iterator();
        while (it.hasNext()) {
            GridTemplate gridTemplate = (GridTemplate) it.next();
            hashMap2.put(Integer.valueOf(gridTemplate.size()), gridTemplate);
        }
        return hashMap2;
    }
}
