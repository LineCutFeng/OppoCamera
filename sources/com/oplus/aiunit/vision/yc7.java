package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.ActivityRecognizeEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;

/* compiled from: ExceptionEntity.java */
/* loaded from: classes11.dex */
public final class yc7 {

    /* renamed from: a  reason: collision with root package name */
    public long f12491a = 0;
    @umm
    public long moduleId = 0;
    @umm
    public long eventTime = 0;
    @umm
    public String exception = "";
    @umm
    public long count = 1;
    @umm
    public String moduleVersion = "";
    @umm
    public String md5 = "";
    @umm
    public String kvProperties = "";

    public static yc7 a(Cursor cursor) {
        yc7 yc7 = new yc7();
        yc7.f12491a = cursor.getLong(cursor.getColumnIndex("_id"));
        yc7.moduleId = cursor.getLong(cursor.getColumnIndex("module_id"));
        yc7.eventTime = cursor.getLong(cursor.getColumnIndex(ActivityRecognizeEvent.BUNDLE_KEY_EVENT_TIME));
        yc7.exception = cursor.getString(cursor.getColumnIndex("exception"));
        yc7.count = cursor.getLong(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT));
        yc7.moduleVersion = cursor.getString(cursor.getColumnIndex("module_version"));
        yc7.md5 = cursor.getString(cursor.getColumnIndex("md5"));
        yc7.kvProperties = cursor.getString(cursor.getColumnIndex("kv_properties"));
        return yc7;
    }
}
