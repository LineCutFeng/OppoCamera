package com.atlas.statistic.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.atlas.statistic.StatisticLog;
import com.atlas.statistic.bean.StatisticsEventBean;
import com.atlas.statistic.util.SecurityKeysHelper;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class StatisticSQLiteDB {
    public static final String DB_NAME = "SQLite_statistic_event.db";
    private static String TAG = "StatisticSQLiteDB";
    public static final int VERSION = 6;
    private static StatisticSQLiteDB sqliteDB;
    private SQLiteDatabase eventCountDB;
    private SQLiteDatabase eventDB;

    private StatisticSQLiteDB(Context context) {
        DBOpenHelper dBOpenHelper = new DBOpenHelper(context, DB_NAME, null, 6);
        EventCountDBOpenHelper eventCountDBOpenHelper = new EventCountDBOpenHelper(context, DB_NAME, null, 6);
        this.eventDB = dBOpenHelper.getWritableDatabase();
        this.eventCountDB = eventCountDBOpenHelper.getWritableDatabase();
    }

    public static synchronized StatisticSQLiteDB getInstance(Context context) {
        StatisticSQLiteDB statisticSQLiteDB;
        synchronized (StatisticSQLiteDB.class) {
            if (sqliteDB == null) {
                sqliteDB = new StatisticSQLiteDB(context);
            }
            statisticSQLiteDB = sqliteDB;
        }
        return statisticSQLiteDB;
    }

    public void addEvent(StatisticsEventBean statisticsEventBean) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ssid", statisticsEventBean.getSsid());
        contentValues.put("bssid", statisticsEventBean.getBssid());
        contentValues.put("lat", statisticsEventBean.getLat());
        contentValues.put("lng", statisticsEventBean.getLng());
        contentValues.put("lbs", statisticsEventBean.getLbs());
        contentValues.put("chan", statisticsEventBean.getChan());
        contentValues.put("schan", statisticsEventBean.getSchan());
        contentValues.put("ctype", statisticsEventBean.getCtype());
        contentValues.put("cver", statisticsEventBean.getCver());
        contentValues.put("appver", statisticsEventBean.getAppver());
        contentValues.put("sysid", statisticsEventBean.getSysid());
        contentValues.put("eventid", statisticsEventBean.getEventid());
        contentValues.put("clttime", Long.valueOf(statisticsEventBean.getClttime()));
        contentValues.put("uid", statisticsEventBean.getUid());
        contentValues.put("ssoid", statisticsEventBean.getSsoid());
        String detail = statisticsEventBean.getDetail();
        if (!TextUtils.isEmpty(detail)) {
            contentValues.put("detail", SecurityKeysHelper.encrypt(detail));
        }
        contentValues.put("region", statisticsEventBean.getRegion());
        contentValues.put("countrycode", statisticsEventBean.getCountryCode());
        contentValues.put("label", statisticsEventBean.getLabel());
        this.eventDB.insert(DBOpenHelper.tableName, null, contentValues);
    }

    public boolean clearAllEvents() {
        this.eventDB.execSQL("delete from t_statistic_event");
        return true;
    }

    public boolean clearEvents(String str, int i) {
        this.eventDB.execSQL("delete from t_statistic_event where id in (select id from t_statistic_event where label = '" + str + "' order by id asc limit " + i + ")");
        return true;
    }

    public boolean clearEvents2(String str, int i) {
        this.eventDB.execSQL("delete from t_statistic_event where id in (select id from t_statistic_event where sysid = " + str + " order by id asc limit " + i + ")");
        return true;
    }

    public void eventIdCountAdd(String str, String str2) {
        long eventIdCount = getEventIdCount(str, str2);
        if (eventIdCount >= 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(GalleryOpenProvider.COLUMN_COUNT, Long.valueOf(eventIdCount));
            try {
                this.eventCountDB.update(EventCountDBOpenHelper.tableName, contentValues, "eventid = ?", new String[]{str2});
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0036, code lost:
        if (r0 != null) goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long getEventIdCount(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r0 = 0
            r1 = -1
            java.lang.String r6 = "label = ? and eventid = ?"
            java.lang.String[] r7 = new java.lang.String[]{r13, r14}     // Catch: Exception -> 0x0036, all -> 0x002f
            android.database.sqlite.SQLiteDatabase r3 = r12.eventCountDB     // Catch: Exception -> 0x0036, all -> 0x002f
            java.lang.String r4 = "t_statistic_event_count"
            r5 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r0 = r3.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: Exception -> 0x0036, all -> 0x002f
        L_0x0017:
            boolean r12 = r0.moveToNext()     // Catch: Exception -> 0x0036, all -> 0x002f
            if (r12 == 0) goto L_0x002b
            r12 = 0
            r0.getLong(r12)     // Catch: Exception -> 0x0036, all -> 0x002f
            r12 = 1
            r0.getString(r12)     // Catch: Exception -> 0x0036, all -> 0x002f
            r12 = 2
            long r1 = r0.getLong(r12)     // Catch: Exception -> 0x0036, all -> 0x002f
            goto L_0x0017
        L_0x002b:
            r0.close()
            goto L_0x0039
        L_0x002f:
            r12 = move-exception
            if (r0 == 0) goto L_0x0035
            r0.close()
        L_0x0035:
            throw r12
        L_0x0036:
            if (r0 == 0) goto L_0x0039
            goto L_0x002b
        L_0x0039:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.atlas.statistic.db.StatisticSQLiteDB.getEventIdCount(java.lang.String, java.lang.String):long");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004c, code lost:
        if (r1 != null) goto L_0x004e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.atlas.statistic.bean.EventIdCount> getEventIddCount(java.lang.String r12) {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            java.lang.String r5 = "label = ?"
            java.lang.String[] r6 = new java.lang.String[]{r12}     // Catch: Exception -> 0x004c, all -> 0x0045
            android.database.sqlite.SQLiteDatabase r2 = r11.eventCountDB     // Catch: Exception -> 0x004c, all -> 0x0045
            java.lang.String r3 = "t_statistic_event_count"
            r4 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: Exception -> 0x004c, all -> 0x0045
        L_0x001a:
            boolean r11 = r1.moveToNext()     // Catch: Exception -> 0x004c, all -> 0x0045
            if (r11 == 0) goto L_0x004e
            r11 = 0
            r1.getLong(r11)     // Catch: Exception -> 0x004c, all -> 0x0045
            r11 = 1
            java.lang.String r11 = r1.getString(r11)     // Catch: Exception -> 0x004c, all -> 0x0045
            r12 = 2
            long r2 = r1.getLong(r12)     // Catch: Exception -> 0x004c, all -> 0x0045
            r12 = 3
            java.lang.String r12 = r1.getString(r12)     // Catch: Exception -> 0x004c, all -> 0x0045
            com.atlas.statistic.bean.EventIdCount r4 = new com.atlas.statistic.bean.EventIdCount     // Catch: Exception -> 0x004c, all -> 0x0045
            r4.<init>()     // Catch: Exception -> 0x004c, all -> 0x0045
            r4.setCountryCode(r12)     // Catch: Exception -> 0x004c, all -> 0x0045
            r4.setEventId(r11)     // Catch: Exception -> 0x004c, all -> 0x0045
            r4.setCount(r2)     // Catch: Exception -> 0x004c, all -> 0x0045
            r0.add(r4)     // Catch: Exception -> 0x004c, all -> 0x0045
            goto L_0x001a
        L_0x0045:
            r11 = move-exception
            if (r1 == 0) goto L_0x004b
            r1.close()
        L_0x004b:
            throw r11
        L_0x004c:
            if (r1 == 0) goto L_0x0051
        L_0x004e:
            r1.close()
        L_0x0051:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.atlas.statistic.db.StatisticSQLiteDB.getEventIddCount(java.lang.String):java.util.List");
    }

    public List<StatisticsEventBean> getEvents(String str, String str2) {
        StatisticsEventBean statisticsEventBean;
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.eventDB.query(DBOpenHelper.tableName, null, "label = ?", new String[]{str}, null, null, "id asc", str2);
            while (cursor.moveToNext()) {
                try {
                    long j = cursor.getLong(0);
                    String string = cursor.getString(1);
                    String string2 = cursor.getString(2);
                    String string3 = cursor.getString(3);
                    String string4 = cursor.getString(4);
                    String string5 = cursor.getString(5);
                    String string6 = cursor.getString(6);
                    String string7 = cursor.getString(7);
                    String string8 = cursor.getString(8);
                    String string9 = cursor.getString(9);
                    String string10 = cursor.getString(10);
                    String string11 = cursor.getString(11);
                    String string12 = cursor.getString(12);
                    try {
                        long j2 = cursor.getLong(13);
                        String string13 = cursor.getString(14);
                        String string14 = cursor.getString(15);
                        String string15 = cursor.getString(16);
                        String string16 = cursor.getString(17);
                        String string17 = cursor.getString(18);
                        String string18 = cursor.getString(19);
                        try {
                            statisticsEventBean = new StatisticsEventBean();
                            statisticsEventBean.setId(j);
                            statisticsEventBean.setSsid(string);
                            statisticsEventBean.setBssid(string2);
                            statisticsEventBean.setLat(string3);
                            statisticsEventBean.setLng(string4);
                            statisticsEventBean.setLbs(string5);
                            statisticsEventBean.setChan(string6);
                            statisticsEventBean.setSchan(string7);
                            statisticsEventBean.setCtype(string8);
                            statisticsEventBean.setCver(string9);
                            statisticsEventBean.setAppver(string10);
                            statisticsEventBean.setSysid(string11);
                            statisticsEventBean.setEventid(string12);
                            statisticsEventBean.setClttime(j2);
                            statisticsEventBean.setUid(string13);
                            statisticsEventBean.setSsoid(string14);
                            String decrypt = SecurityKeysHelper.decrypt(string15);
                            StatisticLog.ERROR("detailTmp===" + decrypt);
                            statisticsEventBean.setDetail(decrypt);
                            statisticsEventBean.setRegion(string16);
                            statisticsEventBean.setCountryCode(string17);
                            statisticsEventBean.setLabel(string18);
                            arrayList = arrayList;
                        } catch (Exception unused) {
                            arrayList = arrayList;
                        } catch (Throwable unused2) {
                            arrayList = arrayList;
                        }
                        try {
                            arrayList.add(statisticsEventBean);
                            cursor = cursor;
                        } catch (Exception unused3) {
                            cursor = cursor;
                            if (cursor != null) {
                                cursor.close();
                            }
                            return arrayList;
                        } catch (Throwable unused4) {
                            cursor = cursor;
                            if (cursor != null) {
                                cursor.close();
                            }
                            return arrayList;
                        }
                    } catch (Exception unused5) {
                        arrayList = arrayList;
                    } catch (Throwable unused6) {
                        arrayList = arrayList;
                    }
                } catch (Exception unused7) {
                } catch (Throwable unused8) {
                }
            }
            cursor.close();
            return arrayList;
        } catch (Exception unused9) {
        } catch (Throwable unused10) {
        }
    }

    public int getEventsSize(String str) {
        Cursor cursor = null;
        try {
            cursor = this.eventDB.query(DBOpenHelper.tableName, new String[]{"count(*)"}, "label = ?", new String[]{str}, null, null, null, null);
            cursor.moveToFirst();
            int i = cursor.getInt(0);
            cursor.close();
            return i;
        } catch (Exception unused) {
            if (cursor != null) {
                cursor.close();
            }
            return 0;
        } catch (Throwable unused2) {
            if (cursor != null) {
                cursor.close();
            }
            return 0;
        }
    }

    public long getOlderEventTime(String str) {
        Cursor cursor = null;
        try {
            cursor = this.eventDB.query(DBOpenHelper.tableName, null, "label = ?", new String[]{str}, null, null, "id asc", "1");
            cursor.moveToFirst();
            long j = cursor.getLong(3);
            cursor.close();
            return j;
        } catch (Exception unused) {
            if (cursor != null) {
                cursor.close();
            }
            return 0;
        } catch (Throwable unused2) {
            if (cursor != null) {
                cursor.close();
            }
            return 0;
        }
    }

    public int getEventsSize() {
        Cursor query = this.eventDB.query(DBOpenHelper.tableName, new String[]{"count(*)"}, null, null, null, null, null, null);
        query.moveToFirst();
        int i = query.getInt(0);
        query.close();
        return i;
    }
}
