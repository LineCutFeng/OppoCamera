package com.oplus.tingle.ipc.internal;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.emd;
import com.oplus.aiunit.vision.itk;
import com.oplus.aiunit.vision.k4o;
import com.oplus.aiunit.vision.m4o;
import com.oplus.aiunit.vision.n0c;
import com.oplus.aiunit.vision.o3o;
import com.oplus.aiunit.vision.oa5;
import com.oplus.aiunit.vision.st;
import com.oplus.aiunit.vision.woe;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
public class TingleProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        n0c.d(getContext());
        Context context = getContext();
        if (context.getApplicationInfo().packageName.equals(oa5.c())) {
            return true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = itk.f5632a;
        if (context instanceof Application) {
            Application application = (Application) context;
        } else {
            Application application2 = (Application) context.getApplicationContext();
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = itk.f5632a;
        copyOnWriteArrayList2.add(new st());
        copyOnWriteArrayList2.add(new woe());
        copyOnWriteArrayList2.add(new emd());
        copyOnWriteArrayList2.add(new m4o());
        copyOnWriteArrayList2.add(new o3o());
        copyOnWriteArrayList2.add(new k4o());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
