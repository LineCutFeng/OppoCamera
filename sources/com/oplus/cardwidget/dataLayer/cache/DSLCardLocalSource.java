package com.oplus.cardwidget.dataLayer.cache;

import android.content.SharedPreferences;
import androidx.preference.PreferenceManager;
import com.oplus.aiunit.vision.nao;
import com.oplus.aiunit.vision.yxh;
import com.oplus.cardwidget.interfaceLayer.DataConvertHelperKt;
import com.oplus.cardwidget.util.Logger;
import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/oplus/cardwidget/dataLayer/cache/DSLCardLocalSource;", "Lcom/oplus/cardwidget/dataLayer/cache/BaseCardSource;", "()V", "sharedPreferences", "Landroid/content/SharedPreferences;", "get", "", "cardId", "", IndexProtocol.METHOD_UPDATE, "", "value", "Companion", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class DSLCardLocalSource extends nao {
    public static final a Companion = new a();
    private static final String TAG = "DSLCardLocalSource";
    private SharedPreferences sharedPreferences;

    /* loaded from: classes7.dex */
    public static final class a {
    }

    public DSLCardLocalSource() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getContext());
        Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(context)");
        this.sharedPreferences = defaultSharedPreferences;
    }

    @Override // com.oplus.aiunit.vision.nao
    public byte[] get(String str) {
        Intrinsics.checkNotNullParameter(str, "cardId");
        Logger.INSTANCE.d(TAG, Intrinsics.stringPlus("get cardId: ", str));
        String string = this.sharedPreferences.getString(str, "");
        if (string == null) {
            return null;
        }
        return DataConvertHelperKt.convertToByteArray(string);
    }

    @Override // com.oplus.aiunit.vision.nao
    public void update(String str, byte[] bArr) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "cardId");
        Logger logger = Logger.INSTANCE;
        StringBuilder a2 = yxh.a("update cardId: ", str, " value size is: ");
        if (bArr == null) {
            num = null;
        } else {
            num = Integer.valueOf(bArr.length);
        }
        a2.append(num);
        logger.d(TAG, a2.toString());
        if (bArr != null) {
            this.sharedPreferences.edit().putString(str, DataConvertHelperKt.convertToString(bArr)).apply();
        }
    }
}
