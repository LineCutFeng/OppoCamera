package com.oplus.cardwidget.dataLayer.cache;

import android.content.SharedPreferences;
import androidx.preference.PreferenceManager;
import com.oplus.aiunit.vision.ubo;
import com.oplus.aiunit.vision.yxh;
import com.oplus.cardwidget.util.Logger;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/oplus/cardwidget/dataLayer/cache/CardParamCache;", "Lcom/oplus/cardwidget/dataLayer/cache/BaseKeyValueCache;", "()V", "layoutParams", "", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "get", "key", IndexProtocol.METHOD_UPDATE, "", "value", "Companion", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class CardParamCache extends ubo {
    public static final a Companion = new a();
    private static final String TAG = "CardParamCache";
    private final Map<String, String> layoutParams = new LinkedHashMap();
    private SharedPreferences sharedPreferences;

    /* loaded from: classes7.dex */
    public static final class a {
    }

    public CardParamCache() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getContext());
        Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(context)");
        this.sharedPreferences = defaultSharedPreferences;
    }

    @Override // com.oplus.aiunit.vision.ubo
    public String get(String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "key");
        Logger.INSTANCE.d(TAG, "get card param key: " + str + ' ');
        synchronized (this.layoutParams) {
            str2 = this.layoutParams.get(str);
            if (str2 == null) {
                str2 = this.sharedPreferences.getString(str, null);
                if (str2 == null) {
                    str2 = null;
                } else {
                    this.layoutParams.put(str, str2);
                }
            }
        }
        return str2;
    }

    @Override // com.oplus.aiunit.vision.ubo
    public boolean update(String str, String str2) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "key");
        Logger logger = Logger.INSTANCE;
        StringBuilder a2 = yxh.a("update key: ", str, " value size is null : ");
        if (str2 == null) {
            z = true;
        } else {
            z = false;
        }
        a2.append(z);
        logger.d(TAG, a2.toString());
        synchronized (this.layoutParams) {
            this.layoutParams.put(str, str2);
            this.sharedPreferences.edit().putString(str, str2).apply();
        }
        return true;
    }
}
