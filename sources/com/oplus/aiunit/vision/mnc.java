package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.OperationApplicationException;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.providers.downloads.Downloads;
import com.oplus.dmp.sdk.BusinessConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Supplier;

/* compiled from: MediaStoreDbDao.java */
/* loaded from: classes9.dex */
public final class mnc implements z7a {
    public static final HashMap b;
    public static Supplier<Boolean> c = null;

    /* renamed from: a  reason: collision with root package name */
    public final ContentResolver f7246a;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(0, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        hashMap.put(1, "images/media");
        hashMap.put(2, "video/media");
        hashMap.put(3, "audio/media");
        hashMap.put(4, Downloads.Impl.AUTHORITY);
    }

    public mnc(Context context) {
        this.f7246a = context.getContentResolver();
    }

    @NonNull
    public static Uri k(@NonNull Uri uri, @NonNull l55 l55) {
        if (l55.e.size() <= 0) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        for (Map.Entry<String, String> entry : l55.e.entrySet()) {
            buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return buildUpon.build();
    }

    public static boolean l() {
        Boolean bool;
        Supplier<Boolean> supplier = c;
        if (supplier == null || (bool = supplier.get()) == null) {
            return true;
        }
        if (!bool.booleanValue()) {
            kg8.e("MediaStoreDbDao", "isAllowVisitMediaStore, isAllowDoMediaSync is false", null);
        }
        return bool.booleanValue();
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final <Result> Result a(gfi<Result> gfi) {
        throw new UnsupportedOperationException();
    }

    @Override // com.oplus.aiunit.vision.z7a
    @NonNull
    public final Uri b(int i, @Nullable String str) {
        String str2 = (String) b.get(Integer.valueOf(i));
        if (TextUtils.isEmpty(str)) {
            str = "external";
        }
        if (TextUtils.isEmpty(str2)) {
            kg8.K("MediaStoreDbDao", "getDaoUri: tableType : " + i + "  map is null", null);
        }
        return new Uri.Builder().scheme("content").authority("media").appendPath(str).appendEncodedPath(str2).build();
    }

    @Override // com.oplus.aiunit.vision.z7a
    @Nullable
    public final Uri c(x2b x2b) {
        Uri uri = null;
        if (!l()) {
            return null;
        }
        try {
            s6o.b();
            try {
                qi8.d("MediaStoreDbDao.insert");
                ContentValues convert = x2b.f.convert(null);
                x65.b(convert);
                uri = this.f7246a.insert(g(x2b), convert);
            } catch (Exception e) {
                kg8.o("MediaStoreDbDao", "insert: ", e);
            }
            return uri;
        } finally {
            qi8.g();
        }
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final int d(ld5 ld5) {
        int i = -1;
        if (!l()) {
            return -1;
        }
        try {
            s6o.b();
            try {
                qi8.d("MediaStoreDbDao.delete");
                i = this.f7246a.delete(g(ld5), ld5.f, ld5.g);
            } catch (Exception e) {
                kg8.o("MediaStoreDbDao", "delete: ", e);
            }
            return i;
        } finally {
            qi8.g();
        }
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final int e(tg2 tg2) {
        int i = -1;
        if (!l()) {
            return -1;
        }
        try {
            s6o.b();
            try {
                qi8.d("MediaStoreDbDao.bulkInsert");
                i = this.f7246a.bulkInsert(g(tg2), tg2.f.convert(null));
            } catch (Exception e) {
                kg8.o("MediaStoreDbDao", "bulkInsert: ", e);
            }
            return i;
        } finally {
            qi8.g();
        }
    }

    @Override // com.oplus.aiunit.vision.z7a
    @NonNull
    public final String f(int i) {
        return (String) b.get(Integer.valueOf(i));
    }

    @Override // com.oplus.aiunit.vision.z7a
    @NonNull
    public final <Result> Uri g(@NonNull l55<Result> l55) {
        return k(b(l55.b, l55.d), l55);
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final int h(h6n h6n) {
        int i = -1;
        if (!l()) {
            return -1;
        }
        s6o.b();
        try {
            try {
                qi8.d("MediaStoreDbDao.update");
                ContentResolver contentResolver = this.f7246a;
                Uri g = g(h6n);
                ContentValues convert = h6n.f.convert(null);
                convert.remove("_data");
                i = contentResolver.update(g, convert, h6n.g, h6n.h);
            } catch (Exception e) {
                kg8.o("MediaStoreDbDao", "update: ", e);
            }
            return i;
        } finally {
            qi8.g();
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x015f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:53:0x0164 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [Result] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x015f, code lost:
        if (((??[int, boolean, OBJECT, ARRAY, byte, short, char]) r2) != r13) goto L_0x0171;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x016f, code lost:
        if (r13 == null) goto L_0x0174;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0171, code lost:
        com.oplus.aiunit.vision.yfa.a(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0174, code lost:
        com.oplus.aiunit.vision.qi8.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0177, code lost:
        return (Result) r2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x017d  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.z7a
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <Result> Result i(com.oplus.aiunit.vision.ebi<Result> r14) {
        /*
        // Method dump skipped, instructions count: 388
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mnc.i(com.oplus.aiunit.vision.ebi):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final oz1[] j(nz1 nz1) {
        int i = 0;
        if (!l()) {
            return new oz1[0];
        }
        try {
            s6o.b();
            oz1[] oz1Arr = new oz1[0];
            try {
                qi8.d("MediaStoreDbDao.applyBatch");
                ArrayList arrayList = nz1.f;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((l55) it.next()).convert(this));
                }
                while (i < arrayList2.size()) {
                    int i2 = i + 500;
                    oz1Arr = (oz1[]) x65.a(oz1Arr, oz1.a(this.f7246a.applyBatch("media", new ArrayList<>(arrayList2.subList(i, Math.min(i2, arrayList2.size()))))));
                    i = i2;
                }
            } catch (OperationApplicationException | RemoteException e) {
                kg8.o("MediaStoreDbDao", "applyBatch: ", e);
            }
            return oz1Arr;
        } finally {
            qi8.g();
        }
    }
}
