package com.cdv.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.cdv.utils.NvAndroidBitmap;
import com.videoeditor.requestconverter.utils.UriUtils;

/* loaded from: classes5.dex */
public class NvAndroidThumbnail {
    private static final String TAG = "NvAndroidThumbnail";

    public static Bitmap createThumbnail(Context context, String str, boolean z, int i, int i2) {
        ContentResolver contentResolver;
        Cursor cursor;
        Bitmap bitmap;
        Uri uri;
        if (context == null || str == null || str.isEmpty() || (contentResolver = context.getContentResolver()) == null) {
            return null;
        }
        boolean startsWith = str.startsWith(UriUtils.CONTENT_PREFIX);
        NvAndroidBitmap.Size size = new NvAndroidBitmap.Size(i, i2);
        if (!startsWith) {
            if (z) {
                uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            } else {
                uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            }
            cursor = contentResolver.query(uri, new String[]{"_id"}, "_data=?", new String[]{str}, null);
        } else {
            cursor = contentResolver.query(Uri.parse(str), new String[]{"_id"}, null, null, null);
        }
        if (cursor == null || !cursor.moveToFirst()) {
            if (cursor != null) {
                cursor.close();
            }
            return createThumbnailFromFile(context, str, z, size);
        }
        int columnIndex = cursor.getColumnIndex("_id");
        if (columnIndex < 0) {
            cursor.close();
        } else {
            long j = cursor.getLong(columnIndex);
            cursor.close();
            if (z) {
                bitmap = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, j, 1, null);
            } else {
                bitmap = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, j, 1, null);
            }
            if (bitmap != null) {
                return transformSystemGeneratedBitmap(context, bitmap, str, z);
            }
            Log.w(TAG, String.format("Fail to get thumbnail file for media '%d'!", Long.valueOf(j)));
        }
        return createThumbnailFromFile(context, str, z, size);
    }

    private static Bitmap createThumbnailFromFile(Context context, String str, boolean z, NvAndroidBitmap.Size size) {
        if (!z) {
            return NvAndroidBitmap.createRotatedBitmap(context, str, size, 2, false);
        }
        Bitmap createVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str, 1);
        if (createVideoThumbnail == null) {
            Log.e(TAG, String.format("Failed to create video thumbnail bitmap for '%s'!", str));
        }
        return createVideoThumbnail;
    }

    private static Bitmap transformSystemGeneratedBitmap(Context context, Bitmap bitmap, String str, boolean z) {
        if (bitmap == null) {
            return null;
        }
        return bitmap;
    }
}
