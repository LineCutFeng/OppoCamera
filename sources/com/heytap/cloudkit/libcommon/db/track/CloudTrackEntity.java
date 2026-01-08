package com.heytap.cloudkit.libcommon.db.track;

import android.content.ContentValues;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.fv3;
import com.oplus.aiunit.vision.kv3;
import com.oplus.aiunit.vision.t65;
import java.util.HashMap;
import java.util.UUID;

@Entity(tableName = CloudTrackEntity.TABLE_NAME)
@Keep
/* loaded from: classes6.dex */
public class CloudTrackEntity {
    private static final String KEY_TRACK_CONTENT = "track_content";
    private static final String KEY_TRACK_ID = "track_id";
    private static final String KEY_TRACK_TYPE = "track_type";
    public static final String TABLE_NAME = "CloudTrackEntity";
    @ColumnInfo(name = KEY_TRACK_CONTENT)
    private String trackContent;
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = KEY_TRACK_ID)
    private long trackId;
    @ColumnInfo(name = KEY_TRACK_TYPE)
    private int trackType;

    public static CloudTrackEntity parseContentValue(ContentValues contentValues) {
        CloudTrackEntity cloudTrackEntity = new CloudTrackEntity();
        cloudTrackEntity.setTrackContent(contentValues.getAsString(KEY_TRACK_CONTENT));
        cloudTrackEntity.setTrackType(contentValues.getAsInteger(KEY_TRACK_TYPE).intValue());
        return cloudTrackEntity;
    }

    @Nullable
    public static ContentValues parseTrackEvent(kv3 kv3) {
        ContentValues contentValues = new ContentValues();
        HashMap hashMap = kv3.f6480a;
        hashMap.put(AddressInfo.COLUMN_TIMESTAMP, Long.valueOf(fv3.a()));
        hashMap.put("uniqId", UUID.randomUUID().toString().replaceAll("[-]", ""));
        String d = t65.d(hashMap);
        if (TextUtils.isEmpty(d)) {
            return null;
        }
        el3.a("CloudTrackUtils", "insert = " + d);
        contentValues.put(KEY_TRACK_CONTENT, d);
        contentValues.put(KEY_TRACK_TYPE, Integer.valueOf(kv3.e.ordinal()));
        return contentValues;
    }

    public String getTrackContent() {
        return this.trackContent;
    }

    public long getTrackId() {
        return this.trackId;
    }

    public int getTrackType() {
        return this.trackType;
    }

    public void setTrackContent(String str) {
        this.trackContent = str;
    }

    public void setTrackId(long j) {
        this.trackId = j;
    }

    public void setTrackType(int i) {
        this.trackType = i;
    }
}
