package com.oplus.tbl.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.offline.DownloadRequest;
import com.oplus.tbl.exoplayer2.util.AtomicFile;
import com.oplus.tbl.exoplayer2.util.Util;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

@Deprecated
/* loaded from: classes11.dex */
final class ActionFile {
    private static final String DOWNLOAD_TYPE_DASH = "dash";
    private static final String DOWNLOAD_TYPE_HLS = "hls";
    private static final String DOWNLOAD_TYPE_PROGRESSIVE = "progressive";
    private static final String DOWNLOAD_TYPE_SS = "ss";
    private static final int VERSION = 0;
    private final AtomicFile atomicFile;

    public ActionFile(File file) {
        this.atomicFile = new AtomicFile(file);
    }

    private static String generateDownloadId(Uri uri, @Nullable String str) {
        if (str != null) {
            return str;
        }
        return uri.toString();
    }

    private static String inferMimeType(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 3680) {
            if (str.equals(DOWNLOAD_TYPE_SS)) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode == 103407) {
            if (str.equals(DOWNLOAD_TYPE_HLS)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != 3075986) {
            if (hashCode == 1131547531 && str.equals(DOWNLOAD_TYPE_PROGRESSIVE)) {
                c = 3;
            }
            c = 65535;
        } else {
            if (str.equals(DOWNLOAD_TYPE_DASH)) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            return "application/dash+xml";
        }
        if (c == 1) {
            return "application/x-mpegURL";
        }
        if (c != 2) {
            return "video/x-unknown";
        }
        return "application/vnd.ms-sstr+xml";
    }

    private static DownloadRequest readDownloadRequest(DataInputStream dataInputStream) {
        byte[] bArr;
        boolean z;
        String str;
        String readUTF = dataInputStream.readUTF();
        int readInt = dataInputStream.readInt();
        Uri parse = Uri.parse(dataInputStream.readUTF());
        boolean readBoolean = dataInputStream.readBoolean();
        int readInt2 = dataInputStream.readInt();
        String str2 = null;
        if (readInt2 != 0) {
            bArr = new byte[readInt2];
            dataInputStream.readFully(bArr);
        } else {
            bArr = null;
        }
        boolean z2 = true;
        if (readInt != 0 || !DOWNLOAD_TYPE_PROGRESSIVE.equals(readUTF)) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = new ArrayList();
        if (!z) {
            int readInt3 = dataInputStream.readInt();
            for (int i = 0; i < readInt3; i++) {
                arrayList.add(readKey(readUTF, readInt, dataInputStream));
            }
        }
        if (readInt >= 2 || (!DOWNLOAD_TYPE_DASH.equals(readUTF) && !DOWNLOAD_TYPE_HLS.equals(readUTF) && !DOWNLOAD_TYPE_SS.equals(readUTF))) {
            z2 = false;
        }
        if (!z2 && dataInputStream.readBoolean()) {
            str2 = dataInputStream.readUTF();
        }
        if (readInt < 3) {
            str = generateDownloadId(parse, str2);
        } else {
            str = dataInputStream.readUTF();
        }
        if (!readBoolean) {
            return new DownloadRequest.Builder(str, parse).setMimeType(inferMimeType(readUTF)).setStreamKeys(arrayList).setCustomCacheKey(str2).setData(bArr).build();
        }
        throw new DownloadRequest.UnsupportedRequestException();
    }

    private static StreamKey readKey(String str, int i, DataInputStream dataInputStream) {
        int i2;
        int i3;
        int i4;
        if ((DOWNLOAD_TYPE_HLS.equals(str) || DOWNLOAD_TYPE_SS.equals(str)) && i == 0) {
            i4 = dataInputStream.readInt();
            i3 = dataInputStream.readInt();
            i2 = 0;
        } else {
            int readInt = dataInputStream.readInt();
            int readInt2 = dataInputStream.readInt();
            int readInt3 = dataInputStream.readInt();
            i2 = readInt;
            i4 = readInt2;
            i3 = readInt3;
        }
        return new StreamKey(i2, i4, i3);
    }

    public void delete() {
        this.atomicFile.delete();
    }

    public boolean exists() {
        return this.atomicFile.exists();
    }

    public DownloadRequest[] load() {
        if (!exists()) {
            return new DownloadRequest[0];
        }
        InputStream inputStream = null;
        try {
            inputStream = this.atomicFile.openRead();
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            int readInt = dataInputStream.readInt();
            if (readInt <= 0) {
                int readInt2 = dataInputStream.readInt();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < readInt2; i++) {
                    try {
                        arrayList.add(readDownloadRequest(dataInputStream));
                    } catch (DownloadRequest.UnsupportedRequestException unused) {
                    }
                }
                return (DownloadRequest[]) arrayList.toArray(new DownloadRequest[0]);
            }
            throw new IOException("Unsupported action file version: " + readInt);
        } finally {
            Util.closeQuietly(inputStream);
        }
    }
}
