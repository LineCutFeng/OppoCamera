package com.baidu.platform.comapi.store;

import com.baidu.mapapi.map.MapLanguage;

/* loaded from: classes.dex */
public class MapLanguageRecord extends a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile MapLanguageRecord f1157a;

    private MapLanguageRecord() {
        super("map_language");
    }

    public static MapLanguageRecord newInstance() {
        if (f1157a != null) {
            return f1157a;
        }
        synchronized (MapLanguageRecord.class) {
            if (f1157a != null) {
                return f1157a;
            }
            f1157a = new MapLanguageRecord();
            return f1157a;
        }
    }

    public void clearMapLanguage() {
        remove();
    }

    public MapLanguage getMapLanguage() {
        MapLanguage mapLanguage = MapLanguage.CHINESE;
        int readInt = readInt(mapLanguage.ordinal());
        if (mapLanguage.ordinal() == readInt) {
            return mapLanguage;
        }
        MapLanguage mapLanguage2 = MapLanguage.ENGLISH;
        if (mapLanguage2.ordinal() == readInt) {
            return mapLanguage2;
        }
        throw new IllegalArgumentException();
    }

    public void setMapLanguage(MapLanguage mapLanguage) {
        if (mapLanguage != null) {
            writeInt(mapLanguage.ordinal());
        }
    }
}
