package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.gallery.videoeditorpage.R$array;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.io.FileNotFoundException;

/* compiled from: UriUtils.java */
/* loaded from: classes11.dex */
public final class w7n {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f11594a = 0;

    static {
        zt4.f13129a.getResources().getStringArray(R$array.domain_white_list);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0046 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x000a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    public static Uri a(@NonNull Context context, @NonNull String str) {
        Throwable th;
        Uri contentUri;
        Exception e;
        Cursor cursor;
        Uri uri = null;
        uri = null;
        uri = null;
        Cursor cursor2 = null;
        if (context == 0 || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            contentUri = MediaStore.Files.getContentUri("external");
        } catch (Throwable th2) {
            th = th2;
            cursor2 = context;
        }
        try {
            cursor = context.getContentResolver().query(contentUri, null, "_display_name= ?", new String[]{str.substring(str.lastIndexOf("/") + 1)}, null);
            try {
                boolean moveToFirst = cursor.moveToFirst();
                context = cursor;
                if (moveToFirst) {
                    int columnIndex = cursor.getColumnIndex("_id");
                    context = cursor;
                    if (columnIndex >= 0) {
                        uri = ContentUris.withAppendedId(contentUri, cursor.getLong(columnIndex));
                        context = cursor;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                kg8.K("UriUtils", "getMediaUriByPath exception: ", e);
                context = cursor;
                t9n.a(context);
                return uri;
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            t9n.a(cursor2);
            throw th;
        }
        t9n.a(context);
        return uri;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(UriUtils.CONTENT_PREFIX);
    }

    public static Bitmap c(Uri uri, ib5 ib5) {
        Throwable th;
        ParcelFileDescriptor parcelFileDescriptor;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        try {
            try {
                parcelFileDescriptor = zt4.f13129a.getContentResolver().openFileDescriptor(uri, "r");
            } catch (FileNotFoundException e) {
                kg8.l("UriUtils", 3, "openUri, fail:" + e.getMessage(), null);
                parcelFileDescriptor = null;
            }
            if (parcelFileDescriptor != null) {
                try {
                    if (parcelFileDescriptor.getFileDescriptor() != null) {
                        Bitmap decodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor());
                        t9n.b(parcelFileDescriptor);
                        return decodeFileDescriptor;
                    }
                } catch (Throwable th2) {
                    parcelFileDescriptor2 = parcelFileDescriptor;
                    th = th2;
                    t9n.b(parcelFileDescriptor2);
                    throw th;
                }
            }
            t9n.b(parcelFileDescriptor);
            return null;
        } catch (Throwable th3) {
            th = th3;
            t9n.b(parcelFileDescriptor2);
            throw th;
        }
    }
}
