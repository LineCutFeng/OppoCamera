package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.DeadObjectException;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Map;

/* compiled from: ContentProviderRecorder.java */
/* loaded from: classes11.dex */
public final class mt4 implements mja {

    /* renamed from: a */
    public static ContentProviderClient f7322a;

    public static boolean c(Context context, String str, ContentValues contentValues) {
        ContentProviderClient contentProviderClient;
        bkl dkc;
        Uri parse = Uri.parse(str);
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            if (zzb.f13200a) {
                Log.d("OplusTrack-".concat("ContentProviderRecorder"), "get resolver failed.");
            }
            return false;
        }
        boolean equals = TextUtils.equals(str, "content://com.oplus.statistics.provider/track_event");
        if (!equals || f7322a == null) {
            contentProviderClient = null;
        } else {
            if (zzb.f13200a) {
                Log.d("OplusTrack-".concat("ContentProviderRecorder"), str + " use ContentProviderClient from cache");
            }
            contentProviderClient = f7322a;
        }
        try {
            if (contentProviderClient == null) {
                try {
                    contentProviderClient = contentResolver.acquireUnstableContentProviderClient(parse);
                    if (equals && contentProviderClient != null) {
                        f7322a = contentProviderClient;
                    }
                } catch (DeadObjectException e) {
                    if (f7322a == null || !equals) {
                        Log.e("OplusTrack-".concat("ContentProviderRecorder"), "insert DeadObjectException:" + e);
                        if (!equals && contentProviderClient != null) {
                            if (zzb.f13200a) {
                                Log.d("OplusTrack-".concat("ContentProviderRecorder"), lda.b("cpc close: ", str));
                            }
                            contentProviderClient.close();
                        }
                        return false;
                    }
                    Log.w("OplusTrack-".concat("ContentProviderRecorder"), "insert DeadObjectException:" + e);
                    try {
                        contentProviderClient = contentResolver.acquireUnstableContentProviderClient(parse);
                        if (contentProviderClient != null) {
                            f7322a = contentProviderClient;
                        }
                        if (contentProviderClient == null) {
                            if (zzb.f13200a) {
                                Log.d("OplusTrack-".concat("ContentProviderRecorder"), "get provider client failed.");
                            }
                            if (!equals && contentProviderClient != null) {
                                if (zzb.f13200a) {
                                    Log.d("OplusTrack-".concat("ContentProviderRecorder"), lda.b("cpc close: ", str));
                                }
                                contentProviderClient.close();
                            }
                            return false;
                        }
                        contentProviderClient.insert(parse, contentValues);
                        if (equals) {
                            return true;
                        }
                        dkc = new dkc(str);
                    } catch (Exception unused) {
                        Log.e("OplusTrack-".concat("ContentProviderRecorder"), "insert exception:" + e);
                        f7322a = null;
                        if (!equals && contentProviderClient != null) {
                            if (zzb.f13200a) {
                                Log.d("OplusTrack-".concat("ContentProviderRecorder"), lda.b("cpc close: ", str));
                            }
                            contentProviderClient.close();
                        }
                        return false;
                    }
                } catch (Exception e2) {
                    if (equals) {
                        f7322a = null;
                    }
                    Log.e("OplusTrack-".concat("ContentProviderRecorder"), "insert exception:" + e2);
                    if (!equals && contentProviderClient != null) {
                        if (zzb.f13200a) {
                            Log.d("OplusTrack-".concat("ContentProviderRecorder"), lda.b("cpc close: ", str));
                        }
                        contentProviderClient.close();
                    }
                    return false;
                }
            }
            if (contentProviderClient == null) {
                if (zzb.f13200a) {
                    Log.d("OplusTrack-".concat("ContentProviderRecorder"), "get provider client failed.");
                }
                if (!equals && contentProviderClient != null) {
                    if (zzb.f13200a) {
                        Log.d("OplusTrack-".concat("ContentProviderRecorder"), lda.b("cpc close: ", str));
                    }
                    contentProviderClient.close();
                }
                return false;
            }
            contentProviderClient.insert(parse, contentValues);
            if (equals) {
                return true;
            }
            dkc = new xle(str);
            zzb.d("ContentProviderRecorder", dkc);
            contentProviderClient.close();
            return true;
        } catch (Throwable th) {
            if (!equals && contentProviderClient != null) {
                if (zzb.f13200a) {
                    Log.d("OplusTrack-".concat("ContentProviderRecorder"), lda.b("cpc close: ", str));
                }
                contentProviderClient.close();
            }
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.mja
    public final void a(@NonNull Context context, @NonNull imm imm) {
        ContentValues contentValues = new ContentValues();
        for (Map.Entry entry : new ArrayMap(imm.b).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                contentValues.put(str, (String) value);
            } else if (value instanceof Integer) {
                contentValues.put(str, (Integer) value);
            } else if (value instanceof Long) {
                contentValues.put(str, (Long) value);
            } else if (value instanceof Boolean) {
                contentValues.put(str, (Boolean) value);
            }
        }
        c(context, "content://com.oplus.statistics.provider/track_event", contentValues);
    }
}
