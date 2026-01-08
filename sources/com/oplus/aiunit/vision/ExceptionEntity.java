package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.ActivityRecognizeEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;

/* loaded from: classes6.dex */
public class ExceptionEntity implements xnm {

    /* renamed from: a  reason: collision with root package name */
    public long f1734a = 0;
    public long b = 0;
    @vmm
    public long eventTime = 0;
    @vmm
    public String exception = "";
    @vmm
    public long count = 1;
    @vmm
    public String moduleVersion = "";
    @vmm
    public String md5 = "";
    @vmm
    public String kvProperties = "";

    public static ExceptionEntity a(Cursor cursor) {
        ExceptionEntity exceptionEntity = new ExceptionEntity();
        exceptionEntity.f1734a = cursor.getLong(cursor.getColumnIndex("_id"));
        exceptionEntity.b = cursor.getLong(cursor.getColumnIndex("module_id"));
        exceptionEntity.eventTime = cursor.getLong(cursor.getColumnIndex(ActivityRecognizeEvent.BUNDLE_KEY_EVENT_TIME));
        exceptionEntity.exception = cursor.getString(cursor.getColumnIndex("exception"));
        exceptionEntity.count = cursor.getLong(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT));
        exceptionEntity.moduleVersion = cursor.getString(cursor.getColumnIndex("module_version"));
        exceptionEntity.md5 = cursor.getString(cursor.getColumnIndex("md5"));
        exceptionEntity.kvProperties = cursor.getString(cursor.getColumnIndex("kv_properties"));
        return exceptionEntity;
    }
}
