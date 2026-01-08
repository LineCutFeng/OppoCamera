package com.oua.classifier.util;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class FileDescriptorCreator implements AutoCloseable {
    private static final String TAG = "ouaFDCreator";
    private final ContentResolver contentResolver;
    private List<ParcelFileDescriptor> fdList = new ArrayList();
    private final Uri uri;

    public FileDescriptorCreator(ContentResolver contentResolver, Uri uri) {
        this.contentResolver = contentResolver;
        this.uri = uri;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        for (ParcelFileDescriptor parcelFileDescriptor : this.fdList) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException e) {
                Log.e(TAG, "Close file descriptor fails");
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
    }

    public int create() {
        try {
            ParcelFileDescriptor openFileDescriptor = this.contentResolver.openFileDescriptor(this.uri, "r");
            this.fdList.add(openFileDescriptor);
            int detachFd = openFileDescriptor.detachFd();
            Log.d(TAG, "Create fd=" + detachFd + ", for uri=" + this.uri.toString());
            return detachFd;
        } catch (FileNotFoundException e) {
            Log.e(TAG, "Create FD fails. Uri=" + this.uri.toString());
            e.printStackTrace();
            return -1;
        }
    }
}
